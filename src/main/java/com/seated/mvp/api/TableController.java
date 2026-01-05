package com.seated.mvp.api;

import com.seated.mvp.domain.*;
import com.seated.mvp.service.TableService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tables")
@RequiredArgsConstructor
public class TableController {

    private final TableService service;

    // GET /tables -> Returns current state of the restaurant
    @GetMapping
    public List<RestaurantTable> getAll() {
        return service.getAllTables();
    }

    // POST /tables/1/seat -> Body: { "partySize": 4 }
    @PostMapping("/{id}/seat")
    public RestaurantTable seat(@PathVariable Integer id, @RequestBody Map<String, Integer> payload) {
        return service.changeState(id, TableState.SEATED, payload.get("partySize"));
    }

    // POST /tables/1/order-taken
    @PostMapping("/{id}/order-taken")
    public RestaurantTable orderTaken(@PathVariable Integer id) {
        return service.changeState(id, TableState.ORDER_PENDING, null);
    }

    // POST /tables/1/confirm-order
    @PostMapping("/{id}/confirm-order")
    public RestaurantTable confirmOrder(@PathVariable Integer id) {
        return service.changeState(id, TableState.IN_PROGRESS, null);
    }

    // POST /tables/1/ready (Kitchen uses this)
    @PostMapping("/{id}/ready")
    public RestaurantTable ready(@PathVariable Integer id) {
        return service.changeState(id, TableState.SERVE, null);
    }

    // POST /tables/1/served
    @PostMapping("/{id}/served")
    public RestaurantTable served(@PathVariable Integer id) {
        return service.changeState(id, TableState.CLEANUP, null);
    }

    // POST /tables/1/cleaned
    @PostMapping("/{id}/cleaned")
    public RestaurantTable cleaned(@PathVariable Integer id) {
        return service.changeState(id, TableState.READY, null);
    }
}