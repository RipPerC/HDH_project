package org.home.backend.catalog.series.domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name="SERIE", schema = "DATA")
@SequenceGenerator(name = "serie_id_sequence", sequenceName = "data.serie_id_seq", allocationSize = 1)
public class Serie {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "serie_id_sequence")
    private long id;
    @Column(name = "TITLE")
    private String title;
    @Column(name = "YEAR")
    private Integer year;
    @Column(name = "DOWNLOADED")
    private Boolean downloaded;
    @Column(name = "WEB")
    private String web;
    @ToString.Exclude
    @OneToMany(mappedBy = "serie")
    private Set<Episode> listEpisodes;

    public Serie (String title, Integer year, Boolean downloaded, String web) {
        this.title = title;
        this.year = year;
        this.downloaded = downloaded;
        this.web = web;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Serie other)) return false;
        return id != 0 && id == other.id;
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

}
