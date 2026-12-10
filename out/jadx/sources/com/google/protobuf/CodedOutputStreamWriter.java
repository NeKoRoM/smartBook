package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
@CheckReturnValue
final class CodedOutputStreamWriter implements Writer {

    /* JADX INFO: renamed from: a */
    private final CodedOutputStream f93778a;

    /* JADX INFO: renamed from: com.google.protobuf.CodedOutputStreamWriter$1 */
    static /* synthetic */ class C124061 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f93779a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f93779a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93779a[WireFormat.FieldType.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93779a[WireFormat.FieldType.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93779a[WireFormat.FieldType.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f93779a[WireFormat.FieldType.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f93779a[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f93779a[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f93779a[WireFormat.FieldType.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f93779a[WireFormat.FieldType.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f93779a[WireFormat.FieldType.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f93779a[WireFormat.FieldType.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f93779a[WireFormat.FieldType.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private CodedOutputStreamWriter(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) Internal.checkNotNull(codedOutputStream, "output");
        this.f93778a = codedOutputStream2;
        codedOutputStream2.wrapper = this;
    }

    /* JADX INFO: renamed from: f */
    public static CodedOutputStreamWriter m88287f(CodedOutputStream codedOutputStream) {
        CodedOutputStreamWriter codedOutputStreamWriter = codedOutputStream.wrapper;
        return codedOutputStreamWriter != null ? codedOutputStreamWriter : new CodedOutputStreamWriter(codedOutputStream);
    }

    /* JADX INFO: renamed from: g */
    private void m88288g(int i3, boolean z2, Object obj, MapEntryLite.Metadata metadata) throws IOException {
        this.f93778a.writeTag(i3, 2);
        this.f93778a.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Boolean.valueOf(z2), obj));
        MapEntryLite.writeTo(this.f93778a, metadata, Boolean.valueOf(z2), obj);
    }

    /* JADX INFO: renamed from: h */
    private void m88289h(int i3, MapEntryLite.Metadata metadata, Map map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i4 = 0;
        while (it.hasNext()) {
            iArr[i4] = ((Integer) it.next()).intValue();
            i4++;
        }
        Arrays.sort(iArr);
        for (int i5 = 0; i5 < size; i5++) {
            int i6 = iArr[i5];
            Object obj = map.get(Integer.valueOf(i6));
            this.f93778a.writeTag(i3, 2);
            this.f93778a.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Integer.valueOf(i6), obj));
            MapEntryLite.writeTo(this.f93778a, metadata, Integer.valueOf(i6), obj);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m88290i(int i3, MapEntryLite.Metadata metadata, Map map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it = map.keySet().iterator();
        int i4 = 0;
        while (it.hasNext()) {
            jArr[i4] = ((Long) it.next()).longValue();
            i4++;
        }
        Arrays.sort(jArr);
        for (int i5 = 0; i5 < size; i5++) {
            long j3 = jArr[i5];
            Object obj = map.get(Long.valueOf(j3));
            this.f93778a.writeTag(i3, 2);
            this.f93778a.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Long.valueOf(j3), obj));
            MapEntryLite.writeTo(this.f93778a, metadata, Long.valueOf(j3), obj);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m88291j(int i3, MapEntryLite.Metadata metadata, Map map) throws IOException {
        switch (C124061.f93779a[metadata.f93884a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    m88288g(i3, false, obj, metadata);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    m88288g(i3, true, obj2, metadata);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                m88289h(i3, metadata, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                m88290i(i3, metadata, map);
                return;
            case 12:
                m88292k(i3, metadata, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + metadata.f93884a);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m88292k(int i3, MapEntryLite.Metadata metadata, Map map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator it = map.keySet().iterator();
        int i4 = 0;
        while (it.hasNext()) {
            strArr[i4] = (String) it.next();
            i4++;
        }
        Arrays.sort(strArr);
        for (int i5 = 0; i5 < size; i5++) {
            String str = strArr[i5];
            Object obj = map.get(str);
            this.f93778a.writeTag(i3, 2);
            this.f93778a.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, str, obj));
            MapEntryLite.writeTo(this.f93778a, metadata, str, obj);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m88293l(int i3, Object obj) throws IOException {
        if (obj instanceof String) {
            this.f93778a.writeString(i3, (String) obj);
        } else {
            this.f93778a.writeBytes(i3, (ByteString) obj);
        }
    }

    @Override // com.google.protobuf.Writer
    /* JADX INFO: renamed from: a */
    public void mo88097a(int i3, MapEntryLite.Metadata metadata, Map map) throws IOException {
        if (this.f93778a.isSerializationDeterministic()) {
            m88291j(i3, metadata, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f93778a.writeTag(i3, 2);
            this.f93778a.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, entry.getKey(), entry.getValue()));
            MapEntryLite.writeTo(this.f93778a, metadata, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.protobuf.Writer
    /* JADX INFO: renamed from: b */
    public void mo88098b(int i3, List list, Schema schema) throws IOException {
        for (int i4 = 0; i4 < list.size(); i4++) {
            mo88132e(i3, list.get(i4), schema);
        }
    }

    @Override // com.google.protobuf.Writer
    /* JADX INFO: renamed from: c */
    public void mo88131c(int i3, Object obj, Schema schema) throws IOException {
        this.f93778a.writeGroup(i3, (MessageLite) obj, schema);
    }

    @Override // com.google.protobuf.Writer
    /* JADX INFO: renamed from: d */
    public void mo88099d(int i3, List list, Schema schema) throws IOException {
        for (int i4 = 0; i4 < list.size(); i4++) {
            mo88131c(i3, list.get(i4), schema);
        }
    }

    @Override // com.google.protobuf.Writer
    /* JADX INFO: renamed from: e */
    public void mo88132e(int i3, Object obj, Schema schema) throws IOException {
        this.f93778a.writeMessage(i3, (MessageLite) obj, schema);
    }

    @Override // com.google.protobuf.Writer
    public Writer.FieldOrder fieldOrder() {
        return Writer.FieldOrder.ASCENDING;
    }

    @Override // com.google.protobuf.Writer
    public void writeBool(int i3, boolean z2) throws IOException {
        this.f93778a.writeBool(i3, z2);
    }

    @Override // com.google.protobuf.Writer
    public void writeBoolList(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f93778a.writeBool(i3, ((Boolean) list.get(i4)).booleanValue());
                i4++;
            }
            return;
        }
        this.f93778a.writeTag(i3, 2);
        int iComputeBoolSizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeBoolSizeNoTag += CodedOutputStream.computeBoolSizeNoTag(((Boolean) list.get(i5)).booleanValue());
        }
        this.f93778a.writeUInt32NoTag(iComputeBoolSizeNoTag);
        while (i4 < list.size()) {
            this.f93778a.writeBoolNoTag(((Boolean) list.get(i4)).booleanValue());
            i4++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeBytes(int i3, ByteString byteString) throws IOException {
        this.f93778a.writeBytes(i3, byteString);
    }

    @Override // com.google.protobuf.Writer
    public void writeBytesList(int i3, List list) throws IOException {
        for (int i4 = 0; i4 < list.size(); i4++) {
            this.f93778a.writeBytes(i3, (ByteString) list.get(i4));
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeDouble(int i3, double d3) throws IOException {
        this.f93778a.writeDouble(i3, d3);
    }

    @Override // com.google.protobuf.Writer
    public void writeDoubleList(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f93778a.writeDouble(i3, ((Double) list.get(i4)).doubleValue());
                i4++;
            }
            return;
        }
        this.f93778a.writeTag(i3, 2);
        int iComputeDoubleSizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeDoubleSizeNoTag += CodedOutputStream.computeDoubleSizeNoTag(((Double) list.get(i5)).doubleValue());
        }
        this.f93778a.writeUInt32NoTag(iComputeDoubleSizeNoTag);
        while (i4 < list.size()) {
            this.f93778a.writeDoubleNoTag(((Double) list.get(i4)).doubleValue());
            i4++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeEndGroup(int i3) throws IOException {
        this.f93778a.writeTag(i3, 4);
    }

    @Override // com.google.protobuf.Writer
    public void writeEnum(int i3, int i4) throws IOException {
        this.f93778a.writeEnum(i3, i4);
    }

    @Override // com.google.protobuf.Writer
    public void writeEnumList(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f93778a.writeEnum(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        this.f93778a.writeTag(i3, 2);
        int iComputeEnumSizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(((Integer) list.get(i5)).intValue());
        }
        this.f93778a.writeUInt32NoTag(iComputeEnumSizeNoTag);
        while (i4 < list.size()) {
            this.f93778a.writeEnumNoTag(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed32(int i3, int i4) throws IOException {
        this.f93778a.writeFixed32(i3, i4);
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed32List(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f93778a.writeFixed32(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        this.f93778a.writeTag(i3, 2);
        int iComputeFixed32SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeFixed32SizeNoTag += CodedOutputStream.computeFixed32SizeNoTag(((Integer) list.get(i5)).intValue());
        }
        this.f93778a.writeUInt32NoTag(iComputeFixed32SizeNoTag);
        while (i4 < list.size()) {
            this.f93778a.writeFixed32NoTag(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed64(int i3, long j3) throws IOException {
        this.f93778a.writeFixed64(i3, j3);
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed64List(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f93778a.writeFixed64(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        this.f93778a.writeTag(i3, 2);
        int iComputeFixed64SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeFixed64SizeNoTag += CodedOutputStream.computeFixed64SizeNoTag(((Long) list.get(i5)).longValue());
        }
        this.f93778a.writeUInt32NoTag(iComputeFixed64SizeNoTag);
        while (i4 < list.size()) {
            this.f93778a.writeFixed64NoTag(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeFloat(int i3, float f3) throws IOException {
        this.f93778a.writeFloat(i3, f3);
    }

    @Override // com.google.protobuf.Writer
    public void writeFloatList(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f93778a.writeFloat(i3, ((Float) list.get(i4)).floatValue());
                i4++;
            }
            return;
        }
        this.f93778a.writeTag(i3, 2);
        int iComputeFloatSizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeFloatSizeNoTag += CodedOutputStream.computeFloatSizeNoTag(((Float) list.get(i5)).floatValue());
        }
        this.f93778a.writeUInt32NoTag(iComputeFloatSizeNoTag);
        while (i4 < list.size()) {
            this.f93778a.writeFloatNoTag(((Float) list.get(i4)).floatValue());
            i4++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeInt32(int i3, int i4) throws IOException {
        this.f93778a.writeInt32(i3, i4);
    }

    @Override // com.google.protobuf.Writer
    public void writeInt32List(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f93778a.writeInt32(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        this.f93778a.writeTag(i3, 2);
        int iComputeInt32SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(((Integer) list.get(i5)).intValue());
        }
        this.f93778a.writeUInt32NoTag(iComputeInt32SizeNoTag);
        while (i4 < list.size()) {
            this.f93778a.writeInt32NoTag(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeInt64(int i3, long j3) throws IOException {
        this.f93778a.writeInt64(i3, j3);
    }

    @Override // com.google.protobuf.Writer
    public void writeInt64List(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f93778a.writeInt64(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        this.f93778a.writeTag(i3, 2);
        int iComputeInt64SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(((Long) list.get(i5)).longValue());
        }
        this.f93778a.writeUInt32NoTag(iComputeInt64SizeNoTag);
        while (i4 < list.size()) {
            this.f93778a.writeInt64NoTag(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeMessage(int i3, Object obj) throws IOException {
        this.f93778a.writeMessage(i3, (MessageLite) obj);
    }

    @Override // com.google.protobuf.Writer
    public final void writeMessageSetItem(int i3, Object obj) throws IOException {
        if (obj instanceof ByteString) {
            this.f93778a.writeRawMessageSetExtension(i3, (ByteString) obj);
        } else {
            this.f93778a.writeMessageSetExtension(i3, (MessageLite) obj);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed32(int i3, int i4) throws IOException {
        this.f93778a.writeSFixed32(i3, i4);
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed32List(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f93778a.writeSFixed32(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        this.f93778a.writeTag(i3, 2);
        int iComputeSFixed32SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeSFixed32SizeNoTag += CodedOutputStream.computeSFixed32SizeNoTag(((Integer) list.get(i5)).intValue());
        }
        this.f93778a.writeUInt32NoTag(iComputeSFixed32SizeNoTag);
        while (i4 < list.size()) {
            this.f93778a.writeSFixed32NoTag(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed64(int i3, long j3) throws IOException {
        this.f93778a.writeSFixed64(i3, j3);
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed64List(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f93778a.writeSFixed64(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        this.f93778a.writeTag(i3, 2);
        int iComputeSFixed64SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeSFixed64SizeNoTag += CodedOutputStream.computeSFixed64SizeNoTag(((Long) list.get(i5)).longValue());
        }
        this.f93778a.writeUInt32NoTag(iComputeSFixed64SizeNoTag);
        while (i4 < list.size()) {
            this.f93778a.writeSFixed64NoTag(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt32(int i3, int i4) throws IOException {
        this.f93778a.writeSInt32(i3, i4);
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt32List(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f93778a.writeSInt32(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        this.f93778a.writeTag(i3, 2);
        int iComputeSInt32SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(((Integer) list.get(i5)).intValue());
        }
        this.f93778a.writeUInt32NoTag(iComputeSInt32SizeNoTag);
        while (i4 < list.size()) {
            this.f93778a.writeSInt32NoTag(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt64(int i3, long j3) throws IOException {
        this.f93778a.writeSInt64(i3, j3);
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt64List(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f93778a.writeSInt64(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        this.f93778a.writeTag(i3, 2);
        int iComputeSInt64SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(((Long) list.get(i5)).longValue());
        }
        this.f93778a.writeUInt32NoTag(iComputeSInt64SizeNoTag);
        while (i4 < list.size()) {
            this.f93778a.writeSInt64NoTag(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeStartGroup(int i3) throws IOException {
        this.f93778a.writeTag(i3, 3);
    }

    @Override // com.google.protobuf.Writer
    public void writeString(int i3, String str) throws IOException {
        this.f93778a.writeString(i3, str);
    }

    @Override // com.google.protobuf.Writer
    public void writeStringList(int i3, List list) throws IOException {
        int i4 = 0;
        if (!(list instanceof LazyStringList)) {
            while (i4 < list.size()) {
                this.f93778a.writeString(i3, (String) list.get(i4));
                i4++;
            }
        } else {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i4 < list.size()) {
                m88293l(i3, lazyStringList.getRaw(i4));
                i4++;
            }
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt32(int i3, int i4) throws IOException {
        this.f93778a.writeUInt32(i3, i4);
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt32List(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f93778a.writeUInt32(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        this.f93778a.writeTag(i3, 2);
        int iComputeUInt32SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(((Integer) list.get(i5)).intValue());
        }
        this.f93778a.writeUInt32NoTag(iComputeUInt32SizeNoTag);
        while (i4 < list.size()) {
            this.f93778a.writeUInt32NoTag(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt64(int i3, long j3) throws IOException {
        this.f93778a.writeUInt64(i3, j3);
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt64List(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f93778a.writeUInt64(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        this.f93778a.writeTag(i3, 2);
        int iComputeUInt64SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(((Long) list.get(i5)).longValue());
        }
        this.f93778a.writeUInt32NoTag(iComputeUInt64SizeNoTag);
        while (i4 < list.size()) {
            this.f93778a.writeUInt64NoTag(((Long) list.get(i4)).longValue());
            i4++;
        }
    }
}
