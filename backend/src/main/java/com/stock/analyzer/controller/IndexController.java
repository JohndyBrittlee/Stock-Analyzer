package com.stock.analyzer.controller;

import com.stock.analyzer.entity.Index;
import com.stock.analyzer.entity.IndexData;
import com.stock.analyzer.service.IndexService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/indices")
@Produces(MediaType.APPLICATION_JSON)
public class IndexController {

    private final IndexService indexService = new IndexService();

    @GET
    @Path("/all")
    public List<Index> getAllIndices(){
        return indexService.getAllIndices();
    }

    @GET
    @Path("/index/{index}")
    public List<IndexData> getIndexData(@PathParam("index") String index){
        return indexService.getIndexData(index);
    }
}
