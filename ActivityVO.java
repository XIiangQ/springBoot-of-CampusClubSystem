package cn.edu.cdcas.vo;
import cn.edu.cdcas.entity.Activity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data @EqualsAndHashCode(callSuper = true)
public class ActivityVO extends Activity {
    private String clubName;
}