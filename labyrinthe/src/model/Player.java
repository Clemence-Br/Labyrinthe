package model;

import java.util.ArrayList;
import java.util.Arrays;

public class Player {
    private final int _id; //l'identifiant du joueur pour les reconnaitre et différencier
    private int[] _position; //coordonnees (x,y) sur le plateau
    private ArrayList<Goal> _goals; //La liste des objectifs que le joueur doit récupérer
    private ArrayList<Goal> _goalsDone; //La liste des objectifs que le joueur a récupéré
    private ArrayList<PlayerObserver> _observers;

    /**
     * cree un nouveau joueur
     * @param coord sa position de depart ( (x,y) avec x et y compris entre 0 et 6)
     * @param goals la liste de ses objectifs pour gagner la partie
     * @param id son identifiant (unique)
     */
     Player(int[] coord, ArrayList<Goal> goals, int id){
         _id = id;
        _position = Arrays.copyOf(coord, 2);
        _goals = new ArrayList<>(goals);
        _goalsDone = new ArrayList<>();
        _observers = new ArrayList<>();
    }

    /**
     * deplace le joueur à une nouvelle position
     * @param coord int[2] les coordonnées (x,y) auxquelles on va bouger le joueur
     */
     void move(int[] coord){
         int[] lastCoord = _position.clone();
        _position[0] = coord[0];
        _position[1] = coord[1];
         System.out.println("last coord:"+lastCoord[0]+";"+lastCoord[1]);
         System.out.println("param coord:"+coord[0]+";"+coord[1]);
         System.out.println("nouv coord:"+_position[0]+";"+_position[1]);

         notifyMove(lastCoord);
    }

    /**
     * ajoute le goal actuel a la liste des goals valides et le retire de la liste de ceux à réaliser
     */
     void nextGoal(){
        notifyNextGoal();
        if (!_goals.isEmpty())
            _goalsDone.add(_goals.remove(0));
        else{
            System.out.println("Gagné !"); //Leur dernier objectif se trouve sur leur case de départ
        }
    }

    /**
     * @return l'objectif actuel du joueur, null s'il n'y en a plus
     */
     Goal getCurrentGoal(){
        if (!_goals.isEmpty())
            return _goals.get(0);
        notifyWin();
        return null;
    }

    /**
     * @return int[2] ses coordonnées actuelles (x,y) x et y compris entre 0 et 6
     */
    int[] getPosition(){
        return _position.clone();
    }

    /**
     * @return le nombre d'objectifs validés réalisés par le joueur (entre 0 et 6)
     */
    int getNbGoalsDone(){
        return _goalsDone.size();
    }

    /**
     * @return le prochain objectif que le joueur doit valider
     */
    Goal getNextGoal(){
        if (!_goals.isEmpty())
            return _goals.get(0);
        return null;
    }

    /**
     * ajoute un observeur au joueur
     * @param observer le PlayerObserver à ajouter à la liste des observeurs
     */
    public void addPlayerObserver(PlayerObserver observer){
        _observers.add(observer);
    }

    /**
     * notifie tous les observeurs lorsque le joueur bouge
     * @param lastCoord ses coordonnées précédentes (avant de bouger)
     */
    private void notifyMove(int[] lastCoord){
        for (PlayerObserver obs: _observers) {
            obs.reactToMove(lastCoord, _position, _id);
        }
    }

    /**
     * nitifie tous les observeurs lorsque le joueur passe a l'objectif suivant
     */
    private void notifyNextGoal(){
        for (PlayerObserver obs: _observers) {
            obs.reactToNextGoal(_goals.get(0), _goals.size(), _goalsDone.size());
        }
    }

    /**
     * notifie tous les observeurs lorsque le joueur gagne (plus d'objectifs)
     */
    private void notifyWin(){
        for (PlayerObserver obs: _observers) {
            obs.reactToWin(_id);
        }
    }

}
