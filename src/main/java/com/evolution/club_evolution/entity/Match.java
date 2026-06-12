package com.evolution.club_evolution.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "matches")
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String lawan;

    private LocalDate tanggalMatch;

    private String lokasi;

    private Integer skorEvolution;

    private Integer skorLawan;

    private String status;

    private String keterangan;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
    this.id = id;
    }

    public String getLawan() {
        return lawan;
    }

    public void setLawan(String lawan) {
        this.lawan = lawan;
    }

    public LocalDate getTanggalMatch() {
        return tanggalMatch;
    }

    public void setTanggalMatch(LocalDate tanggalMatch) {
        this.tanggalMatch = tanggalMatch;
    }

    public String getLokasi() {
        return lokasi;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public Integer getSkorEvolution() {
        return skorEvolution;
    }

    public void setSkorEvolution(Integer skorEvolution) {
        this.skorEvolution = skorEvolution;
    }

    public Integer getSkorLawan() {
        return skorLawan;
    }

    public void setSkorLawan(Integer skorLawan) {
        this.skorLawan = skorLawan;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }
}