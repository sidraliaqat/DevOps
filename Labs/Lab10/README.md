# Lab 10: Build and Manage Multi-Container Applications with Docker Compose

- **Name:** Sidra Liaqat
- **Registration number:** 2023-BCS-083
- **GitHub username:** sidraliaqat

## Task 1: Start Ubuntu and NGINX with Compose

`Task1/compose.yaml` runs an Ubuntu container (kept alive with `sleep infinity`) and NGINX published on port 9000.

![compose.yaml](screenshots/task1_compose_yaml.png)

Started both services and checked them:

```bash
docker compose up
docker compose ps
```

![compose ps](screenshots/task1_compose_ps.png)

From the Ubuntu container, reached NGINX by its container name:

```bash
docker exec ubuntu_container curl http://nginx_container
```

![curl](screenshots/task1_nginx_curl.png)

```bash
docker exec ubuntu_container ping -c 4 nginx_container
```

![ping](screenshots/task1_nginx_ping.png)

NGINX welcome page in the browser on port 9000:

![NGINX webpage](screenshots/task1_nginx_webpage.png)

## Task 2: Build and Run Flask with Compose

`Task2/` has `app.py`, `requirements.txt`, `Dockerfile` and `compose.yaml`. Compose builds the image and publishes Flask on port 8000.

```bash
docker compose up -d
docker compose ps
```

![compose ps](screenshots/task2_compose_ps.png)

![Flask webpage](screenshots/task2_flask_webpage.png)

```bash
docker compose down
```

![compose down](screenshots/task2_compose_down.png)

## Task 3: Update Flask Code with Compose Watch

`Task3/compose.yaml` adds a `develop.watch` rule that syncs `.` to `/code`. Ran with Watch enabled, then changed the text returned by `hello()` in `app.py`:

```bash
docker compose up --watch
sed -i 's/Flask inside Docker!!/Flask updated with Compose Watch!/' app.py
```

![Compose Watch](screenshots/task3_compose_watch.png)

The page shows the updated message:

![Updated page](screenshots/task3_flask_updated_page.png)

## Task 4: Count Page Visits with Flask and Redis

`Task4/` adds a `redis` service. Flask connects to it at `redis:6379` and increments the `hits` key on every request.

```bash
docker compose up -d
docker compose ps
```

![compose ps](screenshots/task4_compose_ps.png)

First visit:

![First visit](screenshots/task4_counter_first_visit.png)

After refreshing:

![After refresh](screenshots/task4_counter_after_refresh.png)

```bash
docker compose down
```

![compose down](screenshots/task4_compose_down.png)

## Task 5: Split Flask and Redis into Two Compose Files

`Task5/infra.yaml` defines Redis. `Task5/compose.yaml` includes it with `include:` and defines Flask.

![Compose files](screenshots/task5_compose_files.png)

```bash
docker compose up -d
```

![Counter page](screenshots/task5_counter_page.png)

```bash
docker compose down
```

![compose down](screenshots/task5_compose_down.png)

## Task 6: Run WordPress and MariaDB with Compose

`Task6/compose.yaml` runs MariaDB (`db`) and WordPress with the named volumes `db_data` and `wp_data`.

```bash
docker compose up -d
docker compose ps
```

![compose ps](screenshots/task6_compose_ps.png)

WordPress dashboard after finishing the installer:

![WordPress dashboard](screenshots/task6_wordpress_dashboard.png)

Stopped the project and removed its volumes:

```bash
docker compose down -v
```

![compose down -v](screenshots/task6_compose_down_volumes.png)

## Task 7: Run the Node.js App with MongoDB and Mongo Express

Cloned the `staging` branch and started the project:

```bash
git clone --branch staging --single-branch https://github.com/WaqasSaleem97/nodejs-app.git ~/nodejs-app-staging
cd ~/nodejs-app-staging
docker compose up -d --build
```

Mongo Express on port 8080:

![Mongo Express](screenshots/task7_mongo_express_webpage.png)

Node.js profile page on port 3000:

![Profile page](screenshots/task7_profile_webpage.png)

```bash
docker compose ps
```

![compose ps](screenshots/task7_compose_ps.png)

```bash
docker compose logs
```

![compose logs](screenshots/task7_compose_logs.png)

```bash
docker compose down -v
```

![compose down -v](screenshots/task7_compose_down_volumes.png)
