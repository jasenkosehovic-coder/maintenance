# CamoMaintenance project

## Prerequisites

Java JDK 21 should be installed on on your system or supported internally by your IDE:

https://www.oracle.com/java/technologies/downloads/

Apache Maven should be installed on your system or supported internally by your IDE:

https://maven.apache.org/install.html

Node 18 & NPM 9 should be installed on your system or supported internally by your IDE:

https://nodejs.org/en/download

## The main build

Main build for all project modules. It is executed by launching the maven build from the root folder of the project:

```bash
mvn clean install
```
Maven build compiles the backend code of all the modules. Their jars will contain the backend code only.

To create entities from database run a mvn profile "generate-entity":
```bash
mvn clean install -P generate-entity-mysql
```

Run application with back-end with active profile (dev, test, prod):

```bash
mvn spring-boot:run -D"spring-boot.run.profiles"=dev
```

With Java, by executing the spring jar file with active profile (dev, test, prod):

  ```bash
  java -jar target/CamoMaintenance-<version>.jar -Dspring.profiles.active=dev
  ```

With Maven, by executing the spring-boot maven plugin's run task:

```bash
    mvn spring-boot:run
```

The backend should be successfully started and available on:

http://localhost:8080/camo

## Maven repository path

On Windows machines with user names that include non-ASCII characters, Maven can fail to create the default local repository under the user profile with an error similar to:

```
Could not create local repository at C:\Users\<username>\.m2\repository
```

To avoid depending on the user profile path, the project configures Maven to store its local repository inside the project directory at `.mvn/repository`. This works with both the Maven Wrapper and standard Maven installations without further setup.

## Running the docker image for mysql database

Open the terminal on WSL Linux/Ubuntu distributions to pull the image from repository.

- create and run container mysqllite (execute only first time):

```bash
sudo docker run --name mysql-server \
  -e MYSQL_ROOT_PASSWORD=6asp2nk \
  -e MYSQL_DATABASE=camo_maintenance \
  -e MYSQL_USER=jasa_amer \
  -e MYSQL_PASSWORD=sokop123 \
  -p 3306:3306 \
  -d mysql:8.0 
```

- run script to create db tables (execute only first time):

```bash
sudo docker exec -it mysql-server /bin/sh -c "/script-mysql.sh"
```

- stop container

```bash
sudo docker container stop mysql-server
```

- start container

```bash
sudo docker container start mysql-server
```

- access mysql

```bash
sudo docker exec -it mysql-server mysql -u root -p
```