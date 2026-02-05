package com.iamneo.ssims.controller;

import com.iamneo.ssims.model.StockEntry;
import com.iamneo.ssims.service.StockEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-entries")
@CrossOrigin(origins = "http://localhost:5173")
public class StockEntryController {

    @Autowired
    private StockEntryService stockEntryService;

    @PostMapping
    public StockEntry createStockEntry(@RequestBody StockEntry stockEntry) {
        return stockEntryService.createStockEntry(stockEntry);
    }

    @GetMapping
    public List<StockEntry> getAllStockEntries() {
        return stockEntryService.getAllStockEntries();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockEntry> getStockEntryById(@PathVariable Long id) {
        return stockEntryService.getStockEntryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStockEntry(@PathVariable Long id) {
        stockEntryService.deleteStockEntry(id);
        return ResponseEntity.noContent().build();
    }
}
