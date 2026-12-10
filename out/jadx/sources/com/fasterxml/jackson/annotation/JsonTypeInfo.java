package com.fasterxml.jackson.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes9.dex */
@JacksonAnnotation
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonTypeInfo {

    /* JADX INFO: renamed from: com.fasterxml.jackson.annotation.JsonTypeInfo$As */
    /* JADX INFO: loaded from: classes12.dex */
    public enum EnumC9477As {
        PROPERTY,
        WRAPPER_OBJECT,
        WRAPPER_ARRAY,
        EXTERNAL_PROPERTY,
        EXISTING_PROPERTY
    }

    /* JADX INFO: renamed from: com.fasterxml.jackson.annotation.JsonTypeInfo$Id */
    /* JADX INFO: loaded from: classes4.dex */
    public enum EnumC9478Id {
        NONE(null),
        CLASS("@class"),
        MINIMAL_CLASS("@c"),
        NAME("@type"),
        DEDUCTION(null),
        CUSTOM(null);


        /* JADX INFO: renamed from: b */
        private final String f69330b;

        EnumC9478Id(String str) {
            this.f69330b = str;
        }

        /* JADX INFO: renamed from: a */
        public String m61822a() {
            return this.f69330b;
        }
    }

    @Deprecated
    public static abstract class None {
    }

    Class defaultImpl() default JsonTypeInfo.class;

    EnumC9477As include() default EnumC9477As.PROPERTY;

    String property() default "";

    EnumC9478Id use();

    boolean visible() default false;
}
