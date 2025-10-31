package com.travelbuddy;

import com.travelbuddy.core.CoreTravelFeatures;
import com.travelbuddy.extra.ExtraTravelFeatures;
import com.travelbuddy.accessibility.InclusiveTravelFeatures;

public class TravelBuddyApp {
    public static void main(String[] args) {
        CoreTravelFeatures.showAll();
        ExtraTravelFeatures.showAll();
        InclusiveTravelFeatures.showAll();
    }
}
