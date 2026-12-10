package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import java.util.Collection;

/* JADX INFO: loaded from: classes7.dex */
public class IgnoredPropertyException extends PropertyBindingException {
    public IgnoredPropertyException(JsonParser jsonParser, String str, JsonLocation jsonLocation, Class cls, String str2, Collection collection) {
        super(jsonParser, str, jsonLocation, cls, str2, collection);
    }

    /* JADX INFO: renamed from: y */
    public static IgnoredPropertyException m64360y(JsonParser jsonParser, Object obj, String str, Collection collection) {
        Class<?> cls = obj instanceof Class ? (Class) obj : obj.getClass();
        IgnoredPropertyException ignoredPropertyException = new IgnoredPropertyException(jsonParser, String.format("Ignored field \"%s\" (class %s) encountered; mapper configured not to allow this", str, cls.getName()), jsonParser.mo62030q(), cls, str, collection);
        ignoredPropertyException.mo62990e(obj, str);
        return ignoredPropertyException;
    }
}
