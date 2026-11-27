import DAO.CompteDAO;
import DAO.ProprietaireDAO;
mport DAO.CompteDAO;
import DAO.ProprietaireDAO;
import Model.proprietaire;
import model.Compte;
import model.proprietaire;

void main(){


    ProprietaireDAO pDAO = new ProprietaireDAO();

    proprietaire p = pDAO.rechercheProprietaire(2);
    if (p !=null){
        pDAO.supprimer(p);
    }


    //p.setAdresse("Dakar");
    // pDAO.modifier(p);


//      proprietaire p = new proprietaire(1 ,"BA", "Ndeye", "thiese");
//      pDAO.ajouter(p);

    // proprietaire p = pDAO.rechercheproprietair(8);

//           if (p !=null){
//           System.out.println(p);
//        }

    // ArrayList<proprietaire> properties = pDAO.getProprietairs();
    // for (proprietaire p : properties){
    //     System.out.println(p);
    //  }

    // pour le compte

    //CompteDAO cDAO = new CompteDAO();

    // Compte c = new Compte("C004",200000,3);
    //cDAO.ajouter(c);

//   ArrayList<Compte> comptes = cDAO.getComptes();
//    for (Compte c : comptes){
//        System.out.println(c);
    // }

    //Compte recherche = cDAO.chercheParNumero("C001");
    // if (recherche != null) {
    //  System.out.println("Compte trouvé : " +
    //          recherche.getNumero());
    // }

    //cDAO.Modifier("C002",20000);

    //cDAO.Supprimer("c003");
}
