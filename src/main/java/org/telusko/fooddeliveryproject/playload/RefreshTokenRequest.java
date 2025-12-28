package org.telusko.fooddeliveryproject.playload;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
 public class RefreshTokenRequest {
    private String refreshToken;
}
