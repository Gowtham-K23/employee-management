
pipeline {

    agent {
        label 'dev_environment'
    }

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code from GitHub'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Employee Management System'
                bat 'mvn -B clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing JUnit test cases'
                bat 'mvn -B test'
            }
        }

        stage('Package') {
            steps {
                echo 'Packaging application into JAR'
                bat 'mvn -B package -DskipTests'
            }
        }

        stage('Verify') {
            steps {
                echo 'Verifying generated JAR'
                bat 'dir target\\*.jar'
            }
        }
    }

    post {

        always {
            junit testResults: 'target/surefire-reports/*.xml',
                  allowEmptyResults: true

            archiveArtifacts artifacts: 'target/*.jar',
                             allowEmptyArchive: true
        }

        success {
            echo 'Employee Management System pipeline completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Please check the console output.'
        }
    }
}
