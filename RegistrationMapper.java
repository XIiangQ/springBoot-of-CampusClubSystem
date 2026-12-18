package cn.edu.cdcas.mapper;

import cn.edu.cdcas.entity.Registration;
import cn.edu.cdcas.vo.RegistrationVO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

public interface RegistrationMapper extends BaseMapper<Registration> {

    @Select("SELECT r.id, r.activity_id AS activityId, a.title AS activityTitle, c.club_name AS clubName, " +
            "r.reg_time AS regTime, r.status " +
            "FROM registration r " +
            "LEFT JOIN activity a ON r.activity_id = a.id " +
            "LEFT JOIN club c ON a.club_id = c.id " +
            "WHERE r.user_id = #{userId} ORDER BY r.reg_time DESC")
    List<RegistrationVO> selectByUserId(@Param("userId") Long userId);

    @Select("SELECT r.id, r.activity_id AS activityId, a.title AS activityTitle, c.club_name AS clubName, " +
            "u.real_name AS realName, u.username, r.reg_time AS regTime, r.status " +
            "FROM registration r " +
            "LEFT JOIN activity a ON r.activity_id = a.id " +
            "LEFT JOIN club c ON a.club_id = c.id " +
            "LEFT JOIN sys_user u ON r.user_id = u.id " +
            "WHERE r.activity_id = #{activityId} ORDER BY r.reg_time DESC")
    List<RegistrationVO> selectByActivityId(@Param("activityId") Long activityId);
}