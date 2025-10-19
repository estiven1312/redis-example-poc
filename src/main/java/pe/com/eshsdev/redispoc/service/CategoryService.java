package pe.com.eshsdev.redispoc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import pe.com.eshsdev.redispoc.model.Category;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class CategoryService {
  private final RedisTemplate<String, Object> redisTemplate;

  public String saveCategory(Category category) {
    String id = UUID.randomUUID().toString();
    category.setId(id);
    String key = "category:" + id;
    redisTemplate.opsForValue().set(key, category, 60, TimeUnit.SECONDS);
    return id;
  }

  public Category getCategory(String key) {
    String fullKey = "category:" + key;
    return (Category) redisTemplate.opsForValue().get(fullKey);
  }
}
