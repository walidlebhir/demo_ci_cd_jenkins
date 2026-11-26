pipeline {
    agent any

    tools {
        jdk 'JDK17'
        maven 'Maven3'

    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'mvnw.cmd -B -DskipTests clean package'
            }
        }

        stage('Test') {
            steps {
                bat 'mvnw.cmd -B test'
            }
        }

        stage('Package') {
            steps {
                bat 'mvnw.cmd -B -DskipTests package'
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/*.xml'
        }
        success {
            echo 'Pipeline CI terminé avec succès (build + test + package).'
        }
        failure {
            echo 'Pipeline CI en échec. Vérifier les logs et les rapports Surefire.'
        }
    }
}
