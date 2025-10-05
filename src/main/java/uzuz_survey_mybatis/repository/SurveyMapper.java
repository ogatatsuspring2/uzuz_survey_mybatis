package uzuz_survey_mybatis.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import uzuz_survey_mybatis.entity.Survey;


@Mapper
public interface SurveyMapper {
  
  List<Survey> selectAll();
  int insert( Survey survey );

}
