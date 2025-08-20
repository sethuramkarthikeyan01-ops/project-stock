package com.example.Stockmanagement.Controller;
import com.example.Stockmanagement.model.stock;
import com.example.Stockmanagement.service.stockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/login/stockmanagement")
public class Homecontroller {
    @Autowired
    private stockService service;
    @GetMapping("/getById/{id}")
    ResponseEntity<stock> getStockById(@PathVariable int id){
        try {
            stock got = service.getStockById(id);
            return new ResponseEntity<stock>(got, HttpStatus.OK);
        } catch (RuntimeException e) {
            throw new RuntimeException("Invalid Id");
        }
    }
    @GetMapping("/getAll")
    ResponseEntity<List<stock>>  getAll(){
        return new ResponseEntity<>(service.getAllStock(),HttpStatus.OK);
    }

    @PostMapping("/insert")
    ResponseEntity<stock>  createStock(@RequestBody stock newStock){
        return new ResponseEntity<>(service.createStock(newStock),HttpStatus.OK);
    }

    @PutMapping("/update")
    ResponseEntity<stock>  updateStock(@RequestBody stock updateStock){
        return new ResponseEntity<>(service.updateStock(updateStock),HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/delete/{id}")
    void deleteStock(@PathVariable int id){
        service.deleteStockById(id);
    }
}