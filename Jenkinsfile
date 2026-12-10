pipeline {

    agent any

    tools {
        maven 'Maven'
    }

    stages {

        stage('Build') {
            steps {
                echo 'Building Maven project...'
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing JUnit tests...'
                bat 'mvn test'
            }
        }

        stage('Code Coverage') {
            steps {
                echo 'Generating JaCoCo report...'
                bat 'mvn jacoco:report'
            }
        }
    }

    post {

        always {
            junit allowEmptyResults: true,
                    testResults: 'target/surefire-reports/*.xml'

            archiveArtifacts artifacts: 'target/site/jacoco/**',
                    allowEmptyArchive: true
        }

        success {
            echo 'CI Pipeline executed successfully!'
        }

        failure {
            echo 'CI Pipeline failed. Check console output.'
        }
    }
}