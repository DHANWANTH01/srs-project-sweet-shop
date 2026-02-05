package com.iamneo.ssims.service;

import com.iamneo.ssims.model.StockEntry;
import com.iamneo.ssims.repository.StockEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StockEntryService {

    @Autowired
    private StockEntryRepository stockEntryRepository;

    public StockEntry createStockEntry(StockEntry stockEntry) {
        return stockEntryRepository.save(stockEntry);
    }

    public List<StockEntry> getAllStockEntries() {
        return stockEntryRepository.findAll();
    }

    public Optional<StockEntry> getStockEntryById(Long id) {
        return stockEntryRepository.findById(id);
    }

    public void deleteStockEntry(Long id) {
        stockEntryRepository.deleteById(id);
    }
}
