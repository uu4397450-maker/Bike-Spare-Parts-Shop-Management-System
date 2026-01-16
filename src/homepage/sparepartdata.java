package homepage;

import java.util.Date;

public class sparepartdata {

    private Integer id;
    private String prod_id;
    private String comp_name;
    private String bike_name;
    private String sparepart_name;
    private Integer stock;
    private Double price;
    private String status;
    private String image;
    private Date date;
    private Integer quantity;

    public sparepartdata(Integer id, String prod_id, String comp_name, String bike_name,
            String sparepart_name, Integer stock, Double price, String status,
            String image, Date date) {
        this.id = id;
        this.prod_id = prod_id;
        this.comp_name = comp_name;
        this.bike_name = bike_name;
        this.sparepart_name = sparepart_name;
        this.stock = stock;
        this.price = price;
        this.status = status;
        this.image = image;
        this.date = date;
    }

    public sparepartdata(Integer id, String prod_id, String sparepart_name, Integer quantity, Double price, String image, Date date) {
        this.id = id;
        this.prod_id = prod_id;
        this.sparepart_name = sparepart_name;
        this.price = price;
        this.image = image;
        this.quantity = quantity;
    }

    public Integer getid() {
        return id;
    }

    public String getProd_id() {
        return prod_id;
    }

    public String getComp_name() {
        return comp_name;
    }

    public String getBike_name() {
        return bike_name;
    }

    public String getSparepart_name() {
        return sparepart_name;
    }

    public Integer getStock() {
        return stock;
    }

    public Double getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }

    public String getImage() {
        return image;
    }

    public Date getDate() {
        return date;
    }

    public Integer getQuantity() {
        return quantity;
    }

}
