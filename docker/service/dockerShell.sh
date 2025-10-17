#!/bin/bash

docker build -t hdc-java-service:v$version  -f docker/service/Dockerfile .;
docker tag hdc-java-service:v$version harbor.centaline.com.cn/house730/hdc-java-service:v$version;
docker login --username $username --password-stdin $password https://harbor.centaline.com.cn
docker push harbor.centaline.com.cn/house730/hdc-java-service:v$version;
current_time=$(date  +%Y%m%d-%H%M%S);
echo '~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~完成时间'${current_time}'~~~~版本号为'$version '~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~'
