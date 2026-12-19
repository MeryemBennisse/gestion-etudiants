# language: fr
@smoke
Fonctionnalité: Vérification de fumée après déploiement

  Scénario: L'application déployée répond et accepte un ajout
    Soit je suis sur la page d'accueil
    Quand j'ajoute depuis l'interface un étudiant avec un nom unique
    Alors cet étudiant apparaît dans la liste affichée