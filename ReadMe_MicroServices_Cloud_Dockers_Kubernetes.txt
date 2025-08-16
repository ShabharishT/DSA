// TODO MicroServices



//TODO Service Mesh
provides security ,reliability and observability to microservice applications by managing the way communication happens between the services.
Linkerd and Istio are examples.




Redis
Redis, which stands for Remote Dictionary Server, is a fast, open-source, in-memory key-value data store for use as a database, cache, message broker, and queue.
All Redis data resides in-memory, in contrast to databases that store data on disk or SSDs.
By eliminating the need to access disks, in-memory data stores such as Redis avoid seek time delays and can access data in microseconds.

Apache Kafka
Kafka is used for real-time streams of data, to collect big data, or to do real time analysis (or both).
Kafka is used with in-memory microservices to provide durability and it can be used to feed events to CEP.

Use Redis:

If you want a fire and forget kind of system, where all the messages that you produce are delivered instantly to consumers.
If speed is most concerned.
If you can live up with data loss.
If you don't want your system to hold the message that has been sent.
The amount of data that is gonna be dealt with is not huge.

Use kafka:

If you want reliability.
If you want your system to have a copy of messages that has been sent even after consumption.
If you can't live up with data loss.
If Speed is not a big concern.
data size is huge

// TODO NOSQL

Couchbase Server
originally known as Membase, is an open-source, distributed multi-model NoSQL document-oriented database software package optimized for interactive applications.

Apache Cassandra
is a free and open-source, distributed, wide-column store, NoSQL database management system designed to handle large amounts of data across
many commodity servers, providing high availability with no single point of failure.

Amazon DynamoDB
is a fully managed NoSQL database that supports both document and key-value store models.

MongoDB
MongoDB is a source-available cross-platform document-oriented database program.
Classified as a NoSQL database program, MongoDB uses JSON-like documents with optional schemas.

// TODO Docker



// TODO Kubernetes




// TODO Distributed computing



// TODO SOA architecture
Service oriented architecture is an architecture style that supports service orientation.


// TODO Load balancers
AWS ELB
Elastic load balancer
The load balancer serves as a single entry point for consumers of the EC2 instances and distributes incoming traffic across all machines available to receive requests.
A load balancer accepts incoming traffic from clients and routes requests to its registered targets (such as EC2 instances) in one or more Availability Zones.
The load balancer also monitors the health of its registered targets and ensures that it routes traffic only to healthy targets.
When the load balancer detects an unhealthy target, it stops routing traffic to that target.
It then resumes routing traffic to that target when it detects that the target is healthy again.

Elastic Load Balancing supports the following types of load balancers:

Application Load Balancers

Network Load Balancers

Gateway Load Balancers

Classic Load Balancers