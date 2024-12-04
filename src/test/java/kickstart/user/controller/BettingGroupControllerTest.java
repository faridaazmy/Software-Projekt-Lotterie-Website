package kickstart.user.controller;

import kickstart.user.service.BettingGroupService;
import kickstart.user.service.ConsumerService;
import kickstart.user.data.BettingGroup;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.Authentication;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(SpringExtension.class)
@SpringBootTest
public class BettingGroupControllerTest {

	@Autowired
	private WebApplicationContext webApplicationContext;

	private MockMvc mockMvc;

	@MockBean
	private BettingGroupService bettingGroupService;

	@MockBean
	private ConsumerService consumerService;

	@InjectMocks
	private BettingGroupController bettingGroupController;

	@BeforeEach
	public void setup() {
		mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

		SecurityContext securityContext = mock(SecurityContext.class);
		Authentication authentication = mock(Authentication.class);
		when(authentication.getName()).thenReturn("testUser");
		when(securityContext.getAuthentication()).thenReturn(authentication);
		SecurityContextHolder.setContext(securityContext);
	}

	@Test
	public void testGetMembers() throws Exception {
		when(consumerService.getConsumer(anyString())).thenReturn(new BettingGroup());

		mockMvc.perform(get("/group/members"))
			.andExpect(status().isOk())
			.andExpect(view().name("groupOverview"))
			.andExpect(model().attributeExists("members"))
			.andExpect(model().attributeExists("member"));
	}

	@Test
	public void testCalculateBet() throws Exception {
		mockMvc.perform(post("/gewinngemeinschaft")
				.param("betAmount", "100"))
			.andExpect(status().isOk())
			.andExpect(view().name("gewinngemeinschaft"))
			.andExpect(model().attributeExists("betAmount"))
			.andExpect(model().attributeExists("possibleWin"));
	}
}


