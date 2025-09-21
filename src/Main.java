public class Main {
    public static void main(String[] args) {
        Pais argentina = new Pais("Argentina");

        Provincia bsas = new Provincia("Buenos Aires", argentina);
        Provincia cordoba = new Provincia("Córdoba", argentina);

        Localidad caba = new Localidad("CABA", bsas);
        Domicilio domCaba = new Domicilio("Av. Corrientes 1234", caba);

        Localidad laPlata = new Localidad("La Plata", bsas);
        Domicilio domLaPlata = new Domicilio("Calle 50 nº 500", laPlata);

        Localidad cordobaCap = new Localidad("Córdoba Capital", cordoba);
        Domicilio domCba = new Domicilio("Av. Colón 1000", cordobaCap);

        Localidad carlosPaz = new Localidad("Villa Carlos Paz", cordoba);
        Domicilio domVpaz = new Domicilio("San Martín 200", carlosPaz);

        Sucursal suc1 = new Sucursal(null, "Sucursal CABA", domCaba);
        Sucursal suc2 = new Sucursal(null, "Sucursal La Plata", domLaPlata);
        Sucursal suc3 = new Sucursal(null, "Sucursal Córdoba", domCba);
        Sucursal suc4 = new Sucursal(null, "Sucursal Villa Carlos Paz", domVpaz);

        Empresa emp1 = new Empresa("Empresa1", "20-12345678-9");
        emp1.addSucursal(suc1);
        emp1.addSucursal(suc2);

        Empresa emp2 = new Empresa("Empresa2", "30-87654321-0");
        emp2.addSucursal(suc3);
        emp2.addSucursal(suc4);

        InMemoryRepository<Empresa> repo = new InMemoryRepository<>();
        repo.save(emp1);
        repo.save(emp2);

        System.out.println("TODAS LAS EMPRESAS ");
        repo.findAll().forEach(System.out::println);

        System.out.println(" BUSCAR POR ID ");
        repo.findById(1L).ifPresent(System.out::println);
        System.out.println("BUSCAR POR NOMBRE ");
        repo.genericFindByField("nombre", "Empresa2")
                .forEach(System.out::println);

        System.out.println(" ACTUALIZAR");
        repo.findById(1L).ifPresent(e -> e.setCuil("20-00000000-0"));
        repo.findAll().forEach(System.out::println);

        // Eliminar
        System.out.println("= ELIMINAR =");
        repo.genericDelete(2L);
        repo.findAll().forEach(System.out::println);
    }
}