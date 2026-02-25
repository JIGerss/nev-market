package team.glhf.nev.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author Steveny
 * @since 2023/9/22
 */
@Data
@Builder
public class AdminLoginReq implements Serializable {
    @Pattern(regexp = "^(?:0|86|\\+?86)?1[3-9]\\d{9}$", message = "please enter the right phone number")
    @NotBlank(message = "param cannot be null")
    private String phone;

    @NotBlank(message = "password cannot be null")
    @Length(max = 20, message = "password cannot be longer than 20 digits")
    private String password;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
