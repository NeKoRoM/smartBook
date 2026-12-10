package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import java.util.Collection;

/* JADX INFO: loaded from: classes7.dex */
public class UnrecognizedPropertyException extends PropertyBindingException {
    public UnrecognizedPropertyException(JsonParser jsonParser, String str, JsonLocation jsonLocation, Class cls, String str2, Collection collection) {
        super(jsonParser, str, jsonLocation, cls, str2, collection);
    }

    /* JADX INFO: renamed from: y */
    public static UnrecognizedPropertyException m64371y(JsonParser jsonParser, Object obj, String str, Collection collection) {
        Class<?> cls = obj instanceof Class ? (Class) obj : obj.getClass();
        UnrecognizedPropertyException unrecognizedPropertyException = new UnrecognizedPropertyException(jsonParser, String.format("Unrecognized field \"%s\" (class %s), not marked as ignorable", str, cls.getName()), jsonParser.mo62030q(), cls, str, collection);
        unrecognizedPropertyException.mo62990e(obj, str);
        return unrecognizedPropertyException;
    }
}
