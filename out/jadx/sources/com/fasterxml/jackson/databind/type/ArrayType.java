package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import com.json.C14170v8;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes7.dex */
public final class ArrayType extends TypeBase {

    /* JADX INFO: renamed from: n */
    protected final JavaType f71409n;

    /* JADX INFO: renamed from: o */
    protected final Object f71410o;

    protected ArrayType(JavaType javaType, TypeBindings typeBindings, Object obj, Object obj2, Object obj3, boolean z2) {
        super(obj.getClass(), typeBindings, null, null, javaType.hashCode(), obj2, obj3, z2);
        this.f71409n = javaType;
        this.f71410o = obj;
    }

    /* JADX INFO: renamed from: d0 */
    public static ArrayType m65331d0(JavaType javaType, TypeBindings typeBindings) {
        return m65332e0(javaType, typeBindings, null, null);
    }

    /* JADX INFO: renamed from: e0 */
    public static ArrayType m65332e0(JavaType javaType, TypeBindings typeBindings, Object obj, Object obj2) {
        return new ArrayType(javaType, typeBindings, Array.newInstance((Class<?>) javaType.m63133s(), 0), obj, obj2, false);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: B */
    public boolean mo63097B() {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: C */
    public boolean mo63098C() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: E */
    public boolean mo63100E() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: F */
    public boolean mo63101F() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: R */
    public JavaType mo63113R(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: T */
    public JavaType mo63115T(JavaType javaType) {
        return new ArrayType(javaType, this.f71443j, Array.newInstance((Class<?>) javaType.m63133s(), 0), this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == ArrayType.class) {
            return this.f71409n.equals(((ArrayType) obj).f71409n);
        }
        return false;
    }

    /* JADX INFO: renamed from: f0 */
    public Object[] m65333f0() {
        return (Object[]) this.f71410o;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public ArrayType mo63116U(Object obj) {
        return obj == this.f71409n.m63136v() ? this : new ArrayType(this.f71409n.mo63120Y(obj), this.f71443j, this.f71410o, this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public ArrayType mo63117V(Object obj) {
        return obj == this.f71409n.m63137w() ? this : new ArrayType(this.f71409n.mo63121Z(obj), this.f71443j, this.f71410o, this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public ArrayType mo63119X() {
        return this.f70050g ? this : new ArrayType(this.f71409n.mo63119X(), this.f71443j, this.f71410o, this.f70048d, this.f70049f, true);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public ArrayType mo63120Y(Object obj) {
        return obj == this.f70049f ? this : new ArrayType(this.f71409n, this.f71443j, this.f71410o, this.f70048d, obj, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public ArrayType mo63121Z(Object obj) {
        return obj == this.f70048d ? this : new ArrayType(this.f71409n, this.f71443j, this.f71410o, obj, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: m */
    public JavaType mo63127m() {
        return this.f71409n;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: n */
    public StringBuilder mo63128n(StringBuilder sb) {
        sb.append('[');
        return this.f71409n.mo63128n(sb);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: p */
    public StringBuilder mo63130p(StringBuilder sb) {
        sb.append('[');
        return this.f71409n.mo63130p(sb);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    public String toString() {
        return "[array type, component type: " + this.f71409n + C14170v8.i.f104248e;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: y */
    public boolean mo63139y() {
        return this.f71409n.mo63139y();
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: z */
    public boolean mo63140z() {
        return super.mo63140z() || this.f71409n.mo63140z();
    }
}
