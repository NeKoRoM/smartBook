package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PolymorphicTypeValidator implements Serializable {

    /* JADX INFO: loaded from: classes13.dex */
    public static abstract class Base extends PolymorphicTypeValidator implements Serializable {
        @Override // com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator
        /* JADX INFO: renamed from: a */
        public Validity mo64762a(MapperConfig mapperConfig, JavaType javaType) {
            return Validity.INDETERMINATE;
        }

        @Override // com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator
        /* JADX INFO: renamed from: b */
        public Validity mo64763b(MapperConfig mapperConfig, JavaType javaType, String str) {
            return Validity.INDETERMINATE;
        }

        @Override // com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator
        /* JADX INFO: renamed from: c */
        public Validity mo64764c(MapperConfig mapperConfig, JavaType javaType, JavaType javaType2) {
            return Validity.INDETERMINATE;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public enum Validity {
        ALLOWED,
        DENIED,
        INDETERMINATE
    }

    /* JADX INFO: renamed from: a */
    public abstract Validity mo64762a(MapperConfig mapperConfig, JavaType javaType);

    /* JADX INFO: renamed from: b */
    public abstract Validity mo64763b(MapperConfig mapperConfig, JavaType javaType, String str);

    /* JADX INFO: renamed from: c */
    public abstract Validity mo64764c(MapperConfig mapperConfig, JavaType javaType, JavaType javaType2);
}
