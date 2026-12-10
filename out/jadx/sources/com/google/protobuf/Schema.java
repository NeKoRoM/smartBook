package com.google.protobuf;

/* JADX INFO: loaded from: classes11.dex */
@CheckReturnValue
interface Schema<T> {
    /* JADX INFO: renamed from: a */
    void mo88537a(Object obj, Writer writer);

    /* JADX INFO: renamed from: b */
    void mo88538b(Object obj, byte[] bArr, int i3, int i4, ArrayDecoders.Registers registers);

    /* JADX INFO: renamed from: c */
    void mo88539c(Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite);

    boolean equals(Object obj, Object obj2);

    int getSerializedSize(Object obj);

    int hashCode(Object obj);

    boolean isInitialized(Object obj);

    void makeImmutable(Object obj);

    void mergeFrom(Object obj, Object obj2);

    Object newInstance();
}
