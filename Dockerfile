FROM eclipse-temurin:21-jdk

COPY build/install/nginx-grpc-issue /app

WORKDIR /kotlin/compiler/daemon/remote-daemon

EXPOSE 8000
ENTRYPOINT ["/app/bin/nginx-grpc-issue"]
CMD []

#docker build --platform=linux/amd64 -t nginx-issue -f Dockerfile .
#docker buildx build --platform linux/amd64,linux/arm64 --progress=plain -f Dockerfile -t registry.jetbrains.team/p/kotlin-build-tools/remote-kotlin-daemon-containers/nginx-issue-example:latest --push .
# helm install nginx-issue-example-websockets k8s/simple-app-customized -f k8s/websockets_values.yaml
# helm install nginx-issue-example-grpc k8s/simple-app-customized -f k8s/grpc_values.yaml