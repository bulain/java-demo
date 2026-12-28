package org.apache.commons.lang.builder;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public class ToStringStyle {

    private boolean useShortClassName = false;
    private boolean useIdentityHashCode = true;

    public void setUseShortClassName(boolean useShortClassName) {
        this.useShortClassName = useShortClassName;
    }

    public void setUseIdentityHashCode(boolean useIdentityHashCode) {
        this.useIdentityHashCode = useIdentityHashCode;
    }

    protected void appendDetail(StringBuffer buffer, String fieldName, Object value) {
        buffer.append(value);
    }

    public String reflectionToString(Object object) {
        if (object == null) {
            return "null";
        }
        Class<?> clazz = object.getClass();
        String className = useShortClassName ? clazz.getSimpleName() : clazz.getName();
        StringBuffer buffer = new StringBuffer(className);
        if (useIdentityHashCode) {
            buffer.append('@').append(Integer.toHexString(System.identityHashCode(object)));
        }
        buffer.append('[');
        Field[] fields = clazz.getDeclaredFields();
        boolean first = true;
        for (Field field : fields) {
            int modifiers = field.getModifiers();
            if (Modifier.isStatic(modifiers) || Modifier.isTransient(modifiers)) {
                continue;
            }
            if (!first) {
                buffer.append(", ");
            }
            first = false;
            buffer.append(field.getName()).append('=');
            try {
                field.setAccessible(true);
                appendDetail(buffer, field.getName(), field.get(object));
            } catch (IllegalAccessException e) {
                buffer.append("<unavailable>");
            }
        }
        buffer.append(']');
        return buffer.toString();
    }
}
