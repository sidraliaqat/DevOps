# DevOps Assignment 01: Multi-Container Web App

**Name:** Sidra Liaqat
**Registration number:** 2023-BCS-083
**Section:** A
**GitHub username:** sidraliaqat

I extended the course starter (main, home, login, signup and Redis) with five Flask page services: about, contact, privacy, settings and credits. All ten services run with Docker Compose, and only `main` publishes a port (5000).

## Run it

Unzip `Docker-multi-container.zip`, then:

```bash
cd Docker-multi-container
docker compose up -d --build
docker compose ps
```

Open `http://<ubuntu-server-ip>:5000`. Stop with `docker compose down`. Do not add `-v`, because that deletes the saved accounts.

## Result

I created the account `testuser1`, removed all containers, started them again and signed in with the same account. The data stayed in the `redis-data` volume mounted at `/data`.

## Screenshots

### Task 1: Clone and inspect

Cloned the starter over SSH

![Cloned the starter over SSH](screenshots/task1_clone_starter.png)

Starter files and five services

![Starter files and five services](screenshots/task1_starter_services.png)

### Task 2: Run the starter

Five containers running

![Five containers running](screenshots/task2_five_running_containers.png)

### Task 3: Add five Flask pages

About Us route and Dockerfile

![About Us route and Dockerfile](screenshots/task3_flask_page_and_dockerfile.png)

Three files in each new folder

![Three files in each new folder](screenshots/task3_page_service_files.png)

### Task 4: Connect and start

Valid Compose file with ten services

![Valid Compose file with ten services](screenshots/task4_compose_config.png)

Ten containers running

![Ten containers running](screenshots/task4_ten_running_containers.png)

PONG and the volume at /data

![PONG and the volume at /data](screenshots/task4_redis_volume.png)

### Task 5: Pages and persistence

Sign Up page

![Sign Up page](screenshots/task5_signup.png)

Profile before recreating

![Profile before recreating](screenshots/task5_profile_before.png)

About Us

![About Us](screenshots/task5_about_page.png)

Contact Us

![Contact Us](screenshots/task5_contact_page.png)

Privacy Policy

![Privacy Policy](screenshots/task5_privacy_page.png)

Settings

![Settings](screenshots/task5_settings_page.png)

Credits

![Credits](screenshots/task5_credits_page.png)

Containers removed and started again

![Containers removed and started again](screenshots/task5_recreate_containers.png)

Same account after recreating

![Same account after recreating](screenshots/task5_profile_after.png)

### Task 6: Source archive

ZIP with Compose file, README and nine Dockerfiles

![ZIP with Compose file, README and nine Dockerfiles](screenshots/task6_source_archive.png)

---

## Assignment handout

# Assignment 01: Build a Multi-Container Web Application with Docker Compose

**Total marks:** 10  
**Execution environment:** Your assigned Ubuntu server  
**Submission repository:** `DevOps`  
**Submission directory:** `Assignments/Assignment01`  
**Screenshot directory:** `Assignments/Assignment01/screenshots`

