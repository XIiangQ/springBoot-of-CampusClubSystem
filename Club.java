package cn.edu.cdcas.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data @TableName("club")
public class Club {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String clubName;
    private String description;
    private String leader;
    private LocalDateTime createTime;
}