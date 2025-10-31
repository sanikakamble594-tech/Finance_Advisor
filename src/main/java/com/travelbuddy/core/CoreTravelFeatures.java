package com.travelbuddy.core;

import com.travelbuddy.core.enums.*;

public class CoreTravelFeatures {
    public static void showAll() {
        System.out.println("=== Essential Travel Features ===");
        languageChoice();
        budgetPlanner();
        budgetLevels();
        bookingHub();
        journeyStyle();
        liveMaps();
        hygieneIndex();
        photoSpots();
        shoppingGuide();
        foodGuide();
        tripScope();
        seasonalAdvice();
        smartPricing();
        agePlans();
        voiceHelper();
        travelTimer();
    }

    private static void languageChoice() { System.out.println("1. Language Selection – Pick any language for a seamless experience."); }
    private static void budgetPlanner() { System.out.println("2. Budget Planner – Input your funds and get personalized destination, stay, travel, and activity ideas."); }
    private static void budgetLevels() {
        System.out.println("3. Budget Levels:");
        for (BudgetLevel level : BudgetLevel.values()) {
            System.out.println("   • " + level);
        }
    }
    private static void bookingHub() {
        System.out.println("4. All-in-One Booking:");
        System.out.println("   • Reserve taxis, trains, buses, flights, and accommodations");
        System.out.println("   • Choose 2-wheeler, 4-wheeler, or public transit");
        System.out.println("   • Food suggestions with local flavor filters");
        System.out.println("   • Explore sights and curated activities");
    }
    private static void journeyStyle() {
        System.out.println("5. Journey Style Options:");
        System.out.println("   • Solo, women-only, group trips");
        System.out.println("   • Enter total travelers");
        System.out.println("   • Extra safety layers for solo/women travelers");
    }
    private static void liveMaps() { System.out.println("6. Live Maps – Real-time routes, traffic alerts, and path planning via Google Maps."); }
    private static void hygieneIndex() { System.out.println("7. Hygiene Index – Cleanliness ratings for stays, eateries, and vehicles."); }
    private static void photoSpots() { System.out.println("8. Photo Hotspots – Prime spots for nature, culture, and social-media-ready shots."); }
    private static void shoppingGuide() { System.out.println("9. Shopping Guide – Hand-picked markets, affordable stores, and upscale boutiques."); }
    private static void foodGuide() { System.out.println("10. Food Guide – Regional dishes, diet filters, and hygiene checks."); }
    private static void tripScope() { System.out.println("11. Trip Scope – National, international, state, or city-focused travel."); }
    private static void seasonalAdvice() { System.out.println("12. Seasonal Advice – Best months to visit (e.g., Kashmir: Jan–Mar)."); }
    private static void smartPricing() {
        System.out.println("13. Smart Pricing – Matches hotels & transport to your budget tier.");
        System.out.println("    Example: ₹1,000 | ₹2,000 | ₹3,000 → shows only what fits.");
    }
    private static void agePlans() { System.out.println("14. Age-Based Plans – Thrilling for youth, relaxed for seniors, family-friendly."); }
    private static void voiceHelper() { System.out.println("15. Voice Helper – Speak to navigate and interact hands-free."); }
    private static void travelTimer() { System.out.println("16. Travel Timer – Estimates total travel time and distance."); }
}
