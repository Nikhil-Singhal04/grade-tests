pipeline {

    agent any

    environment {
        RUNNER_IMAGE = 'grade-runner:v1'
        REPORT_DIR = "${WORKSPACE}\\reports"
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build Image') {
            steps {
                bat 'docker build -t %RUNNER_IMAGE% .'
            }
        }

        stage('Run Tests') {
            steps {

                bat '''
                if not exist "%REPORT_DIR%" mkdir "%REPORT_DIR%"

                docker run --rm ^
                -v "%WORKSPACE%:/app" ^
                -v "%REPORT_DIR%:/app/target/surefire-reports" ^
                -v maven-cache:/root/.m2 ^
                -w /app ^
                %RUNNER_IMAGE% mvn test
                '''
            }
        }

        stage('Publish Results') {
            steps {
                junit 'reports/*.xml'
            }
        }
    }

    post {

        always {
            archiveArtifacts artifacts: 'reports/*.xml'
        }

        success {
            echo 'Build Passed Successfully'
        }

        failure {
            echo 'Build Failed'
        }
    }
}