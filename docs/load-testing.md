# Load Testing

Run:

```bash
jmeter -n -t load-tests/jmeter/checkout-load-test.jmx -l load-tests/results.jtl
```

Target:

- 50K+ orders/day
- 10K checkout attempts/hour
- Avg checkout acceptance latency under 150 ms
- 100% duplicate payment attempts blocked
