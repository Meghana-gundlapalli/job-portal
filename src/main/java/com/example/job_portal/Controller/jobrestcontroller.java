package com.example.job_portal.Controller;

import com.example.job_portal.model.jobpost;
import com.example.job_portal.service.jobservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins="http://localhost:3000")
public class jobrestcontroller {
    @Autowired
    private jobservice service;
    @GetMapping("/jobposts")
    @ResponseBody
    public List<jobpost> getalljobs(){
        return service.getalljobs();
    }
    @GetMapping("jobpost/{postid}")
    public jobpost getjob(@PathVariable int postid){

        return service.getjob(postid);
    }
    @PostMapping("jobpost")
    public jobpost addjob(@RequestBody jobpost job){
        service.addjob(job);
        return service.getjob(job.getId());

    }
    @PutMapping("jobpost")
    public jobpost updatejob(@RequestBody jobpost job){
        service.updatejob(job);
        return service.getjob(job.getId());

    }
    @DeleteMapping("jobpost/{postid}")
    public void deletejob(@PathVariable int postid){
        service.deletejob(postid);

    }
    @GetMapping("load")
    public String loaddata(){
        service.load();
        return "success";
    }
    @GetMapping("jobpost/keyword/{keyword}")
    public List<jobpost> searchByKeyword(@PathVariable("keyword") String keyword){
       return  service.search(keyword);

    }


}
