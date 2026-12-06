# Jenkins com build e testes em contêineres isolados

Projeto da terceira atividade prática de Gerência de Configuração (UFAM, 2026/2). O pipeline usa um contêiner `eclipse-temurin` para compilar e empacotar o código e um segundo contêiner `maven` para compilar e executar os testes JUnit contra o JAR produzido na etapa anterior.

## Entrega

- [Apresentação no Google Slides](https://docs.google.com/presentation/d/14jdXYM90kFvyEGZBet4NahKbMYH20TArHLgBZVIi84o)
- [Assistir ao cenário 1 no Drive institucional](https://drive.google.com/file/d/1LVjjUVQD9LrwJSa5UP5dzYJ-Uc48wuIF/view)
- [Assistir ao cenário 2 no Drive institucional](https://drive.google.com/file/d/14TkKZGhqWb_3IYgLh-HYtQQtbKsKrsCG/view)
- [Pasta oficial de entrega](https://drive.google.com/drive/folders/1MAT27y8zCJz8a95ZkTgEsRym5HfTtvBB)
- [Código e configurações no GitHub](https://github.com/miguelmoraesx/jenkins-docker-containers-ufam)

## Arquitetura

1. O Jenkins obtém o código do GitHub.
2. O serviço `build` compila apenas `src/main/java` e grava `temperature-converter.jar` no volume `gc_build_artifacts`.
3. O serviço `test` executa em outro contêiner e monta o volume de artefatos como somente leitura. O checkout também fica visível em modo somente leitura para localizar o projeto de testes, mas o `pom.xml` não compila os fontes principais: os quatro testes JUnit usam o JAR entregue pela etapa de build.
4. O Jenkins publica o resultado de cada etapa. Uma falha de compilação impede a execução dos testes.

## Executar build e testes sem Jenkins

```bash
./scripts/setup-local.sh
./scripts/run-local-pipeline.sh
```

## Iniciar o Jenkins

```bash
docker compose build jenkins
docker compose up -d jenkins
docker compose logs -f jenkins
```

Abra `http://localhost:8088`, entre com `admin` e a senha do arquivo `.env`. A inicialização cria dois jobs:

- `cenario-1-sucesso`, ligado à branch `main`;
- `cenario-2-falha-compilacao`, ligado à branch `scenario/build-failure`.

Os dois jobs usam o mesmo `Jenkinsfile`. A diferença é a branch obtida do GitHub. A branch de falha contém um erro de sintaxe intencional e verificável no código Java.

## Gravar novamente os cenários

O script `scripts/record-jenkins-scenario.mjs` usa Playwright para abrir o Jenkins, clicar em **Build Now**, acompanhar o console e gravar um WebM. Com Playwright instalado:

```bash
node scripts/record-jenkins-scenario.mjs cenario-1-sucesso SUCCESS cenario-1-sucesso.webm
node scripts/record-jenkins-scenario.mjs cenario-2-falha-compilacao FAILURE cenario-2-falha-compilacao.webm "';' expected"
```

## Encerrar

```bash
docker compose stop jenkins
```

O volume `gc_jenkins_home` preserva configuração e histórico. Para remover os dados, use explicitamente `docker compose down -v`.

