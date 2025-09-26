package com.fincatto.documentofiscal.commons.transformers;

import com.fincatto.documentofiscal.commons.TimeUtils;
import org.junit.Assert;
import org.junit.Test;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class DFDateTimeTransformerTest {

    @Test
    public void deveTestarLeitura() {
        Assert.assertNotNull(new DFDateTimeTransformer().read("2017-09-27T15:03:02-03:00"));
    }

    @Test
    public void deveTestarEscrita() {
        final String data = "2017-09-27T15:03:02-03:00";
        final ZonedDateTime dataEsperada = ZonedDateTime.of(LocalDateTime.from(DateTimeFormatter.ofPattern(
            "yyyy-MM-dd HH:mm:ss").parse("2017-09-27 15:03:02")), TimeUtils.TIMEZONE_SP.toZoneId());
        Assert.assertEquals(data, new DFDateTimeTransformer().write(dataEsperada));
    }

}
