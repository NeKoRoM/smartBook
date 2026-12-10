package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import java.beans.ConstructorProperties;
import java.beans.Transient;

/* JADX INFO: loaded from: classes10.dex */
public class Java7SupportImpl extends Java7Support {
    @Override // com.fasterxml.jackson.databind.ext.Java7Support
    /* JADX INFO: renamed from: a */
    public PropertyName mo64389a(AnnotatedParameter annotatedParameter) {
        ConstructorProperties constructorPropertiesMo64413c;
        AnnotatedWithParams annotatedWithParamsM64500s = annotatedParameter.m64500s();
        if (annotatedWithParamsM64500s == null || (constructorPropertiesMo64413c = annotatedWithParamsM64500s.mo64413c(ConstructorProperties.class)) == null) {
            return null;
        }
        String[] strArrValue = constructorPropertiesMo64413c.value();
        int iM64499r = annotatedParameter.m64499r();
        if (iM64499r < strArrValue.length) {
            return PropertyName.m63329a(strArrValue[iM64499r]);
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.ext.Java7Support
    /* JADX INFO: renamed from: b */
    public Boolean mo64390b(Annotated annotated) {
        Transient transientMo64413c = annotated.mo64413c(Transient.class);
        if (transientMo64413c != null) {
            return Boolean.valueOf(transientMo64413c.value());
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.ext.Java7Support
    /* JADX INFO: renamed from: c */
    public Boolean mo64391c(Annotated annotated) {
        if (annotated.mo64413c(ConstructorProperties.class) != null) {
            return Boolean.TRUE;
        }
        return null;
    }
}
