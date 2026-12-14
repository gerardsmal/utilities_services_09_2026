package com.betacom.ut.rest;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import com.betacom.ut.dto.input.VeicoloReq;
import com.betacom.ut.dto.output.ResponseDTO;
import com.betacom.ut.dto.output.VeicoloDTO;
import com.betacom.ut.exceptions.AcademyException;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@Component
public class VeicoloClient {

    private final RestClient restClient;

    public VeicoloClient(
            @Qualifier("gatewayRestClient")
            RestClient restClient) {

        this.restClient = restClient;
    }

    public ResponseDTO update(VeicoloReq req, Integer id) {
        log.debug("Update veicolo ID: {}", id);
        try {
            ResponseEntity<ResponseDTO> response = restClient.patch()
                .uri(uriBuilder -> uriBuilder
                    .path("/rest/veicolo/admin/update")
                    .queryParam("id", id)
                    .build()
                )
                .contentType(MediaType.APPLICATION_JSON)
                .body(req)
                .retrieve()
                .toEntity(ResponseDTO.class);

            if (response.getStatusCode().is2xxSuccessful()
                    && response.getBody() != null) {
                return response.getBody();
            }
            throw new AcademyException("veicolo_service_error");
        } catch (HttpClientErrorException e) {
        	log.debug(e.getMessage());
        	ResponseDTO error = e.getResponseBodyAs(ResponseDTO.class);
            if (error != null && error.getMsg() != null) {
                throw new AcademyException(error.getMsg());
            }
            throw new AcademyException("veicolo_service_error");
        } catch (HttpServerErrorException e) {
            log.error("Errore veicolo-service", e);
            throw new AcademyException("veicolo_service_error");

        } catch (ResourceAccessException e) {
            log.error("Veicolo-service non disponibile", e);
            throw new AcademyException("veicolo_service_unavailable");
        }
    }
}