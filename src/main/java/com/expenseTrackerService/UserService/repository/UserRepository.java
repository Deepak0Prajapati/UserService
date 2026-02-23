package com.expenseTrackerService.UserService.repository;

import com.expenseTrackerService.UserService.entities.UserInfoDto;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<UserInfoDto,String> {

    UserInfoDto findByUserId(String UserId);

}
