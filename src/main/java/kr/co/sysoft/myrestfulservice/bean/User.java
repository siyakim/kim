package kr.co.sysoft.myrestfulservice.bean;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(value={"password","ssn"})
@Schema(description = "사용자 상세 정보를 위한 도메인 객체")
@Entity
@Table(name="users")
public class User {
    @Schema(title="사용자id", description = "사용자의 id 는 자동생성됩니다.")
    @Id
    @GeneratedValue
    private Integer id;

    @Schema(title="사용자이름", description = "사용자의 이름을 입력하세요.")
    @Size(min = 2, message = "Name은 2글자이상 입력해 주세요.")
    private String name;

    @Schema(title="입력날짜", description = "입력하지 않으면 오늘날짜가 들어갑니다.")
    @Past(message="미래날짜 입력 노노.")
    private Date joinDate;

    @Schema(title="비밀번호", description = "비밀번호를 입력합니다.")
//    @JsonIgnore
    private String password;

    @Schema(title="주민번호", description = "주민번호는 13자리 숫자입니다.")
//    @JsonIgnore
    private String ssn;

    @OneToMany(mappedBy="user")
    @JsonIgnore
    private List<Post> posts;

    public User(Integer id, String name, Date joinDate, String password, String ssn) {
        this.id = id;
        this.name = name;
        this.joinDate = joinDate;
        this.password = password;
        this.ssn = ssn;
    }
}
