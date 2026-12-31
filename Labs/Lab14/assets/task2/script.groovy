def runTest() {
    echo "testing the application..."
    sh 'mvn test'
}

def buildJar() {
    echo "building the application..."
    sh 'mvn package'
}

def buildImage() {
    echo "building the docker image..."
    sh 'docker build -t <dockerhub-username>/java-maven-app:2.0 .'
    sh 'docker tag <dockerhub-username>/java-maven-app:2.0 <NEXUS_HOST>:8007/java-maven-app:2.0'
}

def deployApp() {
    echo 'deploying the application...'
    withCredentials([usernamePassword(credentialsId: 'docker-hub-repo', passwordVariable: 'PASS', usernameVariable: 'USER')]) {
        sh 'echo "$PASS" | docker login -u "$USER" --password-stdin'
        sh 'docker push <dockerhub-username>/java-maven-app:2.0'
    }

    withCredentials([usernamePassword(credentialsId: 'nexus-docker-repo', passwordVariable: 'PASS', usernameVariable: 'USER')]) {
        sh 'echo "$PASS" | docker login -u "$USER" --password-stdin <NEXUS_HOST>:8007'
        sh 'docker push <NEXUS_HOST>:8007/java-maven-app:2.0'
    }
}

return this
