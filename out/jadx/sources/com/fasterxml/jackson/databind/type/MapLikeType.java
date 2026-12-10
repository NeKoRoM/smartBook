package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;

/* JADX INFO: loaded from: classes5.dex */
public class MapLikeType extends TypeBase {

    /* JADX INFO: renamed from: n */
    protected final JavaType f71432n;

    /* JADX INFO: renamed from: o */
    protected final JavaType f71433o;

    protected MapLikeType(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr, JavaType javaType2, JavaType javaType3, Object obj, Object obj2, boolean z2) {
        super(cls, typeBindings, javaType, javaTypeArr, javaType2.hashCode() ^ javaType3.hashCode(), obj, obj2, z2);
        this.f71432n = javaType2;
        this.f71433o = javaType3;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: F */
    public boolean mo63101F() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: L */
    public boolean mo63107L() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: R */
    public JavaType mo63113R(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr) {
        return new MapLikeType(cls, typeBindings, javaType, javaTypeArr, this.f71432n, this.f71433o, this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: T */
    public JavaType mo63115T(JavaType javaType) {
        return this.f71433o == javaType ? this : new MapLikeType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71432n, javaType, this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: W */
    public JavaType mo63118W(JavaType javaType) {
        JavaType javaTypeMo63118W;
        JavaType javaTypeMo63118W2;
        JavaType javaTypeMo63118W3 = super.mo63118W(javaType);
        JavaType javaTypeMo63132r = javaType.mo63132r();
        if ((javaTypeMo63118W3 instanceof MapLikeType) && javaTypeMo63132r != null && (javaTypeMo63118W2 = this.f71432n.mo63118W(javaTypeMo63132r)) != this.f71432n) {
            javaTypeMo63118W3 = ((MapLikeType) javaTypeMo63118W3).mo65359f0(javaTypeMo63118W2);
        }
        JavaType javaTypeMo63127m = javaType.mo63127m();
        return (javaTypeMo63127m == null || (javaTypeMo63118W = this.f71433o.mo63118W(javaTypeMo63127m)) == this.f71433o) ? javaTypeMo63118W3 : javaTypeMo63118W3.mo63115T(javaTypeMo63118W);
    }

    @Override // com.fasterxml.jackson.databind.type.TypeBase
    /* JADX INFO: renamed from: c0 */
    protected String mo65345c0() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f70046b.getName());
        if (this.f71432n != null && m65389b0(2)) {
            sb.append('<');
            sb.append(this.f71432n.mo62773d());
            sb.append(',');
            sb.append(this.f71433o.mo62773d());
            sb.append('>');
        }
        return sb.toString();
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public MapLikeType mo63116U(Object obj) {
        return new MapLikeType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71432n, this.f71433o.mo63120Y(obj), this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public MapLikeType mo63117V(Object obj) {
        return new MapLikeType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71432n, this.f71433o.mo63121Z(obj), this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        MapLikeType mapLikeType = (MapLikeType) obj;
        return this.f70046b == mapLikeType.f70046b && this.f71432n.equals(mapLikeType.f71432n) && this.f71433o.equals(mapLikeType.f71433o);
    }

    /* JADX INFO: renamed from: f0 */
    public MapLikeType mo65359f0(JavaType javaType) {
        return javaType == this.f71432n ? this : new MapLikeType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, javaType, this.f71433o, this.f70048d, this.f70049f, this.f70050g);
    }

    /* JADX INFO: renamed from: g0 */
    public MapLikeType mo65360g0(Object obj) {
        return new MapLikeType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71432n.mo63121Z(obj), this.f71433o, this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public MapLikeType mo63119X() {
        return this.f70050g ? this : new MapLikeType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71432n, this.f71433o.mo63119X(), this.f70048d, this.f70049f, true);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public MapLikeType mo63120Y(Object obj) {
        return new MapLikeType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71432n, this.f71433o, this.f70048d, obj, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public MapLikeType mo63121Z(Object obj) {
        return new MapLikeType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71432n, this.f71433o, obj, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: m */
    public JavaType mo63127m() {
        return this.f71433o;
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
        sb.append('<');
        this.f71432n.mo63130p(sb);
        this.f71433o.mo63130p(sb);
        sb.append(">;");
        return sb;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: r */
    public JavaType mo63132r() {
        return this.f71432n;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    public String toString() {
        return String.format("[map-like type; class %s, %s -> %s]", this.f70046b.getName(), this.f71432n, this.f71433o);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: z */
    public boolean mo63140z() {
        return super.mo63140z() || this.f71433o.mo63140z() || this.f71432n.mo63140z();
    }
}
