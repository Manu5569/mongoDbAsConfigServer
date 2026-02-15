# Spring Cloud Config Server with MongoDB Backend

This project demonstrates how to use **Spring Cloud Config Server** with **MongoDB** as the configuration backend instead of the default Git repository. It allows you to centrally manage application configuration properties stored in MongoDB collections.

---

## Overview

- **Spring Cloud Config Server** provides a central place to manage external properties for applications across all environments.
- Instead of storing configurations in Git, this project uses MongoDB to store config properties.
- The MongoDB collection (`Config_properties`) holds configuration documents keyed by `application`, `profile`, and `label`.

---

## MongoDB Data Example

Here is an example of a configuration document stored in MongoDB:

```json
{
  "_id": { "$oid": "6991ebee5a7aa232dd11d792" },
  "application": "myApp",
  "profile": "dev",
  "label": "v1",
  "propertySource": {
    "server.port": "8081",
    "manoj": "kumar",
    "spring.datasource.url": "jdbc:mysql://localhost:3306/testdb"
  }
}


API response

http://localhost:8080/myApp/dev/v1

{
  "name": "myApp",
  "profiles": ["dev"],
  "label": "v1",
  "version": null,
  "state": null,
  "propertySources": [
    {
      "name": "configs",
      "source": {
        "server.port": "8081",
        "manoj": "kumar",
        "spring.datasource.url": "jdbc:mysql://localhost:3306/testdb"
      }
    }
  ]
}
