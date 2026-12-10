package com.google.protobuf;

import com.google.protobuf.FieldSet.FieldDescriptorLite;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@CheckReturnValue
abstract class ExtensionSchema<T extends FieldSet.FieldDescriptorLite<T>> {
    ExtensionSchema() {
    }

    /* JADX INFO: renamed from: a */
    abstract int mo88316a(Map.Entry entry);

    /* JADX INFO: renamed from: b */
    abstract Object mo88317b(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i3);

    /* JADX INFO: renamed from: c */
    abstract FieldSet mo88318c(Object obj);

    /* JADX INFO: renamed from: d */
    abstract FieldSet mo88319d(Object obj);

    /* JADX INFO: renamed from: e */
    abstract boolean mo88320e(MessageLite messageLite);

    /* JADX INFO: renamed from: f */
    abstract void mo88321f(Object obj);

    /* JADX INFO: renamed from: g */
    abstract Object mo88322g(Object obj, Reader reader, Object obj2, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet, Object obj3, UnknownFieldSchema unknownFieldSchema);

    /* JADX INFO: renamed from: h */
    abstract void mo88323h(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet);

    /* JADX INFO: renamed from: i */
    abstract void mo88324i(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet);

    /* JADX INFO: renamed from: j */
    abstract void mo88325j(Writer writer, Map.Entry entry);
}
