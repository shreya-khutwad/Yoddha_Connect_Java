// package navigation.Controller;

// import com.google.cloud.firestore.CollectionReference;
// import com.google.cloud.firestore.Firestore;
// import com.fasterxml.jackson.databind.JsonNode;
// import java.util.HashMap;
// import java.util.Map;

// public class PushNewsToFirebase {
//     public static void pushNews() throws Exception {
//         Firestore db = FirebaseInit.initialize();
//         CollectionReference newsCollection = db.collection("news");

//         JsonNode articles = NewsFetcher.getTopHeadlines();

//         for (JsonNode article : articles) {
//             Map<String, Object> data = new HashMap<>();
//             data.put("title", article.get("title").asText());
//             data.put("description", article.get("description").asText(""));
//             data.put("url", article.get("url").asText());
//             data.put("image", article.get("urlToImage").asText(""));

//             newsCollection.add(data);
//         }

//         System.out.println("News pushed to Firebase!");
//     }
// }
package navigation.Controller;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;

import java.io.FileInputStream;

public class PushNewsToFirebase {

    private static Firestore firestore = null;

    public static Firestore initialize() throws Exception {

        if (firestore != null) {
            return firestore;
        }

        FileInputStream serviceAccount = new FileInputStream("src/main/resources/serviceAccountKey.json");

        FirebaseOptions options = new FirebaseOptions.Builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();

        if (FirebaseApp.getApps().isEmpty()) {
            FirebaseApp.initializeApp(options);
        }

        firestore = FirestoreClient.getFirestore();
        return firestore;
    }
}
