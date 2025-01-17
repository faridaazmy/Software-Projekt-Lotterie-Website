package kickstart.user.controller;

import kickstart.bet.SoccerBet;
import kickstart.bet.UBet;
import kickstart.bet.UBetService;
import kickstart.bet.USoccerBet;
import kickstart.user.data.BettingGroup;
import kickstart.user.data.Customer;
import kickstart.user.data.CustomerToBettingGroup;
import kickstart.user.service.BettingGroupService;
import kickstart.user.service.ConsumerService;
import kickstart.user.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.salespointframework.catalog.Product;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;


@RequiredArgsConstructor
@Controller
public class CustomerController {


	private final UserAccountManagement userAccountManagement;
	private final BettingGroupService bettingGroupService;
	private final CustomerService customerService;
	private final ConsumerService consumerService;
	private final UBetService uBetService;

	//TODO
	@PreAuthorize("hasRole('ROLE_CUSTOMER')")
	@PostMapping("/bettingGroup/leverage")
	public String leverageGroupBet(@RequestParam("ID") String ID, Principal principal, @ModelAttribute("bet") Long bet_id, @ModelAttribute("memberPassword") String memberPassword, @ModelAttribute("leverage") String leverage){
		String customer_username = principal.getName();

		// customerService.leverageGroupBet(customer_username, Long.parseLong(ID), bet_id, memberPassword, Integer.parseInt(leverage));

		return "";
	}

	@PreAuthorize("hasRole('ROLE_CUSTOMER')")
	@PostMapping("/joinGroup")
	public String joinBettingGroup(@RequestParam("ID") String ID, @ModelAttribute("bettingGroup") BettingGroup b){
		System.out.println(ID);
		String customer_username = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();

		customerService.addBettingGroup(userAccountManagement.findByUsername(customer_username).get(), Long.parseLong(ID));

		return "redirect:/joinGroup";
	}
	@PreAuthorize("hasRole('ROLE_CUSTOMER')")
	@GetMapping("/joinGroup")
	public String bettingGroupSelection(Model model) {
		System.out.println("inside");
		List<BettingGroup> bettingGroups = bettingGroupService.findAll();
		System.out.println(((Customer) consumerService.getConsumer(SecurityContextHolder.getContext().getAuthentication().getName())).getGroups());
		bettingGroups.removeAll(((Customer) consumerService.getConsumer(SecurityContextHolder.getContext().getAuthentication().getName())).getGroups().stream().map(CustomerToBettingGroup::getBettingGroup).toList());
		model.addAttribute("bettingGroups", bettingGroups);
		model.addAttribute("bettingGroup", new BettingGroup());
		return "joinGroup";
	}
	@PreAuthorize("hasRole('ROLE_CUSTOMER')")
	@PostMapping("/leaveGroup")
	public String leaveBettingGroup(@RequestParam("ID") String ID, @ModelAttribute("bettingGroup") BettingGroup b){
		System.out.println(ID);
		String customer_username = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
		customerService.removeBettingGroup(userAccountManagement.findByUsername(customer_username).get(), Long.parseLong(ID));
		return "redirect:/leaveGroup";
	}
	@PreAuthorize("hasRole('ROLE_CUSTOMER')")
	@GetMapping("/leaveGroup")
	public String bettingGroupToRemoveSelection(Principal principal, Model model) {
		Set<CustomerToBettingGroup> myBettingGroups = ((Customer) consumerService.getConsumer(SecurityContextHolder.getContext().getAuthentication().getName())).getGroups();
		Customer customer = (Customer) consumerService.getConsumer(principal.getName());
		List<String> memberpasswords = myBettingGroups.stream().map(CustomerToBettingGroup::getMemberPassword).toList();

		model.addAttribute("bettingGroups", myBettingGroups.stream().map(CustomerToBettingGroup::getBettingGroup).toList());
		model.addAttribute("bettingGroup", new BettingGroup());
		model.addAttribute("details", myBettingGroups.stream().toList());
		model.addAttribute("memberPassword", memberpasswords);
		return "leaveGroup";

	}
	@PreAuthorize("hasRole('ROLE_CUSTOMER')")
	@PostMapping("/groupBets")
	public String redirectToDetails(@RequestParam("groupID") String groupID, @ModelAttribute("bettingGroup") BettingGroup b){
		return "redirect:/groupBetDetails?groupID=" + groupID;
	}
	@PreAuthorize("hasRole('ROLE_CUSTOMER')")
	@GetMapping("/groupBets")
	public String betForBettingGroupSelection(Model model) {
		System.out.println("inside");
		System.out.println(((Customer) consumerService.getConsumer(SecurityContextHolder.getContext().getAuthentication().getName())).getGroups());
		Set<CustomerToBettingGroup> myBettingGroups = ((Customer) consumerService.getConsumer(SecurityContextHolder.getContext().getAuthentication().getName())).getGroups();
		model.addAttribute("bettingGroups", myBettingGroups.stream().map(CustomerToBettingGroup::getBettingGroup).toList());
		model.addAttribute("bettingGroup", new BettingGroup());
		return "groupBets";
	}


	@PreAuthorize("hasRole('ROLE_CUSTOMER')")
	@GetMapping("/groupBetDetails")
	public String groupDetails(@RequestParam String groupID, Model model) {
		BettingGroup bettingGroup = bettingGroupService.findByID(groupID);
		System.out.println(uBetService.getUBetsbyConsumer(bettingGroup));
		model.addAttribute("bettingGroup", bettingGroup);
		List<UBet> bets = uBetService.getUSoccerBetsbyConsumer(bettingGroup);
		List<String> teams = bets.stream().map(b -> {
			if (b instanceof USoccerBet) {
				USoccerBet soccerBet = (USoccerBet) b;
				int bet = soccerBet.getBet();
				if (bet == 1) {
					return ((SoccerBet) soccerBet.getOriginal()).getHomeTeam();
				} else if (bet == 2) {
					return "Draw";
				} else if (bet == 3) {
					return ((SoccerBet) soccerBet.getOriginal()).getAwayTeam();
				}
			}
			return "";
		}).toList();
		System.out.println(bets);
		System.out.println(teams);
		
		model.addAttribute("bets", bets);
		model.addAttribute("team", teams);
		return "groupBetDetails";
	}

	@PreAuthorize("hasRole('ROLE_CUSTOMER')")
	@PostMapping("/groupBetDetails/leverage")
	public String betForBettingGroups(RedirectAttributes redirectAttributes, Principal principal, @RequestParam("bet_id") String bet_id, @RequestParam("bettingGroupID") String bettingGroupID, @RequestParam("memberPassword") String password, @RequestParam("leverage") String leverage){
		String customer_username = principal.getName();

		customerService.leverageGroupBet(customer_username, Long.parseLong(bettingGroupID), Long.parseLong(bet_id), password, Integer.parseInt(leverage));
		redirectAttributes.addAttribute("groupID", bettingGroupID);

		return "redirect:/groupBetDetails";
	}

	}


