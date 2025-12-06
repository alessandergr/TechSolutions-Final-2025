package service.impl;

import service.ICurrencyConverter;

public class CurrencyConverterStatic implements ICurrencyConverter {
	 @Override
	    public double convertir(double monto, String monedaOrigen, String monedaDestino) {
	        // ejemplo: CNY->EUR, PEN->EUR, etc. Valores simulados
	        if (monedaOrigen.equals("CNY") && monedaDestino.equals("EUR")) return monto * 0.13;
	        if (monedaOrigen.equals("PEN") && monedaDestino.equals("EUR")) return monto * 0.25;
	        if (monedaOrigen.equals(monedaDestino)) return monto;
	        // fallback: 1:1
	        return monto;
	    }
}
