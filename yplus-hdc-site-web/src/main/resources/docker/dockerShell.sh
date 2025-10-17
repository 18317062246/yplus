#!/bin/bash
echo '请输入docker版本号'
read version
docker build -t hdc-site-web:v${version} .;
docker tag hdc-site-web:v${version} harbor.centaline.com.cn/house730/hdc-site-web:v${version};
docker push harbor.centaline.com.cn/house730/hdc-site-web:v${version};
current_time=$(date  +%Y%m%d-%H%M%S);
echo '~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~完成时间'${current_time}'~~~~版本号为'${version} '~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~'
