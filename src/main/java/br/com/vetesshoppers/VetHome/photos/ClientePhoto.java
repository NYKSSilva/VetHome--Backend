package br.com.vetesshoppers.VetHome.photos;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Table(name = "cliente_photo")
@Entity(name = "cliente_photo")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(of = "idCliente")
public class ClientePhoto {

    // Mesma chave do cliente: cada cliente tem no máximo uma foto (relação 1 para 1).
    @Id
    private Long idCliente;

    // image/jpeg ou image/png, vindo do Flutter
    private String tipoImagem;

    // Bytes da imagem (coluna MEDIUMBLOB)
    @Lob
    @Column(nullable = false)
    private byte[] dados;

    // Quem preenche é o banco (DEFAULT CURRENT_TIMESTAMP ... ON UPDATE), então é só leitura aqui.
    @Column(insertable = false, updatable = false)
    private LocalDateTime atualizadaEm;

    public ClientePhoto(Long idCliente, String tipoImagem, byte[] dados) {
        this.idCliente = idCliente;
        this.tipoImagem = tipoImagem;
        this.dados = dados;
    }
}