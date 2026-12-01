# springboot4-jpa-example

[English](README.md) / [中文](README_zh.md)

验证globally_quoted_identifiers在开启后，@Table注解未指定表名时，springboot4 + hibernate7 是否能正常识别对应的表名。（若将pom中spring-boot-starter-parent的版本由4.2.0切换为3.5.16可正常识别表名，运行时不报错）


### 验证步骤

第一步：调整数据库配置（数据库地址、账号密码及库名）

第二步：创建对应的数据库【若无需则跳过】

当前默认为db0，对应的创建语句为：

```
CREATE DATABASE db0 DEFAULT CHARACTER SET utf8 COLLATE utf8_bin;
```

第三步：执行建表语句

```
    create table `goods` (
        `id` bigint not null auto_increment,
        `name` varchar(255),
        `price` integer,
        primary key (`id`)
    ) engine=InnoDB
```

第四步：运行程序 / 执行test

### 期望结果：

运行时不进行建表，正常执行不报错。

### 目前hibernate-core-7.4.15版本实际结果（存在问题？）：

程序自动进行建表，提示 Table 'goods' already exists。 

globally_quoted_identifiers开启，Goods类使用了@Table注解未指定表名，正常应识别为goods，却识别为Goods。

程序自动执行的建表语句如下：

```
    create table `Goods` (
        `id` bigint not null auto_increment,
        `name` varchar(255),
        `price` integer,
        primary key (`id`)
    ) engine=InnoDB"
```