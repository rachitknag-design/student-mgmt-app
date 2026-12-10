pipeline {

    agent any

    tools {
        maven 'Maven-3.10.3'
    }

    stages {

        stage('Build') {
            steps {
                echo 'Building Student Management System...'

                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing JUnit 5 test cases...'

                bat 'mvn test'
            }
        }

        stage('Code Coverage') {
            steps {
                echo 'Generating JaCoCo code coverage report...'

                bat 'mvn jacoco:report'
            }
        }
    }

    post {

        always {
            echo 'Publishing test results...'

            junit(
                    allowEmptyResults: true,
                    testResults: 'target/surefire-reports/*.xml'
            )

            echo 'Archiving JaCoCo coverage report...'

            archiveArtifacts(
                    artifacts: 'target/site/jacoco/**',
                    allowEmptyArchive: true
            )
        }

        success {
            echo '======================================'
            echo 'CI PIPELINE EXECUTED SUCCESSFULLY!'
            echo '======================================'
        }

        failure {
            echo '======================================'
            echo 'CI PIPELINE FAILED!'
            echo 'Check Console Output for errors.'
            echo '======================================'
        }
    }
}