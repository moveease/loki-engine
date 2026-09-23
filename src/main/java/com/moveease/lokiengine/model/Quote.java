package com.moveease.lokiengine.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class Quote {

    private String quote;

    public String getQuote() {
        return quote;
    }

    public void setQuote(String quote) {
        this.quote = quote;
    }
}