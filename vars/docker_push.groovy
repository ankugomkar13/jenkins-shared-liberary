def call(String project, String imageTag, String dockerHubUser) {
    withCredentials([
        usernamePassword(
            credentialsId: 'dockerhubcred',
            passwordVariable: 'dockerHubPass',
            usernameVariable: 'dockerHubUser'
        )
    ]) {
        sh '''
            echo "$dockerHubPass" | docker login -u "$dockerHubUser" --password-stdin
        '''
    }

    sh "docker push ${dockerHubUser}/${project}:${imageTag}"
}
