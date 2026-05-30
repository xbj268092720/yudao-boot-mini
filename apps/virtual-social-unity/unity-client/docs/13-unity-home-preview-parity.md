# 13 Unity Home Preview Parity

## Purpose

Keep the Unity UI Toolkit placeholder close to the browser prototype so the first editor-visible result already resembles the current preview.

## Current parity targets

- phone-style shell frame
- login nickname input
- login password input
- login to home route switch
- left-side navigation tabs
- dashboard metric cards
- quick action block
- architecture summary block
- activity feed block
- messages placeholder view
- rooms placeholder view
- profile placeholder view
- logout route switch

## Remaining intentional gaps

- browser preview still has richer CSS layout flexibility
- Unity UI Toolkit version still keeps a more conservative layout for editor stability
- Unity still uses a simplified faux device shell instead of true safe-area adaptation
- room cards and message items are still static placeholders

## Next upgrade after editor hookup

Once the first scene runs correctly:

1. split login and home into separate views or panels
2. decide whether top-level tabs should enter `Navigation` or remain inside a home module state
3. connect home data to a real mock service facade
4. replace placeholder values with backend-driven or local mock JSON
