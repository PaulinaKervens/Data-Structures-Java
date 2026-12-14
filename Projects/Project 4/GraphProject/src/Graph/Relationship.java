package GraphProject.src.Graph;

import java.util.Objects;

/**
 * Class that represents a directed relationship (edge)
 * from source vertex {@code u} to target vertex {@code v}.
 * Represents a connection between two vertex indexes.
 */
public class Relationship implements Comparable<Relationship> {

    /** Source vertex of the directed relationship. */
    public int source;

    /** Target vertex of the directed relationship. */
    public int target;

    /**
     * Args constructs a directed relationship from vertex
     * {@code source} to vertex {@code target}.
     *
     * @param source the source vertex
     * @param target the target vertex
     */
    public Relationship(int source, int target) {
        this.source = source;
        this.target = target;
    }

    /**
     * Method that checks whether this relationship touches the
     * given vertex as either its source or target endpoint.
     *
     * @param target the vertex to check.
     * @return {@code true} if {@code v} matches {@code u} or {@code this.v};
     *         {@code false} otherwise.
     */
    public boolean contains(int target) {
        return source == target || this.target == target;
    }

    /**
     * Checks whether both endpoints of the given relationship are present
     * anywhere among the endpoints of this relationship.
     *
     * @param element the relationship whose endpoints are checked
     * @return {@code true} if both endpoints of {@code element} are contained in this
     *         relationship; {@code false} otherwise
     */
    public boolean contains(Relationship element) {
        Objects.requireNonNull(element, "Relationship must not be null");
        return contains(element.source) && contains(element.target);
    }

    /**
     * Compares this directed relationship to another lexicographically by source
     * vertex {@code source} first, and then by target vertex {@code target}.
     *
     * @param element the other relationship to compare against
     * @return a negative integer, zero, or a positive integer as this
     *         relationship is less than, equal to, or greater than {@code e}
     */
    @Override
    public int compareTo(Relationship element) {
        Objects.requireNonNull(element, "Relationship must not be null");
        int sourceComparison = Integer.compare(this.source, element.source);
        if (sourceComparison != 0) {
            return sourceComparison;
        }
        return Integer.compare(this.target, element.target);
    }

    /**
     * Method that checks whether this relationship starts and ends at the same vertex.
     *
     * @return {@code true} if {@code source} equals {@code target}; {@code false} otherwise
     */
    public boolean isSelfLoop() {
        return source == target;
    }

    /**
     * Checks whether this relationship shares at least one endpoint with
     * another relationship.
     *
     * @param element the other relationship to check for adjacency
     * @return {@code true} if the two relationships share a vertex;
     *         {@code false} otherwise
     */
    public boolean isAdjacent(Relationship element) {
        Objects.requireNonNull(element, "Relationship must not be null");
        return  source == element.source ||
                source == element.target ||
                target == element.source ||
                target == element.target;
    }

    /**
     * Checks whether the given vertex is an endpoint of this relationship.
     *
     * @param vertex the vertex to check
     * @return {@code true} if {@code vertex} equals {@code u} or {@code v};
     *         {@code false} otherwise
     */
    public boolean isAdjacent(int vertex) {
        return source == vertex || target == vertex;
    }

    /**
     * Checks whether another object is a {@code Relationship} with the same
     * directed source and target vertices.
     *
     * @param o the object to compare for equality
     * @return {@code true} if {@code o} is a {@code Relationship} with equal
     *         {@code u} and {@code v}; {@code false} otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Relationship other)) {
            return false;
        }
        return source == other.source && target == other.target;
    }

    /**
     * Computes a hash code consistent with {@link #equals(Object)}.
     *
     * @return the hash code for this relationship
     */
    @Override
    public int hashCode() {
        return Objects.hash(source, target);
    }

    /**
     * Returns the opposite endpoint of this relationship given one endpoint.
     *
     * @param vertex one endpoint of this relationship
     * @return the other endpoint of this relationship
     * @throws IllegalArgumentException if {@code vertex} is neither {@code u} nor {@code v}
     */
    public int other(int vertex) {
        if (vertex == source) {
            return target;
        } else if (vertex == target) {
            return source;
        } else {
            throw new IllegalArgumentException("Illegal endpoint...");
        }
    }

    /**
     * Method that returns a string representation of this directed relationship in the form
     * {@code (source -> target)}.
     *
     * @return string representation of this relationship
     */
    @Override
    public String toString() {
        return "(" + source + " -> " + target + ")";
    }
}