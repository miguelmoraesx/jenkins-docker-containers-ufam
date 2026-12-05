FROM docker:29.1-cli AS docker_cli

FROM jenkins/jenkins:2.528.2-lts-jdk21

USER root
ARG DOCKER_GID=985
COPY --from=docker_cli /usr/local/bin/docker /usr/local/bin/docker
COPY --from=docker_cli /usr/local/libexec/docker/cli-plugins/docker-compose /usr/local/libexec/docker/cli-plugins/docker-compose
RUN groupadd --gid "${DOCKER_GID}" docker-host \
    && usermod --append --groups docker-host jenkins

COPY plugins.txt /usr/share/jenkins/ref/plugins.txt
RUN jenkins-plugin-cli --plugin-file /usr/share/jenkins/ref/plugins.txt

COPY init.groovy.d/ /usr/share/jenkins/ref/init.groovy.d/
USER jenkins

