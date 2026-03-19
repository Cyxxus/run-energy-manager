# Run Energy Manager
## Manages when you run based off of run energy and weight
### Top Threshold:
    Threshold where character runs regardless of weight
### Bottom Threshold:
    Threshold where character only runs with 0 weight

At run energy levels between the two thresholds, the character will run if the following conditional is true.

```Weight <= 64 * ( Run Energy - Bottom Threshold ) / ( Top Threshold - Bottom Threshold )```

Only works if run is toggled off.

This plugin can block typing. Toggle run on to type again.