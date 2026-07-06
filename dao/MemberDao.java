package com.library.dao;

import com.library.model.Author;
import com.library.model.Member;

import java.util.List;

public interface MemberDao {
    Member saveMember(Member member);
    Member findMemberById(int id);


    List<Member> findAllMembers();

    Member updateMember(Member member);

    void deleteMember(Member member);
}
