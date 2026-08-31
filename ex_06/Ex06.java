class Ex06 {
  public static void sequence(int nbr) {
    String nombre = "1";
    System.out.println(1);

    for(int tour = 0; tour < nbr; tour++) {
      String nouvonombre = "";
      int count = 1;

      for(int i = 0; i < nombre.length() - 1; i++) {
        if (nombre.charAt(i) == nombre.charAt(i + 1)) {
          count++;
         }
        else {
          nouvonombre += count;
          nouvonombre += nombre.charAt(i);

          count = 1;
        }
      }
      nouvonombre += count;
      nouvonombre += nombre.charAt(nombre.length() - 1);

      nombre = nouvonombre;

      System.out.println(nombre);
    }
  }
}
