# Kafka Spring Boot Demo

This project is my first attempt at Apache Kafka (with **Spring Boot** and in general).  The idea was to understand event-driven architecture at a very fundamental level and, well, Kafka producers/consumers.

----------

## Overall flow

-   Sends messages to Kafka using a Spring Boot REST API
-   Consumes messages asynchronously using Kafka listeners
-   Basic Kafka topic configuration and setup

----------

## ️ Project Structure

I went for a simple layered architecture to keep concerns separated:
```
├── config/          → Kafka configuration (Producer, Consumer, Topics)
├── controllers/     → REST API endpoints (message publishing)
├── domain/          → Data models / DTOs
├── listeners/       → Kafka consumers (message listeners)
```

### Idea behind this structure

-   **Modular** → Kafka logic is isolated in config and listeners
-   **Readable** → Controllers only handle API requests
-   **Maintainable** → DTOs and configs are not mixed with business logic
-   **Scalable** → Easy to extend with more topics or services later

----------

##  Main Components

###  Kafka Configuration

Located in `config/`:

-   `KafkaProducerConfig` → Configures message producers
-   `KafkaConsumerConfig` → Configures consumers and deserialization
-   `KafkaTopicConfig` → Defines Kafka topics used in the app

----------

###  REST Controller

`controllers/MessageController.java`

-   Exposes endpoints to send messages at `POST: /api/v1/messages`
-   Acts as the entry point for producing Kafka events

----------

###  Domain Model

`domain/MessageRequest.java`

-   Simple DTO used to structure message payloads

----------

###  Kafka Listener

`listeners/KafkaListeners.java`

-   Consumes messages from Kafka topics
-   Logs or processes incoming events

----------

##  Key Learnings

This project helped me understand:

-   How Kafka enables asynchronous communication between services
-   How producers and consumers interact through topics
-   How Spring Boot simplifies Kafka integration
-   How to design a clean layered backend architecture
-   How to separate configuration, API, and messaging logic

----------

##  Running the Project

### 1. Start Kafka (Docker recommended)

Use `docker-compose.yaml` to spin up Kafka and Zookeeper.

### 2. Run the application

```
./mvnw spring-boot:run
```

or on Windows:

```
mvnw.cmd spring-boot:run
```

----------

### 3. Test the flow

1.  Call the REST endpoint in `MessageController`
2.  Message is published to Kafka topic
3.  `KafkaListeners` consumes and processes it

----------

##  Tech Stack

-   Java
-   Spring Boot
-   Apache Kafka
-   Spring Kafka
-   Maven
-   Docker (for Kafka setup)

----------

##  Future Plans
Well, the future of this particular project is not really planned that much just yet. I kept it as a playground to try out new stuff. Some ideas that may be added are:
-   Multiple topics and consumer groups (groups seem interesting actually)
-   Implement some type of retry / error handling (DLQ)
-   Message validation
-   Add logging and/or monitoring
-   Add unit/integration tests for Kafka flows

