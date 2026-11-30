CREATE TABLE cliente_photo (
      id_cliente   INT   NOT NULL PRIMARY KEY,
      tipo_imagem VARCHAR(50)  NOT NULL,
      dados         MEDIUMBLOB   NOT NULL,
      atualizada_em TIMESTAMP    NOT NULL,
--    CONSTRAINT fk_cliente_photo_cliente
      FOREIGN KEY (id_cliente) REFERENCES cliente(id)
);