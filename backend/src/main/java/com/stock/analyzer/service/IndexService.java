package com.stock.analyzer.service;

import com.stock.analyzer.entity.Index;
import com.stock.analyzer.entity.IndexData;
import com.stock.analyzer.repository.IndexRepository;

import java.util.List;
import java.util.stream.Collectors;

public class IndexService {

    private final IndexRepository indexRepository = new IndexRepository();

    public List<Index> getAllIndices() {
        return indexRepository.findAll()
                .stream().map(i -> new Index(i.getId(), i.getIndex()))
                .collect(Collectors.toList());
    }

    public List<IndexData> getIndexData(String index) {
        return indexRepository.findIndexData(index);
    }
}
