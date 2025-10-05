package uzuz_survey_mybatis;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import uzuz_survey_mybatis.entity.Survey;
import uzuz_survey_mybatis.repository.SurveyMapper;
import uzuz_survey_mybatis.service.SurveyService;



@SpringBootApplication
public class UzuzSurveyMybatisApplication implements CommandLineRunner {

  public static void main(String[] args) {
    SpringApplication.run(UzuzSurveyMybatisApplication.class, args);
  }
  
  
  
  private final SurveyMapper surveyMapper;
  private final SurveyService surveyService;
  
  public UzuzSurveyMybatisApplication( SurveyMapper surveyMapper, SurveyService surveyService ) {
    this.surveyMapper = surveyMapper;
    this.surveyService = surveyService;
  }
  
  
  
  @Override
  public void run( String... args ) throws Exception {
    
    System.out.println( "\n*** surveyテーブル全件出力 ***(Repositoryから)" );
    for ( Survey survey: surveyMapper.selectAll() ) {
      System.out.println( survey );
    }
    
    System.out.println( "\n*** surveyテーブル全件出力 ***(Serviceから)" );
    for ( Survey survey: surveyService.findAllSurvey() ) {
      System.out.println( survey );
    }
    
    
  }

}
