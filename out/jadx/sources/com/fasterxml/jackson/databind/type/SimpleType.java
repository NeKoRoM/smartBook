package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;

/* JADX INFO: loaded from: classes3.dex */
public class SimpleType extends TypeBase {
    protected SimpleType(Class cls) {
        this(cls, TypeBindings.m65397j(), null, null);
    }

    protected SimpleType(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr) {
        this(cls, typeBindings, javaType, javaTypeArr, null, null, false);
    }

    protected SimpleType(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr, int i3, Object obj, Object obj2, boolean z2) {
        super(cls, typeBindings, javaType, javaTypeArr, i3, obj, obj2, z2);
    }

    protected SimpleType(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr, Object obj, Object obj2, boolean z2) {
        super(cls, typeBindings, javaType, javaTypeArr, 0, obj, obj2, z2);
    }

    /* JADX INFO: renamed from: d0 */
    public static SimpleType m65387d0(Class cls) {
        return new SimpleType(cls, null, null, null, null, null, false);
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
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContentType()");
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: U */
    public JavaType mo63116U(Object obj) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContenTypeHandler()");
    }

    @Override // com.fasterxml.jackson.databind.type.TypeBase
    /* JADX INFO: renamed from: c0 */
    protected String mo65345c0() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f70046b.getName());
        int iM65404q = this.f71443j.m65404q();
        if (iM65404q > 0 && m65389b0(iM65404q)) {
            sb.append('<');
            for (int i3 = 0; i3 < iM65404q; i3++) {
                JavaType javaTypeMo63122f = mo63122f(i3);
                if (i3 > 0) {
                    sb.append(',');
                }
                sb.append(javaTypeMo63122f.mo62773d());
            }
            sb.append('>');
        }
        return sb.toString();
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public SimpleType mo63117V(Object obj) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContenValueHandler()");
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        SimpleType simpleType = (SimpleType) obj;
        if (simpleType.f70046b != this.f70046b) {
            return false;
        }
        return this.f71443j.equals(simpleType.f71443j);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public SimpleType mo63119X() {
        return this.f70050g ? this : new SimpleType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f70048d, this.f70049f, true);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public SimpleType mo63120Y(Object obj) {
        return this.f70049f == obj ? this : new SimpleType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f70048d, obj, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public SimpleType mo63121Z(Object obj) {
        return obj == this.f70048d ? this : new SimpleType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, obj, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: n */
    public StringBuilder mo63128n(StringBuilder sb) {
        return TypeBase.m65388a0(this.f70046b, sb, true);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: p */
    public StringBuilder mo63130p(StringBuilder sb) {
        TypeBase.m65388a0(this.f70046b, sb, false);
        int iM65404q = this.f71443j.m65404q();
        if (iM65404q > 0) {
            sb.append('<');
            for (int i3 = 0; i3 < iM65404q; i3++) {
                sb = mo63122f(i3).mo63130p(sb);
            }
            sb.append('>');
        }
        sb.append(';');
        return sb;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    public String toString() {
        StringBuilder sb = new StringBuilder(40);
        sb.append("[simple type, class ");
        sb.append(mo65345c0());
        sb.append(']');
        return sb.toString();
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: x */
    public boolean mo63138x() {
        return false;
    }
}
