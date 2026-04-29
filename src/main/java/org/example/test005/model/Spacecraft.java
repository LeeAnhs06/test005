package org.example.test005.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
public class Spacecraft {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên không được để trống")
    @Size(min = 5, max = 150, message = "Tên từ 5-150 ký tự")
    private String name;

    @NotBlank(message = "Series không được để trống")
    private String series;

    @NotNull(message = "Ngày không được để trống")
    @PastOrPresent(message = "Không được chọn ngày tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    public Spacecraft() {}

    public Spacecraft(String name, String series, LocalDate date) {
        this.name = name;
        this.series = series;
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSeries() {
        return series;
    }

    public void setSeries(String series) {
        this.series = series;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}