package tn.esprit.autoloc.service;

import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {
    double calculTarif(Vehicule vehicule, int jours, VehiculeOffre offre);
    Vehicule affecte(Long idVehicule, Long idAgence);
    Vehicule affecteEquipement(Long idVehicule, Long idEquipement);
    Vehicule disaffecte(Long id);
    List<Vehicule> findByTarifMin(BigDecimal tarif);
    Vehicule findByImmatriculation(String immatriculation);
    List<Vehicule> findByEffectifAgenceMin(int effectif);
    List<String> findMarques();
    List<Vehicule> findTarifSuperieurMoyenne();
    Vehicule ajouterVehiculeParDefaut();

}