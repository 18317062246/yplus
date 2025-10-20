FROM shharbor.centaline.com.cn/library/java:8
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone
ADD yplus-hdc-site-web-1.0.0-SNAPSHOT.jar hdc-site-web.jar

ENV JAVA_OPTS ""
ENV APOLLO_META ""
ENV APP_PORT 0
ENV APP_ID ""
ENV APOLLO_SECRET ""
ENTRYPOINT ["sh","-c","java $JAVA_OPTS -Dapollo.meta=${APOLLO_META} -Dapollo.bootstrap.enabled=true -Dapollo.bootstrap.eagerLoad.enabled=true -Dapp.id=${APP_ID} -Dapollo.accesskey.secret=${APOLLO_SECRET} -Djava.security.egd=file:/dev/./urandom -jar /hdc-site-web.jar --server.port=${APP_PORT} "]
