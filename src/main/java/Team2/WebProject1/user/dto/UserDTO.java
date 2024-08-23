package Team2.WebProject1.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
    private int usrId;
    private String usrEmail;
    private String usrPassword;
    private String usrName;
    private String usrPhone;
    private String usrSports;
}