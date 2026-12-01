package com.nhlstenden.fleetmaster.repository;

import com.nhlstenden.fleetmaster.logic.account.Account;
import org.springframework.data.jpa.repository.JpaRepository;
// Used to simplify database access and reduce code in Spring applications
// instead of writing SQL we cna define Java interfaces and the framework will automatically generate the implementation

public interface AccountRepository extends JpaRepository<Account, String>
{

}
