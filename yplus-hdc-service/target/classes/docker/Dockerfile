FROM openjdk:8
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone
ADD hdc-service-0.0.2.jar hdc-service.jar
ENV appId ""
ENV APOLLO_META ""
ENV appPort 0
ENV JAVA_OPTS ""
ENV JMX_OPTS ""
ENTRYPOINT ["sh","-c","java $JAVA_OPTS $JMX_OPTS -Djava.security.egd=file:/dev/./urandom -jar /hdc-service.jar --apollo.meta=${APOLLO_META} --apollo.bootstrap.enabled=true --app.id=${appId} --server.port=${appPort}"]
