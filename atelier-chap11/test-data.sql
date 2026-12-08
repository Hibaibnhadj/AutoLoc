-- Test data for Chapter 11 (run in MySQL on autoloc_db AFTER starting the app once, so the tables exist)
-- Two agences share the name 'AutoLoc Centre' -> used to test the 409 (non-unique) case.
INSERT INTO agence (nom, ville, adresse, telephone, effectif) VALUES
 ('AutoLoc Lac',    'Tunis',  'Rue du Lac Malaren, Les Berges du Lac', '71123456', 8),
 ('AutoLoc Centre', 'Tunis',  'Avenue Habib Bourguiba',                '71654321', 3),
 ('AutoLoc Centre', 'Sousse', 'Avenue Habib Bourguiba, Sousse',        '73111222', 5),
 ('AutoLoc Sfax',   'Sfax',   'Route de Gabes km 2',                   '74333444', 2);

INSERT INTO vehicule (immatriculation, marque, modele, categorie, tarif_journalier, statut, agence_id_agence) VALUES
 ('123 TUN 4567', 'Peugeot',  '208',     'ECONOMIQUE', 90.00,  'DISPONIBLE', (SELECT id_agence FROM (SELECT * FROM agence) a WHERE nom='AutoLoc Lac')),
 ('124 TUN 1000', 'Renault',  'Clio',    'ECONOMIQUE', 80.00,  'DISPONIBLE', (SELECT id_agence FROM (SELECT * FROM agence) a WHERE nom='AutoLoc Lac')),
 ('200 TUN 2222', 'Mercedes', 'Classe C','LUXE',       350.00, 'DISPONIBLE', (SELECT id_agence FROM (SELECT * FROM agence) a WHERE nom='AutoLoc Sfax')),
 ('210 TUN 3333', 'Kia',      'Sportage','SUV',        180.00, 'LOUE',       (SELECT MIN(id_agence) FROM (SELECT * FROM agence) a WHERE nom='AutoLoc Centre'));

INSERT INTO contrat (date_signature, montant_total, valide) VALUES
 (CURDATE(),                              450.00, true),
 (DATE_SUB(CURDATE(), INTERVAL 1 YEAR),   300.00, true);
