package com.venthon.ecommerce.user.dto;

import lombok.Builder;

@Builder
public record UserQueryRequest(
        String userName,
        String gender,
        String mobilePhone,
        String id
) {
}
