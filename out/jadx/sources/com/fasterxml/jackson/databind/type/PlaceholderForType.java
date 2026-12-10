package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;

/* JADX INFO: loaded from: classes8.dex */
public class PlaceholderForType extends TypeBase {

    /* JADX INFO: renamed from: n */
    protected final int f71434n;

    /* JADX INFO: renamed from: o */
    protected JavaType f71435o;

    public PlaceholderForType(int i3) {
        super(Object.class, TypeBindings.m65397j(), TypeFactory.m65410R(), null, 1, null, null, false);
        this.f71434n = i3;
    }

    /* JADX INFO: renamed from: d0 */
    private Object m65372d0() {
        throw new UnsupportedOperationException("Operation should not be attempted on " + getClass().getName());
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: F */
    public boolean mo63101F() {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: R */
    public JavaType mo63113R(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr) {
        return (JavaType) m65372d0();
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: T */
    public JavaType mo63115T(JavaType javaType) {
        return (JavaType) m65372d0();
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: U */
    public JavaType mo63116U(Object obj) {
        return (JavaType) m65372d0();
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: V */
    public JavaType mo63117V(Object obj) {
        return (JavaType) m65372d0();
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: X */
    public JavaType mo63119X() {
        return (JavaType) m65372d0();
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: Y */
    public JavaType mo63120Y(Object obj) {
        return (JavaType) m65372d0();
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: Z */
    public JavaType mo63121Z(Object obj) {
        return (JavaType) m65372d0();
    }

    @Override // com.fasterxml.jackson.databind.type.TypeBase
    /* JADX INFO: renamed from: c0 */
    protected String mo65345c0() {
        return toString();
    }

    /* JADX INFO: renamed from: e0 */
    public JavaType m65373e0() {
        return this.f71435o;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    public boolean equals(Object obj) {
        return obj == this;
    }

    /* JADX INFO: renamed from: f0 */
    public void m65374f0(JavaType javaType) {
        this.f71435o = javaType;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: n */
    public StringBuilder mo63128n(StringBuilder sb) {
        sb.append('$');
        sb.append(this.f71434n + 1);
        return sb;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: p */
    public StringBuilder mo63130p(StringBuilder sb) {
        return mo63128n(sb);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    public String toString() {
        return mo63128n(new StringBuilder()).toString();
    }
}
