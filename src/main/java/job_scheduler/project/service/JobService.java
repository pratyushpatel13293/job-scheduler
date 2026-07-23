package job_scheduler.project.service;

import job_scheduler.project.entities.Job;
import job_scheduler.project.entities.JobStatus;
import job_scheduler.project.handlers.JobHandler;
import job_scheduler.project.repository.JobRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.support.CronExpression;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepo jobRepo;
    private final List<JobHandler> jobHandlers;

    public Job createJob(Job job) {
        try {
            CronExpression.parse(job.getCronExpression());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid cron expression: " + job.getCronExpression());
        }
        job.setJobStatus(JobStatus.SCHEDULED);
        job.setRetryCount(0);

        return jobRepo.save(job);
    }

    @Scheduled(fixedDelay = 60000)
    public void checkDueJobs(){
        List<Job> scheduledJobs = jobRepo.findByJobStatus(JobStatus.SCHEDULED);
        LocalDateTime now = LocalDateTime.now();
        for(Job job : scheduledJobs){
            CronExpression cron = CronExpression.parse(job.getCronExpression());
            LocalDateTime referencePoint;
            if(job.getLastRunTime()==null ){
                referencePoint =job.getStartTime();
            }
            else{
                referencePoint = job.getLastRunTime();
            }
            LocalDateTime nextRun = cron.next(referencePoint);

            if (nextRun.isBefore(now) || nextRun.isEqual(now)) {
                job.setJobStatus(JobStatus.RUNNING);
                job.setLastRunTime(now);
                jobRepo.save(job);
            }
        }
    }


}
