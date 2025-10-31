package com.travelbuddy.accessibility;

public class InclusiveTravelFeatures {

    public static void showAll() {
        System.out.println("\n=== Inclusive & Accessible Travel ===");
        voiceNavigation();
        screenReaderSupport();
        hapticCues();
        audioTours();
        mobilityFilters();
        infrastructureInfo();
        accessibleVehicles();
        helperRequest();
        urgentAid();
    }

    private static void voiceNavigation() {
        System.out.println("22. Voice Navigation – Full audio guidance and feedback.");
    }

    private static void screenReaderSupport() {
        System.out.println("23. Screen Reader Ready – Works with TalkBack & VoiceOver.");
    }

    private static void hapticCues() {
        System.out.println("24. Haptic Alerts – Vibrations for landmarks and safe areas.");
    }

    private static void audioTours() {
        System.out.println("25. Audio Tours – Descriptive soundtracks for heritage sites and photo spots.");
    }

    private static void mobilityFilters() {
        System.out.println("26. Mobility Filters – Wheelchair-friendly hotels, transport, attractions.");
    }

    private static void infrastructureInfo() {
        System.out.println("27. Infrastructure Info – Ramp & elevator availability details.");
    }

    private static void accessibleVehicles() {
        System.out.println("28. Accessible Vehicles – Book rides with wheelchair space.");
    }

    private static void helperRequest() {
        System.out.println("29. Helper Mode – Request a guide or assistant on demand.");
    }

    private static void urgentAid() {
        System.out.println("30. Urgent Aid – Instant medical and safe-zone access.");
    }
}