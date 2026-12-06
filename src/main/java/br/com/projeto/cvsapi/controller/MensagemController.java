package br.com.projeto.cvsapi.controller;

import java.util.Locale;
import java.util.Map;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mensagens")
public class MensagemController {

    private final MessageSource messageSource;

    public MensagemController(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @GetMapping("/sucesso")
    public Map<String, String> mensagemSucesso() {

        Locale idioma = LocaleContextHolder.getLocale();

        String mensagem = messageSource.getMessage(
                "mensagem.sucesso",
                null,
                idioma
        );

        return Map.of("mensagem", mensagem);
    }
}
