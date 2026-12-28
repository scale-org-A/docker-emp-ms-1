
```markdown
## Running the Microservices with Docker

Follow these steps to build and run the services and databases using Docker.

### 1. Build Docker Images

```sh
docker build -t emp-service:1.0 .
docker build -t dept-service:1.0 .
```

### 2. Create Docker Network

```sh
docker network create my-ms-net
```

### 3. Start MySQL Databases

```sh
docker run -d --name dept-db --network my-ms-net \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=dept_db \
  -e MYSQL_USER=deptuser \
  -e MYSQL_PASSWORD=deptpass \
  -p 3308:3306 mysql:8

docker run -d --name emp-db --network my-ms-net \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=emp_db \
  -e MYSQL_USER=empuser \
  -e MYSQL_PASSWORD=emppass \
  -p 3307:3306 mysql:8
```

### 4. Run Microservices

```sh
docker run -d --name dept-service --network my-ms-net -p 8080:8080 dept-service:1.0
docker run -d --name emp-service --network my-ms-net -p 8082:8082 emp-service:1.0
```
```
