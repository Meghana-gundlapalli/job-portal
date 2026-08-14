package com.example.job_portal.service;

import com.example.job_portal.model.jobpost;
import com.example.job_portal.repository.jobrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class jobservice {
    @Autowired
    private jobrepo repo;


    public void addjob(jobpost job) {
        repo.save(job);

    }

    public List<jobpost> getalljobs() {
        return repo.findAll();

    }

    public  jobpost getjob(int postid) {

        System.out.println("searchingid" + postid);
        List<jobpost> jobs=repo.findAll();
        for(jobpost job:jobs){
            if(job.getId()!= null && job.getId()==postid){
                return job;
            }
        }
        System.out.println(jobs);
       // return repo.findById(postid).orElseThrow(() -> new RuntimeException("job not found with id"+postid));
        throw new RuntimeException("job not found with id"+postid);
    }

    public void updatejob(jobpost job) {

        repo.save(job);
    }


    public void deletejob(int postid) {
        repo.deleteById(postid);
    }
    public void load(){
        List<jobpost> jobs=new ArrayList<>(Arrays.asList(
                new jobpost(1,"React developer","tcs",2,Arrays.asList("java,Python")),
                new jobpost(2,"software developer","wipro",2,Arrays.asList("dsa","java")),
                new jobpost(3,"fronted developer","infosys",2,Arrays.asList("html","css")),
                new jobpost(4,"backend developer","EY",2,Arrays.asList("springboot","hibernate"))
        ));
        repo.saveAll(jobs);
    }


    public List<jobpost> search(String keyword) {
        return repo.findByPostProfileContainingOrPostDescContaining(keyword,keyword);

    }
}

