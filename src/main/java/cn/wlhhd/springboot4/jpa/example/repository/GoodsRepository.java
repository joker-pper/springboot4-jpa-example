package cn.wlhhd.springboot4.jpa.example.repository;

import cn.wlhhd.springboot4.jpa.example.entity.Goods;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GoodsRepository extends JpaRepository<Goods, String> {
}
