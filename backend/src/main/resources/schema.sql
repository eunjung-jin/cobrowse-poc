DROP TABLE IF EXISTS consultation_requests;
DROP TABLE IF EXISTS insurance_products;

CREATE TABLE insurance_products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    description VARCHAR(1000),
    monthly_premium INT NOT NULL,
    coverage_amount VARCHAR(100),
    image_url VARCHAR(255),
    features VARCHAR(500),
    is_popular BOOLEAN DEFAULT FALSE
);

CREATE TABLE consultation_requests (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(50) NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    email VARCHAR(100),
    product_category VARCHAR(50) NOT NULL,
    inquiry_content VARCHAR(1000),
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    cobrowse_session_id VARCHAR(100),
    cobrowse_session_code VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP
);
