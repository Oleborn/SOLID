package devforge.lsp.controller;

import devforge.lsp.model.dto.TransferRequestDto;
import devforge.lsp.model.dto.TransferResponseDto;
import devforge.lsp.model.dto.TransferResultDto;
import devforge.lsp.service.TransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class TransferController {

    private final TransferService transferService;

    @PostMapping
    public ResponseEntity<TransferResponseDto> transfer(
            @RequestBody TransferRequestDto request
    ) {
        TransferResultDto result = transferService.transfer(
                request.sourceId(),
                request.targetId(),
                request.amount()
        );

        return ResponseEntity.ok(
                TransferResponseDto.builder()
                        .sourceId(request.sourceId())
                        .targetId(request.targetId())
                        .sourceBalance(result.sourceBalance())
                        .targetBalance(result.targetBalance())
                        .build()
        );
    }
}