package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes13.dex */
public final class MapType extends MapLikeType {
    private MapType(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr, JavaType javaType2, JavaType javaType3, Object obj, Object obj2, boolean z2) {
        super(cls, typeBindings, javaType, javaTypeArr, javaType2, javaType3, obj, obj2, z2);
    }

    /* JADX INFO: renamed from: l0 */
    public static MapType m65364l0(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr, JavaType javaType2, JavaType javaType3) {
        return new MapType(cls, typeBindings, javaType, javaTypeArr, javaType2, javaType3, null, null, false);
    }

    @Override // com.fasterxml.jackson.databind.type.MapLikeType, com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: R */
    public JavaType mo63113R(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr) {
        return new MapType(cls, typeBindings, javaType, javaTypeArr, this.f71432n, this.f71433o, this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.MapLikeType, com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: T */
    public JavaType mo63115T(JavaType javaType) {
        return this.f71433o == javaType ? this : new MapType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71432n, javaType, this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.MapLikeType
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public MapType mo63116U(Object obj) {
        return new MapType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71432n, this.f71433o.mo63120Y(obj), this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.MapLikeType
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public MapType mo63117V(Object obj) {
        return new MapType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71432n, this.f71433o.mo63121Z(obj), this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.MapLikeType
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public MapType mo65359f0(JavaType javaType) {
        return javaType == this.f71432n ? this : new MapType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, javaType, this.f71433o, this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.MapLikeType
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public MapType mo65360g0(Object obj) {
        return new MapType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71432n.mo63121Z(obj), this.f71433o, this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.MapLikeType
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public MapType mo63119X() {
        return this.f70050g ? this : new MapType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71432n.mo63119X(), this.f71433o.mo63119X(), this.f70048d, this.f70049f, true);
    }

    @Override // com.fasterxml.jackson.databind.type.MapLikeType
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public MapType mo63120Y(Object obj) {
        return new MapType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71432n, this.f71433o, this.f70048d, obj, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.MapLikeType
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public MapType mo63121Z(Object obj) {
        return new MapType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71432n, this.f71433o, obj, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.MapLikeType, com.fasterxml.jackson.databind.JavaType
    public String toString() {
        return "[map type; class " + this.f70046b.getName() + ", " + this.f71432n + " -> " + this.f71433o + C14170v8.i.f104248e;
    }
}
