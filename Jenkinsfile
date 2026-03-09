pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    stages {

        stage('Checkout') {
            steps {
                git 'https://github.com/manaspratap1/TopBrainsAssessment1.git'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean install'
            }
        }

    }
}
