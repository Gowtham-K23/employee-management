
pipeline {

    agent {
        label 'dev_environment'
    }

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    environment {
        DOCKER = 'C:\\Users\\Gowtham K\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe'
        IMAGE_NAME = 'employee-management:1.0'
        CONTAINER_NAME = 'employee-management-container'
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
                echo 'Loading database configuration securely'

                withCredentials([
                    file(
                        credentialsId: 'db-config',
                        variable: 'DB_CONFIG'
                    )
                ]) {
                    bat 'copy /Y "%DB_CONFIG%" env.properties'
                    bat 'mvn -B test'
                }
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

        stage('Docker Check') {
            steps {
                echo 'Checking Docker CLI availability'
                bat '"%DOCKER%" --version'

                echo 'Checking Docker Engine connectivity'
                bat '"%DOCKER%" info'
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Building Employee Management Docker Image'

                bat '"%DOCKER%" build -t %IMAGE_NAME% .'

                echo 'Listing generated Docker image'
                bat '"%DOCKER%" images'
            }
        }

        stage('Deploy to Dev') {
            steps {
                echo 'Deploying Employee Management System to dev_environment'

                bat '''
                    echo Deployment Node:
                    hostname

                    echo Docker Image:
                    "%DOCKER%" images %IMAGE_NAME%
                '''

                withCredentials([
                    file(
                        credentialsId: 'db-config-docker',
                        variable: 'DB_CONFIG_DOCKER'
                    )
                ]) {
                    try {
                        bat '''
                            copy /Y "%DB_CONFIG_DOCKER%" env-docker.properties

                            "%DOCKER%" run --rm ^
                                --name %CONTAINER_NAME% ^
                                -v "%WORKSPACE%\\env-docker.properties:/app/env.properties:ro" ^
                                %IMAGE_NAME%
                        '''
                    } finally {
                        bat 'if exist env-docker.properties del /Q env-docker.properties'
                    }
                }

                echo 'Dev deployment execution completed successfully'
            }
        }
    }

    post {

        always {
            junit(
                testResults: 'target/surefire-reports/*.xml',
                allowEmptyResults: true
            )

            archiveArtifacts(
                artifacts: 'target/*.jar',
                allowEmptyArchive: true
            )
        }

        success {
            echo 'Employee Management System pipeline completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Please check the console output.'
        }
    }
}
