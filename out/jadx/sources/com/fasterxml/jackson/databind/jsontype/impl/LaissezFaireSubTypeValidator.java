package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator;

/* JADX INFO: loaded from: classes13.dex */
public final class LaissezFaireSubTypeValidator extends PolymorphicTypeValidator.Base {

    /* JADX INFO: renamed from: b */
    public static final LaissezFaireSubTypeValidator f71060b = new LaissezFaireSubTypeValidator();

    @Override // com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator.Base, com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator
    /* JADX INFO: renamed from: a */
    public PolymorphicTypeValidator.Validity mo64762a(MapperConfig mapperConfig, JavaType javaType) {
        return PolymorphicTypeValidator.Validity.INDETERMINATE;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator.Base, com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator
    /* JADX INFO: renamed from: b */
    public PolymorphicTypeValidator.Validity mo64763b(MapperConfig mapperConfig, JavaType javaType, String str) {
        return PolymorphicTypeValidator.Validity.ALLOWED;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator.Base, com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator
    /* JADX INFO: renamed from: c */
    public PolymorphicTypeValidator.Validity mo64764c(MapperConfig mapperConfig, JavaType javaType, JavaType javaType2) {
        return PolymorphicTypeValidator.Validity.ALLOWED;
    }
}
