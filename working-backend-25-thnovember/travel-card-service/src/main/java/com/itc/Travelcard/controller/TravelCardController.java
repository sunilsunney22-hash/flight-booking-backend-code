package com.itc.Travelcard.controller;
import com.itc.Travelcard.dto.CreateTravelCardRequest;
import com.itc.Travelcard.dto.TravelCardResponse;
import com.itc.Travelcard.service.TravelCardService;





import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;




import java.util.List;

@RestController
@RequestMapping("/api/travelcards")
@CrossOrigin
public class TravelCardController {

    private final TravelCardService travelCardService;

    public TravelCardController(TravelCardService travelCardService) {
        this.travelCardService = travelCardService;
    }

    // Create a travel card
    @PostMapping
    public ResponseEntity<TravelCardResponse> createTravelCard(@Valid @RequestBody CreateTravelCardRequest request) {
        TravelCardResponse response = travelCardService.createTravelCard(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Approve a travel card
    @PutMapping("/{cardId}/approve")
    public ResponseEntity<TravelCardResponse> approveCard(@PathVariable Long cardId) {
        TravelCardResponse response = travelCardService.approveCard(cardId);
        return ResponseEntity.ok(response);
    }

    // ADMIN: List all travel card requests
    @GetMapping
    public ResponseEntity<List<TravelCardResponse>> getAllTravelCards() {
        List<TravelCardResponse> cards = travelCardService.getAllTravelCards();
        return ResponseEntity.ok(cards);
    }

    // USER: List all requests by userId (shows status for user's requests)
    @GetMapping("/user/{userId}")
    public ResponseEntity <TravelCardResponse> getTravelCardsByUserId(@PathVariable Long userId) {
        TravelCardResponse cards = travelCardService.getTravelCardsByUserId(userId);
        return ResponseEntity.ok(cards);
    }
}