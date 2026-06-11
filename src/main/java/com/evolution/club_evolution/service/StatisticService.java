package com.evolution.club_evolution.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.evolution.club_evolution.entity.Statistic;
import com.evolution.club_evolution.repository.StatisticRepository;

@Service
public class StatisticService {

    @Autowired
    private StatisticRepository statisticRepository;

    public List<Statistic> getAllStatistics() {
        return statisticRepository.findAll();
    }

    public Statistic saveStatistic(Statistic statistic) {
        return statisticRepository.save(statistic);
    }

    public Statistic getStatisticById(Long id) {
        return statisticRepository.findById(id).orElse(null);
    }

    public void deleteStatistic(Long id) {
        statisticRepository.deleteById(id);
    }
}