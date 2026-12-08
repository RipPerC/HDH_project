package org.home.backend.catalog.series.domain;

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name="EPISODE", schema = "DATA")
@SequenceGenerator(name = "episode_id_sequence", sequenceName = "data.episode_id_seq", allocationSize = 1)
public class Episode {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "episode_id_sequence")
    private long id;
    @ToString.Exclude
    @ManyToOne
    @JoinColumn(name = "FK_SERIE", nullable = false)
    private Serie serie;
    @Column(name = "SEASON")
    private Integer season;
    @Column(name = "EPISODE")
    private Integer episode;
    @Column(name = "AUDIO")
    private String audio;
    @Column(name = "SUBTITLE")
    private String subtitle;

    public Episode (Serie serie, Integer season, Integer episode, String audio, String subtitle) {
        this.serie = serie;
        this.season = season;
        this.episode = episode;
        this.audio = audio;
        this.subtitle = subtitle;
    }

    @ToString.Include(name = "serieId")
    private Long serieId() {
        return serie == null ? null : serie.getId();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Episode other)) return false;
        return id != 0 && id == other.id;
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

}
