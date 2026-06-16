pipeline {
    agent any
    tools {
        maven 'Maven3'
        jdk 'Java11'
    }
    stages {
        stage('Pull SCM Workspace') {
            steps {
                echo 'Checking out source control branch updates...'
            }
        }
        stage('Sanitize Configurations') {
            steps {
                sh 'mvn clean compile'
            }
        }
        stage('Execute Core Regression Test Matrix') {
            steps {
                sh 'mvn test -DsuiteXmlFile=testng.xml'
            }
        }
    }
    post {
        always {
            echo 'Compiling Test Execution Quality Gates Report Metrics...'
            archiveArtifacts artifacts: '**/target/*.html', allowEmptyArchive: true
        }
    }
}
