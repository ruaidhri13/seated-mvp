package com.seated.mvp.service;

import com.seated.mvp.domain.*;
import com.seated.mvp.repo.TableRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TableService {

    private final TableRepository repo;

    public List<RestaurantTable> getAllTables() {
        return repo.findAll();
    }

    // The logic to move a table from State A to State B
    public RestaurantTable changeState(Integer tableId, TableState nextState, Integer partySize) {
        RestaurantTable table = repo.findById(tableId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        // RULE 1: Is this move allowed
        if (!table.getState().canTransitionTo(nextState)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Cannot move from " + table.getState() + " to " + nextState);
        }

        // RULE 2: Handle specific data changes
        if (nextState==TableState.SEATED) {
            if (partySize == null || partySize < 1) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Party size required");
            }
            table.setPartySize(partySize);
        }
        else if (nextState == TableState.READY) {
            table.setPartySize(null); // clear data when table is cleaned
        }

        // RULE 3: Update state and timer
        table.setState(nextState);
        table.setStateSince(Instant.now());
        
        return repo.save(table);
    }
}