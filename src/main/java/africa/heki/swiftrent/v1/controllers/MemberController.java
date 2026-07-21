package africa.heki.swiftrent.v1.controllers;

import africa.heki.swiftrent.entities.Member;
import africa.heki.swiftrent.v1.services.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/member")
@CrossOrigin
public class MemberController {
    @Autowired
    MemberService memberService;

    @GetMapping("/all")
    public List<Member> getAllMembers(){
        return memberService.getAllMembers();
    }

    @GetMapping("/one/{id}")
    public Member getMemberById(@PathVariable("id") Long id){
        return memberService.getMemberById(id);
    }

    @PostMapping("/create")
    public Member createMember(@RequestBody Member m){
        return memberService.saveMember(m);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteMember(@PathVariable("id") Long id ){
        memberService.deleteMemberById(id);
    }

    @PutMapping("/update")
    public Member updateMember(@PathVariable("member") Member member){
        return memberService.updateMember(member);
    }


}
