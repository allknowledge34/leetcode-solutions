#include <iostream>
#include <string>
#include <cassert>

using namespace std;

class Solution {
public:
    string trafficSignal(int remainingTimeInSeconds) {
        if (remainingTimeInSeconds == 0) {
            return "Green";
        }
        
        if (remainingTimeInSeconds == 30) {
            return "Orange";
        }
        
        if (remainingTimeInSeconds > 30 && remainingTimeInSeconds <= 90) {
            return "Red";
        }
        
        return "Invalid";
    }
};

void runExtensiveVerificationTests() {
    Solution signalStateEvaluator;
    
    assert(signalStateEvaluator.trafficSignal(0) == "Green");
    
    assert(signalStateEvaluator.trafficSignal(30) == "Orange");
    
    assert(signalStateEvaluator.trafficSignal(31) == "Red");
    assert(signalStateEvaluator.trafficSignal(60) == "Red");
    assert(signalStateEvaluator.trafficSignal(89) == "Red");
    assert(signalStateEvaluator.trafficSignal(90) == "Red");
    
    assert(signalStateEvaluator.trafficSignal(1) == "Invalid");
    assert(signalStateEvaluator.trafficSignal(5) == "Invalid");
    assert(signalStateEvaluator.trafficSignal(29) == "Invalid");
    assert(signalStateEvaluator.trafficSignal(91) == "Invalid");
    assert(signalStateEvaluator.trafficSignal(500) == "Invalid");
    assert(signalStateEvaluator.trafficSignal(1000) == "Invalid");

    cout << "All verification tests passed successfully. Logic is fully verified." << endl;
}