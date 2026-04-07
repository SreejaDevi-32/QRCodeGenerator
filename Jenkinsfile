pipeline {
    agent any

    tools {
        maven 'Maven3'   // must match Jenkins config
        jdk 'Java17'
    }

    stages {

        stage('Checkout Code') {
            steps {
                git 'https://github.com/SreejaDevi-32/QRCodeGenerator'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean install'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                bat 'mvn package'
            }
        }

    }

    post {
        success {
            echo 'Build SUCCESS ✅'
        }
        failure {
            echo 'Build FAILED ❌'
        }
    }
}
