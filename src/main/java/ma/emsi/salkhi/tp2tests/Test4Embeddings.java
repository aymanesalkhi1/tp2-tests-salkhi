package ma.emsi.salkhi.tp2tests;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.CosineSimilarity;

public class Test4Embeddings {
    public static void main(String[] args) {
        EmbeddingModel modele = new BgeSmallEnV15EmbeddingModel();

        String[][] couples = {
                {"Bonjour, comment allez-vous ?", "Salut, quoi de neuf ?"},
                {"Ce film est excellent.", "Ce film est horrible."},
                {"Le chat dort sur le canape.", "La capitale du Japon est Tokyo."},
                {"Le soleil brille.", "Le ciel est degage et il fait beau."},
                {"Le train est en retard.", "Je prepare une tarte aux pommes."},
                {"Ou est la gare ?", "Comment aller a la gare ?"}
        };

        for (String[] couple : couples) {
            String phrase1 = couple[0];
            String phrase2 = couple[1];
            Response<Embedding> reponse1 = modele.embed(phrase1);
            Response<Embedding> reponse2 = modele.embed(phrase2);
            Embedding emb1 = reponse1.content();
            Embedding emb2 = reponse2.content();
            double similarite = CosineSimilarity.between(emb1, emb2);
            System.out.println(phrase1 + " / " + phrase2);
            System.out.println("Similarité cosinus : " + similarite);
        }
    }
}