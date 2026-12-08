package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.calcul.IOffreStrategy;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Service
public class VehiculeServiceImpl extends GenericServiceImpl<Vehicule, Long> implements IVehiculeService {
    private final Map<String, IOffreStrategy> strategies;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final IVehiculeRepository vehiculeRepository;

    private static final DateTimeFormatter IMMAT_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    public VehiculeServiceImpl(IVehiculeRepository repository, Map<String, IOffreStrategy> strategies,
                               IAgenceRepository agenceRepository,
                               IEquipementRepository equipementRepository) {
        super(repository);
        this.strategies = strategies;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
        this.vehiculeRepository = repository;
    }

    @Override
    protected String getEntityName() {
        return "Vehicule";
    }

    @Override
    protected Long getId(Vehicule vehicule) {
        return vehicule.getIdVehicule();
    }

    @Override
    protected void setFields(Vehicule source, Vehicule target) {
        target.setImmatriculation(source.getImmatriculation());
        target.setMarque(source.getMarque());
        target.setModele(source.getModele());
        target.setCategorie(source.getCategorie());
        target.setTarifJournalier(source.getTarifJournalier());
        target.setStatut(source.getStatut());
        target.setAgence(source.getAgence());
    }

    @Override
    public boolean check(Vehicule vehicule, boolean isNew) {
        return Utils.isNotEmpty(vehicule.getImmatriculation())
                && Utils.isNotEmpty(vehicule.getMarque())
                && Utils.isNotEmpty(vehicule.getModele());
    }

    @Override
    public double calculTarif(Vehicule vehicule, int jours, VehiculeOffre offre) {
        double tarifJour = vehicule.getTarifJournalier().doubleValue();
        return strategies.get(toBeanName(offre)).calculer(tarifJour, jours);   // CHANGE 1
    }

    private String toBeanName(VehiculeOffre offre) {
        return switch (offre) {
            case STANDARD -> "standard";
            case WEEKEND -> "weekend";
            case LONGUE_DUREE -> "longueDuree";
        };
    }

    @Override
    public Vehicule disaffecte(Long id) {
        Vehicule vehicule = findById(id);
        vehicule.setAgence(null);
        return repository.save(vehicule);
    }

    @Override
    public Vehicule affecte(Long idVehicule, Long idAgence) {
        Vehicule vehicule = findById(idVehicule);
        vehicule.setAgence(agenceRepository.findById(idAgence).orElseThrow(() ->
                new ResourceNotFoundException("Agence not found with id ", idAgence.toString())));
        return repository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecteEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findById(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement).orElseThrow(() ->
                new ResourceNotFoundException("Equipement not found with id ", idEquipement.toString()));
        equipement.getVehicules().add(vehicule);   // owner side
        equipementRepository.save(equipement);
        return vehicule;
    }

    // Step 7
    @Override
    public List<Vehicule> findByTarifMin(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(tarif);
    }

    // Step 10
    @Override
    public Vehicule findByImmatriculation(String immatriculation) {
        return vehiculeRepository.rechercherParImmatriculation(immatriculation).orElseThrow(() ->
                new ResourceNotFoundException(getEntityName(), "immatriculation", immatriculation));
    }

    // Step 11
    @Override
    public List<Vehicule> findByEffectifAgenceMin(int effectif) {
        return vehiculeRepository.rechercherParEffectifAgenceMin(effectif);
    }

    // Step 12
    @Override
    public List<String> findMarques() {
        return vehiculeRepository.listerMarques();
    }

    // Step 13
    @Override
    public List<Vehicule> findTarifSuperieurMoyenne() {
        return vehiculeRepository.rechercherTarifSuperieurMoyenne();
    }

    // Step 16: default vehicule, immatriculation built from the current date/time (e.g. TUN-20261208-101530)
    @Override
    public Vehicule ajouterVehiculeParDefaut() {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation("TUN-" + LocalDateTime.now(ZoneId.of("Africa/Tunis")).format(IMMAT_FORMAT));
        vehicule.setMarque("Defaut");
        vehicule.setModele("Defaut");
        vehicule.setCategorie(CategorieVehicule.ECONOMIQUE);
        vehicule.setTarifJournalier(new BigDecimal("100.00"));
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        return create(vehicule);
    }
}
