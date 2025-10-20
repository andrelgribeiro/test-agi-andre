# BlazeDemo Performance Test

## Instruções de execução
1. Instalar Java 17
2. Instalar JMeter 5.6.3
3. Abrir o terminal e executar:
   ```bash
   jmeter -n -t scripts/blaze_demo_test.jmx -l reports/result.jtl -e -o reports/blaze_demo_report
