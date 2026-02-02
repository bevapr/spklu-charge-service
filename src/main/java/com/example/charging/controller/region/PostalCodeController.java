package com.example.charging.controller.region;

import com.example.charging.dto.region.PostalCodeRequest;
import com.example.charging.dto.region.PostalCodeResponse;
import com.example.charging.service.region.PostalCodeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/region/postal-code")
@RequiredArgsConstructor
public class PostalCodeController {

    private final PostalCodeService postalCodeService;

    @PostMapping
    public ResponseEntity<PostalCodeResponse> createPostalCode(
            @Valid @RequestBody PostalCodeRequest request) {
        log.info("POST /api/region/postal-code - Creating postal code: {} for village: {}",
                request.getKodepos(), request.getVillageId());

        PostalCodeResponse response = postalCodeService.createPostalCode(request);

        log.info("Postal code created successfully - ID: {}, Kode Pos: {}",
                response.getId(), response.getKodepos());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostalCodeResponse> updatePostalCode(
            @PathVariable String id,
            @Valid @RequestBody PostalCodeRequest request) {
        log.info("PUT /api/region/postal-code/{} - Updating postal code", id);

        PostalCodeResponse response = postalCodeService.updatePostalCode(id, request);

        log.info("Postal code {} updated successfully", id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePostalCode(@PathVariable String id) {
        log.warn("DELETE /api/region/postal-code/{} - Deleting postal code", id);

        postalCodeService.deletePostalCode(id);

        log.info("Postal code {} deleted successfully", id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostalCodeResponse> getPostalCodeById(@PathVariable String id) {
        log.debug("GET /api/region/postal-code/{} - Fetching postal code details", id);

        PostalCodeResponse response = postalCodeService.getPostalCodeById(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<PostalCodeResponse>> getAllPostalCodes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        log.info("GET /api/region/postal-code - page: {}, size: {}", page, size);

        Pageable pageable = PageRequest.of(page, size);
        Page<PostalCodeResponse> response = postalCodeService.getAllPostalCodes(pageable);

        log.debug("Found {} postal codes", response.getNumberOfElements());
        return ResponseEntity.ok(response);
    }

}