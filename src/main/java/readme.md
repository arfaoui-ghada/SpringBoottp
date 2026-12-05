Question 1 : pourquoi id et statut sont dans la réponse mais pas dans la requête ?
Ils sont gérés par le serveur : l'id est généré par la base et le statut est fixé à DISPONIBLE à la création. Le client peut les lire, mais ne doit pas les imposer.

Question 2 : pourquoi toDto s'exécute dans la méthode @Transactional du service ?
toDto accède à l'agence et aux équipements, qui peuvent être chargés en mode lazy. La transaction garde la session Hibernate ouverte. En dehors, on risque une LazyInitializationException.

Question 3 : pourquoi placer la validation sur le DTO de requête plutôt que sur l'entité ?
Les règles concernent les données reçues par l'API. Elles sont ainsi vérifiées avant d'atteindre le service, peuvent varier selon l'opération (création, modification) et l'entité reste indépendante de l'API