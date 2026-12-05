import hudson.security.FullControlOnceLoggedInAuthorizationStrategy
import hudson.security.HudsonPrivateSecurityRealm
import hudson.plugins.git.BranchSpec
import hudson.plugins.git.GitSCM
import hudson.plugins.git.UserRemoteConfig
import jenkins.model.Jenkins
import org.jenkinsci.plugins.workflow.cps.CpsScmFlowDefinition
import org.jenkinsci.plugins.workflow.job.WorkflowJob

def jenkins = Jenkins.get()
def adminId = System.getenv('JENKINS_ADMIN_ID') ?: 'admin'
def adminPassword = System.getenv('JENKINS_ADMIN_PASSWORD')
def repositoryUrl = System.getenv('GITHUB_REPO_URL')

if (!adminPassword) {
    throw new IllegalStateException('JENKINS_ADMIN_PASSWORD precisa estar definido')
}
if (!repositoryUrl) {
    throw new IllegalStateException('GITHUB_REPO_URL precisa estar definido')
}

def securityRealm = new HudsonPrivateSecurityRealm(false)
securityRealm.createAccount(adminId, adminPassword)
jenkins.setSecurityRealm(securityRealm)
jenkins.setAuthorizationStrategy(new FullControlOnceLoggedInAuthorizationStrategy())

def createPipeline = { String jobName, String branchName, String description ->
    def job = jenkins.getItem(jobName) as WorkflowJob
    if (job == null) {
        job = jenkins.createProject(WorkflowJob, jobName)
    }
    job.setDescription(description)
    def scm = new GitSCM(
        [new UserRemoteConfig(repositoryUrl, null, null, null)],
        [new BranchSpec("*/${branchName}")],
        false,
        [],
        null,
        null,
        []
    )
    def definition = new CpsScmFlowDefinition(scm, 'Jenkinsfile')
    definition.setLightweight(true)
    job.setDefinition(definition)
    job.setDisabled(false)
    job.save()
}

createPipeline(
    'cenario-1-sucesso',
    'main',
    'Execução manual: o build gera o JAR e os quatro testes passam em outro contêiner.'
)
createPipeline(
    'cenario-2-falha-compilacao',
    'scenario/build-failure',
    'Execução manual: um erro de sintaxe Java interrompe o build antes da etapa de testes.'
)

jenkins.save()

