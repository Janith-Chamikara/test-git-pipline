pipeline {
    agent any

    stages {
        stage('Print Hello World'){
            steps {
                echo "Hello, World!"
            }
        }

        stage('Instantiate tf setup'){
            steps {
                sh '''
                    terraform init
                    terraform plan
                    terraform apply
                    '''
            }
        }

        stage('Configure environment'){
            steps {
                sh '''
                    ansible-playbook playbook.yml -i inventory.ini
                    '''
            }
        }        

        stage('Run application'){
            steps {
                checkout scm
                sh 'python3 hello_world.py'
            }
        }
    }
}