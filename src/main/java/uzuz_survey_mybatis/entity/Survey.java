package uzuz_survey_mybatis.entity;

import java.sql.Timestamp;

import lombok.Data;

@Data
public class Survey {
  
  private String    name ;                //名前
  private Integer   age ;                 //年齢
  private Integer   sex ;                 //性別
  private Integer   satisfactionLevel;    //満足度
  private String    message ;             //メッセージ
  private Timestamp time ;                //更新時刻

}
