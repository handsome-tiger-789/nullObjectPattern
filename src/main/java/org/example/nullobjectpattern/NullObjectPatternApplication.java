package org.example.nullobjectpattern;

import org.example.nullobjectpattern.domain.Member;
import org.example.nullobjectpattern.domain.NullMember;
import org.example.nullobjectpattern.domain.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NullObjectPatternApplication {

    public static void main(String[] args) {
        // case 1 : User not Null
        Member member = new Member();
        member.setName("ksy");
        User user = member;

        System.out.println("user.getName() = " + user.getName());

        // case 2 : User is Null
        User nullUser = new NullMember();
        System.out.println("nullUser.getName() = " + nullUser.getName());

        // Null 여부에 따른 예외처리가 필요 없어짐.
        // 간단한 예시라 와닿지 않을 수 있지만 service단에서 User 객체를 위와 같이 이용하게 되면
        // NPE 에서 유리해질 수 있음.
    }

}
