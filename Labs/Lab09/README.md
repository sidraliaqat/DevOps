# Lab 9: Docker Volumes and Data Persistence

- **Name:** Sidra Liaqat
- **Registration number:** 2023-BCS-083
- **GitHub username:** sidraliaqat

## Task 1: Share a Docker Volume Between Containers

`task1/Dockerfile`:

```dockerfile
FROM ubuntu
VOLUME ["/myvolume1"]
CMD ["/bin/bash"]
```

Built the image:

```bash
docker build -t volume-demo .
```

![Image build](screenshots/task1_image_build.png)

Started `container1`, wrote `Data` to `/myvolume1/myfile`, then exited:

```bash
docker run -it --name container1 volume-demo /bin/bash
```

![container1 write](screenshots/task1_container1_write.png)

Inspected the mounts of `container1`:

```bash
docker inspect container1 --format '{{json .Mounts}}'
```

![Volume inspect](screenshots/task1_volume_inspect.png)

Started `container2` with the volume from `container1` and read the file:

```bash
docker run -it --name container2 --volumes-from container1 ubuntu /bin/bash
```

![container2 read](screenshots/task1_container2_read.png)

## Task 2: Create and Reuse an Anonymous Volume

Wrote `anonymous.txt` in the `anonymous` container, then read it from `container3`:

```bash
docker run -it --name anonymous -v /data --privileged ubuntu /bin/bash
docker run -it --name container3 --volumes-from anonymous ubuntu /bin/bash
```

![Anonymous volume](screenshots/task2_anonymous_volume.png)

## Task 3: Share Host Files with a Bind Mount

Mounted `~/host` at `/data` in `hc`, created `test.txt` inside the container, then read it on the host:

```bash
docker run -it --name hc -v ~/host:/data --privileged ubuntu /bin/bash
```

![Bind mount](screenshots/task3_bind_mount.png)

## Task 4: Share Data Using a Named Volume

Created `shared-data`, wrote `hello` from one container and read it from another:

```bash
docker volume create shared-data
docker run --rm -v shared-data:/data ubuntu sh -c 'echo hello > /data/message.txt'
docker run --rm -v shared-data:/data ubuntu cat /data/message.txt
```

![Named volume](screenshots/task4_named_volume.png)

## Task 5: Persist MongoDB Data Across Containers

Started `mongodb` with the `mongo-data` volume and inserted a document:

```bash
docker run -d --name mongodb -v mongo-data:/data/db -p 27017:27017 mongo
docker exec mongodb mongosh --quiet --eval 'db.demo.insertOne({course:"Docker"})'
```

![MongoDB insert](screenshots/task5_mongodb_insert.png)

Removed `mongodb`, started `mongodb-new` on the same volume and read the document back:

```bash
docker rm -f mongodb
docker run -d --name mongodb-new -v mongo-data:/data/db mongo
docker exec mongodb-new mongosh --quiet --eval 'db.demo.find().toArray()'
```

![MongoDB persistence](screenshots/task5_mongodb_persistence.png)

## Task 6: Inspect and Clean Up Docker Volumes

Inspected `shared-data` and listed its files:

```bash
sudo ls /var/lib/docker/volumes
docker volume inspect shared-data
sudo ls /var/lib/docker/volumes/shared-data/_data
```

![shared-data inspect](screenshots/task6_shared_data_inspect.png)

Inspected `mongo-data` and listed the MongoDB storage files:

```bash
docker volume inspect mongo-data
sudo ls /var/lib/docker/volumes/mongo-data/_data
```

![mongo-data inspect](screenshots/task6_mongo_data_inspect.png)

Checked that no container uses `shared-data`, then removed it:

```bash
docker ps -a --filter volume=shared-data
docker volume rm shared-data
```

![Volume remove](screenshots/task6_volume_remove.png)

Listed dangling volumes and ran prune:

```bash
docker volume ls --filter dangling=true
docker volume prune
```

![Volume prune](screenshots/task6_volume_prune.png)
