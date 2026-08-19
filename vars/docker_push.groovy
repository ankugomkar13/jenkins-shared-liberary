def call(String project, String imageTag, String dockerHubUser) {
    withCredentials([
        usernamePassword(
            credentialsId: 'dockerhubcred',
            passwordVariable: 'dockerHubPass',
            usernameVariable: 'dockerHubCredentialUser'
        )
    ]) {
        sh '''
            echo "$dockerHubPass" | docker login -u "$dockerHubCredentialUser" --password-stdin
        '''

        sh "docker tag ${project}:${imageTag} ${dockerHubUser}/${project}:${imageTag}"
        sh "docker push ${dockerHubUser}/${project}:${imageTag}"
    }
}
