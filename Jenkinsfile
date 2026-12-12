
pipeline {
    agent any
    options {
        timestamps()
    }
    stages {
        stage('Checkout') {
            steps {
                echo 'Downloading source code'
                checkout scm
            }
        }
        stage('Build') {
            steps {
                echo 'Building Java application'
                sh 'mvn -B clean compile'
            }
        }
        stage('Test') {
            steps {
                echo 'Running unit tests'
                sh 'mvn -B test'
            }
        }
        stage('Package') {
            steps {
                echo 'Creating JAR artifact'
                sh 'mvn -B package -DskipTests'
            }
        }
        stage('Archive') {
            steps {
                archiveArtifacts artifacts:
                    'target/l6-java-cicd-1.0-SNAPSHOT.jar',
                    fingerprint: true
            }
        }
        stage('Deploy') {
            steps {
                echo 'Deploying Java application'
                sh '''
                    set -e
                    cp target/l6-java-cicd-1.0-SNAPSHOT.jar \
                    /opt/l6-java-app/app.jar
                    sudo /usr/bin/systemctl restart l6-java-app
                    sleep 3
                    curl -fsS http://localhost:8081/health
                '''
            }
        }
    }
    post {
        success {
            echo 'CI/CD pipeline completed successfully'
        }
        failure {
            echo 'CI/CD pipeline failed. Check the stage logs.'
        }
    }
}
