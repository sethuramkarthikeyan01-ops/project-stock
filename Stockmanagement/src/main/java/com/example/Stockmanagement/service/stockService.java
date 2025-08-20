package com.example.Stockmanagement.service;
import com.example.Stockmanagement.model.stock;
import com.example.Stockmanagement.repositories.stockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class stockService {
    @Autowired
    private stockRepository stockRepo;

    public stock createStock(stock newStock){
        if(newStock.getQuantity()>25){
            newStock.setReorderStatus("Available");
        }
        else{
            newStock.setReorderStatus("Low");
        }
        return stockRepo.save(newStock);
    }

    public stock updateStock(stock updateStock){
        if(updateStock.getQuantity()>25){
            updateStock.setReorderStatus("Available");
        }
        else{
            updateStock.setReorderStatus("Low");
        }
        return stockRepo.save(updateStock);
    }

    public stock getStockById(int id){
        return stockRepo.findById(id).orElseThrow(()-> new RuntimeException("Invalid Id"));
    }

    public List<stock> getAllStock(){
        return stockRepo.findAll();
    }

    public void deleteStockById(int id){
        stockRepo.deleteById(id);
    }
}
