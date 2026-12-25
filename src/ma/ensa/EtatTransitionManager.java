package ma.ensa;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class EtatTransitionManager {

    private List<Transition> transitions;

    private EtatTransitionManager(List<Transition> transitions) {
        this.transitions = transitions;
    }

    // Vérifier et effectuer les transitions
    public void verifierTransition(Compte compte) {

        boolean transitionEffectuee;

        do {

            transitionEffectuee = false;

            for (Transition t : transitions) {

                if (compte.getEtat().getClass()
                        .equals(t.source)
                        && t.condition.test(compte)) {

                    try {

                        EtatCompte nouvelEtat =
                                t.destination
                                        .getDeclaredConstructor()
                                        .newInstance();

                        compte.setEtat(nouvelEtat);

                        transitionEffectuee = true;

                        break;

                    } catch (Exception e) {

                        throw new RuntimeException(e);
                    }
                }
            }

        } while (transitionEffectuee);
    }

    // Classe représentant une transition
    private static class Transition {

        Class<? extends EtatCompte> source;

        Class<? extends EtatCompte> destination;

        Predicate<Compte> condition;

        public Transition(
                Class<? extends EtatCompte> source,
                Class<? extends EtatCompte> destination,
                Predicate<Compte> condition) {

            this.source = source;
            this.destination = destination;
            this.condition = condition;
        }
    }

    // Builder
    public static class Builder {

        private List<Transition> transitions = new ArrayList<>();

        public Builder addTransition(
                Class<? extends EtatCompte> source,
                Class<? extends EtatCompte> destination,
                Predicate<Compte> condition) {

            transitions.add(
                    new Transition(source, destination, condition)
            );

            return this;
        }

        public EtatTransitionManager build() {

            return new EtatTransitionManager(transitions);
        }
    }
}