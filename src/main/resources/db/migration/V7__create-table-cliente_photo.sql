CREATE TABLE cliente_photo (
   id_cliente   CHAR(11)     NOT NULL PRIMARY KEY,
   tipo_imagem VARCHAR(50)  NOT NULL,
   dados         MEDIUMBLOB   NOT NULL,
   atualizada_em TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
       ON UPDATE CURRENT_TIMESTAMP,
   CONSTRAINT fk_cliente_photo_cliente
       FOREIGN KEY (id_cliente) REFERENCES cliente(id) ON DELETE CASCADE
);