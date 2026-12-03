package com.weIntern.smartlibrarymanagement.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.weIntern.smartlibrarymanagement.entity.Member;
import com.weIntern.smartlibrarymanagement.repository.MemberRepository;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Member saveMember(Member member) {
        member.setStatus("ACTIVE");
        return memberRepository.save(member);
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public void deleteMember(Long id) {
        memberRepository.deleteById(id);
    }
}
