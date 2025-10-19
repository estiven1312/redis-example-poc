package pe.com.eshsdev.redispoc.model;

import lombok.Data;

@Data
public class Product {
  private String id;
  private String name;
  private String description;
  private double price;
  private String idCategory;
}
