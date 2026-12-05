package com.example.RecyclingApp.service;

import com.example.RecyclingApp.dto.MemberDTO;
import com.example.RecyclingApp.entity.MemberEntity;
import com.example.RecyclingApp.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class MemberService {
    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    public void save(MemberDTO.MemberRequest request) {
        MemberEntity memberEntity = MemberDTO.MemberRequest.toEntity(request);

        memberEntity.setPassword(passwordEncoder.encode(request.getPassword()));
        memberEntity.setAuthority("ROLE_USER");

        memberRepository.save(memberEntity);
    }

    public List<MemberDTO.MemberResponse> findAll() {
        List<MemberEntity> memberEntityList = memberRepository.findAll();
        List<MemberDTO.MemberResponse> memberList = new ArrayList<>();
        for (MemberEntity memberEntity: memberEntityList){
            memberList.add(MemberDTO.MemberResponse.fromEntity(memberEntity));
        }
        return memberList;
    }

    public MemberDTO.MemberResponse findById(Long id) {
        MemberEntity memberEntity= memberRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Id not found"));
        return MemberDTO.MemberResponse.fromEntity(memberEntity);
    }

    public MemberDTO.MemberResponse updateForm(String emailAddress) {
        MemberEntity memberEntity = memberRepository.findByEmailAddress(emailAddress)
                .orElseThrow(()-> new RuntimeException("Email not found"));
        return MemberDTO.MemberResponse.fromEntity(memberEntity);
    }

    public void update(Long id, MemberDTO.MemberRequest request) {
        MemberEntity memberEntity = memberRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Member not found"));
        memberEntity.setFirstname(request.getFirstname());
        memberEntity.setLastname(request.getLastname());
        memberEntity.setPassword(passwordEncoder.encode(request.getPassword()));
        memberEntity.setCity(request.getCity());
        memberEntity.setCounty(request.getCounty());
        memberRepository.save(memberEntity);
    }

    public void deleteById(Long id) {
        memberRepository.deleteById(id);
    }
}
