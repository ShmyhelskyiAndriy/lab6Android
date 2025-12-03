package com.ldubgd.list;

public class Product {
    private final String name;
    private int count;
    private final String unit;

    public Product(String name, String unit) {
        this.name = name;
        this.count = 0;
        this.unit = unit;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        if (count < 0) count = 0;
        this.count = count;
    }
}
