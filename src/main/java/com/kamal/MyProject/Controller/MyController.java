package com.kamal.MyProject.Controller;

import com.kamal.MyProject.Records.Details;
import com.kamal.MyProject.Service.FacadeService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class MyController {
    private List<Details> detailsList = new ArrayList<>();

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello World";
    }

    @PostMapping("/details")
    public String sayDetails(@RequestBody Details details) {
        detailsList.add(details);
        return "added successfully";
    }

  @PutMapping("/details/{id}")
    public String updateDetails(@PathVariable int id, @RequestBody Details updatedDetails) {


        for (Details details : detailsList) {
            if (details.id() == id) {
                Details obj = new Details(1,"rahul");
                detailsList.add(obj);
                return "Data Updated Successfully";
            }
        }
        return "Detail not found!";
    }

    // DELETE API → Remove detail by ID
    @DeleteMapping("/details/{id}")
    public String deleteDetails(@PathVariable int id) {
        detailsList.removeIf(details -> details.id() == id);
        return "Data Deleted Successfully";
    }

/*    @GetMapping("/order")
    public String placeOrder(){
        FacadeService facadeService = new FacadeService();
        facadeService.placeOrder();
        return "success";
    }*/
}
