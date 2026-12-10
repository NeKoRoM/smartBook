package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes10.dex */
public final class CollectionType extends CollectionLikeType {
    private CollectionType(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr, JavaType javaType2, Object obj, Object obj2, boolean z2) {
        super(cls, typeBindings, javaType, javaTypeArr, javaType2, obj, obj2, z2);
    }

    /* JADX INFO: renamed from: j0 */
    public static CollectionType m65351j0(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr, JavaType javaType2) {
        return new CollectionType(cls, typeBindings, javaType, javaTypeArr, javaType2, null, null, false);
    }

    @Override // com.fasterxml.jackson.databind.type.CollectionLikeType, com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: R */
    public JavaType mo63113R(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr) {
        return new CollectionType(cls, typeBindings, javaType, javaTypeArr, this.f71417n, this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.CollectionLikeType, com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: T */
    public JavaType mo63115T(JavaType javaType) {
        return this.f71417n == javaType ? this : new CollectionType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, javaType, this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.CollectionLikeType
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public CollectionType mo63116U(Object obj) {
        return new CollectionType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71417n.mo63120Y(obj), this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.CollectionLikeType
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public CollectionType mo63117V(Object obj) {
        return new CollectionType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71417n.mo63121Z(obj), this.f70048d, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.CollectionLikeType
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public CollectionType mo63119X() {
        return this.f70050g ? this : new CollectionType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71417n.mo63119X(), this.f70048d, this.f70049f, true);
    }

    @Override // com.fasterxml.jackson.databind.type.CollectionLikeType
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public CollectionType mo63120Y(Object obj) {
        return new CollectionType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71417n, this.f70048d, obj, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.CollectionLikeType
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public CollectionType mo63121Z(Object obj) {
        return new CollectionType(this.f70046b, this.f71443j, this.f71441h, this.f71442i, this.f71417n, obj, this.f70049f, this.f70050g);
    }

    @Override // com.fasterxml.jackson.databind.type.CollectionLikeType, com.fasterxml.jackson.databind.JavaType
    public String toString() {
        return "[collection type; class " + this.f70046b.getName() + ", contains " + this.f71417n + C14170v8.i.f104248e;
    }
}
