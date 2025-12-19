
import java.io.*;
import java.util.*;

public class Main {
    static final int MONTHS = 12;
    static final int DAYS = 28;
    static final int COMMS = 5;
    static String[] commodities = {"Gold", "Oil", "Silver", "Wheat", "Copper"};
    static String[] months = {"January","February","March","April","May","June",
                              "July","August","September","October","November","December"};

    static int[][][] profitData = new int[MONTHS][COMMS][DAYS];
    static boolean dataLoaded = false;

    private static int getCommodityIndex(String comm) {
        if (comm == null) return -1;
        for (int i = 0; i < COMMS; i++) {
            if (commodities[i].equals(comm)) {
                return i;
            }
        }
        return -1;
    }

    // ======== REQUIRED METHOD LOAD DATA (Students fill this) ========
    public static void loadData() {
        String folderPath = "Data_Files";

        for (int m = 0; m < MONTHS; m++) {
            String fileName = folderPath + File.separator + months[m] + ".txt";
            try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length == 3) {
                        try {
                            int day = Integer.parseInt(parts[0].trim());
                            String commName = parts[1].trim();

                            int profit = Integer.parseInt(parts[2].trim());

                            int commIdx = getCommodityIndex(commName);

                            if (day >= 1 && day <= DAYS && commIdx != -1) {
                                profitData[m][commIdx][day - 1] = profit;
                            }
                        } catch (NumberFormatException e) {

                        }
                    }
                }
            } catch (IOException e) {
                //catch hatayı geçer
            }
        }
        dataLoaded = true;
    }

    // ======== 10 REQUIRED METHODS (Students fill these) ========


//1-------
    public static String mostProfitableCommodityInMonth(int month) {
        if (month < 0 || month >= MONTHS) return "INVALID_MONTH";

        long maxProfit = Long.MIN_VALUE;
        int bestCommIdx = -1;

        for (int c = 0; c < COMMS; c++) {
            long currentTotal = 0;
            for (int d = 0; d < DAYS; d++) {
                currentTotal += profitData[month][c][d];
            }

            // Eğer bu emtianın karı maxProfit'ten büyükse veya ilk emtiadaysak
            if (currentTotal > maxProfit || bestCommIdx == -1) {
                maxProfit = currentTotal;
                bestCommIdx = c;
            }
        }

        if (bestCommIdx == -1) return "DUMMY"; // Should not happen if data exists
        return commodities[bestCommIdx] + " " + maxProfit;
    }


    //2-------------
    public static int totalProfitOnDay(int month, int day) {
        if (month < 0 || month >= MONTHS) return -99999;
        if (day < 1 || day > DAYS) return -99999;

        int total = 0;
        int dayIdx = day - 1;

        for (int c = 0; c < COMMS; c++) {
            total += profitData[month][c][dayIdx];
        }
        return total;
    }


    //3--------
    public static int commodityProfitInRange(String commodity, int from, int to) {
        int cIdx = getCommodityIndex(commodity);
        if (cIdx == -1) return -99999;
        if (from < 1 || to > DAYS || from > to) return -99999;

        int total = 0;

        for (int m = 0; m < MONTHS; m++) {
            for (int d = from; d <= to; d++) {
                total += profitData[m][cIdx][d - 1];
            }
        }
        return total;
    }


    //4-------------
    public static int bestDayOfMonth(int month) {
        if (month < 0 || month >= MONTHS) return -1;

        long maxProfit = Long.MIN_VALUE;
        int bestDay = -1;

        for (int d = 0; d < DAYS; d++) {
            long dailyTotal = 0;
            for (int c = 0; c < COMMS; c++) {
                dailyTotal += profitData[month][c][d];
            }

            if (dailyTotal > maxProfit) {
                maxProfit = dailyTotal;
                bestDay = d + 1; // Convert back to 1-based
            }
        }
        return bestDay;
    }


    //5------------------
    public static String bestMonthForCommodity(String commodity) {
        int cIndex = getCommodityIndex(commodity);

        if (cIndex == -1) {
            return "INVALID_COMMODITY";
        }

        long maxProfit = Long.MIN_VALUE;
        String bestMonthName = "";

        for (int m = 0; m < MONTHS; m++) {
            long currentProfit = 0;

            // Ayın tüm günleri için COM kârını topla
            for (int d = 0; d < DAYS; d++) {
                currentProfit += profitData[m][d][cIndex];
            }

            if (currentProfit > maxProfit) {
                maxProfit = currentProfit;
                bestMonthName = months[m];
            }
        }

        return bestMonthName;
    }


//6-------------
public static int consecutiveLossDays(String comm) {
    int cIdx = getCommodityIndex(comm);
    if (cIdx == -1) return -1;

    int maxStreak = 0;
    int currentStreak = 0;

    for (int m = 0; m < MONTHS; m++) {
        for (int d = 0; d < DAYS; d++) {
            if (profitData[m][cIdx][d] < 0) {
                currentStreak++;
            } else {
                if (currentStreak > maxStreak) {
                    maxStreak = currentStreak;
                }
                currentStreak = 0;
            }
        }
    }
    if (currentStreak > maxStreak) {
        maxStreak = currentStreak;
    }
    return maxStreak;
}


    //7---------------
    public static int daysAboveThreshold(String comm, int threshold) {
        int cIdx = getCommodityIndex(comm);
        if (cIdx == -1) return -1;

        int count = 0;
        for (int m = 0; m < MONTHS; m++) {
            for (int d = 0; d < DAYS; d++) {
                if (profitData[m][cIdx][d] > threshold) {
                    count++;
                }
            }
        }
        return count;
    }

//8----------------
    public static int biggestDailySwing(int month) { 
        return 1234; 
    }


    //9--------------------------
    public static String compareTwoCommodities(String c1, String c2) { 
        return "DUMMY is better by 1234"; 
    }


    //10----------------
    public static String bestWeekOfMonth(int month) { 
        return "DUMMY"; 
    }

    public static void main(String[] args) {
        loadData();
        System.out.println("Data loaded – ready for queries");
    }
}


