    create table Token(
        id int PRIMARY KEY AUTO_INCREMENT,
        token varchar(255) NOT NULL,
        created_at timestamp DEFAULT CURRENT_TIMESTAMP
    );
