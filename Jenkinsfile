pipeline {
    agent any

    options {
        timestamps()
        disableConcurrentBuilds()
    }

    stages {
        stage('Checkout do GitHub') {
            steps {
                checkout scm
                sh 'git log -1 --oneline'
            }
        }

        stage('Build em contêiner isolado') {
            steps {
                sh '''
                    docker compose -f compose.yaml -f compose.jenkins.yaml \
                      run --rm --no-deps -e SOURCE_DIR="$WORKSPACE" build
                '''
            }
        }

        stage('Testes em outro contêiner') {
            steps {
                sh '''
                    docker compose -f compose.yaml -f compose.jenkins.yaml \
                      run --rm --no-deps -e SOURCE_DIR="$WORKSPACE" test
                '''
            }
        }
    }

    post {
        always {
            sh 'docker compose -f compose.yaml -f compose.jenkins.yaml ps -a || true'
        }
        success {
            echo 'Pipeline concluído: build e quatro testes passaram em contêineres distintos.'
        }
        failure {
            echo 'Pipeline interrompido por falha real de compilação ou teste.'
        }
    }
}

