//package com.Loan.LoanApplication.Entity;
//
//import jakarta.persistence.*;
//
//@Entity
//public class City {
//    @Id
//    private Long cityId;
//    private String cityName;
//
//    public Long getCityId() {
//        return cityId;
//    }
//
//    public void setCityId(Long cityId) {
//        this.cityId = cityId;
//    }
//
//    public String getCityName() {
//        return cityName;
//    }
//
//    public void setCityName(String cityName) {
//        this.cityName = cityName;
//    }
//}

package com.Loan.LoanApplication.Entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "City_Master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class City {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "city_id")
    private int cityId;

    @Column(name = "city_name", nullable = false)
    private String cityName;
}