package br.com.vetesshoppers.VetHome.repositories;

import br.com.vetesshoppers.VetHome.photos.ClientePhoto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientePhotoRepository extends JpaRepository<ClientePhoto, Long> {
}
