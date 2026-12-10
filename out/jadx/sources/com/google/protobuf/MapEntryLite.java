package com.google.protobuf;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MapEntryLite<K, V> {
    private static final int KEY_FIELD_NUMBER = 1;
    private static final int VALUE_FIELD_NUMBER = 2;
    private final K key;
    private final Metadata<K, V> metadata;
    private final V value;

    /* JADX INFO: renamed from: com.google.protobuf.MapEntryLite$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C124371 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f93883a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f93883a = iArr;
            try {
                iArr[WireFormat.FieldType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93883a[WireFormat.FieldType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93883a[WireFormat.FieldType.GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static class Metadata<K, V> {

        /* JADX INFO: renamed from: a */
        public final WireFormat.FieldType f93884a;

        /* JADX INFO: renamed from: b */
        public final Object f93885b;

        /* JADX INFO: renamed from: c */
        public final WireFormat.FieldType f93886c;

        /* JADX INFO: renamed from: d */
        public final Object f93887d;

        public Metadata(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
            this.f93884a = fieldType;
            this.f93885b = obj;
            this.f93886c = fieldType2;
            this.f93887d = obj2;
        }
    }

    private MapEntryLite(Metadata<K, V> metadata, K k3, V v2) {
        this.metadata = metadata;
        this.key = k3;
        this.value = v2;
    }

    private MapEntryLite(WireFormat.FieldType fieldType, K k3, WireFormat.FieldType fieldType2, V v2) {
        this.metadata = new Metadata<>(fieldType, k3, fieldType2, v2);
        this.key = k3;
        this.value = v2;
    }

    static <K, V> int computeSerializedSize(Metadata<K, V> metadata, K k3, V v2) {
        return FieldSet.m88362e(metadata.f93884a, 1, k3) + FieldSet.m88362e(metadata.f93886c, 2, v2);
    }

    public static <K, V> MapEntryLite<K, V> newDefaultInstance(WireFormat.FieldType fieldType, K k3, WireFormat.FieldType fieldType2, V v2) {
        return new MapEntryLite<>(fieldType, k3, fieldType2, v2);
    }

    static <K, V> Map.Entry<K, V> parseEntry(CodedInputStream codedInputStream, Metadata<K, V> metadata, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        Object field = metadata.f93885b;
        Object field2 = metadata.f93887d;
        while (true) {
            int tag = codedInputStream.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == WireFormat.makeTag(1, metadata.f93884a.getWireType())) {
                field = parseField(codedInputStream, extensionRegistryLite, metadata.f93884a, field);
            } else if (tag == WireFormat.makeTag(2, metadata.f93886c.getWireType())) {
                field2 = parseField(codedInputStream, extensionRegistryLite, metadata.f93886c, field2);
            } else if (!codedInputStream.skipField(tag)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(field, field2);
    }

    static <T> T parseField(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, WireFormat.FieldType fieldType, T t2) throws IOException {
        int i3 = C124371.f93883a[fieldType.ordinal()];
        if (i3 == 1) {
            MessageLite.Builder builder = ((MessageLite) t2).toBuilder();
            codedInputStream.readMessage(builder, extensionRegistryLite);
            return (T) builder.buildPartial();
        }
        if (i3 == 2) {
            return (T) Integer.valueOf(codedInputStream.readEnum());
        }
        if (i3 != 3) {
            return (T) FieldSet.m88356C(codedInputStream, fieldType, true);
        }
        throw new RuntimeException("Groups are not allowed in maps.");
    }

    static <K, V> void writeTo(CodedOutputStream codedOutputStream, Metadata<K, V> metadata, K k3, V v2) throws IOException {
        FieldSet.m88358G(codedOutputStream, metadata.f93884a, 1, k3);
        FieldSet.m88358G(codedOutputStream, metadata.f93886c, 2, v2);
    }

    public int computeMessageSize(int i3, K k3, V v2) {
        return CodedOutputStream.computeTagSize(i3) + CodedOutputStream.computeLengthDelimitedFieldSize(computeSerializedSize(this.metadata, k3, v2));
    }

    public K getKey() {
        return this.key;
    }

    Metadata<K, V> getMetadata() {
        return this.metadata;
    }

    public V getValue() {
        return this.value;
    }

    public Map.Entry<K, V> parseEntry(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return parseEntry(byteString.newCodedInput(), this.metadata, extensionRegistryLite);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void parseInto(MapFieldLite<K, V> mapFieldLite, CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
        Metadata<K, V> metadata = this.metadata;
        Object field = metadata.f93885b;
        Object field2 = metadata.f93887d;
        while (true) {
            int tag = codedInputStream.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == WireFormat.makeTag(1, this.metadata.f93884a.getWireType())) {
                field = parseField(codedInputStream, extensionRegistryLite, this.metadata.f93884a, field);
            } else if (tag == WireFormat.makeTag(2, this.metadata.f93886c.getWireType())) {
                field2 = parseField(codedInputStream, extensionRegistryLite, this.metadata.f93886c, field2);
            } else if (!codedInputStream.skipField(tag)) {
                break;
            }
        }
        codedInputStream.checkLastTagWas(0);
        codedInputStream.popLimit(iPushLimit);
        mapFieldLite.put(field, field2);
    }

    public void serializeTo(CodedOutputStream codedOutputStream, int i3, K k3, V v2) throws IOException {
        codedOutputStream.writeTag(i3, 2);
        codedOutputStream.writeUInt32NoTag(computeSerializedSize(this.metadata, k3, v2));
        writeTo(codedOutputStream, this.metadata, k3, v2);
    }
}
