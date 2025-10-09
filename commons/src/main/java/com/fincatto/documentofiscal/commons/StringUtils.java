package com.fincatto.documentofiscal.commons;

import java.util.TimeZone;
import java.util.regex.Pattern;

public class StringUtils {

    /**
     * Remove espaços do início e fim da string. Se a string for nula, retorna null.
     * @param value String a ser tratada
     * @return String sem espaços nas extremidades ou null se a entrada for nula
     */
    public static String trim(String value) {
        return value == null ? null : value.trim();
    }

    /**
     * Verifica se o texto base contém o termo informado, ignorando diferenças entre maiúsculas e minúsculas.
     * Retorna false se qualquer argumento for nulo.
     *
     * @param base Texto onde será feita a busca
     * @param termo Texto a ser buscado
     * @return true se base contém termo (ignorando case), false caso contrário ou se algum argumento for nulo
     */
    public static boolean containsIgnoreCase(final String base, final String termo) {
        if (base == null || termo == null) {
            return false;
        }
        return base.toLowerCase().contains(termo.toLowerCase());
    }

    /**
     * Verifica se a string fornecida representa um número válido.
     * Considera apenas dígitos (0-9), não aceita sinais, pontos ou vírgulas.
     * Retorna false para null ou string vazia.
     *
     * @param value String a ser verificada
     * @return true se a string contém apenas dígitos, false caso contrário
     */
    public static boolean isNumeric(final String value) {
        if (value == null || value.isEmpty()) {
            return false;
        }
        for (int i = 0; i < value.length(); i++) {
            if (!Character.isDigit(value.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * Compara duas strings para igualdade, considerando nulls.
     * Retorna true se ambas forem nulas ou se forem iguais pelo método equals.
     *
     * @param str1 Primeira string para comparação
     * @param str2 Segunda string para comparação
     * @return true se ambas forem nulas ou iguais, false caso contrário
     */
    public static boolean equals(final String str1, final String str2) {
        if (str1 == null && str2 == null) {
            return true;
        }
        if (str1 == null || str2 == null) {
            return false;
        }
        return str1.equals(str2);
    }

    /**
     * Compara duas strings para igualdade, ignorando diferenças entre maiúsculas e minúsculas.
     * Retorna true se ambas forem nulas ou se forem iguais ignorando case.
     *
     * @param str1 Primeira string para comparação
     * @param str2 Segunda string para comparação
     * @return true se ambas forem nulas ou iguais ignorando case, false caso contrário
     */
    public static boolean equalsIgnoreCase(final String str1, final String str2) {
        if (str1 == null && str2 == null) {
            return true;
        }
        if (str1 == null || str2 == null) {
            return false;
        }
        return str1.equalsIgnoreCase(str2);
    }

    /**
     * Verifica se o texto base contém algum dos termos informados no array, ignorando diferenças entre maiúsculas e minúsculas.
     * Retorna false se o texto base ou o array de termos for nulo ou vazio.
     *
     * @param base Texto onde será feita a busca
     * @param termos Array de termos a serem buscados
     * @return true se algum termo for encontrado em base (ignorando case), false caso contrário ou se base/termos forem nulos ou vazios
     */
    public static boolean containsAny(final String base, final String[] termos) {
        if (base == null || termos == null) {
            return false;
        }
        for (String termo : termos) {
            if (termo != null && containsIgnoreCase(base, termo)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Preenche a string informada à esquerda com o texto de preenchimento até atingir o tamanho desejado.
     * Se a string for nula, retorna null.
     * Se o tamanho desejado for menor ou igual ao tamanho da string, retorna a string original.
     *
     * @param original String a ser preenchida
     * @param size Tamanho final desejado
     * @param pad Texto de preenchimento
     * @return String preenchida à esquerda até o tamanho desejado, ou original se já tiver o tamanho
     */
    public static String leftPad(final String original, final int size, final String pad) {
        if (original == null || pad == null || pad.isEmpty()) {
            return original;
        }
        if (size <= original.length()) {
            return original;
        }
        StringBuilder sb = new StringBuilder();
        int padLen = pad.length();
        int padsNeeded = size - original.length();
        while (sb.length() < padsNeeded) {
            if (padLen <= (padsNeeded - sb.length())) {
                sb.append(pad);
            } else {
                sb.append(pad.substring(0, padsNeeded - sb.length()));
            }
        }
        sb.append(original);
        return sb.toString();
    }

    /**
     * Preenche a string informada à direita com o texto de preenchimento até atingir o tamanho desejado.
     * Se a string for nula, retorna null.
     * Se o tamanho desejado for menor ou igual ao tamanho da string, retorna a string original.
     *
     * @param original String a ser preenchida
     * @param size Tamanho final desejado
     * @param pad Texto de preenchimento
     * @return String preenchida à direita até o tamanho desejado, ou original se já tiver o tamanho
     */
    public static String rightPad(final String original, final int size, final String pad) {
        if (original == null || pad == null || pad.isEmpty()) {
            return original;
        }
        if (size <= original.length()) {
            return original;
        }
        StringBuilder sb = new StringBuilder(original);
        while (sb.length() < size) {
            int remaining = size - sb.length();
            if (pad.length() <= remaining) {
                sb.append(pad);
            } else {
                sb.append(pad.substring(0, remaining));
            }
        }
        return sb.toString();
    }

    /**
     * Divide a string informada usando o delimitador especificado.
     * Se a string for nula, retorna um array vazio.
     * Se o delimitador for nulo ou vazio, retorna a string original em um array.
     * O delimitador é tratado como texto literal, não como expressão regular.
     *
     * @param texto String a ser dividida
     * @param delimitador Delimitador para divisão
     * @return Array de CharSequence com os fragmentos da string
     */
    public static CharSequence[] split(final String texto, final String delimitador) {
        if (texto == null) {
            return new CharSequence[0];
        }
        if (delimitador == null || delimitador.isEmpty()) {
            return new CharSequence[] { texto };
        }
        String[] partes = texto.split(Pattern.quote(delimitador));
        CharSequence[] resultado = new CharSequence[partes.length];
        System.arraycopy(partes, 0, resultado, 0, partes.length);
        return resultado;
    }

    /**
     * Verifica se a string informada não é nula, não está vazia e não contém apenas espaços em branco.
     *
     * @param value String a ser verificada
     * @return true se a string não for nula, não estiver vazia e contiver pelo menos um caractere não branco
     */
    public static boolean isNotBlank(final String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * Verifica se a string informada é nula, vazia ou contém apenas espaços em branco.
     *
     * @param value String a ser verificada
     * @return true se a string for nula, vazia ou contiver apenas espaços em branco; false caso contrário
     */
    public static boolean isBlank(final String value) {
        return value == null || value.trim().isEmpty();
    }

    /**
     * Retorna a string informada se ela não for nula, vazia ou composta apenas por espaços em branco.
     * Caso contrário, retorna o valor padrão fornecido.
     *
     * @param value String a ser verificada
     * @param defaultValue Valor padrão a ser retornado caso value seja nula, vazia ou apenas espaços em branco
     * @return value se não for blank, caso contrário defaultValue
     */
    public static String defaultIfBlank(final String value, final String defaultValue) {
        return isBlank(value) ? defaultValue : value;
    }

    /**
     * Retorna uma substring da string informada, do índice beginIndex (inclusive) até endIndex (exclusive).
     * Se a string for nula, retorna null. Se os índices forem inválidos, lança IndexOutOfBoundsException.
     *
     * @param value String de origem
     * @param beginIndex Índice inicial (inclusivo)
     * @param endIndex Índice final (exclusivo)
     * @return Substring correspondente ou null se value for nula
     * @throws IndexOutOfBoundsException se os índices forem inválidos
     */
    public static String substring(final String value, final int beginIndex, final int endIndex) {
        if (value == null) {
            return null;
        }
        return value.substring(beginIndex, endIndex);
    }

    /**
     * Retorna o comprimento da string informada.
     * Se a string for nula, retorna 0.
     *
     * @param value String a ser verificada
     * @return Comprimento da string ou 0 se for nula
     */
    public static int length(final String value) {
        return value == null ? 0 : value.length();
    }

    /**
     * Converte a string informada para letras maiúsculas.
     * Se a string for nula, retorna null.
     *
     * @param value String a ser convertida
     * @return String em maiúsculas ou null se a entrada for nula
     */
    public static String upperCase(final String value) {
        return value == null ? null : value.toUpperCase();
    }

    /**
     * Remove espaços do início e fim da string. Se a string for nula, retorna string vazia.
     *
     * @param value String a ser tratada
     * @return String sem espaços nas extremidades ou string vazia se a entrada for nula
     */
    public static String stripToEmpty(final String value) {
        return value == null ? "" : value.trim();
    }

    /**
     * Verifica se a string informada é igual a qualquer uma das strings no array fornecido.
     * Retorna false se a string base ou o array for nulo.
     * A comparação é case-sensitive e considera valores nulos.
     *
     * @param str String a ser comparada
     * @param searchStrings Array de strings para comparação
     * @return true se str for igual a qualquer string do array, false caso contrário
     */
    public static boolean equalsAny(final String str, final String... searchStrings) {
        if (searchStrings == null) {
            return false;
        }
        for (String searchString : searchStrings) {
            if (equals(str, searchString)) {
                return true;
            }
        }
        return false;
    }
}
