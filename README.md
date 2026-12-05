# Jenkins com build e testes em contêineres isolados

Projeto da terceira atividade prática de Gerência de Configuração (UFAM, 2026/2). O pipeline usa um contêiner `eclipse-temurin` para compilar e empacotar o código e um segundo contêiner `maven` para compilar e executar os testes JUnit contra o JAR produzido na etapa anterior.

## Arquitetura

1. O Jenkins obtém o código do GitHub.
2. O serviço `build` compila apenas `src/main/java` e grava `temperature-converter.jar` no volume `gc_build_artifacts`.
3. O serviço `test` monta o volume de artefatos como somente leitura. Ele não recebe os fontes principais e executa quatro testes JUnit contra o JAR.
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

Abra `http://localhost:8080`, entre com `admin` e a senha do arquivo `.env`. A inicialização cria dois jobs:

- `cenario-1-sucesso`, ligado à branch `main`;
- `cenario-2-falha-compilacao`, ligado à branch `scenario/build-failure`.

Os dois jobs usam o mesmo `Jenkinsfile`. A diferença é a branch obtida do GitHub. A branch de falha contém um erro de sintaxe intencional e verificável no código Java.

## Encerrar

```bash
docker compose stop jenkins
```

O volume `gc_jenkins_home` preserva configuração e histórico. Para remover os dados, use explicitamente `docker compose down -v`.

