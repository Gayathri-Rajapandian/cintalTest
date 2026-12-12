pipeline {
 agent any
 tools { jdk 'JDK17'; maven 'Maven3' }
 stages {
  stage('Checkout') { steps { checkout scm } }
  stage('Build') { steps { sh 'mvn -B -DskipTests compile' } }
  stage('Test') { steps { sh 'mvn -B test -Dheadless=true' } }
 }
 post {
  always {
   junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
   archiveArtifacts allowEmptyArchive: true, artifacts: 'target/cucumber-reports/**'
  }
 }
}