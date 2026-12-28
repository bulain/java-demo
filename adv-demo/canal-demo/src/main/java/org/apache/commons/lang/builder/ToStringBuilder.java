package org.apache.commons.lang.builder;

public class ToStringBuilder {

    private ToStringBuilder() {
    }

    public static String reflectionToString(Object object, ToStringStyle style) {
        if (style == null) {
            return String.valueOf(object);
        }
        return style.reflectionToString(object);
    }
}
