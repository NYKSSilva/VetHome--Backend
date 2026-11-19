package br.com.vetesshoppers.VetHome.controller;

import br.com.vetesshoppers.VetHome.infra.RegraDeNegocioException;
import br.com.vetesshoppers.VetHome.photos.ClientePhoto;
import br.com.vetesshoppers.VetHome.repositories.ClientePhotoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/pet")
public class PetPhotoController {

    @Autowired
    private ClientePhotoRepository repository;

    @PostMapping(value = "/{cpf}/foto", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Transactional
    public void salvarFoto(@PathVariable long idCliente,
                           @RequestParam("foto") MultipartFile foto) throws IOException {
        String tipoImagem = foto.getContentType();
        if (!List.of("image/jpeg", "image/png").contains(tipoImagem)) {
            throw new RegraDeNegocioException(HttpStatus.BAD_REQUEST, "Envie uma imagem JPEG ou PNG.");
        }
        repository.save(new ClientePhoto(idCliente, tipoImagem, foto.getBytes()));
    }
}