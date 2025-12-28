package org.telusko.fooddeliveryproject.playload;

import lombok.*;
import org.telusko.fooddeliveryproject.dto.UserDto;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JwtResponse {
    private String accessToken;
    private String refreshToken;
    private UserDto user;
}
