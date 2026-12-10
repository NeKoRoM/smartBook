package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeBindings;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes10.dex */
public interface TypeResolutionContext {

    /* JADX INFO: loaded from: classes14.dex */
    public static class Basic implements TypeResolutionContext {

        /* JADX INFO: renamed from: b */
        private final TypeFactory f70977b;

        /* JADX INFO: renamed from: c */
        private final TypeBindings f70978c;

        public Basic(TypeFactory typeFactory, TypeBindings typeBindings) {
            this.f70977b = typeFactory;
            this.f70978c = typeBindings;
        }

        @Override // com.fasterxml.jackson.databind.introspect.TypeResolutionContext
        /* JADX INFO: renamed from: a */
        public JavaType mo64422a(Type type) {
            return this.f70977b.m65431P(type, this.f70978c);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class Empty implements TypeResolutionContext {

        /* JADX INFO: renamed from: b */
        private final TypeFactory f70979b;

        @Override // com.fasterxml.jackson.databind.introspect.TypeResolutionContext
        /* JADX INFO: renamed from: a */
        public JavaType mo64422a(Type type) {
            return this.f70979b.m65427K(type);
        }
    }

    /* JADX INFO: renamed from: a */
    JavaType mo64422a(Type type);
}
