# Auditoria da atividade prática 03 — Jenkins com Docker

**Parecer: APTO PARA ENTREGA.** Os dois players avançaram em uma sessão anônima do Chrome, com mídia carregada (readyState 4). Na sessão institucional, o player do primeiro vídeo marcou 0:45 de 1:29 e o segundo marcou 0:18 de 1:03. O professor pode assistir no navegador pelos links dos slides 19 e 21.

A pasta contém os dois MP4, o README com o endereço do único Google Slides oficial, um ZIP com as configurações e evidências das duas execuções e este relatório com a matriz. O documento Slides continua no Meu Drive institucional e seu identificador foi preservado.

Revisão de 06/12/2026. As execuções desta entrega foram gravadas em 05/12, horário de Manaus. A API do Jenkins confirma os resultados abaixo. As execuções #2 e #3 descritas no relatório anterior pertenciam aos vídeos antigos.

## Material oficial

- [Apresentação com 25 slides](https://docs.google.com/presentation/d/14jdXYM90kFvyEGZBet4NahKbMYH20TArHLgBZVIi84o)
- [Pasta oficial](https://drive.google.com/drive/folders/1MAT27y8zCJz8a95ZkTgEsRym5HfTtvBB)
- [Vídeo 1 — sucesso](https://drive.google.com/file/d/1LVjjUVQD9LrwJSa5UP5dzYJ-Uc48wuIF/view)
- [Vídeo 2 — falha de compilação](https://drive.google.com/file/d/14TkKZGhqWb_3IYgLh-HYtQQtbKsKrsCG/view)
- [Código e instruções de reprodução](https://github.com/miguelmoraesx/jenkins-docker-containers-ufam)

## Resultados e integridade

| Cenário | Versão obtida do GitHub | Duração do job | Resultado observado |
|---|---|---:|---|
| cenario-1-sucesso #3 | main, 467dad6 | 10,882 s | Contêiner build 01c114f583ef, teste d54c68ccb59f. Surefire executou 4 testes, com 0 falhas, erros e ignorados. SUCCESS. |
| cenario-2-falha-compilacao #4 | scenario/build-failure, aac5bd6 | 5,170 s | Contêiner build 6cd91b96c72b. TemperatureConverter.java:9, `error: ';' expected`. Saída 123. O Jenkins pula a etapa de testes e registra FAILURE. |

O build gera um JAR com javac e jar. O contêiner Maven monta o JAR em leitura e compila os testes contra ele. O override dá aos dois serviços acesso de leitura ao volume jenkins_home. Os logs de #3 mostram dois nomes de contêiner e a soma SHA-256 do JAR. O código de saída determina o status do job. A verificação dos logs e dos arquivos selecionados para publicação não encontrou a senha local. Não foram identificados resultados fabricados no material inspecionado.

## Vídeos e revisão visual

Os WebM anteriores duravam 16,84 e 9,24 s. Já mostravam o console, mas o acionamento, a configuração e a leitura do resultado tinham pouco espaço. A gravação final mostra comandos Bash executados progressivamente, a interface real do Jenkins e pausas sobre resultados específicos. A navegação e o clique em Construir agora são automatizados. A autenticação ocorre antes da captura. O pipeline executa na sua velocidade normal.

Ambos os MP4 são H.264, 1920 × 1080, 25 fps, sem áudio. O primeiro dura 1:29,04 e o segundo 1:03,16. O vídeo 1 mostra o conversor, as assertions, o Compose e os dois contêineres. O vídeo 2 mostra o diff da branch, a mensagem do compilador e o estágio pulado. Os arquivos foram decodificados, inspecionados em amostras ao longo da duração e comparados com as capturas e os logs das mesmas execuções.

| MP4 | SHA-256 |
|---|---|
| 01_Cenario_Sucesso_Jenkins_Docker.mp4 | 404ee556687d466c4d9559a9b4a89ab793bdfd705dd2ad9a5aedb11c907ad78c |
| 02_Cenario_Falha_Compilacao_Jenkins_Docker.mp4 | 1f3d06b20089d549f56f3e4e11e7b2bb1c6ed2bdb4b58287dfe43dd1a63f590e |

Os 40 slides da atividade anterior foram renderizados. A apresentação nova segue suas proporções 16:9, os dois símbolos institucionais no topo, fundo branco, Arial, títulos em itálico sublinhado, destaques #085261 e #E0F7FA, rodapé e numeração. A capa usa o nome e a matrícula que constam no PowerPoint original. Os 25 slides foram exportados e inspecionados. As evidências de console dos slides 20 e 22 são recortes das execuções filmadas.

## Matriz de conformidade

| ID | Requisito do professor | Evidência real | Arquivo ou localização | Slide | Vídeo e timestamp | Status |
|---:|---|---|---|---|---|---|
| 1 | Jenkins local | Controlador local em :8088, jobs consultados pela API | compose.yaml; jenkins/Dockerfile | 5, 12–13 | V1 00:43–00:50 | ATENDIDO |
| 2 | Integração com GitHub | remote, hash e checkout | init.groovy.d; console #3 | #16 | V1 00:02–00:06 e 01:00–01:05 | ATENDIDO |
| 3 | Dois métodos | Conversões F→C e C→F | TemperatureConverter.java | 6 | V1 00:09–00:13 | ATENDIDO |
| 4 | Pelo menos dois testes | Quatro @Test com assertEquals | TemperatureConverterTest.java | 7 | V1 00:17–00:20 | ATENDIDO |
| 5 | Pipeline integrado | GitSCM por branch, checkout scm | Jenkinsfile | 16–17 | V1 00:22–00:26 | ATENDIDO |
| 6 | Build em Docker | javac, jar e hash | compose.yaml; console #3 | 8–9 | V1 00:28–00:33 e 01:05–01:09 | ATENDIDO |
| 7 | Testes em outro contêiner | Maven + Surefire, 4/4 | compose.yaml; tests/pom.xml | 10–11, 20 | V1 01:10–01:23 | ATENDIDO |
| 8 | Isolamento | IDs diferentes, JAR montado somente leitura | compose.jenkins.yaml; logs | 14–15, 18 | V1 01:05–01:15 | ATENDIDO |
| 9 | Dois acionamentos manuais | Botão do job acionado pela automação da interface | console #3 e #4 | 19, 21 | V1 00:48–00:51; V2 00:28–00:31 | ATENDIDO |
| 10 | Arquivos Compose | Serviços, comandos, volumes e override completos | compose.yaml e compose.jenkins.yaml | 8–15 | V1 00:27–00:41 (serviços) | ATENDIDO |
| 11 | Chamada pelo Jenkinsfile | Dois comandos compose run com ambos os arquivos | Jenkinsfile | 17 | V1 00:22–00:26 | ATENDIDO |
| 12 | Apresentação da adaptação | Comparação e fluxo editável | Google Slides | 3–4, 18 | — | ATENDIDO |
| 13 | Vídeos reais | Build #3 SUCCESS e #4 FAILURE; teste pulado no segundo | MP4 e logs | 19–23 | V1 00:48–01:28; V2 00:28–01:02 | ATENDIDO |
| 14 | Links na apresentação | Dois botões com IDs UFAM verificados no Drive | Google Slides | 19, 21 | — | ATENDIDO |

Total dos 14 requisitos do enunciado: 14 atendidos, 0 parciais, 0 não atendidos e 0 não verificados. A verificação operacional do player é registrada separadamente.

## Publicação e reprodutibilidade

Os dois uploads foram concluídos pelo perfil UFAM. Metadados do Drive confirmam titularidade institucional e os mesmos tamanhos dos arquivos locais (8.467.336 e 5.883.528 bytes). A permissão herdada é Editor para qualquer pessoa com o link, conforme escolha do titular. Os botões dos slides usam os IDs das cópias institucionais. A localização oficial agrega os vídeos, evidências, configurações, instruções de reprodução e este relatório.

As tags do controlador e as versões dos plugins permitem variação em uma reinstalação. Fixá-las é uma melhoria opcional de reprodutibilidade. A identificação acadêmica foi resolvida com o PowerPoint de referência. As alterações de entrega abrangem a apresentação, a documentação, a matriz e os MP4. A implementação e a branch de falha foram preservadas.

