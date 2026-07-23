package job_scheduler.project.handlers;

import job_scheduler.project.entities.Job;
import job_scheduler.project.entities.JobType;

public class ReportGenerationJobHandler implements JobHandler {
    @Override
    public void execute(Job job) {
        System.out.println("the actual Report-generation logic goes here.");

    }
    @Override
    public JobType getJobType() {
        return JobType.REPORT_GENERATION;
    }
}
