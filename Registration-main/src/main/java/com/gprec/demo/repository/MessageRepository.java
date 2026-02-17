package com.gprec.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gprec.demo.model.Message;

public interface MessageRepository extends JpaRepository<Message, Long> {
}
