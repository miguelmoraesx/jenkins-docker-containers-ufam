# Auditoria final — Jenkins com Docker

Data da auditoria: **05/12/2026**, fuso `America/Manaus`  
Classificação: **APTO COM RESSALVAS**

## Escopo e resultado executivo

Foram auditados o repositório Git, as duas branches de cenário, o Jenkins em execução, os arquivos Compose, o código Java, os testes JUnit, os logs integrais dos jobs, os vídeos finais e a apresentação indicada para entrega.

Os requisitos funcionais foram demonstrados com comandos e resultados reais:

- build Java 21 executado no contêiner `eclipse-temurin:21-jdk`;
- testes executados em outro contêiner, `maven:3.9.9-eclipse-temurin-21`;
- quatro testes JUnit concluídos com `Failures: 0`, `Errors: 0` e `Skipped: 0`;
- falha real de compilação na branch dedicada, com `error: ';' expected`;
- etapa de testes pulada após a falha de compilação;
- vídeos novos gravados a partir de acionamento manual pelo botão **Build Now**;
- apresentação final criada no documento Google Slides solicitado.

As ressalvas não invalidam a demonstração: o nome dos integrantes não foi fornecido/verificado e algumas dependências de infraestrutura usam tags ou plugins não fixados por digest/versão.

## Artefatos finais

- Repositório público: <https://github.com/miguelmoraesx/jenkins-docker-containers-ufam>
- Apresentação: <https://docs.google.com/presentation/d/14jdXYM90kFvyEGZBet4NahKbMYH20TArHLgBZVIi84o>
- Vídeo — sucesso: <https://github.com/miguelmoraesx/jenkins-docker-containers-ufam/releases/download/atividade-2026-2/cenario-1-sucesso.webm>
- Vídeo — falha: <https://github.com/miguelmoraesx/jenkins-docker-containers-ufam/releases/download/atividade-2026-2/cenario-2-falha-compilacao.webm>

## Ambiente efetivamente validado

| Componente | Versão observada | Origem da evidência |
|---|---:|---|
| Jenkins | 2.580.3 | cabeçalho HTTP `X-Jenkins` |
| Java no Jenkins/build | Eclipse Temurin 21.0.13.1 | `java -version` no contêiner |
| Maven no teste | 3.9.9 | `mvn -version` na imagem de teste |
| Java no teste | 21.0.7 | `mvn -version` na imagem de teste |
| Docker Engine | 29.5.3 | `docker version` |
| Docker CLI no Jenkins | 29.1.5 | `docker version` dentro do Jenkins |
| Docker Compose no Jenkins | 5.0.1 | `docker compose version` dentro do Jenkins |
| Docker Compose no host | 5.1.0 | `docker compose version` |

## Execuções Jenkins auditadas

### Cenário 1 — sucesso

- Job: `cenario-1-sucesso` **#2**
- Início: `05/12/2026 22:48:54.765` (Manaus)
- Duração: `12,969 s`
- Branch: `main`
- Commit obtido pelo Jenkins: `9665aa784487503c5fa9a804f2726ff4361e73dd`
- Resultado: `SUCCESS`
- Evidência principal do log: `Tests run: 4, Failures: 0, Errors: 0, Skipped: 0`, `BUILD SUCCESS` e `Finished: SUCCESS`.

### Cenário 2 — falha de compilação

- Job: `cenario-2-falha-compilacao` **#3**
- Início: `05/12/2026 22:49:19.262` (Manaus)
- Duração: `5,410 s`
- Branch: `scenario/build-failure`
- Commit obtido pelo Jenkins: `aac5bd6585ccb5d7a7e74590bcdb8a4ec9c3c60f`
- Resultado: `FAILURE`
- Evidência principal do log: `error: ';' expected`, `Stage "Testes em outro contêiner" skipped due to earlier failure(s)` e `Finished: FAILURE`.

## Auditoria dos vídeos

| Arquivo | Propriedades | SHA-256 | Eventos observados |
|---|---|---|---|
| `cenario-1-sucesso.webm` | 1440×900, VP8, 25 fps, 16,84 s, sem áudio | `93cf6df2ae5f5be6bd1dbe9075c7eff2e741545bcd440c86ac3d024d67a80166` | 0,5–4 s: job e checkout; 6–10 s: criação dos contêineres de build/teste; 12–16 s: 4/4 testes e `Finished: SUCCESS` |
| `cenario-2-falha-compilacao.webm` | 1440×900, VP8, 25 fps, 9,24 s, sem áudio | `5abaf8f8fc911cb193cd88fed731aed25afb877743c27ce42afc9b2e7059d3c8` | 0,5–2 s: Stage View de falha; 4–6 s: checkout da branch; 6–8,5 s: erro do `javac`, testes pulados e `Finished: FAILURE` |

