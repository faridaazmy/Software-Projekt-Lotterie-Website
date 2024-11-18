/*
 * Copyright 2014-2023 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package kickstart;

import kickstart.user.data.UserForm;
import kickstart.user.service.UserService;
import lombok.AllArgsConstructor;
import bet.BetRepository;
import bet.SoccerBet;
import org.salespointframework.EnableSalespoint;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.diagnostics.analyzer.BeanNotOfRequiredTypeFailureAnalyzer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer.FrameOptionsConfig;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;

import java.io.IOException;

/**
 * The main application class.
 */
@EnableSalespoint
@EnableJpaRepositories(basePackages = {"org.salespointframework", "kickstart"})
//@EnableJpaRepositories
public class Application {
	/**
	 * The main application method
	 *
	 * @param args application arguments
	 */

//	@Autowired
//	private UserService userService;

	public static void main(String[] args) throws IOException {
		SpringApplication.run(Application.class, args);
//		new Application().init();
	}

//	public void init(){
//		userService.createUser(new UserForm("Hans", "123", "hans@gmail.com"));
//		userService.createUser(new UserForm("Franz", "123", "franz@gmail.com"));
//		userService.createUser(new UserForm("Kranz", "123", "kranz@gmail.com"));
//	}

	@Configuration
	@AllArgsConstructor
	static class WebSecurityConfiguration {

		@Autowired
		private final UserDetailsService userDetailsService;

		@Bean
		SecurityFilterChain videoShopSecurity(HttpSecurity http) throws Exception {

			return http
					.headers(headers -> headers.frameOptions(FrameOptionsConfig::sameOrigin))
					.csrf(AbstractHttpConfigurer::disable)
					.formLogin(login -> login.loginProcessingUrl("/login").defaultSuccessUrl("/konto"))
					.userDetailsService(userDetailsService)
					.logout(logout -> logout.logoutUrl("/logout").logoutSuccessUrl("/"))
					.build();
		}


	}
}