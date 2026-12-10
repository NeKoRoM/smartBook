package androidx.content.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class MessageSetSchema<T> implements Schema<T> {

    /* JADX INFO: renamed from: a */
    private final MessageLite f36992a;

    /* JADX INFO: renamed from: b */
    private final UnknownFieldSchema f36993b;

    /* JADX INFO: renamed from: c */
    private final boolean f36994c;

    /* JADX INFO: renamed from: d */
    private final ExtensionSchema f36995d;

    private MessageSetSchema(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MessageLite messageLite) {
        this.f36993b = unknownFieldSchema;
        this.f36994c = extensionSchema.mo29629e(messageLite);
        this.f36995d = extensionSchema;
        this.f36992a = messageLite;
    }

    /* JADX INFO: renamed from: c */
    private int m29921c(UnknownFieldSchema unknownFieldSchema, Object obj) {
        return unknownFieldSchema.mo30069i(unknownFieldSchema.mo30067g(obj));
    }

    /* JADX INFO: renamed from: d */
    private void m29922d(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite) {
        Object objMo30066f = unknownFieldSchema.mo30066f(obj);
        FieldSet fieldSetMo29628d = extensionSchema.mo29628d(obj);
        while (reader.getFieldNumber() != Integer.MAX_VALUE) {
            try {
                if (!m29924f(reader, extensionRegistryLite, extensionSchema, fieldSetMo29628d, unknownFieldSchema, objMo30066f)) {
                    return;
                }
            } finally {
                unknownFieldSchema.mo30075o(obj, objMo30066f);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    static MessageSetSchema m29923e(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MessageLite messageLite) {
        return new MessageSetSchema(unknownFieldSchema, extensionSchema, messageLite);
    }

    /* JADX INFO: renamed from: f */
    private boolean m29924f(Reader reader, ExtensionRegistryLite extensionRegistryLite, ExtensionSchema extensionSchema, FieldSet fieldSet, UnknownFieldSchema unknownFieldSchema, Object obj) throws InvalidProtocolBufferException {
        int tag = reader.getTag();
        if (tag != WireFormat.f37138a) {
            if (WireFormat.m30262b(tag) != 2) {
                return reader.skipField();
            }
            Object objMo29626b = extensionSchema.mo29626b(extensionRegistryLite, this.f36992a, WireFormat.m30261a(tag));
            if (objMo29626b == null) {
                return unknownFieldSchema.m30073m(obj, reader);
            }
            extensionSchema.mo29632h(reader, objMo29626b, extensionRegistryLite, fieldSet);
            return true;
        }
        Object objMo29626b2 = null;
        ByteString bytes = null;
        int uInt32 = 0;
        while (reader.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = reader.getTag();
            if (tag2 == WireFormat.f37140c) {
                uInt32 = reader.readUInt32();
                objMo29626b2 = extensionSchema.mo29626b(extensionRegistryLite, this.f36992a, uInt32);
            } else if (tag2 == WireFormat.f37141d) {
                if (objMo29626b2 != null) {
                    extensionSchema.mo29632h(reader, objMo29626b2, extensionRegistryLite, fieldSet);
                } else {
                    bytes = reader.readBytes();
                }
            } else if (!reader.skipField()) {
                break;
            }
        }
        if (reader.getTag() != WireFormat.f37139b) {
            throw InvalidProtocolBufferException.m29762a();
        }
        if (bytes != null) {
            if (objMo29626b2 != null) {
                extensionSchema.mo29633i(bytes, objMo29626b2, extensionRegistryLite, fieldSet);
            } else {
                unknownFieldSchema.mo30064d(obj, uInt32, bytes);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    private void m29925g(UnknownFieldSchema unknownFieldSchema, Object obj, Writer writer) {
        unknownFieldSchema.mo30079s(unknownFieldSchema.mo30067g(obj), writer);
    }

    @Override // androidx.content.preferences.protobuf.Schema
    /* JADX INFO: renamed from: a */
    public void mo29919a(Object obj, Writer writer) {
        Iterator itM29679r = this.f36995d.mo29627c(obj).m29679r();
        while (itM29679r.hasNext()) {
            Map.Entry entry = (Map.Entry) itM29679r.next();
            FieldSet.FieldDescriptorLite fieldDescriptorLite = (FieldSet.FieldDescriptorLite) entry.getKey();
            if (fieldDescriptorLite.getLiteJavaType() != WireFormat.JavaType.MESSAGE || fieldDescriptorLite.isRepeated() || fieldDescriptorLite.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof LazyField.LazyEntry) {
                writer.writeMessageSetItem(fieldDescriptorLite.getNumber(), ((LazyField.LazyEntry) entry).m29777a().m29783e());
            } else {
                writer.writeMessageSetItem(fieldDescriptorLite.getNumber(), entry.getValue());
            }
        }
        m29925g(this.f36993b, obj, writer);
    }

    @Override // androidx.content.preferences.protobuf.Schema
    /* JADX INFO: renamed from: b */
    public void mo29920b(Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite) {
        m29922d(this.f36993b, this.f36995d, obj, reader, extensionRegistryLite);
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public boolean equals(Object obj, Object obj2) {
        if (!this.f36993b.mo30067g(obj).equals(this.f36993b.mo30067g(obj2))) {
            return false;
        }
        if (this.f36994c) {
            return this.f36995d.mo29627c(obj).equals(this.f36995d.mo29627c(obj2));
        }
        return true;
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public int getSerializedSize(Object obj) {
        int iM29921c = m29921c(this.f36993b, obj);
        return this.f36994c ? iM29921c + this.f36995d.mo29627c(obj).m29674i() : iM29921c;
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public int hashCode(Object obj) {
        int iHashCode = this.f36993b.mo30067g(obj).hashCode();
        return this.f36994c ? (iHashCode * 53) + this.f36995d.mo29627c(obj).hashCode() : iHashCode;
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public final boolean isInitialized(Object obj) {
        return this.f36995d.mo29627c(obj).m29678o();
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public void makeImmutable(Object obj) {
        this.f36993b.mo30070j(obj);
        this.f36995d.mo29630f(obj);
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public void mergeFrom(Object obj, Object obj2) {
        SchemaUtil.m29966G(this.f36993b, obj, obj2);
        if (this.f36994c) {
            SchemaUtil.m29964E(this.f36995d, obj, obj2);
        }
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public Object newInstance() {
        return this.f36992a.newBuilderForType().buildPartial();
    }
}
