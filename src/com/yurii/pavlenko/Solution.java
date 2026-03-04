package com.yurii.pavlenko;

import java.time.LocalTime;

/**
 * Schedule management utility.
 * Description: Compares two meeting times to determine their chronological order.
 */
public class Solution {

    public static void main(String[] args) {
        // Define meeting times
        LocalTime meeting = LocalTime.of(8, 0);
        LocalTime presentation = LocalTime.of(14, 30);

        // Compare if the meeting is scheduled before the presentation
        if (meeting.isBefore(presentation)) {
            // Success: meeting is earlier presentation
            System.out.println("Meeting at " + meeting + " is before " + "presentation at " + presentation);
        } else {
            // Failure: meeting is not earlier presentation
            System.out.println("Presentation at " + presentation + " is before " + "meeting at " + meeting);
        }
    }
}