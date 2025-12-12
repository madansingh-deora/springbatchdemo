package com.madan.springbatchdemo.repo;

import com.madan.springbatchdemo.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepo  extends JpaRepository<Person,Long> {
}
