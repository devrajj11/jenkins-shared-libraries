def call(String Project, String ImageTag, String dockerhubuser){
  echo "This is pushing the image to Docker Hub"
  withCredentials([usernamePassword(credentialsId: "dockerhubcred", passwordVariable: "dockerhubpass", usernameVariable: "dockerhubuser")]){
    sh "docker login -u ${dockerhubuser} -p ${dockerhubpass}"
  }
  sh "docker push ${dockerhubuser}/${Project}:${ImageTag}"
}
