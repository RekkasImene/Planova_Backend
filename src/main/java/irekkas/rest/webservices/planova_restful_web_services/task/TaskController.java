package irekkas.rest.webservices.planova_restful_web_services.task;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class TaskController {

    @GetMapping(path = "/tasks")
    public List<Task> getTasks(){
        return new ArrayList<Task>();
    }

    @GetMapping(path = "/tasks/{userId}")
    public List<Task> getTasksByUser(@PathVariable int userId){
        return  new ArrayList<Task>();
    }

    @GetMapping(path = "/tasks/{id}")
    public String getTask(@PathVariable int id){
        return String.format("task id %d", id);
    }
}
