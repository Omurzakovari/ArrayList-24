package Java;

import Java.service.MedicineService;
import Java.service.PharmacyService;
import Java.service.impl.MedicineServiceImpl;
import Java.service.impl.PharmacyServiceImpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main{
 public  static void main() {
    PharmacyService pharmacyService = new PharmacyServiceImpl();
    MedicineService medicineService = new MedicineServiceImpl();

    System.out.println("ADD Java.Pharmacy --->");
    System.out.println(pharmacyService.addPharmacy(new Pharmacy(1L,"Neman", "chyi 144a",
            new ArrayList<>(), new ArrayList<>())));
    System.out.println(pharmacyService.addPharmacy(new Pharmacy(2L,"Farma Mir", "frunze 56/4",
            new ArrayList<>(), new ArrayList<>())));

    System.out.println("GET ALL ---> ");
    pharmacyService.getAllPharmacy();
    System.out.println("GET find by ID  ---> ");
    System.out.println(pharmacyService.findByPharmacyId(2L));
    System.out.println("UPDATE ---> ");
    pharmacyService.updateByPharmacyId(2L,new Pharmacy("Dinara farm","kulatov 67"));
    System.out.println("GET ALL ---> ");
    pharmacyService.getAllPharmacy();
    System.out.println("DELETE --->");
    pharmacyService.deleteByPharmacyId(1L);
    System.out.println("GET ALL ---> ");
    pharmacyService.getAllPharmacy();

    System.out.println("  -------------  Java.Medicine   -------------");


    List<Medicine> medicines = new ArrayList<>( List.of(
            new Medicine(1L,"trumol",150,"trumol sonun sonun",
                    LocalDate.of(2027,12,27)),
            new Medicine(2L,"nurafen",500,"nurafen sonun sonun",
                    LocalDate.of(2026,12,26)),
            new Medicine(3L,"taila xod ",300,"taila xod ich  ich tez tez ",
                    LocalDate.of(2028,12,28))
    ));
    System.out.println(" ADD MEDICINE ---- >> ");
    medicineService.addMedicineByPharmacyId(2L,medicines);
    System.out.println("GET ALL MEDICINE ------ >  ");
    medicineService.getAllMedicineBYPharmacyId(2L);

    }
}
