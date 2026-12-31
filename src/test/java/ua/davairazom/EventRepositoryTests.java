package ua.davairazom;

import java.time.Instant;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;
import ua.davairazom.event.Event;
import ua.davairazom.event.EventRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
@Transactional // Spring rolls back database changes after each test to keep tests isolated.
class EventRepositoryTests {

	@Autowired
	private EventRepository events;

	@Autowired
	private EntityManager entityManager;

	@Test
	void savesAndReloadsEventFromPostgres() {
		Instant startsAt = Instant.parse("2027-05-10T15:30:00Z");
		Event saved = events.saveAndFlush(new Event("Прогулянка", "Пішохідна", "Київ", startsAt));
		assertNotNull(saved.getId());
		entityManager.clear();

		Event reloaded = events.findById(saved.getId()).orElseThrow();
		assertEquals("Прогулянка", reloaded.getTitle());
		assertEquals("Пішохідна", reloaded.getType());
		assertEquals("Київ", reloaded.getLocation());
		assertEquals(startsAt, reloaded.getStartsAt());
	}

	@Test
	void rejectsMissingStartTime() {
		Event event = new Event("Прогулянка", "Пішохідна", "Київ", null);
		assertThrows(DataIntegrityViolationException.class, () -> events.saveAndFlush(event));
	}

}
