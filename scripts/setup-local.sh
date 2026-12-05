#!/usr/bin/env bash
set -euo pipefail

repository_url="${1:-https://github.com/miguelmoraesx/jenkins-docker-containers-ufam.git}"
docker_gid="$(stat -c '%g' /var/run/docker.sock)"
admin_password="$(openssl rand -base64 18 | tr -d '/+=' | cut -c1-20)"

cat > .env <<EOF
DOCKER_GID=${docker_gid}
JENKINS_ADMIN_ID=admin
JENKINS_ADMIN_PASSWORD=${admin_password}
GITHUB_REPO_URL=${repository_url}
EOF
chmod 600 .env
printf 'Arquivo .env criado. Usuário Jenkins: admin\n'
printf 'Senha Jenkins: %s\n' "${admin_password}"

