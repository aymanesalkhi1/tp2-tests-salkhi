package ma.emsi.salkhi.tp2tests;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.output.TokenUsage;

public class Test2Couts {
    public static void main(String[] args) {
        String cle = System.getenv("GEMINI_KEY");
        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        UserMessage message = UserMessage.from("Traduis 'bonjour' en anglais");
        ChatResponse reponse = modele.chat(message);
        String texteReponse = reponse.aiMessage().text();
        TokenUsage usage = reponse.tokenUsage();
        int inputTokens = usage.inputTokenCount();
        int outputTokens = usage.outputTokenCount();

        double cout = inputTokens * 0.30 / 1_000_000
                + outputTokens * 2.50 / 1_000_000;
        double requetesPourUnDollar = 1.0 / cout;

        System.out.println(texteReponse);
        System.out.println("Tokens entrée : " + inputTokens);
        System.out.println("Tokens sortie : " + outputTokens);
        System.out.println("Coût en dollars : " + cout);
        System.out.println("Requêtes pour 1 dollar : " + requetesPourUnDollar);
    }
}