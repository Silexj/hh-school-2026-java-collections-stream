package tasks;

import common.Person;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/*
Далее вы увидите код, который специально написан максимально плохо.
Постарайтесь без ругани привести его в надлежащий вид
P.S. Код в целом рабочий (не везде), комментарии оставлены чтобы вам проще понять чего же хотел автор
P.P.S Здесь ваши правки необходимо прокомментировать (можно в коде, можно в PR на Github)
 */
public class Task9 {


  // Не безопасный код, т.к. изменяет полученную коллекцию.
  // Переписал на стримы, для лучшей читаемости
  public List<String> getNames(List<Person> persons) {
    return persons.stream()
        .skip(1)
        .map(Person::firstName)
        .collect(Collectors.toList());
  }

  // distinct() излишний, мы стрим собираем в сет, что нам и так дает уникальность.
  // И также здесь вполне можно обойтись без стримов, просто создать новый сет
  public Set<String> getDifferentNames(List<Person> persons) {
    return new HashSet<>(getNames(persons));
  }

  // Много if, более лаконично через стримы
  public String convertPersonToString(Person person) {
    return Stream.of(person.secondName(), person.firstName(), person.secondName())
        .filter(Objects::nonNull)
        .collect(Collectors.joining(" "));
  }

  // Через стримы, обязательно обрабатываем повторения используя 3 параметр для мержа
  public Map<Integer, String> getPersonNames(Collection<Person> persons) {
    return persons.stream()
        .collect(Collectors.toMap(
            Person::id,
            this::convertPersonToString,
            (prev, cur) -> prev
        ));
  }

  // Код неэффективный, у нас всегда будет n^2, т.к. даже если нашли повторку продолжаем идти
  // Переписал на за O(n), и плюс мы остановимся в случае повторения сразу
  public boolean hasSamePersons(Collection<Person> persons1, Collection<Person> persons2) {
    Set<Person> set = new HashSet<>(persons1);
    return persons1.stream()
        .allMatch(set::contains);
  }

  // Лишняя переменная, так ещё и зачем-то не локальная
  public long countEven(Stream<Integer> numbers) {
    return numbers.filter(num -> num % 2 == 0).count();
  }

  // Загадка - объясните почему assert тут всегда верен
  // Пояснение в чем соль - мы перетасовали числа, обернули в HashSet, а toString() у него вернул их в сортированном порядке
  // Хеши нашего созданного стримами листа идут последовательно, заполняя бакеты HashSet один за другим,
  // т.к. размер известен заранее то у нас не будет перетасовки бакетов
  // итератор при вызове toString() проходится по бакетам последовательно, формируя строку в отсортированном порядке
  void listVsSet() {
    List<Integer> integers = IntStream.rangeClosed(1, 10000).boxed().collect(Collectors.toList());
    List<Integer> snapshot = new ArrayList<>(integers);
    Collections.shuffle(integers);
    Set<Integer> set = new HashSet<>(integers);
    assert snapshot.toString().equals(set.toString());
  }

  public static void main(String[] args) {
    List<Integer> integers = IntStream.rangeClosed(1, 2000).boxed().collect(Collectors.toList());
    List<Integer> snapshot = new ArrayList<>(integers);
    Collections.shuffle(integers);
    Set<Integer> set = new HashSet<>(integers);
    snapshot.forEach(num -> System.out.println(num.hashCode()));
    System.out.println("-------------------------------");
    set.forEach(num -> System.out.println(num.hashCode()));
  }
}
