CREATE TABLE pet_photo (
   id_pet        INT          NOT NULL PRIMARY KEY,
   tipo_imagem   VARCHAR(50)  NOT NULL,
   imagem        MEDIUMBLOB   NOT NULL,
   atualizada_em TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
       ON UPDATE CURRENT_TIMESTAMP,
   CONSTRAINT fk_pet_photo_pet
       FOREIGN KEY (id_pet) REFERENCES pet(id) ON DELETE CASCADE
);