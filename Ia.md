# Questions posées à l'IA pendant le TP 2

Deux erreurs rencontrées dans `tp2-tests-salkhi`, et les questions posées pour les corriger.

## Erreur 1 : `infos.txt` introuvable

**Moi :**

```text
Exception in thread "main" java.lang.IllegalArgumentException: 'infos.txt' is not a file
```

Le fichier est dans le projet, mais le test RAG s'arrête.

**Réponse :**

Le chargeur cherche `infos.txt` à la racine du projet, à côté de `pom.xml`. Le fichier présent s'appelait `info.txt` et n'était pas à cet endroit. Il faut le renommer `infos.txt` et le placer à la racine, avec exactement le contenu demandé par le TP :

```text
Le nom du chien de Jacques est Médor.
Le nom du chat de Pierre est Felix.
La capitale de la France est Paris.
```

## Erreur 2 : l'exécution semble bloquée, puis quota Gemini

**Moi :**

`Test7Outils` affiche la question sur Zzyzx, puis plus rien. Je croyais que le programme était bloqué.

Le log finit par afficher :

```text
dev.langchain4j.exception.RateLimitException: 429 RESOURCE_EXHAUSTED.
Quota exceeded for metric: generativelanguage.googleapis.com/generate_content_free_tier_requests,
limit: 20, model: gemini-3.6-flash
Please retry in 7h2m32s.
```

**Réponse :**

Le code des outils est correct. Le premier `Request` est bien écrit dans la console. L'appel s'arrête ensuite parce que le quota gratuit du jour pour `gemini-3.5-flash` est atteint : 20 requêtes. LangChain4j réessaie, donc la console reste longtemps sans nouvelle ligne.

Le TP autorise un autre modèle quand celui-ci n'est pas disponible, et il donne `gemini-3.5-flash-lite` en exemple pour ce test. Il suffit de changer le nom du modèle dans le builder, de relancer `Test7Outils`, et de reposer la même question. Le quota de l'autre modèle est séparé.