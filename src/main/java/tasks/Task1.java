package tasks;

import common.Person;
import common.PersonService;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/*
Задача 1
Метод на входе принимает List<Integer> id людей, ходит за ними в сервис
(он выдает несортированный Set<Person>, внутренняя работа сервиса неизвестна)
нужно их отсортировать в том же порядке, что и переданные id.
Оценить асимптотику работы
 */
public class Task1 {

  private final PersonService personService;

  public Task1(PersonService personService) {
    this.personService = personService;
  }

  /*
  Асимптотика данного решения по времени O(n), где n - personsIds.size()
  т.к. методы для мапы работают за O(1)
  у нас просто проход по всему листу personIds.
  По памяти O(m), где m - persons.size()
   */
  public List<Person> findOrderedPersons(List<Integer> personIds) {
    Set<Person> persons = personService.findPersons(personIds);

    // Мапа для доступа к person по id
    Map<Integer, Person> map = persons.stream()
        .collect(Collectors.toMap(
            Person::id, Function.identity()
        ));

    return personIds.stream()
        .map(map::get)
        .toList();
  }
}
