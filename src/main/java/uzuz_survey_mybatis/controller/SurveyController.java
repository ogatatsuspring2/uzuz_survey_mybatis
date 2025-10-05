package uzuz_survey_mybatis.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import uzuz_survey_mybatis.entity.Survey;
import uzuz_survey_mybatis.form.SurveyForm;
import uzuz_survey_mybatis.service.SurveyService;
import uzuz_survey_mybatis.utils.SurveyUtils;


@Controller
public class SurveyController {
  
  private final SurveyService surveyService;
  
  public SurveyController( SurveyService surveyService ) {
    this.surveyService = surveyService;
  }
  
  
  
  @GetMapping( "/InputSurvey" )
  public String inputSurvey( SurveyForm surveyForm ) {
    return "surveyForm";
  }
  
  
  
  @PostMapping( "/SaveSurvey" )
  public String saveSurvey(
    @Validated SurveyForm surveyForm,
    BindingResult bindingResult ) {
    
    if ( bindingResult.hasErrors() ) {
      return "surveyForm";
    }
    
    Survey survey = SurveyUtils.convertSurvey( surveyForm );
    surveyService.insertSurvey( survey );
    return "redirect:/html/finish.html";
  }
  
  
  
  @GetMapping( "/ShowAllSurvey" )
  public String showAllSurvey( Model model ) {
    model.addAttribute( "surveys", surveyService.findAllSurvey() );
    return "surveyList";
  }

}
