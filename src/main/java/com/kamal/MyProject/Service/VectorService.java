package com.kamal.MyProject.Service;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.JsonReader;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import javax.print.Doc;
import java.util.List;
import java.util.Map;

@Service
public class VectorService {

    @Autowired
    VectorStore vectorStore;

    @Value("classpath:data/bikes.json")
    Resource bikeResource;

    public List<Document> simpleVector(String query){
        List<Document> documents = List.of(new Document("Spring AI rocks. AI rocks. AI rocks. AI rocks."),
                new Document("The spring 23222 world is big and crowded"),
                new Document("The spring AI world is big and crowded"));

        vectorStore.add(documents);

        //return vectorStore.similaritySearch(query);
        return vectorStore.similaritySearch(SearchRequest.builder().query(query).topK(1).build());

    }

    public List<Document> queryJsonResource(String query){
        JsonReader reader = new JsonReader(bikeResource,"brand","id","type","model","price");
        List<Document> documents = reader.get();
        vectorStore.add(documents);



        return vectorStore.similaritySearch(SearchRequest.builder().query(query).
                topK(2).build());
    }
}
