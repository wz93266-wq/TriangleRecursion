package org.example;



public class TriangleNumberCalculator {
    public int value(int n_value) {
        if (n_value <= 1) {
            return n_value;
        }
        return n_value + value(n_value - 1);
    }

    public int add(int n) {
        return value(n) + value(n);
    }

    public int subtract(int n) {
        return value(n) - value(n);
    }

    public int add(int n_value, int m_value) {
        return value(n_value) + value(m_value);
    }

    public int subtract(int n_value, int m_value) {
        return value(n_value) - value(m_value);
    }
}
