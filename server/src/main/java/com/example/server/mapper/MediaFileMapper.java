package com.example.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.server.dto.SubmissionMetadata;
import com.example.server.entity.MediaFile;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface MediaFileMapper extends BaseMapper<MediaFile> {
  // The checkpoint primary key is (media_id, checkpoint_key). Never fetch its large payload here.
  @Select(
      """
      SELECT m.id, m.user_id AS userId, m.content_hash AS contentHash,
             c.media_id IS NOT NULL AS resultPresent
      FROM media_files m
      LEFT JOIN agent_checkpoints c
        ON c.media_id = m.id AND c.checkpoint_key = #{resultKey}
      WHERE m.id = #{mediaId}
      """)
  SubmissionMetadata findSubmissionMetadata(
      @Param("mediaId") Long mediaId, @Param("resultKey") String resultKey);
}
