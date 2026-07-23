package job_scheduler.project.handlers;

import job_scheduler.project.entities.Job;
import job_scheduler.project.entities.JobType;

public class EmailJobHandler implements JobHandler {
    @Override
    public void execute(Job job) {
        System.out.println("the actual email-sending logic goes here.");

    }

    @Override
    public JobType getJobType() {
        return JobType.EMAIL;
    }
}
