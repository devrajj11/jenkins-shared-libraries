def call(String ProjectName, String ImageTag, String DockerHubUser){
  echo "Building image"
  sh "docker build -t ${DockerHubUser}/${ProjectName}:${ImageTag} ."
}
