class Solution {
    public String trafficSignal(int t) {
        if (t == 0) return "Green";
        if (t == 30) return "Orange";
        return t > 30 && t <= 90 ? "Red" : "Invalid";
    }
}