Start with the [Docker-multi-container starter project](https://github.com/WaqasSaleem97/Docker-multi-container). The starter already handles Redis persistence and login. Add five Flask pages in separate containers, run the ten-service application, and prove that a saved account survives container recreation.

```text
DevOps/
└── Assignments/
    └── Assignment01/
        ├── README.md
        ├── Assignment01_Solution.pdf
        ├── Docker-multi-container.zip
        └── screenshots/
            ├── task1_clone_starter.png
            ├── task1_starter_services.png
            ├── task2_five_running_containers.png
            ├── task3_flask_page_and_dockerfile.png
            ├── task3_page_service_files.png
            ├── task4_compose_config.png
            ├── task4_ten_running_containers.png
            ├── task4_redis_volume.png
            ├── task5_signup.png
            ├── task5_profile_before.png
            ├── task5_about_page.png
            ├── task5_contact_page.png
            ├── task5_privacy_page.png
            ├── task5_settings_page.png
            ├── task5_credits_page.png
            ├── task5_recreate_containers.png
            ├── task5_profile_after.png
            └── task6_source_archive.png
```

## Assignment Objective

- Verify that the starter’s named Redis volume keeps a saved account when the containers are recreated.
- Serve About Us, Contact Us, Privacy Policy, Settings, and Credits from five new Flask containers.
- Connect the services on the Compose network and use the main web app as the browser entry point.
- Document how to run the app and submit the source and evidence without private files.

## Prerequisites

- Your assigned Ubuntu server, Git, and [Docker with the Compose plugin](../../Labs/Lab07/README.md#task-1-install-docker-and-docker-compose).
- GitHub SSH access configured for the account you use on Ubuntu.
- An existing `DevOps` submission repository and a free host port (5000 by default).
- A browser that can reach the assigned Ubuntu server, and `unzip` for checking the source archive.

## Task List

- [Task 1: Clone and Inspect the Starter Project](#task-1-clone-and-inspect-the-starter-project)
- [Task 2: Run the Prepared Starter](#task-2-run-the-prepared-starter)
- [Task 3: Add Five Flask Page Containers](#task-3-add-five-flask-page-containers)
- [Task 4: Connect the Services and Start the Stack](#task-4-connect-the-services-and-start-the-stack)
- [Task 5: Verify the Pages and Prove Redis Persistence](#task-5-verify-the-pages-and-prove-redis-persistence)
- [Task 6: Document and Package the Completed Code](#task-6-document-and-package-the-completed-code)
- [Final Submission Checklist](#final-submission-checklist)
- [Submission](#submission)

---

## Screenshot Rules

1. Use an Ubuntu terminal prompt that shows your registered GitHub username before `@` and `ubuntu` as the hostname, for example `YourGitHubUsername@ubuntu`. The username must match your Student Marks Portal registration.
2. For terminal evidence, show your prompt, the required commands, and their relevant output. For browser evidence, show the page and address bar with your Ubuntu terminal visible beside the browser.
3. Capture the evidence at the step that asks for it. Keep the relevant output together if a step groups commands for one screenshot.
4. Save the original, readable PNGs inside `Assignments/Assignment01/screenshots/` and use the exact filenames below.
5. Keep tokens, personal passwords, and SSH keys out of screenshots and Git. Use a disposable account in the app.
6. Capture your own work. Commit and push the complete assignment folder to your `DevOps` repository.

### Required Screenshot Filenames

Assignment 01 requires these 18 guided-task screenshots:

```text
task1_clone_starter.png
task1_starter_services.png
task2_five_running_containers.png
task3_flask_page_and_dockerfile.png
task3_page_service_files.png
task4_compose_config.png
task4_ten_running_containers.png
task4_redis_volume.png
task5_signup.png
task5_profile_before.png
task5_about_page.png
task5_contact_page.png
task5_privacy_page.png
task5_settings_page.png
task5_credits_page.png
task5_recreate_containers.png
task5_profile_after.png
task6_source_archive.png
```

## Getting Started

Use your existing `DevOps` repository for submission. Create the evidence directory on Ubuntu and save this assignment handout as `Assignments/Assignment01/README.md` there.

```bash
mkdir -p ~/DevOps/Assignments/Assignment01/screenshots
```

Work in the separate starter clone from Task 1. Copy your screenshots and final ZIP to the submission directory as you progress.

---

## Task 1: Clone and Inspect the Starter Project

1. In your home directory on the assigned Ubuntu server, clone the starter repository using SSH:

   ```bash
   git clone git@github.com:WaqasSaleem97/Docker-multi-container.git
   ```

   ```bash
   cd Docker-multi-container
   ```

   ```bash
   git remote -v
   ```

   - Screenshot as `task1_clone_starter.png` — show the clone, your Ubuntu prompt, and the starter remote.

2. Inspect the project and list its initial Compose services. The starter has four Flask services and Redis. The `main` service is the browser entry point; `login`, `signup`, and `home` support authentication and the profile page.

   ```bash
   ls
   ```

   ```bash
   docker compose config --services
   ```

   - Screenshot as `task1_starter_services.png` — show the starter files and five service names.

**Screenshots Required:**

- `task1_clone_starter.png`
- `task1_starter_services.png`

---

## Task 2: Run the Prepared Starter

1. From the starter clone, build and start the five existing services. If host port 5000 is busy, run `export APP_PORT=5005` in the same shell before starting Docker Compose.

   ```bash
   docker compose up -d --build
   ```

   ```bash
   docker compose ps
   ```

   - Screenshot as `task2_five_running_containers.png` — show the five starter containers running and the published browser port for `main`.

2. Open `http://<ubuntu-server-ip>:5000` (or the port you selected) and confirm the welcome page loads. The starter is ready for the new services in Task 3.

**Screenshots Required:**

- `task2_five_running_containers.png`

---

## Task 3: Add Five Flask Page Containers

1. Make these directories alongside `main/`, `home/`, `login/`, and `signup/`:

   ```bash
   mkdir -p about contact privacy settings credits
   ```

   Give each folder an `app.py`, `requirements.txt`, and `Dockerfile`. In each `requirements.txt`, put `Flask` on its own line.

2. Start with the example in `about/app.py`. In the other four folders, write each page's own heading and a short paragraph. Each Flask app serves its page at `/` inside its container.

   ```python
   from flask import Flask

   app = Flask(__name__)


   @app.get("/")
   def page():
       return "<h1>About Us</h1><p>Our team built this site as a DevOps classroom project.</p>"
   ```

   Use this Dockerfile in each new folder:

   ```dockerfile
   FROM python:3.11-slim
   WORKDIR /app
   COPY requirements.txt .
   RUN pip install --no-cache-dir -r requirements.txt
   COPY app.py .
   EXPOSE 5000
   CMD ["flask", "--app", "app", "run", "--host=0.0.0.0", "--port=5000"]
   ```

   - Screenshot as `task3_flask_page_and_dockerfile.png` — show your About Us route and its Dockerfile.

3. Verify the five folders:

   ```bash
   find about contact privacy settings credits -maxdepth 1 -type f | sort
   ```

   - Screenshot as `task3_page_service_files.png` — show all five folders, each containing its three required files.

**Screenshots Required:**

- `task3_flask_page_and_dockerfile.png`
- `task3_page_service_files.png`

---

## Task 4: Connect the Services and Start the Stack

1. In `compose.yaml`, add the five page services under the existing `services:` key. Each one builds from its own folder.

   ```yaml
     about:
       build: ./about

     contact:
       build: ./contact

     privacy:
       build: ./privacy

     settings:
       build: ./settings

     credits:
       build: ./credits
   ```

   In the existing `main` service, add the following setting at the same indentation level as `build:` and `ports:`. This enables the page links and routes that are already in the starter:

   ```yaml
   environment:
     ENABLE_EXTRA_PAGES: "true"
   ```

2. Validate your configuration and list the ten services:

   ```bash
   docker compose config --quiet && echo "Compose configuration is valid"
   ```

   ```bash
   docker compose config --services
   ```

   - Screenshot as `task4_compose_config.png` — show successful validation and all ten service names.

3. Build and start the project:

   ```bash
   docker compose up -d --build
   ```

   ```bash
   docker compose ps
   ```

   - Screenshot as `task4_ten_running_containers.png` — show the nine Flask containers and Redis running, and the published port for `main`.

4. Confirm that Redis replies and has the named volume mounted at `/data`:

   ```bash
   docker compose exec redis redis-cli ping
   ```

   ```bash
   docker inspect --format '{{range .Mounts}}{{.Type}} {{.Name}} -> {{.Destination}}{{println}}{{end}}' "$(docker compose ps -q redis)"
   ```

   - Screenshot as `task4_redis_volume.png` — show `PONG` and the named volume mounted at `/data`.

**Screenshots Required:**

- `task4_compose_config.png`
- `task4_ten_running_containers.png`
- `task4_redis_volume.png`

---

## Task 5: Verify the Pages and Prove Redis Persistence

Use `http://<ubuntu-server-ip>:5000` in your browser. Replace the IP with your assigned server's IP and use the value of `APP_PORT` if you changed it.

1. Open the main page and select **Sign Up**. Create a disposable account for the assignment.

   - Screenshot as `task5_signup.png` — show the Sign Up page and address bar before entering the practice password.

2. Sign in with the account you just created. Confirm the profile displays the same username.

   - Screenshot as `task5_profile_before.png` — show the profile with your test username before recreating the containers.

3. Follow each new link from the main page or profile. Check the page heading and save a separate browser screenshot for each page:

   | Service | Path on the main app | Expected heading | Screenshot |
   | --- | --- | --- | --- |
   | `about` | `/about` | About Us | `task5_about_page.png` |
   | `contact` | `/contact` | Contact Us | `task5_contact_page.png` |
   | `privacy` | `/privacy` | Privacy Policy | `task5_privacy_page.png` |
   | `settings` | `/settings` | Settings | `task5_settings_page.png` |
   | `credits` | `/credits` | Credits | `task5_credits_page.png` |

4. Sign out. From the project directory on Ubuntu, remove the containers and start them again. Leave the named volume in place by using `down` without `-v`:

   ```bash
   docker compose down
   ```

   ```bash
   docker compose up -d
   ```

   - Screenshot as `task5_recreate_containers.png` — show both Compose commands and the relevant removal and startup results.

5. Open a new private browser window and sign in with the **same account**. Do not create the account again. A successful login after recreating the Redis container is the persistence check.

   - Screenshot as `task5_profile_after.png` — show the profile with the same test username after recreating the containers.

**Screenshots Required:**

- `task5_signup.png`
- `task5_profile_before.png`
- `task5_about_page.png`
- `task5_contact_page.png`
- `task5_privacy_page.png`
- `task5_settings_page.png`
- `task5_credits_page.png`
- `task5_recreate_containers.png`
- `task5_profile_after.png`

---

## Task 6: Document and Package the Completed Code

1. In the cloned project, write an application `README.md`. Include:
   - The requirements and the default browser port, plus how to override `APP_PORT` if needed.
   - How to build and start the stack, which port to open, and what each of the ten services does.
   - How to sign up, sign in, open the new pages, and verify the Redis volume.
   - How to stop the containers while keeping the data.

2. Review and commit the completed application files in the starter clone. Use the starter’s `.gitignore` to keep local files out of the ZIP.

   ```bash
   git add -- .gitignore README.md compose.yaml home login signup main about contact privacy settings credits
   ```

   ```bash
   git status --short
   ```

   ```bash
   git commit -m "Complete DevOps Assignment 01 application"
   ```

3. From the starter clone, create the source ZIP in your submission directory. If your `DevOps` checkout is somewhere else, use its actual path.

   ```bash
   git archive --format=zip --prefix=Docker-multi-container/ --output="$HOME/DevOps/Assignments/Assignment01/Docker-multi-container.zip" HEAD
   ```

   ```bash
   unzip -l "$HOME/DevOps/Assignments/Assignment01/Docker-multi-container.zip" | grep -E '(compose\.yaml|Dockerfile|README\.md)$'
   ```

   - Screenshot as `task6_source_archive.png` — show the archive listing with `compose.yaml`, the application's README, and all nine Flask Dockerfiles.

   The ZIP must contain the complete codebase: the Compose file defining ten services, each Flask service's sources and Dockerfile, and the application README. The Redis service uses its official image and the named volume in `compose.yaml`.

**Screenshots Required:**

- `task6_source_archive.png`

---

## Final Submission Checklist

- [ ] My assignment handout is at `Assignments/Assignment01/README.md`.
- [ ] My Compose project runs ten services: nine Flask services and Redis.
- [ ] Redis uses the `redis-data` volume at `/data`, and I can log in again with the same account after recreating the containers.
- [ ] All five new pages load through the browser entry point.
- [ ] `Docker-multi-container.zip` includes the complete app, Compose configuration, nine Dockerfiles, and the application README.
- [ ] All 18 PNGs are in `Assignments/Assignment01/screenshots/`, and `Assignment01_Solution.pdf` contains the evidence in task order.
- [ ] I kept passwords, private files, and Redis data out of the submission.

## Submission

1. Prepare `Assignment01_Solution.pdf` with your name, registration number, section, and GitHub username. Put the screenshots in task order with a short caption for each.
2. Put the PDF, ZIP, and original PNGs in the directory structure shown above.
3. In your `DevOps` repository, stage and push the assignment:

   ```bash
   cd ~/DevOps
   ```

   ```bash
   git add -- Assignments/Assignment01/README.md Assignments/Assignment01/screenshots Assignments/Assignment01/Docker-multi-container.zip
   ```

   ```bash
   git add -f -- Assignments/Assignment01/Assignment01_Solution.pdf
   ```

   ```bash
   git commit -m "Submit DevOps Assignment 01"
   ```

   ```bash
   git push origin main
   ```

4. Open your GitHub repository and verify that the files are visible under `Assignments/Assignment01/`. Be ready to demonstrate the running application in class.

## Official References

- [GitHub: Connecting with SSH](https://docs.github.com/en/authentication/connecting-to-github-with-ssh)
- [Docker Compose: Networking](https://docs.docker.com/compose/how-tos/networking/)
- [Docker Compose: Stop and remove containers](https://docs.docker.com/reference/cli/docker/compose/down/)
- [Redis: Persistence](https://redis.io/docs/latest/operate/oss_and_stack/management/persistence/)
- [Werkzeug: Password hashing](https://werkzeug.palletsprojects.com/en/stable/utils/#module-werkzeug.security)
