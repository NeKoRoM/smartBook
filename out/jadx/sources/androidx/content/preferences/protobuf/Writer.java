package androidx.content.preferences.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
interface Writer {

    /* JADX INFO: loaded from: classes11.dex */
    public enum FieldOrder {
        ASCENDING,
        DESCENDING
    }

    /* JADX INFO: renamed from: a */
    void mo29245a(int i3, ByteString byteString);

    /* JADX INFO: renamed from: b */
    void mo29246b(int i3, Object obj, Schema schema);

    /* JADX INFO: renamed from: c */
    void mo29211c(int i3, MapEntryLite.Metadata metadata, Map map);

    /* JADX INFO: renamed from: d */
    void mo29212d(int i3, List list, Schema schema);

    /* JADX INFO: renamed from: e */
    void mo29249e(int i3, Object obj, Schema schema);

    /* JADX INFO: renamed from: f */
    void mo29213f(int i3, List list, Schema schema);

    FieldOrder fieldOrder();

    void writeBool(int i3, boolean z2);

    void writeBoolList(int i3, List list, boolean z2);

    void writeBytesList(int i3, List list);

    void writeDouble(int i3, double d3);

    void writeDoubleList(int i3, List list, boolean z2);

    void writeEndGroup(int i3);

    void writeEnum(int i3, int i4);

    void writeEnumList(int i3, List list, boolean z2);

    void writeFixed32(int i3, int i4);

    void writeFixed32List(int i3, List list, boolean z2);

    void writeFixed64(int i3, long j3);

    void writeFixed64List(int i3, List list, boolean z2);

    void writeFloat(int i3, float f3);

    void writeFloatList(int i3, List list, boolean z2);

    void writeInt32(int i3, int i4);

    void writeInt32List(int i3, List list, boolean z2);

    void writeInt64(int i3, long j3);

    void writeInt64List(int i3, List list, boolean z2);

    void writeMessage(int i3, Object obj);

    void writeMessageSetItem(int i3, Object obj);

    void writeSFixed32(int i3, int i4);

    void writeSFixed32List(int i3, List list, boolean z2);

    void writeSFixed64(int i3, long j3);

    void writeSFixed64List(int i3, List list, boolean z2);

    void writeSInt32(int i3, int i4);

    void writeSInt32List(int i3, List list, boolean z2);

    void writeSInt64(int i3, long j3);

    void writeSInt64List(int i3, List list, boolean z2);

    void writeStartGroup(int i3);

    void writeString(int i3, String str);

    void writeStringList(int i3, List list);

    void writeUInt32(int i3, int i4);

    void writeUInt32List(int i3, List list, boolean z2);

    void writeUInt64(int i3, long j3);

    void writeUInt64List(int i3, List list, boolean z2);
}
