package africa.heki.swiftrent.v1.services;

import africa.heki.swiftrent.entities.Member;
import africa.heki.swiftrent.repos.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {

     @Autowired
     MemberRepository memberRepository;

    @Override
    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }

    @Override
    public Member updateMember(Member member) {
        return memberRepository.save(member);
    }

    @Override
    public void deleteMemberById(Long id) {
     memberRepository.deleteById(id);
    }

    @Override
    public Member getMemberById(Long id) {
        return memberRepository.findById(id).get();
    }

    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @Override
    public List<Member> getMembersByUpdate(Boolean isUpdate) {
        return memberRepository.getMembersByUpdate(isUpdate);
    }

    @Override
    public Member getMemberByEmail(String email) {
        return memberRepository.getMemberByEmail(email);
    }

    @Override
    public Member getMemberByPhoneNumber(String phoneNumber) {
        return memberRepository.getMemberByPhoneNumber(phoneNumber);
    }

    @Override
    public List<Member> getAdminMembers() {
        return memberRepository.getAdminMembers();
    }

    @Override
    public List<Member> getMembersByActivedAccount() {
        return memberRepository.getMembersByActivedAccount();
    }

    @Override
    public Member connectMemberByEmail(String email, String password) {
        return memberRepository.connectMemberByEmail(email, password);
    }

    @Override
    public Member connectMemberByPhoneNumber(String phoneNumber, String password) {
        return memberRepository.connectMemberByPhoneNumber(phoneNumber, password);
    }
}
