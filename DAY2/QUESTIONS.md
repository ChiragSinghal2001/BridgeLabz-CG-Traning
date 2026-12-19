5. Three-Factor Loan Approval Risk Tier Screener
Scenario
At ApexCredit Bank, credit officers review three applicant numbers before quoting interest rates: credit score (0-900), annual income, and monthly debt-to-income percentage. Approval rules: score < 600 is Rejected; score 600-749 with debt <= 35% and income >= Rs 400000 is 'Approved (Standard 11.5%)'; score >= 750 with debt <= 40% is 'Approved (Prime 9.0%)'; all other combinations require 'Manual Review'.
Screen an applicant with score 780, income Rs 900000, and debt ratio 32%.
Priority Screening: Reject < 600 first; check Prime >= 750 with debt <= 40%; check Standard 600-749 with debt <= 35% and income >= 400000; else Manual Review.
Verdict: Print full decision label.
Problem Requirement
Classify a loan application into Prime, Standard, Manual Review, or Rejected using three financial measures.
Sample Input
Credit Score: 780 | Annual Income: Rs 900000 | Debt Ratio: 32%
Sample Output
Loan Decision: Approved (Prime 9.0%)

6. Quadratic Equation Roots Nature and Value Finder
Scenario
Engineering tutor Kabir checks quick quadratic test problems of the form ax^2 + bx + c = 0 (like a=1, b=-5, c=6). Computing the discriminant (bb - 4a*c) immediately tells whether two distinct real roots exist (> 0), one repeated real root exists (== 0), or no real roots exist (< 0).
Compute and print the discriminant, root nature, and exact real roots to two decimal places when available.
Discriminant: D = bb - 4a*c (with a != 0).
Cases: D > 0 prints two roots; D == 0 prints one repeated root; D < 0 prints 'Complex (No Real Roots)'.
Problem Requirement
Classify the roots of a quadratic equation using its discriminant and display real root values when they exist.
Sample Input
Coefficients: a = 1, b = -5, c = 6
Sample Output
Discriminant: 1.00 | Nature: Two Real Roots Root 1: 3.00 | Root 2: 2.00

7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
Scenario
At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, and 'U' Suite Rs 7000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.
Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
Base & Season: Apply 25% peak uplift directly onto the base nightly rate.
Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.
Problem Requirement
Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.
Sample Input
Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
Sample Output
Nightly Rate : Rs 5850.00 3-Night Total: Rs 17550.00

8. Warehouse Four-Corner Overlap Rectangle Checker
Scenario
At MegaBay Storage, floor planner Sanjay verifies whether two reserved rectangular floor zones overlap on the ground map. Zone 1 spans bottom-left (0,0) to top-right (5,5), while Zone 2 spans (3,3) to (8,8). Two rectangles fail to overlap only when one sits completely left, right, above, or below the other.
Check both zones and also report the overlapping area in square meters if they collide.
Overlap Area: Compute overlap width = min(x2, x4) - max(x1, x3) and height = min(y2, y4) - max(y1, y3).
Verdict: Overlap exists when width > 0 AND height > 0.
Problem Requirement
Detect whether two axis-aligned rectangles overlap and compute the overlap area.
Sample Input
Zone 1: (0,0) to (5,5) | Zone 2: (3,3) to (8,8)
Sample Output
Zones Overlap: Yes | Overlap Area: 4 sq.m