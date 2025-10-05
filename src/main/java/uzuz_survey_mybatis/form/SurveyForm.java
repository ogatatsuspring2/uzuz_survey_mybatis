package uzuz_survey_mybatis.form;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Data
public class SurveyForm {
      
  @NotBlank( message = "名前は必須です。" )
  @Size( max = 10 )
  private String name;

  @NotNull( message = "年齢は必須です。" )
  @Min( 0 )
  @Max( 100 )
  private Integer age;

  @NotNull
  @Min( 1 )
  @Max( 2 )
  private Integer sex;
  
  @NotNull
  @Min( 1 )
  @Max( 5 )
  private Integer satisfaction_level;

  @NotBlank( message = "飼い主へのご意見・ご感想は必須です。" )
  @Size( max = 500 )
  private String message;

}
