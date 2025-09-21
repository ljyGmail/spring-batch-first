# Spring Batch

- 使用该命令来参加一个mysql的docker容器
```bash
docker run -d \
--name mysql \
-e MYSQL_ROOT_PASSWORD=123456 \
-v ~/Desktop/mysql-data:/var/lib/mysql \
mysql:8.0
```