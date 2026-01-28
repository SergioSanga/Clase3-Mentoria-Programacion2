import java.util.*;

public class UniArrayList<T> implements List<T>, Sortable<T>, Unique<T> {

    List<T> list;
    public UniArrayList(T[] ints) {

        list = new ArrayList<T>(Arrays.asList(ints));
        //list = new ArrayList<>();
    }

    public UniArrayList () {
        this.list = new ArrayList<T>();
    }

    @Override
    public int size() {
        return list.size();//Delega al Arraylist interno
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return list.contains(o);
    }

    @Override
    public Iterator<T> iterator() {
        return list.iterator(); //Retorna el iterador del Arraylist
    }

    @Override
    public Object[] toArray() {
        return list.toArray();
    }

    @Override
    public boolean add(T o) {
        return list.add(o); //agregar al final de lista
    }

    @Override
    public boolean remove(Object o) {
        return list.remove(o); //elimina la primera ocurrencia
    }

    @Override
    public boolean addAll(Collection<? extends T>c) {
        return list.addAll(c);
    }

    @Override
    public boolean addAll(int index, Collection<? extends T>c) {
        return list.addAll(index, c);
    }

    @Override
    public void clear() {
        list.clear();

    }

    @Override
    public T get(int index) {
        return list.get(index); //obtener elemento en posicion index
    }

    @Override
    public T set(int index, T element) {
        return list.set(index, element);
    }

    @Override
    public void add(int index, T element) {
        list.add(index, element); //insertar en la posicion index
    }

    @Override
    public T remove(int index) {
        return list.remove(index); //Eliminar y retorna elemento en index
    }

    @Override
    public int indexOf(Object o) {
        return list.indexOf(o);
    }


    @Override
    public int lastIndexOf(Object o) {
        return list.lastIndexOf(o);
    }

    @Override
    public ListIterator<T> listIterator() {
        return list.listIterator();
    }

    @Override
    public ListIterator<T> listIterator(int index) {
        return list.listIterator(index);
    }

    @Override
    public List<T> subList(int fromIndex, int toIndex) {
        return list.subList(fromIndex, toIndex);
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        return list.retainAll(c);
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        return list.removeAll(c);
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        return list.containsAll(c);
    }

    @Override
    public <T1> T1[] toArray(T1[] a) {
        return list.toArray(a);
    }

    @Override
    public String toString() {
        return this.list.toString();
    }

    @Override
    public void sort() {
        //ordenar usando el orden natural definido en compareto()
        //Para student: ordena por nombre alfabeticamente
        //Cast necesario porque T no esta restringido a comparable
        list.sort(null);

    }

    @Override
    public void sortBy(Comparator<T> comparator) {
        //ordenar usando un comparator personalizado
        //Ejemplo" Student.bygrade() ordena por calificacion
        list.sort(comparator);

    }

    @Override
    public void unique() {
        //eliminar duplicados manteniendo el orden de aparicion
        //LinkedHashset: mantiene orden y no permite duplicados
        Set<T> seen = new LinkedHashSet<>(list);
        list.clear();
        list.addAll(seen);

    }
}
