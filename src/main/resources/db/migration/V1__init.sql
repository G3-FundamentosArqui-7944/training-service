-- training-service initial schema

CREATE TABLE workout_sessions (
    id            BIGSERIAL PRIMARY KEY,
    user_id       BIGINT NOT NULL,
    title         VARCHAR(120) NOT NULL,
    started_at    TIMESTAMP NOT NULL,
    completed_at  TIMESTAMP,
    status        VARCHAR(20) NOT NULL,
    notes         VARCHAR(1000),
    created_at    TIMESTAMP NOT NULL,
    updated_at    TIMESTAMP NOT NULL
);

CREATE INDEX idx_workout_sessions_user_id ON workout_sessions(user_id);

CREATE TABLE exercise_executions (
    id                  BIGSERIAL PRIMARY KEY,
    exercise_name       VARCHAR(120) NOT NULL,
    sets                INT NOT NULL,
    reps                INT NOT NULL,
    load_value          NUMERIC(19, 2),
    load_unit           VARCHAR(10),
    duration_seconds    INT,
    rest_seconds        INT,
    notes               VARCHAR(500),
    workout_session_id  BIGINT REFERENCES workout_sessions(id) ON DELETE CASCADE,
    created_at          TIMESTAMP NOT NULL,
    updated_at          TIMESTAMP NOT NULL
);

CREATE INDEX idx_exercise_executions_workout ON exercise_executions(workout_session_id);

CREATE TABLE performance_metrics (
    id           BIGSERIAL PRIMARY KEY,
    user_id      BIGINT NOT NULL,
    metric_type  VARCHAR(30) NOT NULL,
    value        NUMERIC(8, 2) NOT NULL,
    unit         VARCHAR(10) NOT NULL,
    recorded_at  TIMESTAMP NOT NULL,
    created_at   TIMESTAMP NOT NULL,
    updated_at   TIMESTAMP NOT NULL
);

CREATE INDEX idx_performance_metrics_user ON performance_metrics(user_id);

CREATE TABLE progress_records (
    id           BIGSERIAL PRIMARY KEY,
    user_id      BIGINT NOT NULL,
    milestone    VARCHAR(120) NOT NULL,
    description  VARCHAR(1000),
    achieved_at  TIMESTAMP NOT NULL,
    created_at   TIMESTAMP NOT NULL,
    updated_at   TIMESTAMP NOT NULL
);

CREATE INDEX idx_progress_records_user ON progress_records(user_id);
