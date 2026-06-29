package com.dinhnam.tickets.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
//auditing tụ động lưu thông tin như ai tạo dl, tạo lúc nào, ai sửa, sửa lúc nào
@EnableJpaAuditing
public class JpaConfiguration {
}
