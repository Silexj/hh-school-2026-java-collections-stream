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

  // Под перетасовкой я имел в виду операции над бакетами в процессе ресайза.
  // Почитав как устроен HashMap, понял что тут суть в процессе вычисления индекса для каждого Integer.
  // Индекс вычисляется как остаток от деления на размер массива бакетов и при ресайзе происходит пере-вычисление индекса с новым размером.
  // Хеши у Integer это просто их значение, причем у нас нет повторок и не будет коллизий.
  // Объекты заполнили мапу и каждое значение соответствует индексу, итератор прошёлся по всему массиву сформировав отсортированную строку.
  // Также обнаружил при тестировании, что assert по дефолту выключен в новых джавах и для его работы нужно указывать параметр в конфиге VM.
  // И если не передавать в конструктор лист целиком, а заполнять его поэлементно, то при loadFactor > 1.0 этот assert уже не пройдёт
  // т.к. размер массива бакетов будет меньше чем значение, от чего возникнут коллизии и итератор соберёт строку не в возрастающем порядке
  void listVsSet() {
    List<Integer> integers = IntStream.rangeClosed(1, 10000).boxed().collect(Collectors.toList());
    List<Integer> snapshot = new ArrayList<>(integers);
    Collections.shuffle(integers);
    Set<Integer> set = new HashSet<>(integers);
    assert snapshot.toString().equals(set.toString());
  }

  public static void main(String[] args) {
    List<Integer> integers = IntStream.rangeClosed(1, 10000).boxed().collect(Collectors.toList());
    List<Integer> snapshot = new ArrayList<>(integers);
    Collections.shuffle(integers);
    Set<Integer> set = new HashSet<>(1, 1.5f);
    for (int num : integers) {
      set.add(num);
    }
    assert snapshot.toString().equals(set.toString());
    System.out.println(set.toString());
    System.out.println(snapshot.toString());
  }
}