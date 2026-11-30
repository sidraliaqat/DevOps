# Lab 8: Building, Networking, and Publishing Docker Applications

**Student:** Sidra Liaqat (GitHub: sidraliaqat)
**Environment:** Ubuntu server (`sidraliaqat@ubuntu`), Docker 29.1.3

This lab builds Docker images with Ubuntu, compares CMD and ENTRYPOINT, connects containers using Docker networks, runs MongoDB with mongo-express, and runs a Node.js app on the host and in Docker.

## Folder structure

```
Lab08/
├── README.md
├── task1/            Dockerfile, myfile
├── task2/            Dockerfile
├── task3/
│   ├── cmd/          Dockerfile
│   └── entrypoint/   Dockerfile
└── screenshots/      all 33 screenshots
```

---

## Task 1: Build an Ubuntu image that prints a file

Files: [task1/Dockerfile](task1/Dockerfile), [task1/myfile](task1/myfile)

The Dockerfile uses `FROM`, `LABEL`, `COPY`, `RUN`, `ADD`, `WORKDIR` and `CMD`. `COPY` adds `myfile`, `RUN` appends a line, `ADD` downloads the Python logo, and `CMD` prints the file.

```bash
docker build -t my-ubuntu:1.0 .
docker images
docker run --name my-ubuntu-demo my-ubuntu:1.0
docker logs my-ubuntu-demo
```

**Dockerfile**
![task1 dockerfile](screenshots/task1_dockerfile.png)

**Image build**
![task1 image build](screenshots/task1_image_build.png)

**Image list and container run**
![task1 image run](screenshots/task1_image_run.png)

**Container logs**
![task1 container logs](screenshots/task1_container_logs.png)

---

## Task 2: Serve an HTML page on port 3000

File: [task2/Dockerfile](task2/Dockerfile)

`ENV PAGE_TITLE="DevOps"` provides the page title. `RUN echo` creates `index.html` during the build. `EXPOSE 3000` documents the port, and `CMD` starts Python's HTTP server so the container keeps running.

```bash
docker build -t my-ubuntu:1.1 .
docker run -d --name my-ubuntu-web -p 3000:3000 my-ubuntu:1.1
docker ps
```

**Dockerfile**
![task2 web files](screenshots/task2_web_files.png)

**Image build**
![task2 image build](screenshots/task2_image_build.png)

**Container running with port 3000 mapped**
![task2 container running](screenshots/task2_container_running.png)

**Web page in the browser**
![task2 webpage](screenshots/task2_webpage.png)

---

## Task 3: Compare CMD and ENTRYPOINT

Files: [task3/cmd/Dockerfile](task3/cmd/Dockerfile), [task3/entrypoint/Dockerfile](task3/entrypoint/Dockerfile)

With `CMD`, arguments after the image name replace the whole command (`ls -l` ran instead of `echo`). With `ENTRYPOINT`, the arguments are appended to it (`goodbye` was added to the echo output).

### CMD

```bash
docker build -t my-image:cmd .
docker run my-image:cmd
docker run my-image:cmd ls -l
```

**Dockerfile**
![task3 cmd dockerfile](screenshots/task3_cmd_dockerfile.png)

**Build**
![task3 cmd build](screenshots/task3_cmd_build.png)

**Run with default CMD and with `ls -l`**
![task3 cmd run](screenshots/task3_cmd_run.png)

### ENTRYPOINT

```bash
docker build -t my-image:entrypoint .
docker run my-image:entrypoint
docker run my-image:entrypoint goodbye
```

**Dockerfile**
![task3 entrypoint dockerfile](screenshots/task3_entrypoint_dockerfile.png)

**Build**
![task3 entrypoint build](screenshots/task3_entrypoint_build.png)

**Run with and without `goodbye`**
![task3 entrypoint run](screenshots/task3_entrypoint_run.png)

---

## Task 4: Connect containers with a Docker network

On the user-defined network `app-net`, containers can reach each other by container name, so `nginx` resolves from both the Alpine and Ubuntu containers.

```bash
docker network ls
docker network create app-net
docker network ls
docker run -d --name nginx --network app-net nginx:alpine
```

**Network setup**
![task4 network setup](screenshots/task4_network_setup.png)

**Ping nginx from Alpine**
```bash
docker run --rm --network app-net alpine ping -c 3 nginx
```
![task4 alpine ping](screenshots/task4_alpine_ping.png)

**HTTP request to nginx from Alpine**
```bash
docker run --rm --network app-net alpine wget -qO- http://nginx
```
![task4 alpine http](screenshots/task4_alpine_http.png)

