package com.example.charging.service.charging;

import com.example.charging.dto.charging.ConnectorRequest;
import com.example.charging.dto.charging.ConnectorResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ConnectorService {
    ConnectorResponse createConnector(ConnectorRequest request);
    ConnectorResponse updateConnector(String id, ConnectorRequest request);
    void deleteConnector(String id);
    ConnectorResponse getConnectorById(String id);
    Page<ConnectorResponse> getAllConnectors(Pageable pageable);
}
