package ma.emsi.salkhi.tp2tests;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
// import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.CosineSimilarity;

import java.time.Duration;

public class Test4Embeddings {
    public static void main(String[] args) {
        String[][] couples = {
                {"Bonjour, comment allez-vous ?", "Salut, quoi de neuf ?"},
                {"Ce film est excellent.", "Ce film est horrible."},
                {"Le chat dort sur le canape.", "La capitale du Japon est Tokyo."},
                {"Le soleil brille.", "Le ciel est degage et il fait beau."},
                {"Le train est en retard.", "Je prepare une tarte aux pommes."},
                {"Ou est la gare ?", "Comment aller a la gare ?"}
        };

        // Modèle intégré BgeSmallEnV15EmbeddingModel.
        // Dépendance mise en commentaire pour le test 5 (conflit avec easy-rag).
        // EmbeddingModel integre = new BgeSmallEnV15EmbeddingModel();
        // for (String[] couple : couples) {
        //     String phrase1 = couple[0];
        //     String phrase2 = couple[1];
        //     Response<Embedding> reponse1 = integre.embed(phrase1);
        //     Response<Embedding> reponse2 = integre.embed(phrase2);
        //     Embedding emb1 = reponse1.content();
        //     Embedding emb2 = reponse2.content();
        //     double similarite = CosineSimilarity.between(emb1, emb2);
        //     System.out.println(phrase1 + " / " + phrase2);
        //     System.out.println("Similarité cosinus : " + similarite);
        // }

        System.out.println("Modele Google gemini-embedding-001");
        String cle = System.getenv("GEMINI_KEY");
        EmbeddingModel google = GoogleGenAiEmbeddingModel.builder()
                .apiKey(cle)
                .modelName("gemini-embedding-001")
                .taskType(GoogleGenAiEmbeddingModel.TaskTypeEnum.SEMANTIC_SIMILARITY)
                .timeout(Duration.ofSeconds(2))
                .build();
        for (String[] couple : couples) {
            String phrase1 = couple[0];
            String phrase2 = couple[1];
            Response<Embedding> reponse1 = google.embed(phrase1);
            Response<Embedding> reponse2 = google.embed(phrase2);
            Embedding emb1 = reponse1.content();
            Embedding emb2 = reponse2.content();
            double similarite = CosineSimilarity.between(emb1, emb2);
            System.out.println(phrase1 + " / " + phrase2);
            System.out.println("Similarité cosinus : " + similarite);
        }
    }
}