As gravações finais começam após a autenticação. Não exibem senha, token ou outra credencial. Os arquivos anteriores foram preservados localmente em `evidencias/original/` e não fazem parte do Git.

## Matriz de rastreabilidade

| # | Requisito | Implementação/evidência | Status |
|---:|---|---|---|
| 1 | Jenkins local integrado ao GitHub | `compose.yaml`, `jenkins/Dockerfile`, `01-security-and-jobs.groovy`; repositório público | Atendido |
| 2 | Fonte em Java com dois métodos | `TemperatureConverter.java`, métodos F→C e C→F | Atendido |
| 3 | Pelo menos dois testes | `TemperatureConverterTest.java`, quatro testes JUnit | Atendido |
| 4 | Pipeline em Jenkins | `Jenkinsfile` declarativo com checkout, build e teste | Atendido |
| 5 | Build em contêiner | serviço `build`, imagem Temurin 21 | Atendido |
| 6 | Testes em outro contêiner | serviço `test`, imagem Maven/Temurin | Atendido |
| 7 | Etapas isoladas | processos/imagens/targets distintos; compartilhamento controlado de checkout e artefato | Atendido |
| 8 | Integração entre as etapas | volume `gc_build_artifacts`; teste usa o JAR em modo somente leitura | Atendido |
| 9 | Execução manual com sucesso | Jenkins job #2 e vídeo do cenário 1 | Atendido |
| 10 | Build e testes bem-sucedidos | 4/4 testes, `BUILD SUCCESS`, `Finished: SUCCESS` | Atendido |
| 11 | Execução manual com falha de compilação | Jenkins job #3 e vídeo do cenário 2 | Atendido |
| 12 | Testes não executados após falha | stage explicitamente pulado no log | Atendido |
| 13 | Apresentação explica configuração e integração | 23 slides no documento solicitado, com arquivos, arquitetura e evidências | Atendido |
| 14 | Links dos vídeos na apresentação | botões nos slides de evidência e referências finais | Atendido |
| 15 | Sem dados simulados | logs, metadados e capturas provêm das execuções reais | Atendido |
| 16 | Integrantes no título quando em dupla | nenhum nome verificável foi fornecido | Pendente de informação |

## Correções realizadas durante a auditoria

1. Removidas mensagens `echo` que poderiam ser confundidas com evidência de sucesso.
2. Removido o diagnóstico `docker compose ... ps -a || true` do `post` do Jenkinsfile. Os resultados agora dependem apenas dos códigos de saída reais.
3. Corrigida a documentação de isolamento: o checkout é montado como somente leitura no contêiner de testes, mas os fontes principais não são recompilados; o teste consome o JAR produzido.
4. Alterado o gravador Playwright para autenticar antes de iniciar a captura, evitando registrar a tela de login.
5. Reexecutados e republicados os dois vídeos, mantendo URLs estáveis na release.
6. Atualizada a apresentação existente, originalmente vazia, com conteúdo e capturas reais.

## Segurança e higiene

- `.env` está ignorado e não é rastreado.
- O histórico Git foi varrido para padrões de token, chave privada e senha literal; nenhum segredo foi encontrado.
- O repositório está público, com branch padrão `main`.
- Os targets e o volume de artefato são limpos antes de cada execução.
- `docker compose run --rm --no-deps` remove os contêineres one-off e não inicia serviços desnecessários.

## Ressalvas e recomendações

1. **Identificação dos integrantes:** preencher o nome completo na capa somente após confirmação do aluno ou da dupla.
2. **Reprodutibilidade de longo prazo:** substituir `jenkins/jenkins:lts-jdk21` e `docker:29.1-cli` por versões/digests fixos; fixar versões dos plugins em `plugins.txt`.
3. **Relatórios Jenkins:** em uma evolução futura, copiar o XML do Surefire para o workspace e publicar com a etapa `junit`, mantendo a execução dos testes no contêiner.

## Referências oficiais consultadas

- Jenkins Pipeline: <https://www.jenkins.io/doc/pipeline/>
- Jenkins Pipeline Syntax: <https://www.jenkins.io/doc/book/pipeline/syntax/>
- Docker Compose `run`: <https://docs.docker.com/reference/cli/docker/compose/run/>
- Maven Surefire com JUnit Platform: <https://maven.apache.org/surefire/maven-surefire-plugin/examples/junit-platform.html>
- JUnit 5 User Guide: <https://junit.org/junit5/docs/current/user-guide/>

