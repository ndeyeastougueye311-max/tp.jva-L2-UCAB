package DAO;

import Model.proprietaire;
import confige.Connexion;

import java.sql.Connection;
import java.sql.PreparedStatement;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Properties;


public class ProprietaireDAO {


    public ArrayList<proprietaire> getProprietaire() throws SQLException {

        ArrayList<proprietaire> proprietaires = new ArrayList<>();

        String sql = "SELECT id, nom, prenom, adresse FROM proprietaire";

        try (Connection cn = (Connection) Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int id = rs.getInt("id");
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                String adresse = rs.getString("adresse");

                proprietaire p = new proprietaire(id, nom, prenom, adresse);

                proprietaires.add(p);
            }

        } catch (SQLException ex) {
            System.out.println("Erreur : " + ex.getMessage());
        }

        return proprietaires;
    }
public proprietaire rechercheProprietaire(int id) {


    String sql = "SELECT id, nom, prenom, adresse FROM proprietaire WHERE id = ?";

    try (Connection cn = (Connection) Connexion.ouvrir();
         PreparedStatement ps = cn.prepareStatement(sql)) {

        // On donne une valeur au paramètre ?
        ps.setInt(1, id);

        // Exécution de la requête
        try (ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int idp = rs.getInt("id");
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                String adresse = rs.getString("adresse");

                return new proprietaire(idp, nom, prenom, adresse);


            }
        }

    } catch (SQLException ex) {
        System.out.println("Erreur : " + ex.getMessage());
    }


    return null;
}



    public void ajouter(proprietaire p) {


        String sql = "UPDATE Proprietaire SET nom = ?,prenom =?, addresse = ? WHERE id =?";
        try (Connection cn = (Connection) Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1,p.getNom());
            ps.setString(2,p.getPrenom());
            ps.setString(3,p.getAdresse());

            ps.executeUpdate();
            System.out.println("Proprietaire modifie avec succes !");



        } catch (SQLException ex) {
            System.out.println("Erreur : " + ex.getMessage());
        }


    }



    public void modifier(proprietaire p) {


        String sql = "UPDATE Proprietaire SET nom = ?,prenom =?, addresse = ? WHERE id =?";
        try (Connection cn = (Connection) Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1,p.getNom());
            ps.setString(2,p.getPrenom());
            ps.setString(3,p.getAdresse());

            ps.executeUpdate();
            System.out.println("Proprietaire modifie avec succes !");



        } catch (SQLException ex) {
            System.out.println("Erreur : " + ex.getMessage());
        }


    }






        public void supprimer(proprietaire p) {


            String sql = "DELETE FROM proprietaire   WHERE id =?";
            try (Connection cn = (Connection) Connexion.ouvrir();
                 PreparedStatement ps = cn.prepareStatement(sql)) {

               ps.setInt(1,p.getId());

                ps.executeUpdate();
                System.out.println("Proprietaire supprrime avec succes !");



            } catch (SQLException ex) {
                System.out.println("Erreur : " + ex.getMessage());
            }
            return null;



        }




    }