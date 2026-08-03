# cache-proxy

Project built with Ktor.
It uses redisson as a redis client.

## How to run

1. Install docker on your computer
2. Run `docker-compose up` to start redis server
3. Run gradle run command with required arguments that is `url` and optional arguments like `ttl`, `strategy` and `port`. For example: `gradlew run --args="--ttl=60 --strategy=cache-aside --url=https://dummyjson.com"`

## TODO:
- Add ETag support for caching
- Add support for different caching strategies