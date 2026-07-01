package com.kamal.MyProject.Service;

import com.kamal.MyProject.dto.BookDetails;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

@Service
public class AIService {

    private final ChatClient chatClient;

    public AIService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public  String getJoke(@RequestParam(value = "topic",defaultValue = "programming")String topic){
        return this.chatClient.prompt()
                .user("Tell me a funny joke about"+topic)
                .call()
                .content();
    }

    public String getBooks(String category,String year){
        return chatClient.prompt()
                .user("Please provide me best book of category "+category+" and the year"+year+
                        "please do provide summary of the book , should not in depth very limited in size. " +
                        "and provide all details in json format")
                .call()
                .content();
    }

    public BookDetails getBookInJson(String category, String year){

        //Manual way to convert result into DTO

        /*BeanOutputConverter<BookDetails> conver = new BeanOutputConverter<>(BookDetails.class);

        String text = chatClient.prompt()
                .user("Please provide me best book of category "+category+" and the year"+year+
                        "please do provide summary of the book , should not in depth very limited in size. " +
                        "and provide all details in json format"+conver.getFormat())
                .call()
                .content();
        System.out.println(text);
        return  conver.convert(text);*/


        return chatClient.prompt()
                // Using prompt templates with parameters is cleaner and safer than string concatenation
                .user(u -> u.text("Please provide me the best book of category {category} and the year {year}. " +
                                "Provide a summary of the book that is limited in size and not too in-depth.")
                        .param("category", category)
                        .param("year", year))
                .call()
                .entity(BookDetails.class); // Automatically handles schema generation and JSON parsing

    }

}
