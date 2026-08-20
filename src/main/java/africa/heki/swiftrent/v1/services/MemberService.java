package africa.heki.swiftrent.v1.services;

import africa.heki.swiftrent.entities.Member;

import java.util.List;

public interface MemberService {
    Member saveMember(Member member);
    Member updateMember(Member member);
    void deleteMemberById(Long id);
    Member getMemberById(Long id);
    List<Member> getAllMembers();

    Member getMemberByEmail(String email);
    
    Member getMemberByPhoneNumber(String phoneNumber);
    List<Member> getMembersByUpdate(Boolean updated);
    List<Member> getAdminMembers();
    List<Member> getMembersByActivedAccount();
    //void verifyMemberPhoneNumber(String phoneNumber);
    //void verifyMemberEmail(String email);
    Member connectMemberByEmail(String email, String password);
    Member connectMemberByPhoneNumber(String phoneNumber, String password);
    //void desconnectMember();
}
