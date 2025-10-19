// TelecomBillingSystem.java
package question4;

public class TelecomBillingSystem {
    
    // Constants for billing rates
    private static final double SERVICE_CHARGE_RATE = 0.10; // 10%
    private static final int CALL_RATE_PER_SECOND = 200; // UGX per second
    
    public static void main(String[] args) {
        System.out.println("PART C: TELECOM BILLING SYSTEM");
        System.out.println("===============================\n");
        
        // Given user data
        double airtimeLoaded = 10000; // UGX
        int callDurationSeconds = 5 * 60; // 5 minutes converted to seconds
        
        calculateBalance(airtimeLoaded, callDurationSeconds);
        
        // Additional test cases
        System.out.println("\nADDITIONAL TEST CASES:");
        System.out.println("----------------------");
        calculateBalance(5000, 2 * 60);  // 5000 UGX, 2 minutes call
        calculateBalance(15000, 10 * 60); // 15000 UGX, 10 minutes call
    }
    
    public static void calculateBalance(double airtimeLoaded, int callDurationSeconds) {
        System.out.println("USER TRANSACTION DETAILS:");
        System.out.println("- Airtime loaded: UGX " + airtimeLoaded);
        System.out.println("- Call duration: " + callDurationSeconds + " seconds (" + 
                          (callDurationSeconds / 60) + " minutes)");
        
        // Calculate service charge (10% of loaded airtime)
        double serviceCharge = airtimeLoaded * SERVICE_CHARGE_RATE;
        double netAirtime = airtimeLoaded - serviceCharge;
        
        System.out.println("\nCHARGES BREAKDOWN:");
        System.out.println("- Service charge (10%): UGX " + serviceCharge);
        System.out.println("- Net airtime after service charge: UGX " + netAirtime);
        
        // Calculate call cost
        double callCost = callDurationSeconds * CALL_RATE_PER_SECOND;
        System.out.println("- Call cost (" + callDurationSeconds + "s × UGX " + 
                          CALL_RATE_PER_SECOND + "/s): UGX " + callCost);
        
        // Calculate final balance
        double finalBalance = netAirtime - callCost;
        
        System.out.println("\nFINAL BALANCE CALCULATION:");
        System.out.println("- Net Airtime: UGX " + netAirtime);
        System.out.println("- Call Cost: UGX " + callCost);
        System.out.println("- Final Balance: UGX " + netAirtime + " - UGX " + callCost + " = UGX " + finalBalance);
        
        // Check if balance is sufficient
        if(finalBalance >= 0) {
            System.out.println("✅ Sufficient balance. Transaction completed successfully.");
        } else {
            System.out.println("❌ Insufficient balance! Shortfall: UGX " + Math.abs(finalBalance));
        }
        
        System.out.println("\n" + "=".repeat(50));
    }
}