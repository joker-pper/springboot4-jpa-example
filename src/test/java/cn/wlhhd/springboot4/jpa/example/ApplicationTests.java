package cn.wlhhd.springboot4.jpa.example;

import cn.wlhhd.springboot4.jpa.example.entity.Goods;
import cn.wlhhd.springboot4.jpa.example.repository.GoodsRepository;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class ApplicationTests {

    @Resource
    private GoodsRepository goodsRepository;

    @Test
    void contextLoads() {
    }

    @Test
    void findAll() {
        List<Goods> goodsList = goodsRepository.findAll();
        System.out.println(goodsList);
    }

}
