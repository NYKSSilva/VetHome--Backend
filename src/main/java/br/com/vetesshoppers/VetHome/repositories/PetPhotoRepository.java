package br.com.vetesshoppers.VetHome.repositories;

import br.com.vetesshoppers.VetHome.photos.PetPhoto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetPhotoRepository extends JpaRepository<PetPhoto, Long> {
}
