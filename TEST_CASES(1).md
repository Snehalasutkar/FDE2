# Test Cases

## TC01 Valid Request

Expected: HTTP 200, status=VALID

## TC02 Invalid Weight

Expected: INVALID_INPUT

## TC03 Fallback Pricing

Expected: pricingMode=FALLBACK_USED

## TC04 Missing Pricing

Expected: DEGRADED

## TC05 Multiple Missing Pricing

Expected: REVIEW_REQUIRED

## TC06 Duplicate requestId

Expected: Cached response returned.
