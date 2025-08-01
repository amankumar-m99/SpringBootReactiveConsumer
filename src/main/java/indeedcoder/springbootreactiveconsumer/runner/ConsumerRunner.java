package indeedcoder.springbootreactiveconsumer.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import indeedcoder.springbootreactiveconsumer.entity.Person;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class ConsumerRunner implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Running consumer|web client....");
		
		String providerUri = "http://localhost:8085";

		// 1. Create WebClient object
		WebClient client = WebClient.create(providerUri);

		// 2. Create request and execute
		System.out.println("Create a POST request and execute...");
		Mono<Person> mono1 = client.post().uri("/person").body(Mono.just(new Person(null, 102, "AmanK")), Person.class)
				.retrieve().bodyToMono(Person.class);
		mono1.subscribe(p ->{
			System.out.print("Post request result:");
			System.out.println(p);
		});
		
		// 3. Fetch all rows
		System.out.println("Fetch all rows...");
		Flux<Person> flux = client.get().uri("/person/all").retrieve().bodyToFlux(Person.class);
		flux.doOnNext(System.out::println).blockLast();

		// 4. Fetch one row
		String sampleId = "688cda5e7246ea9b57cba7e8";
		System.out.println("Fetch one row with id " + sampleId + " ...");
		Mono<Person> mono2 = client.get().uri("/person/" + sampleId).retrieve().bodyToMono(Person.class);
		mono2.subscribe(System.out::println);
		
		// 5. Delete by id
		System.out.println("Delete one row with id " + sampleId + " ...");
		Mono<Void> mono3 = client.delete().uri("/person/" + sampleId).retrieve().bodyToMono(Void.class);
		mono3.subscribe(System.out::println);
	}

}
