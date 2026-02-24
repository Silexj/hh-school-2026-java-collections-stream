package tasks;

import common.Person;
import common.PersonService;

import java.util.List;
import java.util.Set;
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

    // Что придумал без переменной дополнительной, но по времени теперь получается O(m*n),
    // т.к. мы для каждого personId проходим persons
    return personIds.stream()
        .map(id -> persons.stream()
            .filter(person -> person.id().equals(id))
            .findFirst().orElse(null)
        )
        .toList();
  }
}
