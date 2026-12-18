package cn.edu.cdcas.mapper;

import cn.edu.cdcas.entity.Activity;
import cn.edu.cdcas.vo.ActivityVO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.time.LocalDateTime;

public interface ActivityMapper extends BaseMapper<Activity> {

    @Select("<script>" +
            "SELECT a.*, c.club_name AS clubName FROM activity a " +
            "LEFT JOIN club c ON a.club_id = c.id " +
            "WHERE 1=1 " +
            "<if test='title != null and title != \"\"'> AND a.title LIKE CONCAT('%',#{title},'%') </if>" +
            "<if test='clubId != null'> AND a.club_id = #{clubId} </if>" +
            "<if test='status != null and status != \"\"'> AND a.status = #{status} </if>" +
            "<if test='startTime != null'> AND a.start_time &gt;= #{startTime} </if>" +
            "<if test='endTime != null'> AND a.end_time &lt;= #{endTime} </if>" +
            "ORDER BY a.create_time DESC" +
            "</script>")
    Page<ActivityVO> selectActivityPage(Page<ActivityVO> page,
                                        @Param("title") String title,
                                        @Param("clubId") Long clubId,
                                        @Param("status") String status,
                                        @Param("startTime") LocalDateTime startTime,
                                        @Param("endTime") LocalDateTime endTime);

    @Select("SELECT a.*, c.club_name AS clubName FROM activity a LEFT JOIN club c ON a.club_id=c.id WHERE a.id=#{id}")
    ActivityVO selectDetailById(@Param("id") Long id);
}