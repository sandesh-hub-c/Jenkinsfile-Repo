
    agent none
    tools{
        maven 'mymaven'
    }
    stages{
        stage('Build on Dev Server'){
            agent any
            steps{
                git 'https://github.com/Sonal0409/DevOpsCodeDemo.git'
                sh 'mvn package'
            }
        }
        stage('Build on Test Server'){
            agent {
               label'linux-node'
            }
            steps{
                git 'https://github.com/Sonal0409/DevOpsCodeDemo.git'
                sh 'mvn test'
            }
        }
    }
}