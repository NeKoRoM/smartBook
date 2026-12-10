package com.fasterxml.jackson.databind.annotation;

import com.fasterxml.jackson.annotation.JacksonAnnotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes4.dex */
@JacksonAnnotation
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonPOJOBuilder {

    /* JADX INFO: loaded from: classes5.dex */
    public static class Value {

        /* JADX INFO: renamed from: a */
        public final String f70247a;

        /* JADX INFO: renamed from: b */
        public final String f70248b;

        public Value(JsonPOJOBuilder jsonPOJOBuilder) {
            this(jsonPOJOBuilder.buildMethodName(), jsonPOJOBuilder.withPrefix());
        }

        public Value(String str, String str2) {
            this.f70247a = str;
            this.f70248b = str2;
        }
    }

    String buildMethodName() default "build";

    String withPrefix() default "with";
}
