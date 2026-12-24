# DevOps Lab 13: Jenkins Pipeline as Code

**Name:** Sidra Liaqat  
**Registration No:** 2023-BCS-083  
**GitHub Username:** sidraliaqat

## Overview

I created a Jenkins Pipeline job (`my-pipeline`) that reads its `Jenkinsfile` from the `jenkins-jobs` branch of my [java-maven-app](https://github.com/sidraliaqat/java-maven-app/tree/jenkins-jobs) fork. The lab covers post actions, conditional stages, environment variables, credentials, Maven packaging, build parameters and loading a Groovy script.

## Environment

- Ubuntu server with Jenkins running in a Docker container (`jenkins/jenkins:lts`)
- Jenkins port: `8080` (the lab sheet uses `8000`)
- Maven 3.9.16, configured in Jenkins Tools as `Maven`

## Tasks

| Task | What I did | Result |
|---|---|---|
| 1. Pipeline from Git | Loaded the Hello World sample, then switched the job to Pipeline script from SCM | Build #1 failed with a missing `Jenkinsfile`; build #2 passed after it was added |
| 2. Post actions | Added `always`, `success` and `failure`, then forced an error in Test | Deploy was skipped on failure and the matching post actions ran |
| 3. Conditional stages | Used `when` with `BRANCH_NAME` and `BUILD_NUMBER` | Test was skipped; Build ran on #6 and was skipped on #7 |
| 4. Variables and credentials | Set `NEW_VERSION` and bound a practice credential in two ways | Version `1.3.0` printed and the password was masked |
| 5. Maven | Ran `mvn package` in the Build stage | JAR created and `BUILD SUCCESS` |
| 6. Build parameters | Added `ENVIRONMENT`, `VERSION` and `EXEC_TESTS` | The checkbox controlled whether Test ran |
| 7. Groovy script | Loaded `script.groovy` and called its functions | All stages finished with `SUCCESS` |

## Files

```
Labs/Lab13/
├── README.md
├── Lab13_Solution.pdf
├── assets/
└── screenshots/        # 19 screenshots, named by task
```

The final `Jenkinsfile` and `script.groovy` are on the [jenkins-jobs branch](https://github.com/sidraliaqat/java-maven-app/tree/jenkins-jobs).
