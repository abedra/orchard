# Orchard [![CI](https://github.com/abedra/orchard/actions/workflows/ci.yml/badge.svg?branch=master)](https://github.com/abedra/orchard/actions/workflows/ci.yml) [![License](http://img.shields.io/:license-apache-blue.svg)](http://www.apache.org/licenses/LICENSE-2.0.html) 

A CIDR processing library for Java. Supports IPv4 and IPv6 Addresses.

Requires Java 17 or later.

## Installation

```xml
<dependency>
    <groupId>com.aaronbedra</groupId>
    <artifactId>orchard</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Usage

```java
import com.aaronbedra.orchard.CIDR;

if (CIDR.valueOf("1.1.1.0/24").contains("1.1.1.2")) {
  // do stuff
} else {
  // do other stuff
}
```

```java
import com.aaronbedra.orchard.CIDR;

int mask = CIDR.valueOf("1.1.1.0/24").getMask();
```
