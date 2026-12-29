package com.exemplo.orcamento.web;

import com.exemplo.orcamento.ai.AssistenteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/assistente")
public class AssistenteController {
    private final AssistenteService assistente;

    public AssistenteController(AssistenteService assistente) {
        this.assistente = assistente;
    }

    public record Mensagem(String texto) {}

    @PostMapping("/texto")
    public Mensagem texto(@RequestBody Mensagem mensagem) {
        return new Mensagem(assistente.conversar(mensagem.texto()));
    }

    @PostMapping(value = "/voz", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = "audio/mpeg")
    public byte[] voz(@RequestParam("audio") MultipartFile audio) {
        if (audio.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Áudio vazio");
        }
        return assistente.conversarPorVoz(audio.getResource());
    }
}
