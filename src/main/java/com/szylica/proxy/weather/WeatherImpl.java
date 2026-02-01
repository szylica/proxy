package com.szylica.proxy.weather;

public class Weather {

    public Weather() throws InterruptedException {
        refreshData();
    }

    public String getWeather() {
        return "sunny";
    }

    public void refreshData() throws InterruptedException {
        Thread.sleep(5000);
    }
}
