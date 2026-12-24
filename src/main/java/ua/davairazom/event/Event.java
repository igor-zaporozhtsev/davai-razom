package ua.davairazom.event;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Table(name = "events")
@Getter
public class Event {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String title;

	@Column(nullable = false)
	private String type;

	@Column(nullable = false)
	private String location;

	@Column(name = "starts_at", nullable = false)
	private Instant startsAt;

	protected Event() {
	}

	public Event(String title, String type, String location, Instant startsAt) {
		this.title = title;
		this.type = type;
		this.location = location;
		this.startsAt = startsAt;
	}

}
