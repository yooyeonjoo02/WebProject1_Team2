package Team2.WebProject1.user.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usr_id", nullable = false)
    private int usrId;

    @Column(name = "usr_email", nullable = false, unique = true, length = 20)
    private String usrEmail;

    @Column(name = "usr_pw", nullable = false, length = 20)
    private String usrPassword;

    @Column(name = "usr_name", nullable = false, length = 20)
    private String usrName;

    @Column(name = "usr_phone", nullable = false, length = 20)
    private String usrPhone;

    @Column(name = "usr_sports", nullable = false, length = 20)
    private String usrSports;
}

