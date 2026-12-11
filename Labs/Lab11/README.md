# Lab 11: Publish and Run Docker Images with Docker Hub

**Name:** Sidra Liaqat  
**Registration number:** 2023-BCS-083  
**GitHub username:** sidraliaqat

In this lab I built the Node.js app image from the `staging` branch, pushed it to Docker Hub, ran it with Docker Compose, pushed it to a Nexus registry, and logged out of both registries.

## Task 1: Build and Push an Image to Docker Hub

### Build the image

```bash
docker build -t sidraliaqat/my-app:1.0 .
```

![task1_image_build](screenshots/task1_image_build.png)

### Push while signed out (denied)

```bash
docker logout
docker push sidraliaqat/my-app:1.0
```

![task1_push_denied](screenshots/task1_push_denied.png)

### Log in with a personal access token

```bash
docker login -u sidraliaqat
```

![task1_docker_login](screenshots/task1_docker_login.png)

### Push the image

```bash
docker push sidraliaqat/my-app:1.0
```

![task1_image_push](screenshots/task1_image_push.png)

### Check the tag on Docker Hub

![task1_dockerhub_tag](screenshots/task1_dockerhub_tag.png)

### Remove the local tag

```bash
docker rmi sidraliaqat/my-app:1.0
```

![task1_local_image_removed](screenshots/task1_local_image_removed.png)

## Task 2: Run the Docker Hub Image with Compose

### Update compose.yaml: remove `build: .` and use the Docker Hub image

```bash
cat compose.yaml
```

![task2_registry_compose](screenshots/task2_registry_compose.png)

### Start the stack

```bash
docker compose up -d
```

![task2_compose_pull](screenshots/task2_compose_pull.png)

### Check the services

```bash
docker compose ps
```

![task2_compose_ps](screenshots/task2_compose_ps.png)

### Mongo Express on port 8080

![task2_mongo_express_webpage](screenshots/task2_mongo_express_webpage.png)

### Profile app on port 3000

![task2_profile_webpage](screenshots/task2_profile_webpage.png)

## Task 3: Push an Image to the Nexus Registry

### Log in to Nexus

```bash
docker login 192.168.219.129:8007
```

![task3_nexus_login](screenshots/task3_nexus_login.png)

### Tag and push

```bash
docker tag sidraliaqat/my-app:1.0 192.168.219.129:8007/my-app:1.0
docker push 192.168.219.129:8007/my-app:1.0
```

![task3_nexus_push](screenshots/task3_nexus_push.png)

### Check the tag in Nexus

![task3_nexus_tag](screenshots/task3_nexus_tag.png)

## Task 4: Log Out of Docker Hub and Nexus

### Log out of both registries

```bash
docker logout
docker logout 192.168.219.129:8007
```

![task4_registry_logout](screenshots/task4_registry_logout.png)
