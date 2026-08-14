package com.example.job_portal.repository;
import com.example.job_portal.model.jobpost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface jobrepo extends JpaRepository<jobpost ,Integer> {
    List<jobpost> findByPostProfileContainingOrPostDescContaining(String postProfile, String postDesc);






    //    for(jobpost job1:jobs){
     //       if(job1.getJobID()==postid){
               // jobs.remove(job1);
      //      }
    //    }
   // }
}
