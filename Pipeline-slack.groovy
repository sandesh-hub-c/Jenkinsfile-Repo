pipeline {
    agent any
    tools {
        maven 'mymaven'
    }
    stages {
        stage('Clone the Repo') {
            steps {
                git 'https://github.com/sandesh-hub-c/DevOpsCodeDemo.git' 
                }
                post{
                    success{
                        slackSend channel: '#jenkins-slack-channel', message: 'The stage clone repo is executed successfully '
                    }
                    failure{
                        slackSend channel: '#jenkins-slack-channel', message: 'The stage clone repo failed '
                    }
                }
            }
        stage('Code Review') {
            steps {
                        sh 'mvn pmd:pmd'
                    }
                    post{
                        always{
                            slackSend channel: '#jenkins-slack-channel', message: 'The code review stage is execcuted '
                        }
                        success{
                            slackSend channel: '#jenkins-slack-channel', message: 'The code review is successful'
                        }
                        failure{
                            slackSend channel: '#jenkins-slack-channel', message: 'The code review is failure ' 
                        }
                    }
                 }
        stage('Test Code'){
            steps {
                        sh 'mvn test'
                    }   
                }
            }
            //post step add slack notification  that will send job name & job status to slack channel
            post {
                always{
                    script{
                        def jobStatus = currentBuild.currentResult
                        def jobName = env.JOB_NAME
                        def slackmessage= "Job ${jobName} is finished with status : ${jobStatus}"
                        slackSend channel: '#jenkins-slack-channel', message: "${slackmessage}"
                    }
                }
            }
        }   
    