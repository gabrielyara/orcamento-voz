package com.exemplo.orcamento.ai;

import org.springframework.ai.audio.transcription.TranscriptionModel;
import org.springframework.ai.audio.tts.TextToSpeechModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class AssistenteService {
    private final ChatClient chatClient;
    private final TranscriptionModel transcricao;
    private final TextToSpeechModel voz;

    public AssistenteService(ChatClient.Builder builder, OrcamentoTools tools,
                             TranscriptionModel transcricao, TextToSpeechModel voz) {
        this.chatClient = builder
                .defaultSystem("""
                        Você é um assistente de orçamento pessoal. Responda em português, em até duas frases.
                        Use as ferramentas para registrar e consultar gastos e nunca invente valores.
                        Se faltar o valor de um gasto, pergunte antes de registrar.
                        """)
                .defaultTools(tools)
                .build();
        this.transcricao = transcricao;
        this.voz = voz;
    }

    public String conversar(String mensagem) {
        return chatClient.prompt().user(mensagem).call().content();
    }

    public byte[] conversarPorVoz(Resource audio) {
        String comando = transcricao.transcribe(audio);
        return voz.call(conversar(comando));
    }
}
