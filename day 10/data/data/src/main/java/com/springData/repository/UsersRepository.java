package com.springData.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.springData.entity.Users;

@Repository
public interface UsersRepository extends CrudRepository<Users, String> {
}