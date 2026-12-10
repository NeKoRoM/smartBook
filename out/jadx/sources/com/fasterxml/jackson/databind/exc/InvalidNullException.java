package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.util.ClassUtil;

/* JADX INFO: loaded from: classes12.dex */
public class InvalidNullException extends MismatchedInputException {

    /* JADX INFO: renamed from: g */
    protected final PropertyName f70776g;

    protected InvalidNullException(DeserializationContext deserializationContext, String str, PropertyName propertyName) {
        super(deserializationContext.m63059Y(), str);
        this.f70776g = propertyName;
    }

    /* JADX INFO: renamed from: y */
    public static InvalidNullException m64366y(DeserializationContext deserializationContext, PropertyName propertyName, JavaType javaType) {
        InvalidNullException invalidNullException = new InvalidNullException(deserializationContext, String.format("Invalid `null` value encountered for property %s", ClassUtil.m65513c0(propertyName, "<UNKNOWN>")), propertyName);
        if (javaType != null) {
            invalidNullException.m64370x(javaType);
        }
        return invalidNullException;
    }
}
