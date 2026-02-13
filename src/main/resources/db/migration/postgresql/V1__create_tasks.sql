CREATE SEQUENCE IF NOT EXISTS tasks_seq
    START WITH 1
    INCREMENT BY 1;

CREATE TABLE tasks (
    task_id BIGINT NOT NULL DEFAULT nextval('tasks_seq'),
    title VARCHAR(255) NOT NULL,
    description TEXT,
    status VARCHAR(50) NOT NULL,
    due_date TIMESTAMP NOT NULL,
    CONSTRAINT pk_tasks PRIMARY KEY (task_id)
);

CREATE INDEX idx_tasks_status ON tasks(status);
