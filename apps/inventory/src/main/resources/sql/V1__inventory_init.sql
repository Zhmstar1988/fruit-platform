-- fruit-inventory schema
CREATE TABLE IF NOT EXISTS inventory (
    id         BIGINT       NOT NULL COMMENT '主键',
    code       VARCHAR(64)  NOT NULL COMMENT '业务编号',
    name       VARCHAR(128) NOT NULL COMMENT '名称',
    status     TINYINT      NOT NULL DEFAULT 1 COMMENT '状态 1-启用 0-禁用',
    created_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_code (code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='fruit-inventory';
