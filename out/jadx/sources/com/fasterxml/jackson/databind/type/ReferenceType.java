package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public class ReferenceType extends SimpleType {

    /* JADX INFO: renamed from: n */
    protected final JavaType f71436n;

    /* JADX INFO: renamed from: o */
    protected final JavaType f71437o;

    protected ReferenceType(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr, JavaType javaType2, JavaType javaType3, Object obj, Object obj2, boolean z2) {
        super(cls, typeBindings, javaType, javaTypeArr, Objects.hashCode(javaType2), obj, obj2, z2);
        this.f71436n = javaType2;
        this.f71437o = javaType3 == null ? this : javaType3;
    }

    /* JADX INFO: renamed from: j0 */
    public static ReferenceType m65375j0(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr, JavaType javaType2) {
        return new ReferenceType(cls, typeBindings, javaType, javaTypeArr, javaType2, null, null, null, false);
    }

    @Override // com.fasterxml.jackson.databind.type.SimpleType, com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: R */
    public JavaType mo63113R(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr) {
        return new ReferenceType(cls, this.f71443j, javaType, javaTypeArr, this.f71436n, this.f71437o, this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.SimpleType, com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: T */
    public JavaType mo63115T(JavaType javaType) {
        return this.f71436n == javaType ? this : new ReferenceType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, javaType, this.f71437o, this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.core.type.ResolvedType
    /* JADX INFO: renamed from: c */
    public boolean mo62772c() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.type.SimpleType, com.fasterxml.jackson.databind.type.TypeBase
    /* JADX INFO: renamed from: c0 */
    protected String mo65345c0() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f70046b.getName());
        if (this.f71436n != null && m65389b0(1)) {
            sb.append('<');
            sb.append(this.f71436n.mo62773d());
            sb.append('>');
        }
        return sb.toString();
    }

    @Override // com.fasterxml.jackson.databind.type.SimpleType, com.fasterxml.jackson.databind.JavaType
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        ReferenceType referenceType = (ReferenceType) obj;
        if (referenceType.f70046b != this.f70046b) {
            return false;
        }
        return this.f71436n.equals(referenceType.f71436n);
    }

    @Override // com.fasterxml.jackson.databind.type.SimpleType, com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public ReferenceType mo63116U(Object obj) {
        return obj == this.f71436n.m63136v() ? this : new ReferenceType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71436n.mo63120Y(obj), this.f71437o, this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.SimpleType
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public ReferenceType mo63117V(Object obj) {
        if (obj == this.f71436n.m63137w()) {
            return this;
        }
        return new ReferenceType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71436n.mo63121Z(obj), this.f71437o, this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: m */
    public JavaType mo63127m() {
        return this.f71436n;
    }

    @Override // com.fasterxml.jackson.databind.type.SimpleType
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public ReferenceType mo63119X() {
        return this.f70050g ? this : new ReferenceType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71436n.mo63119X(), this.f71437o, this.f70048d, this.f70049f, true);
    }

    @Override // com.fasterxml.jackson.databind.type.SimpleType, com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: n */
    public StringBuilder mo63128n(StringBuilder sb) {
        return TypeBase.m65388a0(this.f70046b, sb, true);
    }

    @Override // com.fasterxml.jackson.databind.type.SimpleType
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public ReferenceType mo63120Y(Object obj) {
        return obj == this.f70049f ? this : new ReferenceType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71436n, this.f71437o, this.f70048d, obj, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.SimpleType
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public ReferenceType mo63121Z(Object obj) {
        return obj == this.f70048d ? this : new ReferenceType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71436n, this.f71437o, obj, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.SimpleType, com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: p */
    public StringBuilder mo63130p(StringBuilder sb) {
        TypeBase.m65388a0(this.f70046b, sb, false);
        sb.append('<');
        StringBuilder sbMo63130p = this.f71436n.mo63130p(sb);
        sbMo63130p.append(">;");
        return sbMo63130p;
    }

    @Override // com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.core.type.ResolvedType
    /* JADX INFO: renamed from: t */
    public JavaType mo62771b() {
        return this.f71436n;
    }

    @Override // com.fasterxml.jackson.databind.type.SimpleType, com.fasterxml.jackson.databind.JavaType
    public String toString() {
        StringBuilder sb = new StringBuilder(40);
        sb.append("[reference type, class ");
        sb.append(mo65345c0());
        sb.append('<');
        sb.append(this.f71436n);
        sb.append('>');
        sb.append(']');
        return sb.toString();
    }

    @Override // com.fasterxml.jackson.databind.type.SimpleType, com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: x */
    public boolean mo63138x() {
        return true;
    }
}
