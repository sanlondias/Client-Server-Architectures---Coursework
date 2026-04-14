# Client-Server-Architectures---Coursework

Question: In your report, explain the default lifecycle of a JAX-RS Resource class. Is a new instance instantiated for every incoming request, or does the runtime treat it as a singleton? Elaborate on how this architectural decision impacts the way you manage and synchronize your in-memory data structures (maps/lists) to prevent data loss or race con-ditions
Answer:In JAX-RS, resource classes are request-scoped by default. This means a new instance of the resource class is created for every incoming HTTP request because of this lifecycle any non-static instance variables inside a resource class are not shared between requests. Data stored inside resource objects would be lost after the request finishes. Concurrent requests would operate on different instances, causing inconsistent state.
Therefore, to maintain persistent in-memory data across requests the application must use static shared data structures (e.g., HashMap, ArrayList) placed in a separate repository class (e.g., DataStore). This ensures data consistency and prevents race conditions when multiple requests access the same resources.

Question: Why is the provision of ”Hypermedia” (links and navigation within responses) considered a hallmark of advanced RESTful design (HATEOAS)? How does this approach benefit client developers compared to static documentation?
Answer:HATEOAS (Hypermedia As The Engine Of Application State) is a core principle of REST by including links to related resources inside API responses Clients do not need hardcoded knowledge of endpoint URLs. The API becomes self-describing and discoverable. If endpoints change, clients can still navigate using provided links. It reduces dependency on static documentation. This approach improves flexibility and makes the API easier to consume and maintain.

Question: When returning a list of rooms, what are the implications of returning only IDs versus returning the full room objects? Consider network bandwidth and client side processing.
Answer:Returning only IDs reduces network bandwidth usage, improves response speed for large datasets and requires additional requests from the client to fetch full details.
Returning full Room objects provides complete information in a single request, reduces the number of API calls needed and increases payload size.
The choice depends on whether the client prioritises performance (IDs) or convenience (full objects).

Question: Is the DELETE operation idempotent in your implementation? Provide a detailed justification by describing what happens if a client mistakenly sends the exact same DELETE request for a room multiple times.
Answer:Yes, the DELETE operation is idempotent. Idempotency means performing the same operation multiple times results in the same final state. The first DELETE removes the room. Subsequent DELETE requests for the same room do not change the system state because the room no longer exists. This regardless of how many times the DELETE is sent, the final result remains the same.

Question: We explicitly use the @Consumes (MediaType.APPLICATION_JSON) annotation on the POST method. Explain the technical consequences if a client attempts to send data in a different format, such as text/plain or application/xml. How does JAX-RS handle this mismatch?
Answer:The POST method uses: @Consumes(MediaType.APPLICATION_JSON) If a client sends data as text/plain or application/xml JAX-RS cannot find a suitable message body reader.The request is automatically rejected and the server returns HTTP 415 — Unsupported Media Type. This ensures strict format validation and protects the API from invalid input.

Question: You implemented this filtering using @QueryParam. Contrast this with an alterna-tive design where the type is part of the URL path (e.g., /api/vl/sensors/type/CO2). Why is the query parameter approach generally considered superior for filtering and searching collections?
Answer:Using a query parameter: /sensors?type=CO2
is superior to: /sensors/type/CO2
This is because query parameters are designed for filtering collections. They allow multiple filters (e.g., ?type=CO2&status=ACTIVE) and they do not change the resource path, only the view of the collection. This follows RESTful best practices for searching and filtering.

Question: Discuss the architectural benefits of the Sub-Resource Locator pattern. How does delegating logic to separate classes help manage complexity in large APIs compared to defining every nested path (e.g., sensors/{id}/readings/{rid}) in one massive controller class?
Answer:The Sub-Resource Locator pattern improves architecture by delegating nested logic to specialized classes, preventing a single large “controller” class with many responsibilities, improving readability and maintainability and making the API scalable as more nested resources are added. This separation of concerns is essential in large REST APIs.

Question: Why is HTTP 422 often considered more semantically accurate than a standard 404 when the issue is a missing reference inside a valid JSON payload?
Answer:A 404 error means the requested URL does not exist.In this case the URL /sensors is valid, the JSON payload is valid and the problem is a missing referenced roomId inside the payload. Therefore, HTTP 422 — Unprocessable Entity is more semantically correct because the server understands the request but cannot process it due to invalid data.

Question: From a cybersecurity standpoint, explain the risks associated with exposing internal Java stack traces to external API consumers. What specific information could an attacker gather from such a trace?
Answer:Cybersecurity risks of exposing Java stack traces. Exposing stack traces can reveal internal package names and class structure, server file paths, libraries and framework versions and logic flow of the application. Attackers can use this information to discover vulnerabilities and plan targeted attacks. Returning a generic HTTP 500 response prevents information leakage.

Question: Why is it advantageous to use JAX-RS filters for cross-cutting concerns like logging, rather than manually inserting Logger.info() statements inside every single resource method?
Answer:Using JAX-RS filters centralizes logging logic in one place, automatically logs every request and response, avoids code duplication in every resource method and keeps resource classes clean and focused on business logic. This is known as handling cross-cutting concerns efficiently.
