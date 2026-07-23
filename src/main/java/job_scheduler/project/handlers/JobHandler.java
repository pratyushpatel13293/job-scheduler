package job_scheduler.project.handlers;

import job_scheduler.project.entities.Job;
import job_scheduler.project.entities.JobType;

public interface JobHandler {
    void execute(Job job);
    JobType getJobType();
}
