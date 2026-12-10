package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;

/* JADX INFO: loaded from: classes2.dex */
public class ResolvedRecursiveType extends TypeBase {

    /* JADX INFO: renamed from: n */
    protected JavaType f71438n;

    public ResolvedRecursiveType(Class cls, TypeBindings typeBindings) {
        super(cls, typeBindings, null, null, 0, null, null, false);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: F */
    public boolean mo63101F() {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: R */
    public JavaType mo63113R(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: T */
    public JavaType mo63115T(JavaType javaType) {
        return this;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: U */
    public JavaType mo63116U(Object obj) {
        return this;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: V */
    public JavaType mo63117V(Object obj) {
        return this;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: X */
    public JavaType mo63119X() {
        return this;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: Y */
    public JavaType mo63120Y(Object obj) {
        return this;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: Z */
    public JavaType mo63121Z(Object obj) {
        return this;
    }

    /* JADX INFO: renamed from: d0 */
    public JavaType m65385d0() {
        return this.f71438n;
    }

    /* JADX INFO: renamed from: e0 */
    public void m65386e0(JavaType javaType) {
        if (this.f71438n == null) {
            this.f71438n = javaType;
            return;
        }
        throw new IllegalStateException("Trying to re-set self reference; old value = " + this.f71438n + ", new = " + javaType);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // com.fasterxml.jackson.databind.type.TypeBase, com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: k */
    public TypeBindings mo63126k() {
        JavaType javaType = this.f71438n;
        return javaType != null ? javaType.mo63126k() : super.mo63126k();
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: n */
    public StringBuilder mo63128n(StringBuilder sb) {
        JavaType javaType = this.f71438n;
        return javaType != null ? javaType.mo63128n(sb) : sb;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: p */
    public StringBuilder mo63130p(StringBuilder sb) {
        JavaType javaType = this.f71438n;
        if (javaType != null) {
            return javaType.mo63128n(sb);
        }
        sb.append("?");
        return sb;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    public String toString() {
        StringBuilder sb = new StringBuilder(40);
        sb.append("[recursive type; ");
        JavaType javaType = this.f71438n;
        if (javaType == null) {
            sb.append("UNRESOLVED");
        } else {
            sb.append(javaType.m63133s().getName());
        }
        return sb.toString();
    }

    @Override // com.fasterxml.jackson.databind.type.TypeBase, com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: u */
    public JavaType mo63135u() {
        JavaType javaType = this.f71438n;
        return javaType != null ? javaType.mo63135u() : super.mo63135u();
    }
}
