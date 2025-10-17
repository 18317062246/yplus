#!/bin/bash
docker build --build-arg SONAR=true -t hdc-site-web:v$version -f docker/web/Dockerfile .;
docker tag hdc-site-web:v$version harbor.centaline.com.cn/house730/hdc-site-web:v$version;
docker login --username $username --password-stdin $password https://harbor.centaline.com.cn
docker push harbor.centaline.com.cn/house730/hdc-site-web:v$version;
current_time=$(date  +%Y%m%d-%H%M%S);
echo '~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~完成时间'${current_time}'~~~~版本号为'$version '~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~'
