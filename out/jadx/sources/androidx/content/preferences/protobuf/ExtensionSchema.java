package androidx.content.preferences.protobuf;

import androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
abstract class ExtensionSchema<T extends FieldSet.FieldDescriptorLite<T>> {
    ExtensionSchema() {
    }

    /* JADX INFO: renamed from: a */
    abstract int mo29625a(Map.Entry entry);

    /* JADX INFO: renamed from: b */
    abstract Object mo29626b(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i3);

    /* JADX INFO: renamed from: c */
    abstract FieldSet mo29627c(Object obj);

    /* JADX INFO: renamed from: d */
    abstract FieldSet mo29628d(Object obj);

    /* JADX INFO: renamed from: e */
    abstract boolean mo29629e(MessageLite messageLite);

    /* JADX INFO: renamed from: f */
    abstract void mo29630f(Object obj);

    /* JADX INFO: renamed from: g */
    abstract Object mo29631g(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet, Object obj2, UnknownFieldSchema unknownFieldSchema);

    /* JADX INFO: renamed from: h */
    abstract void mo29632h(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet);

    /* JADX INFO: renamed from: i */
    abstract void mo29633i(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet);

    /* JADX INFO: renamed from: j */
    abstract void mo29634j(Writer writer, Map.Entry entry);
}
