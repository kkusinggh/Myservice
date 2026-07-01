package com.kamal.MyProject.Controller;

import com.kamal.MyProject.Service.AIService;
import com.kamal.MyProject.Service.VectorService;
import com.kamal.MyProject.dto.BookDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AIController {

   // private final ChatClient chatClient;

   /* public AIController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }
*/
    @Autowired
    AIService aiService;

    @Autowired
    VectorService vectorService;

    @GetMapping("/joke")
    public  String getJoke(@RequestParam(value = "topic",defaultValue = "programming")String topic){
        return  aiService.getJoke(topic);
    }

    @GetMapping("/getBooks")
    public String getBook(@RequestParam String category, @RequestParam String year){
        return aiService.getBooks(category,year);
    }

    @GetMapping("/getBookJson")
    public BookDetails getBookInJson(@RequestParam String category, @RequestParam String year){
        return aiService.getBookInJson(category,year);
    }

    @GetMapping("/genVectorRes")
    public String genVectorSearch(@RequestParam String query){
        return vectorService.simpleVector(query).get(0).getFormattedContent();
    }

    @GetMapping("getVectorResForJson")
    public String getVectorSearchForJson(@RequestParam String query){
        return vectorService.queryJsonResource(query).get(0).getFormattedContent();
    }

}
