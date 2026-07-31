package com.examly.springapp.service;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.examly.springapp.exceptions.UserNotFoundException;
import com.examly.springapp.model.Enquiry;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.EnquiryRepo;
import com.examly.springapp.repository.UserRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EnquiryServiceImpl implements EnquiryService {

    private final EnquiryRepo enquiryRepo;
    private final UserRepo userRepo;

    @Override
    public Enquiry addEnquiry(Enquiry enquiry) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepo.findByEmail(email);

        if (user == null) {
            throw new UserNotFoundException(
                    "User not found with email: " + email
            );
        }

        enquiry.setUser(user);

        return enquiryRepo.save(enquiry);
    }

    @Override
    public Enquiry getEnquirybyId(Long id) {

        return enquiryRepo.findById(id)
                .orElse(null);
    }

    @Override
    public List<Enquiry> getAllEnquiries() {

        return enquiryRepo.findAll();
    }

    @Override
    public List<Enquiry> getEnquiriesByUserId(int userId) {

        return enquiryRepo.findByUserUserId(userId);
    }

    @Override
    public Enquiry deleteEnquiry(Long id) {

        Enquiry enquiry = enquiryRepo.findById(id)
                .orElse(null);

        if (enquiry != null) {
            enquiryRepo.delete(enquiry);
        }

        return enquiry;
    }

    @Override
    @Transactional
public Enquiry answerEnquiry(Long id, String answer) {

    Enquiry enquiry = enquiryRepo.findById(id)
            .orElseThrow(() ->
                    new RuntimeException(
                            "Enquiry not found with id: " + id
                    )
            );

    if (answer == null || answer.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "Answer cannot be empty"
        );
    }

    enquiry.setAnswer(answer.trim());

    return enquiryRepo.saveAndFlush(enquiry);
}

    @Override
    public List<Enquiry> searchAllEnquiries(String keyword) {
        return enquiryRepo.searchAllByKeyword(keyword);
    }

    @Override
    public List<Enquiry> searchEnquiriesByUserId(int userId, String keyword) {
        return enquiryRepo.searchByUserIdAndKeyword(userId, keyword);
    }
}