package com.example.charging.service.region;

import com.example.charging.dto.region.PostalCodeRequest;
import com.example.charging.dto.region.PostalCodeResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PostalCodeService {
    PostalCodeResponse createPostalCode(PostalCodeRequest request);
    PostalCodeResponse updatePostalCode(String id, PostalCodeRequest request);
    void deletePostalCode(String id);
    PostalCodeResponse getPostalCodeById(String id);
    Page<PostalCodeResponse> getAllPostalCodes(Pageable pageable);
}