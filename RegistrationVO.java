package cn.edu.cdcas.vo;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class RegistrationVO {
    private Long id;
    private Long activityId;
    private String activityTitle;
    private String clubName;
    private String realName;
    private String username;
    private LocalDateTime regTime;
    private String status;
}