import fs from "node:fs/promises";
import path from "node:path";
import process from "node:process";
import { chromium } from "playwright";

const [jobName, expectedResult, outputName, focusText] = process.argv.slice(2);
if (!jobName || !expectedResult || !outputName) {
  throw new Error("Uso: node record-jenkins-scenario.mjs JOB RESULTADO ARQUIVO.webm");
}

const envText = await fs.readFile(".env", "utf8");
const localEnv = Object.fromEntries(
  envText
    .split(/\r?\n/)
    .filter(Boolean)
    .map((line) => {
      const separator = line.indexOf("=");
      return [line.slice(0, separator), line.slice(separator + 1)];
    }),
);

const evidenceDir = path.resolve("evidencias");
const rawVideoDir = path.join(evidenceDir, "raw-video");
await fs.mkdir(rawVideoDir, { recursive: true });

const browser = await chromium.launch({
  headless: true,
  executablePath: "/usr/bin/google-chrome",
  args: ["--no-sandbox"],
});
const authenticationContext = await browser.newContext({
  viewport: { width: 1440, height: 900 },
});
const authenticationPage = await authenticationContext.newPage();

await authenticationPage.goto("http://127.0.0.1:8088/login", {
  waitUntil: "domcontentloaded",
});
await authenticationPage.locator("#j_username").fill(localEnv.JENKINS_ADMIN_ID);
await authenticationPage
  .locator("input[name='j_password']")
  .fill(localEnv.JENKINS_ADMIN_PASSWORD);
await authenticationPage.getByRole("button", { name: /sign in|entrar/i }).click();
await authenticationPage.waitForLoadState("networkidle");
const storageState = await authenticationContext.storageState();
await authenticationContext.close();

const context = await browser.newContext({
  viewport: { width: 1440, height: 900 },
  storageState,
  recordVideo: { dir: rawVideoDir, size: { width: 1440, height: 900 } },
});
const page = await context.newPage();

await page.goto(`http://127.0.0.1:8088/job/${jobName}/`, { waitUntil: "networkidle" });
await page.getByText(/Build Now|Construir agora/i).click();
await page.waitForTimeout(1500);
await page.goto(`http://127.0.0.1:8088/job/${jobName}/lastBuild/console`, {
  waitUntil: "domcontentloaded",
});

await page.waitForFunction(
  (result) => document.body.innerText.includes(`Finished: ${result}`),
  expectedResult,
  { timeout: 180_000 },
);
if (focusText) {
  await page.getByText(focusText, { exact: false }).first().scrollIntoViewIfNeeded();
} else {
  await page.evaluate(() => window.scrollTo(0, document.body.scrollHeight));
}
await page.waitForTimeout(2500);
await page.screenshot({
  path: path.join(evidenceDir, `${outputName.replace(/\.webm$/, "")}.png`),
  fullPage: false,
});

const recordedVideo = page.video();
await context.close();
const recordedPath = await recordedVideo.path();
await fs.copyFile(recordedPath, path.join(evidenceDir, outputName));
await browser.close();

console.log(`Vídeo: ${path.join(evidenceDir, outputName)}`);

