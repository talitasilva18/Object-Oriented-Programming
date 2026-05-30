CREATE DATABASE estoque_veiculos;

USE estoque_veiculos;

CREATE TABLE marcas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE modelos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    marca_id BIGINT NOT NULL,

    CONSTRAINT fk_modelo_marca
        FOREIGN KEY (marca_id)
        REFERENCES marcas(id)
);

CREATE TABLE veiculos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    modelo_id BIGINT NOT NULL,

    ano INT NOT NULL,

    cor VARCHAR(50),

    preco DECIMAL(10,2),

    quilometragem INT,

    status VARCHAR(30),

    CONSTRAINT fk_veiculo_modelo
        FOREIGN KEY (modelo_id)
        REFERENCES modelos(id)
);


select * from marcas;

select * from modelos;

select * from veiculos;