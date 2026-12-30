Inheritance, composition and aggregation

| Criteria     | Inheritance      | Composition        | Aggregation         |
|--------------|------------------|--------------------|---------------------|
| Relationship | IS-A             | HAS-A (owns)       | HAS-A (uses)        |
| Dependency   | Between classes  | Strong             | Weak                |
| Lifetime     | Not applicable   | Owned by the whole | Independent objects |
| Java         | extends          | new object, final  | Existing object     |
| Example      | Dog is an Animal | Car owns an Engine | Car has a Driver    |

Inheritance allows a class to reuse methods from another class
Composition means that one object owns another object
Aggregation means that one object uses another independent object
