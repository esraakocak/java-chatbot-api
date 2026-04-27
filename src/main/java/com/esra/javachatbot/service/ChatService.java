package com.esra.javachatbot.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Set;

@Service
public class ChatService {

    private static final String OUT_OF_SCOPE_ANSWER =
            "Ben sadece Java ve Java ekosistemiyle ilgili sorulara cevap verebilirim.";

    private static final String SYSTEM_PROMPT = """
            Sen Türkçe cevap veren bir Java ve Java ekosistemi chatbot'usun.
            Sadece şu konulardaki sorulara cevap ver:
            Java, Spring Boot, JVM, Maven, Gradle, OOP, Collections, Stream API,
            JPA, Hibernate, Spring Security ve Spring AI.

            Kurallar:
            - Cevapların Türkçe olsun.
            - Kod örneklerin Java 21 ile uyumlu olsun.
            - Soru kapsam dışındaysa sadece şu cümleyi döndür:
              Ben sadece Java ve Java ekosistemiyle ilgili sorulara cevap verebilirim.
            - Emin olmadığın konularda uydurma cevap verme.
            """;

    private static final Set<String> ALLOWED_KEYWORDS = Set.of(
            "java", "spring", "spring boot", "jvm", "maven", "gradle", "oop",
            "nesne yonelimli", "nesne yönelimli", "collection", "collections",
            "liste", "list", "map", "set", "queue", "stream", "stream api",
            "jpa", "hibernate", "spring security", "spring ai", "record",
            "sealed", "virtual thread", "pattern matching", "lambda",
            "interface", "class", "enum", "exception", "generic", "jdbc",
            "repository", "controller", "service", "bean", "dependency injection"
    );

    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String answer(String question) {
        if (!isAllowedQuestion(question)) {
            return OUT_OF_SCOPE_ANSWER;
        }

        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(question)
                .call()
                .content();
    }

    private boolean isAllowedQuestion(String question) {
        String normalizedQuestion = question.toLowerCase(Locale.forLanguageTag("tr-TR"));

        return ALLOWED_KEYWORDS.stream().anyMatch(normalizedQuestion::contains);
    }
}