**Ubuntu container on the same network**
```bash
docker run -it --network app-net --name ubuntu-app-net ubuntu /bin/bash
apt update && apt install -y iputils-ping curl
```
![task4 ubuntu packages](screenshots/task4_ubuntu_packages.png)

**curl nginx from Ubuntu**
```bash
curl http://nginx
```
![task4 ubuntu http](screenshots/task4_ubuntu_http.png)

**ping nginx from Ubuntu**
```bash
ping nginx
```
![task4 ubuntu ping](screenshots/task4_ubuntu_ping.png)

**Network inspect**
```bash
docker network inspect app-net
```
![task4 network inspect](screenshots/task4_network_inspect.png)

**Disconnect, reconnect and cleanup**
```bash
docker network disconnect app-net nginx
docker network connect app-net nginx
docker rm -f nginx
docker rm -f ubuntu-app-net
docker network rm app-net
```
![task4 network cleanup](screenshots/task4_network_cleanup.png)

---

## Task 5: Run MongoDB and mongo-express on a Docker network

MongoDB and mongo-express run as two containers on `mongo-network`. mongo-express reaches the database by the container name `mongodb`.

**Pull the mongo image**
```bash
docker pull mongo
```
![task5 mongo pull](screenshots/task5_mongo_pull.png)

**Pull the mongo-express image**
```bash
docker pull mongo-express
```
![task5 mongo express pull](screenshots/task5_mongo_express_pull.png)

**Images and network**
```bash
docker images
docker network create mongo-network
docker network ls
```
![task5 images network](screenshots/task5_images_network.png)

**Start both containers**
```bash
docker run -d \
  -e MONGO_INITDB_ROOT_USERNAME=admin \
  -e MONGO_INITDB_ROOT_PASSWORD=password \
  --name mongodb \
  --network mongo-network \
  mongo

docker run -d \
  -p 8081:8081 \
  -e ME_CONFIG_MONGODB_ADMINUSERNAME=admin \
  -e ME_CONFIG_MONGODB_ADMINPASSWORD=password \
  -e ME_CONFIG_MONGODB_SERVER=mongodb \
  --network mongo-network \
  --name mongo-express \
  mongo-express
```
![task5 containers run](screenshots/task5_containers_run.png)

**mongo-express in the browser (port 8081)**
![task5 mongo express webpage](screenshots/task5_mongo_express_webpage.png)

---

## Task 6: Run the Node.js app on the host and in Docker

The app is cloned from `https://github.com/WaqasSaleem97/nodejs-app.git`. MongoDB was recreated with `-p 27017:27017` so the host app can reach it through `localhost:27017`.

```bash
docker stop mongodb && docker rm mongodb
docker run -d -p 27017:27017 \
  -e MONGO_INITDB_ROOT_USERNAME=admin \
  -e MONGO_INITDB_ROOT_PASSWORD=password \
  --name mongodb --network mongo-network mongo
docker restart mongo-express
docker stop my-ubuntu-web
```

### Run on the host

`server.js` uses the host connection:

```js
let mongoUrlLocal = "mongodb://admin:password@localhost:27017";
```

![task6 server js](screenshots/task6_server_js.png)

```bash
npm install
node server.js
```

![task6 app running](screenshots/task6_app_running.png)

**App in the browser (port 3000)**
![task6 webpage](screenshots/task6_webpage.png)

### Run in Docker

Inside a container on `mongo-network`, the database is reached by its container name:

```js
let mongoUrlLocal = "mongodb://admin:password@mongodb:27017";
```

![task6 container server js](screenshots/task6_container_server_js.png)

```bash
cd ~/nodejs-app
docker build -t my-app:1.0 .
```

![task6 image build](screenshots/task6_image_build.png)

```bash
docker run -d \
  -p 3000:3000 \
  --network mongo-network \
  --name my-app \
  my-app:1.0
```

**App running from the Docker container**
![task6 container webpage](screenshots/task6_container_webpage.png)

---

## Summary

- Built `my-ubuntu:1.0` and `my-ubuntu:1.1`, printed a file and served a web page on port 3000.
- Compared CMD (replaced by extra arguments) and ENTRYPOINT (extra arguments appended).
- Used `app-net` so containers could reach nginx by name, then inspected and cleaned up the network.
- Ran MongoDB and mongo-express on `mongo-network` and logged in on port 8081.
- Ran the Node.js app on the host with `localhost:27017`, then built `my-app:1.0` and ran it on `mongo-network` using `mongodb:27017`.
- The optional ECR bonus task was not attempted.
