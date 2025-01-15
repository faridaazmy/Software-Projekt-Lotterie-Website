package kickstart.user.controller;

import kickstart.user.data.BettingGroup;
import kickstart.user.data.Customer;
import kickstart.user.data.CustomerToBettingGroup;
import kickstart.user.repository.CustomerToBettingGroupRepository;
import kickstart.user.service.BettingGroupService;
import kickstart.user.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Principal;

@RequiredArgsConstructor
@Controller
public class BettingGroupController {

	private final BettingGroupService bettingGroupService;
	private final ConsumerService consumerService;
	private final CustomerToBettingGroupRepository customerToBettingGroupRepository;
	//generate
	@PreAuthorize("hasRole('ROLE_BETTING_GROUP')")
	@PostMapping("/group/members/password")
	public String generateMemberPassword(Model model, Principal principal, @RequestParam("ID") String ID, @ModelAttribute("member") Customer member){

		String memberPassword = bettingGroupService.distributeMemberPassword(principal.getName(), Long.parseLong(ID));
		model.addAttribute("memberPassword", memberPassword);

		return "redirect:/group/members";
	}
	@PreAuthorize("hasRole('ROLE_BETTING_GROUP')")
	@GetMapping("/group/members")
	public String getMembers(Model model){
		//if Role == BettingGroup
		//TODO check for ROLE
		System.out.println(((BettingGroup) consumerService.getConsumer(SecurityContextHolder.getContext().getAuthentication().getName())).getMembers());
		model.addAttribute("members", ((BettingGroup) consumerService.getConsumer(SecurityContextHolder.getContext().getAuthentication().getName())).getMembers().stream().map(CustomerToBettingGroup::getCustomer));
		model.addAttribute("member", new Customer());

		return "groupOverview";
	}
	@PreAuthorize("hasRole('ROLE_BETTING_GROUP')")
	@PostMapping("/group/members/warn")
	public String warnMember(Principal principal, @RequestParam("ID") String ID, @ModelAttribute("member") Customer member){
		bettingGroupService.warnMember(principal.getName(), Long.parseLong(ID));
		return "redirect:/group/members";
	}
	@PreAuthorize("hasRole('ROLE_BETTING_GROUP')")
	@PostMapping("/group/members/kick")
	public String kickMember(Principal principal, @RequestParam("ID") String ID, @ModelAttribute("member") Customer member){
		bettingGroupService.kickMember(principal.getName(), Long.parseLong(ID));
		return "redirect:/group/members";
	}
	@PreAuthorize("hasRole('ROLE_BETTING_GROUP')")
	@PostMapping("/gewinngemeinschaft")
	public String calculateBet(@RequestParam("betAmount") String betAmountStr, Model model) {

		double betAmount = 0.0;
		double possibleWin = 0.0;
		try {
			betAmount = Double.parseDouble(betAmountStr);
			if (betAmount > 0) {
				double multiplier = 1.70;
				possibleWin = betAmount * multiplier;
			} else {
				model.addAttribute("error", "Bitte geben Sie einen positiven Betrag ein.");
			}
		} catch (NumberFormatException e) {
			model.addAttribute("error", "Ungültiger Betrag. Bitte geben Sie eine Zahl ein.");
		}


		model.addAttribute("betAmount", String.format("%.2f", betAmount));
		model.addAttribute("possibleWin", String.format("%.2f", possibleWin));


		return "gewinngemeinschaft";
	}






}
