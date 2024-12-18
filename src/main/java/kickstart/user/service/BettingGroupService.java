package kickstart.user.service;

import kickstart.bank.CompanyAccountRepository;
import kickstart.bank.Transfer;
import kickstart.bank.Type;
import kickstart.bet.UBet;
import kickstart.bet.USoccerBet;
import kickstart.user.data.*;
import kickstart.user.repository.BettingGroupRepository;
import kickstart.user.repository.CBGToBetRepository;
import kickstart.user.repository.CustomerRepository;
import kickstart.user.repository.CustomerToBettingGroupRepository;
import lombok.AllArgsConstructor;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import org.yaml.snakeyaml.events.Event;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
/**
 * Für  Verwaltung von BettingGroups.
 * Bietet Methoden zur Erstellung von BettingGroups und zur Verwaltung von Customern
 */
public class BettingGroupService {

	private final BettingGroupRepository bettingGroupRepository;
	private final CustomerRepository customerRepository;
	private final UserAccountManagement userAccountManagement;
	private final CustomerToBettingGroupRepository cbgRepository;
	private final CompanyAccountRepository companyAccountRepository;
	private final CBGToBetRepository cbgToBetRepo;
	private final CustomerToBettingGroupRepository customerToBettingGroupRepository;
	private final ConsumerService consumerService;

	public String distributeMemberPassword(String bettingGroupEmail, Long ID){
		BettingGroup group = bettingGroupRepository.findByUserAccount(userAccountManagement.findByUsername(bettingGroupEmail).get());
		Customer customer = customerRepository.findById(ID).get();
		CustomerToBettingGroup cbg = cbgRepository.findByBettingGroupAndCustomer(group, customer);

		cbg.generateMemberPassword();

		cbg = cbgRepository.save(cbg);

		return cbg.getMemberPassword();
	}

	/**
	 * Entfernt ein Mitglied aus einer Wettgruppe.
	 *
	 * @param bettingGroupEmail die E-Mail-Adresse des Accounts der BettingGroup.
	 * @param userAccount der Account des zu entfernenden Customers.
	 */
	public void removeMembers(String bettingGroupEmail, UserAccount userAccount) {
		BettingGroup bettingGroup = bettingGroupRepository.findByUserAccount(userAccountManagement.findByUsername(bettingGroupEmail).get());
		Customer customer = customerRepository.findByUserAccount(userAccount);
		bettingGroup.removeMember(customer);
		bettingGroupRepository.save(bettingGroup);
	}

	/**
	 * Erstellt eine neue BettingGroup.
	 *
	 * @param userAccount der Account der BettingGroup, die erstellt werden soll.
	 * @return die erstellte BettingGroup.
	 */

	public BettingGroup createBettingGroup(UserAccount userAccount) {
		BettingGroup bettingGroup = new BettingGroup(userAccount);
		return bettingGroupRepository.save(bettingGroup);
	}

	/**
	 * Ruft alle BettingGroups ab.
	 *
	 * @return eine Liste aller BettingGroups.
	 */
	public List<BettingGroup> findAll() {
		return bettingGroupRepository.findAll();
	}


	public BettingGroup findByID(String id){
		long LID = Long.parseLong(id);
		return bettingGroupRepository.findById(LID).orElse(null);
	}

	public String getMemberpassword(BettingGroup bettingGroup, Customer customer){
		return cbgRepository.findByBettingGroupAndCustomer(bettingGroup, customer).getMemberPassword();

	}



	/**
	 * Warnt einen Customer in einer BettingGroup.
	 *
	 * @param name der Name der BettingGroup
	 * @param id die ID des Customers, der gewarnt werden soll.
	 */
    public void warnMember(String name, Long id) {
		//TODO
		BettingGroup bettingGroup = bettingGroupRepository.findByUserAccount(userAccountManagement.findByUsername(name).get());
		Customer customer = customerRepository.findById(id).get();
		bettingGroup.warnMember(customer);
		Transfer transfer = new Transfer(customer, Type.WARNING, LocalDateTime.now(), -2);
		companyAccountRepository.save(transfer);
		bettingGroupRepository.save(bettingGroup).getMembers().stream().forEach(cb -> System.out.println(cb.getWarnings()));
    }

	/**
	 * Entfernt einen Customer aus einer BettingGroup.
	 * @param name der Name der BettingGroup
	 * @param id die ID des zu entfernenden Customers.
	 */
	public void kickMember(String name, Long id) {
		//TODO
		BettingGroup bettingGroup = bettingGroupRepository.findByUserAccount(userAccountManagement.findByUsername(name).get());
		bettingGroup.removeMember(customerRepository.findById(id).get());

		bettingGroupRepository.save(bettingGroup).getMembers().stream().forEach(cb -> System.out.println(cb.isWasKicked()));
	}

	public void registerBetByCustomer(USoccerBet userBet, BettingGroup bettingGroup, Customer customer, int leverage) {
		cbgToBetRepo.save(new CBGToBet(customerToBettingGroupRepository.findByBettingGroupAndCustomer(bettingGroup, customer), userBet, leverage));
	}

	public List<UBet> getBetsByCustomerPerBettingGroup(String customer_name, Long bettingGroupID){
		Customer customer = (Customer) consumerService.getConsumer(customer_name);
		BettingGroup bettingGroup = bettingGroupRepository.findById(bettingGroupID).get();

		return cbgToBetRepo.findByCustomerToBettingGroup(customerToBettingGroupRepository.findByBettingGroupAndCustomer(bettingGroup, customer)).stream().map(CBGToBet::getUBet).toList();

	}
}

