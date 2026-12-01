# springboot4-jpa-example

[English](README.md) / [中文](README_zh.md)

Verify whether springboot4 + hibernate7 can correctly resolve the corresponding table name when `globally_quoted_identifiers` is enabled and no table name is specified in the `@Table` annotation.
(If the version of `spring-boot-starter-parent` in pom is switched from 4.2.0 to 3.5.16, the table name can be resolved correctly without runtime errors.)

### Verification Steps

Step 1: Modify database configuration (database address, username, password and schema name)

Step 2: Create the target database [Skip this step if not needed]

The default schema is db0. The corresponding DDL statement:

```
CREATE DATABASE db0 DEFAULT CHARACTER SET utf8 COLLATE utf8_bin;
```

Step 3: Execute the table creation statement

```
    create table `goods` (
        `id` bigint not null auto_increment,
        `name` varchar(255),
        `price` integer,
        primary key (`id`)
    ) engine=InnoDB
```

Step 4: Run the application / Execute tests

### Expected Result:

No automatic table creation at runtime; the application runs normally without errors.

### Actual Result with hibernate-core-7.4.15 (Potential Issue):

The application attempts to create the table automatically and reports that Table 'goods' already exists.

When `globally_quoted_identifiers` is enabled and the `Goods` entity class is annotated with `@Table` without an explicit table name, the expected resolved table name should be `goods`, but it is resolved as `Goods`.

The auto-executed DDL from the application is shown below:

```
    create table `Goods` (
        `id` bigint not null auto_increment,
        `name` varchar(255),
        `price` integer,
        primary key (`id`)
    ) engine=InnoDB"
```