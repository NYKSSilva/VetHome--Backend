package br.com.vetesshoppers.VetHome.photos;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "pet_photo")
@Entity(name = "pet_photo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "idPet")
public class PetPhoto {
    @Id
    private Long idPet;
}
