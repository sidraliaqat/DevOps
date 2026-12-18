# Lab 12: Jenkins Freestyle CI — Maven Builds and Docker Image Publishing

| | |
|---|---|
| **Name** | Sidra Liaqat |
| **Registration No** | 2023-BCS-083 |
| **GitHub Username** | sidraliaqat |
| **Course** | DevOps |

## Overview

Jenkins LTS was run in Docker (host port 8000, later 8080) with a named `jenkins_home` volume, and the setup wizard was completed. Maven and Node.js were configured, and Freestyle jobs were used to check tool versions, chain a second job automatically, check out a Git repository, run a repository script, test and package a Java application with Maven, and publish its Docker image to Docker Hub and Nexus.

## Contents

- [Task 1: Install Jenkins and Complete Initial Setup](#task-1-install-jenkins-and-complete-initial-setup)
- [Task 2: Configure Maven and Node.js in Jenkins](#task-2-configure-maven-and-nodejs-in-jenkins)
- [Task 3: Create and Chain Freestyle Jobs](#task-3-create-and-chain-freestyle-jobs)
- [Task 4: Check Out a Git Repository in Jenkins](#task-4-check-out-a-git-repository-in-jenkins)
- [Task 5: Run a Script and Build with Maven](#task-5-run-a-script-and-build-with-maven)
- [Task 6: Build and Push a Docker Image from Jenkins](#task-6-build-and-push-a-docker-image-from-jenkins)
- [Task 7: Push the Docker Image to Nexus Repository](#task-7-push-the-docker-image-to-nexus-repository)
- [Submission Files](#submission-files)

---

## Task 1: Install Jenkins and Complete Initial Setup

### 1. `task1_jenkins_running.png`

Jenkins LTS container started with `docker run`; `docker ps` shows it running with host port 8000 mapped to 8080 and port 50000 mapped.

![task1_jenkins_running.png](screenshots/task1_jenkins_running.png)

### 2. `task1_jenkins_volume.png`

`docker volume inspect jenkins_home` with the mount point, and the directory listing showing the `secrets` folder and `initialAdminPassword` file.

![task1_jenkins_volume.png](screenshots/task1_jenkins_volume.png)

### 3. `task1_jenkins_dashboard.png`

Jenkins dashboard after completing the setup wizard and signing in as administrator.

![task1_jenkins_dashboard.png](screenshots/task1_jenkins_dashboard.png)

---

## Task 2: Configure Maven and Node.js in Jenkins

### 4. `task2_jenkins_maven.png`

Saved Maven installation (`maven-3`) in Manage Jenkins > Tools.

![task2_jenkins_maven.png](screenshots/task2_jenkins_maven.png)

### 5. `task2_jenkins_nodejs_plugin.png`

NodeJS plugin listed under Installed plugins.

![task2_jenkins_nodejs_plugin.png](screenshots/task2_jenkins_nodejs_plugin.png)

### 6. `task2_jenkins_nodejs_tool.png`

Saved NodeJS installation (`my-nodejs`) in Manage Jenkins > Tools.

![task2_jenkins_nodejs_tool.png](screenshots/task2_jenkins_nodejs_tool.png)

### 7. `task2_nodejs_versions.png`

`node --version` and `npm --version` inside the Jenkins container after installing Node.js 26.

![task2_nodejs_versions.png](screenshots/task2_nodejs_versions.png)

---

## Task 3: Create and Chain Freestyle Jobs

### 8. `task3_maven_console.png`

1st-Job console output showing the Maven version, Maven home and `Finished: SUCCESS`.

![task3_maven_console.png](screenshots/task3_maven_console.png)

### 9. `task3_npm_console.png`

1st-Job console output with the `npm --version` shell step and successful result.

![task3_npm_console.png](screenshots/task3_npm_console.png)

### 10. `task3_downstream_trigger.png`

Post-build action *Build other projects* with 2nd-Job selected and *Trigger only if build is stable*.

![task3_downstream_trigger.png](screenshots/task3_downstream_trigger.png)

### 11. `task3_nodejs_console.png`

2nd-Job console showing it was started by upstream project 1st-Job, the Node.js version and `Finished: SUCCESS`.

![task3_nodejs_console.png](screenshots/task3_nodejs_console.png)

---

## Task 4: Check Out a Git Repository in Jenkins

### 12. `task4_pull_repo_git_config.png`

Pull-Repo Source Code Management with the java-maven-app repository URL and Branch Specifier `*/main`.

![task4_pull_repo_git_config.png](screenshots/task4_pull_repo_git_config.png)

### 13. `task4_pull_repo_console.png`

Pull-Repo console output showing the Git fetch/clone, branch checkout and successful build.

![task4_pull_repo_console.png](screenshots/task4_pull_repo_console.png)

### 14. `task4_pull_repo_build_files.png`

Pull-Repo job directory, `builds/` folder and the contents of build 1 inside the Jenkins container.

![task4_pull_repo_build_files.png](screenshots/task4_pull_repo_build_files.png)

### 15. `task4_pull_repo_workspace.png`

Pull-Repo workspace listing with the checked-out project files (including `pom.xml`).

![task4_pull_repo_workspace.png](screenshots/task4_pull_repo_workspace.png)

---

## Task 5: Run a Script and Build with Maven

### 16. `task5_freestyle_script_console.png`

Console output for the `jenkins-jobs` branch checkout, `freestyle-build.sh` execution and npm version.

![task5_freestyle_script_console.png](screenshots/task5_freestyle_script_console.png)

### 17. `task5_maven_test_console.png`

Maven test run showing the AppTest result and `BUILD SUCCESS`.

![task5_maven_test_console.png](screenshots/task5_maven_test_console.png)

### 18. `task5_maven_package_console.png`

Maven package phase producing the JAR in `target/` with `BUILD SUCCESS`.

![task5_maven_package_console.png](screenshots/task5_maven_package_console.png)

### 19. `task5_maven_jar.png`

Workspace and `target` directory listings showing `java-maven-app-1.1.0-SNAPSHOT.jar`.

![task5_maven_jar.png](screenshots/task5_maven_jar.png)

---

## Task 6: Build and Push a Docker Image from Jenkins

### 20. `task6_redis_image.png`

Successful `docker pull redis` from inside the Jenkins container and `redis:latest` in the image listing.

![task6_redis_image.png](screenshots/task6_redis_image.png)

### 21. `task6_docker_build_console.png`

Pull-Repo console showing the Docker image tagged `java-maven-app:1.0` and `Finished: SUCCESS`.

![task6_docker_build_console.png](screenshots/task6_docker_build_console.png)

### 22. `task6_java_maven_image.png`

`docker ps` and `docker images` showing the `java-maven-app` repository with tag `1.0`.

![task6_java_maven_image.png](screenshots/task6_java_maven_image.png)

### 23. `task6_dockerhub_tag.png`

Docker Hub `java-maven-app` repository showing the `1.0` tag.

![task6_dockerhub_tag.png](screenshots/task6_dockerhub_tag.png)

---

## Task 7: Push the Docker Image to Nexus Repository

### 24. `task7_nexus_push_console.png`

Jenkins console showing the successful push of `java-maven-app:1.0` to Nexus on port 8007 and the final build result.

![task7_nexus_push_console.png](screenshots/task7_nexus_push_console.png)

### 25. `task7_nexus_image_tag.png`

Nexus `docker-hosted` repository showing the `java-maven-app` image with tag `1.0`.

![task7_nexus_image_tag.png](screenshots/task7_nexus_image_tag.png)

---

## Submission Files

- `README.md` — this file
- `Lab12_Solution.pdf` — PDF report with identity, captions and all 25 screenshots in step order
- `screenshots/` — the 25 original screenshots
