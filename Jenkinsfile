pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }

        stage('Build (container Docker)') {
            steps {
                sh '''
                    export USER_ID=$(id -u)
                    export GROUP_ID=$(id -g)
                    docker compose -f docker-compose.build.yml up --abort-on-container-exit --exit-code-from build
                '''
            }
            post {
                always { sh 'docker compose -f docker-compose.build.yml down' }
            }
        }

        stage('Test (container Docker)') {
            steps {
                sh '''
                    export USER_ID=$(id -u)
                    export GROUP_ID=$(id -g)
                    docker compose -f docker-compose.test.yml up --abort-on-container-exit --exit-code-from test
                '''
            }
            post {
                always {
                    sh 'docker compose -f docker-compose.test.yml down'
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
    }
}
