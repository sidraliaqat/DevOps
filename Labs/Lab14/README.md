# 🚀 Lab 14: Jenkins CI/CD Pipeline with Maven, Docker Hub and Nexus

| | |
|---|---|
| **Name** | Sidra Liaqat |
| **Registration No.** | 2023-BCS-083 |
| **GitHub** | [sidraliaqat](https://github.com/sidraliaqat) |

📄 Full report: [Lab14_Solution.pdf](Lab14_Solution.pdf) · 📘 Original lab manual: [LAB_INSTRUCTIONS.md](LAB_INSTRUCTIONS.md)

## 🎯 What this lab does

A Jenkins pipeline loads `script.groovy` from Git, tests and packages a Java app, builds a Docker image and publishes it to two registries.

```
GitHub → Jenkins → mvn test → mvn package → docker build → Docker Hub + Nexus
```

## 🛠️ Setup

| Item | Value |
|---|---|
| Jenkins | Docker container on port `8080` |
| Nexus UI / Docker registry | ports `8006` / `8007` |
| Application fork | [java-maven-app](https://github.com/sidraliaqat/java-maven-app), branch `complete-pipeline` |
| Image | `sidraliaqat/java-maven-app:2.0` |
| Credential IDs | `docker-hub-repo`, `nexus-docker-repo` |

## ✅ Task 1: Pipeline and Credentials

![Pipeline job](screenshots/task1_complete_pipeline_job.png)
![Credentials](screenshots/task1_registry_credentials.png)

## ✅ Task 2: Build and Publish

![SCM config](screenshots/task2_pipeline_scm_config.png)
![Maven test](screenshots/task2_maven_test_console.png)
![Pipeline result](screenshots/task2_pipeline_result.png)
![Docker Hub tag](screenshots/task2_dockerhub_tag.png)
![Nexus tag](screenshots/task2_nexus_tag.png)

## ✅ Task 3: Multibranch Pipeline

Automatic triggering is suppressed, so scanning discovers branches without publishing images. After a rescan, `multibranch-scan-demo` appeared as a new child pipeline.

![Git source](screenshots/task3_multibranch_git_source.png)
![Scan log](screenshots/task3_multibranch_scan_log.png)
![Branch list](screenshots/task3_multibranch_branch_list.png)

## 🐞 Problem I solved

`docker exec jenkins docker ps` failed with *permission denied* on `/var/run/docker.sock`. Adding the `jenkins` user to a group with the same GID as the socket, then restarting the container, fixed it.

## 💡 What I learned

- Keeping pipeline logic in a separate Groovy file
- Using Jenkins credentials so passwords stay out of the code
- Pushing one image to two registries
- Discovering branches with a Multibranch Pipeline
