package com.istad.itpmongodb;

import com.istad.itpmongodb.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ItpmongodbApplicationTests {

    @Autowired
    private UserRepository userRepository;
	@Test
	void FindByName_Query() {
        System.out.println(userRepository.findByName("Ervin Howell"));
	}

    @Test
    void Filter_Query() {
        System.out.println(userRepository.filter("ss",28));
    }





}
