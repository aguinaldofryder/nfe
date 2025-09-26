package com.fincatto.documentofiscal.commons;

import java.math.BigDecimal;

public class ObjectUtils {
    /**
     * Retorna o valor do Boolean informado, ou o valor padrão se for nulo.
     *
     * @param value Valor Boolean a ser verificado
     * @param defaultValue Valor padrão a ser retornado caso value seja nulo
     * @return value se não for nulo, caso contrário defaultValue
     */
    public static Boolean defaultIfNull(final Boolean value, final boolean defaultValue) {
        return value != null ? value : defaultValue;
    }

    /**
     * Retorna o valor do Integer informado, ou o valor padrão se for nulo.
     *
     * @param value Valor Integer a ser verificado
     * @param defaultValue Valor padrão a ser retornado caso value seja nulo
     * @return value se não for nulo, caso contrário defaultValue
     */
    public static Integer defaultIfNull(final Integer value, final int defaultValue) {
        return value != null ? value : defaultValue;
    }

    /**
     * Retorna o valor do BigDecimal informado, ou o valor padrão se for nulo.
     *
     * @param value Valor BigDecimal a ser verificado
     * @param defaultValue Valor padrão a ser retornado caso value seja nulo
     * @return value se não for nulo, caso contrário defaultValue
     */
    public static BigDecimal defaultIfNull(final BigDecimal value, final BigDecimal defaultValue) {
        return value != null ? value : defaultValue;
    }
}
