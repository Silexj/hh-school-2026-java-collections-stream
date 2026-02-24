package tasks;

import common.Person;

import java.time.Instant;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/*
Задача 3
Отсортировать коллекцию сначала по фамилии, по имени (при равной фамилии), и по дате создания (при равных фамилии и имени)
 */
public class Task3 {

  // Метод падает если в person есть null поля
  // Такой вопрос, а может ли в реальном коде быть персона без фамилии или имени, или даты создания?
  public static List<Person> sort(Collection<Person> persons) {

    return persons.stream()
        .sorted(Comparator.comparing(Person::secondName, Comparator.nullsLast(String::compareTo))
            .thenComparing(Person::firstName, Comparator.nullsLast(String::compareTo))
            .thenComparing(Person::createdAt, Comparator.nullsLast(Instant::compareTo))
        )
        .toList();
  }
}


