package job_scheduler.project.repository;

import job_scheduler.project.entities.Job;
import job_scheduler.project.entities.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface JobRepo extends JpaRepository<Job, Long> {
    List<Job> findByJobStatus(JobStatus jobStatus);
    List<Job> findByCronExpression(String cronExpression);
    List<Job> findByJobStatusAndJobType(JobStatus jobStatus, String jobType);
}
