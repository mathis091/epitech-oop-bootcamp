public class Duet {
  public static <T extends Comparable<T>> T min(T nbr1, T nbr2) {
    if (nbr1.compareTo(nbr2) <= 0) {
      return nbr1;
    } else {
      return nbr2;
    }
  }

  public static <T extends Comparable<T>> T max(T nbr1, T nbr2) {
    if (nbr1.compareTo(nbr2) >= 0) {
      return nbr1;
    } else {
      return nbr2;
    }
  }
}
