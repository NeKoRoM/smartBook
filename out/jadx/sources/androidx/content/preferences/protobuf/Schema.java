package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes9.dex */
interface Schema<T> {
    /* JADX INFO: renamed from: a */
    void mo29919a(Object obj, Writer writer);

    /* JADX INFO: renamed from: b */
    void mo29920b(Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite);

    boolean equals(Object obj, Object obj2);

    int getSerializedSize(Object obj);

    int hashCode(Object obj);

    boolean isInitialized(Object obj);

    void makeImmutable(Object obj);

    void mergeFrom(Object obj, Object obj2);

    Object newInstance();
}
