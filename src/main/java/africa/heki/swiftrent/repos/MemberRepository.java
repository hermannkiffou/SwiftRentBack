package africa.heki.swiftrent.repos;

import africa.heki.swiftrent.entities.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {
    //User saveUser(User user);
    //User updateUser(User user);
    //void deleteUserById(Long id);

    //User getUserById(Long id);
    //List<User> getAllUsers();

    @Query("select m from Member m where m.isUpdate = :updated")
    List<Member> getMembersByUpdate(@Param("updated") Boolean updated);

    @Query("select m from Member m where m.email=:email")
    Member getMemberByEmail(@Param("email") String email);

    @Query("select m from Member m where m.phoneNumber=:phoneNumber")
    Member getMemberByPhoneNumber(@Param("phoneNumber") String phoneNumber);

    @Query("select m from Member m where m.isAdmin=true")
    List<Member> getAdminMembers();

    @Query("select m from Member m where m.isActive=true")
    List<Member> getMembersByActivedAccount();

    //void verifyUserPhoneNumber(String phoneNumber);
    //void verifyUserEmail(String email);

    @Query("select m from Member m where m.email=:email and m.password=:password")
    Member connectMemberByEmail(@Param("email") String email, @Param("password") String password);

    @Query("select m from Member m where m.phoneNumber=:phoneNumber and m.password=:password")
    Member connectMemberByPhoneNumber(@Param("phoneNumber") String phoneNumber, @Param("password") String password);
    //void desconnectUser();
}
