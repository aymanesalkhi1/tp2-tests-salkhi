package ma.emsi.salkhi.tp2tests;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;

import java.util.Map;

public class Test3Traducteur {
    public static void main(String[] args) {
        String cle = System.getenv("GEMINI_KEY");
        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash")
                .temperature(0.7)
                .build();

        PromptTemplate unParametre = PromptTemplate.from(
                "Traduis le texte suivant en anglais : {{texte}}");
        Prompt prompt1 = unParametre.apply(Map.of("texte", "bonjour"));
        System.out.println(modele.chat(prompt1.text()));

        PromptTemplate deuxParametres = PromptTemplate.from(
                "Traduis le texte suivant en {{langue}} : {{texte}}");
        Prompt prompt2 = deuxParametres.apply(Map.of(
                "langue", "anglais",
                "texte", "bonjour"));
        System.out.println(modele.chat(prompt2.text()));
    }
}