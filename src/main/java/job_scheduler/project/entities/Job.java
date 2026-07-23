package job_scheduler.project.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
@Entity
@Data
@NoArgsConstructor

public class Job {
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    Long id;

    String jobName;
    String cronExpression;
    LocalDateTime startTime;
    LocalDateTime stopTime;
    Integer numberOfIterations;
    @Enumerated(EnumType.STRING)
    private JobStatus jobStatus;
    @Enumerated(EnumType.STRING)
    private JobType jobType;
    Integer maxRetries;
    Integer retryCount;
    String lastFailureReason;
    LocalDateTime lastRunTime;


}
