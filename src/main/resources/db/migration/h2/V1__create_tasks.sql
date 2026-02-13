CREATE SEQUENCE tasks_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE tasks (
    task_id BIGINT NOT NULL,
    title VARCHAR(255) NOT NULL,
    description VARCHAR,
    status VARCHAR(50) NOT NULL,
    due_date TIMESTAMP NOT NULL,
    CONSTRAINT pk_tasks PRIMARY KEY (task_id)
);
