package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
final class CodedOutputStreamWriter implements Writer {
    private final CodedOutputStream output;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter$1 */
    static /* synthetic */ class C116301 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private CodedOutputStreamWriter(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) Internal.checkNotNull(codedOutputStream, "output");
        this.output = codedOutputStream2;
        codedOutputStream2.wrapper = this;
    }

    public static CodedOutputStreamWriter forCodedOutput(CodedOutputStream codedOutputStream) {
        CodedOutputStreamWriter codedOutputStreamWriter = codedOutputStream.wrapper;
        return codedOutputStreamWriter != null ? codedOutputStreamWriter : new CodedOutputStreamWriter(codedOutputStream);
    }

    private <V> void writeDeterministicBooleanMapEntry(int i3, boolean z2, V v2, MapEntryLite.Metadata<Boolean, V> metadata) throws IOException {
        this.output.writeTag(i3, 2);
        this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Boolean.valueOf(z2), v2));
        MapEntryLite.writeTo(this.output, metadata, Boolean.valueOf(z2), v2);
    }

    private <V> void writeDeterministicIntegerMap(int i3, MapEntryLite.Metadata<Integer, V> metadata, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i4 = 0;
        while (it.hasNext()) {
            iArr[i4] = it.next().intValue();
            i4++;
        }
        Arrays.sort(iArr);
        for (int i5 = 0; i5 < size; i5++) {
            int i6 = iArr[i5];
            V v2 = map.get(Integer.valueOf(i6));
            this.output.writeTag(i3, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Integer.valueOf(i6), v2));
            MapEntryLite.writeTo(this.output, metadata, Integer.valueOf(i6), v2);
        }
    }

    private <V> void writeDeterministicLongMap(int i3, MapEntryLite.Metadata<Long, V> metadata, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i4 = 0;
        while (it.hasNext()) {
            jArr[i4] = it.next().longValue();
            i4++;
        }
        Arrays.sort(jArr);
        for (int i5 = 0; i5 < size; i5++) {
            long j3 = jArr[i5];
            V v2 = map.get(Long.valueOf(j3));
            this.output.writeTag(i3, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Long.valueOf(j3), v2));
            MapEntryLite.writeTo(this.output, metadata, Long.valueOf(j3), v2);
        }
    }

    private <K, V> void writeDeterministicMap(int i3, MapEntryLite.Metadata<K, V> metadata, Map<K, V> map) throws IOException {
        switch (C116301.$SwitchMap$com$google$protobuf$WireFormat$FieldType[metadata.keyType.ordinal()]) {
            case 1:
                V v2 = map.get(Boolean.FALSE);
                if (v2 != null) {
                    writeDeterministicBooleanMapEntry(i3, false, v2, metadata);
                }
                V v3 = map.get(Boolean.TRUE);
                if (v3 != null) {
                    writeDeterministicBooleanMapEntry(i3, true, v3, metadata);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                writeDeterministicIntegerMap(i3, metadata, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                writeDeterministicLongMap(i3, metadata, map);
                return;
            case 12:
                writeDeterministicStringMap(i3, metadata, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + metadata.keyType);
        }
    }

    private <V> void writeDeterministicStringMap(int i3, MapEntryLite.Metadata<String, V> metadata, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i4 = 0;
        while (it.hasNext()) {
            strArr[i4] = it.next();
            i4++;
        }
        Arrays.sort(strArr);
        for (int i5 = 0; i5 < size; i5++) {
            String str = strArr[i5];
            V v2 = map.get(str);
            this.output.writeTag(i3, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, str, v2));
            MapEntryLite.writeTo(this.output, metadata, str, v2);
        }
    }

    private void writeLazyString(int i3, Object obj) throws IOException {
        if (obj instanceof String) {
            this.output.writeString(i3, (String) obj);
        } else {
            this.output.writeBytes(i3, (ByteString) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public Writer.FieldOrder fieldOrder() {
        return Writer.FieldOrder.ASCENDING;
    }

    public int getTotalBytesWritten() {
        return this.output.getTotalBytesWritten();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeBool(int i3, boolean z2) throws IOException {
        this.output.writeBool(i3, z2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeBoolList(int i3, List<Boolean> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.output.writeBool(i3, list.get(i4).booleanValue());
                i4++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeBoolSizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeBoolSizeNoTag += CodedOutputStream.computeBoolSizeNoTag(list.get(i5).booleanValue());
        }
        this.output.writeUInt32NoTag(iComputeBoolSizeNoTag);
        while (i4 < list.size()) {
            this.output.writeBoolNoTag(list.get(i4).booleanValue());
            i4++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeBytes(int i3, ByteString byteString) throws IOException {
        this.output.writeBytes(i3, byteString);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeBytesList(int i3, List<ByteString> list) throws IOException {
        for (int i4 = 0; i4 < list.size(); i4++) {
            this.output.writeBytes(i3, list.get(i4));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeDouble(int i3, double d3) throws IOException {
        this.output.writeDouble(i3, d3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeDoubleList(int i3, List<Double> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.output.writeDouble(i3, list.get(i4).doubleValue());
                i4++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeDoubleSizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeDoubleSizeNoTag += CodedOutputStream.computeDoubleSizeNoTag(list.get(i5).doubleValue());
        }
        this.output.writeUInt32NoTag(iComputeDoubleSizeNoTag);
        while (i4 < list.size()) {
            this.output.writeDoubleNoTag(list.get(i4).doubleValue());
            i4++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeEndGroup(int i3) throws IOException {
        this.output.writeTag(i3, 4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeEnum(int i3, int i4) throws IOException {
        this.output.writeEnum(i3, i4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeEnumList(int i3, List<Integer> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.output.writeEnum(i3, list.get(i4).intValue());
                i4++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeEnumSizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(list.get(i5).intValue());
        }
        this.output.writeUInt32NoTag(iComputeEnumSizeNoTag);
        while (i4 < list.size()) {
            this.output.writeEnumNoTag(list.get(i4).intValue());
            i4++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeFixed32(int i3, int i4) throws IOException {
        this.output.writeFixed32(i3, i4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeFixed32List(int i3, List<Integer> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.output.writeFixed32(i3, list.get(i4).intValue());
                i4++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeFixed32SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeFixed32SizeNoTag += CodedOutputStream.computeFixed32SizeNoTag(list.get(i5).intValue());
        }
        this.output.writeUInt32NoTag(iComputeFixed32SizeNoTag);
        while (i4 < list.size()) {
            this.output.writeFixed32NoTag(list.get(i4).intValue());
            i4++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeFixed64(int i3, long j3) throws IOException {
        this.output.writeFixed64(i3, j3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeFixed64List(int i3, List<Long> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.output.writeFixed64(i3, list.get(i4).longValue());
                i4++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeFixed64SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeFixed64SizeNoTag += CodedOutputStream.computeFixed64SizeNoTag(list.get(i5).longValue());
        }
        this.output.writeUInt32NoTag(iComputeFixed64SizeNoTag);
        while (i4 < list.size()) {
            this.output.writeFixed64NoTag(list.get(i4).longValue());
            i4++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeFloat(int i3, float f3) throws IOException {
        this.output.writeFloat(i3, f3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeFloatList(int i3, List<Float> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.output.writeFloat(i3, list.get(i4).floatValue());
                i4++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeFloatSizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeFloatSizeNoTag += CodedOutputStream.computeFloatSizeNoTag(list.get(i5).floatValue());
        }
        this.output.writeUInt32NoTag(iComputeFloatSizeNoTag);
        while (i4 < list.size()) {
            this.output.writeFloatNoTag(list.get(i4).floatValue());
            i4++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeGroup(int i3, Object obj) throws IOException {
        this.output.writeGroup(i3, (MessageLite) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeGroup(int i3, Object obj, Schema schema) throws IOException {
        this.output.writeGroup(i3, (MessageLite) obj, schema);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeGroupList(int i3, List<?> list) throws IOException {
        for (int i4 = 0; i4 < list.size(); i4++) {
            writeGroup(i3, list.get(i4));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeGroupList(int i3, List<?> list, Schema schema) throws IOException {
        for (int i4 = 0; i4 < list.size(); i4++) {
            writeGroup(i3, list.get(i4), schema);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeInt32(int i3, int i4) throws IOException {
        this.output.writeInt32(i3, i4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeInt32List(int i3, List<Integer> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.output.writeInt32(i3, list.get(i4).intValue());
                i4++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeInt32SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(list.get(i5).intValue());
        }
        this.output.writeUInt32NoTag(iComputeInt32SizeNoTag);
        while (i4 < list.size()) {
            this.output.writeInt32NoTag(list.get(i4).intValue());
            i4++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeInt64(int i3, long j3) throws IOException {
        this.output.writeInt64(i3, j3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeInt64List(int i3, List<Long> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.output.writeInt64(i3, list.get(i4).longValue());
                i4++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeInt64SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(list.get(i5).longValue());
        }
        this.output.writeUInt32NoTag(iComputeInt64SizeNoTag);
        while (i4 < list.size()) {
            this.output.writeInt64NoTag(list.get(i4).longValue());
            i4++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public <K, V> void writeMap(int i3, MapEntryLite.Metadata<K, V> metadata, Map<K, V> map) throws IOException {
        if (this.output.isSerializationDeterministic()) {
            writeDeterministicMap(i3, metadata, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.output.writeTag(i3, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, entry.getKey(), entry.getValue()));
            MapEntryLite.writeTo(this.output, metadata, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeMessage(int i3, Object obj) throws IOException {
        this.output.writeMessage(i3, (MessageLite) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeMessage(int i3, Object obj, Schema schema) throws IOException {
        this.output.writeMessage(i3, (MessageLite) obj, schema);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeMessageList(int i3, List<?> list) throws IOException {
        for (int i4 = 0; i4 < list.size(); i4++) {
            writeMessage(i3, list.get(i4));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeMessageList(int i3, List<?> list, Schema schema) throws IOException {
        for (int i4 = 0; i4 < list.size(); i4++) {
            writeMessage(i3, list.get(i4), schema);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void writeMessageSetItem(int i3, Object obj) throws IOException {
        if (obj instanceof ByteString) {
            this.output.writeRawMessageSetExtension(i3, (ByteString) obj);
        } else {
            this.output.writeMessageSetExtension(i3, (MessageLite) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeSFixed32(int i3, int i4) throws IOException {
        this.output.writeSFixed32(i3, i4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeSFixed32List(int i3, List<Integer> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.output.writeSFixed32(i3, list.get(i4).intValue());
                i4++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeSFixed32SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeSFixed32SizeNoTag += CodedOutputStream.computeSFixed32SizeNoTag(list.get(i5).intValue());
        }
        this.output.writeUInt32NoTag(iComputeSFixed32SizeNoTag);
        while (i4 < list.size()) {
            this.output.writeSFixed32NoTag(list.get(i4).intValue());
            i4++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeSFixed64(int i3, long j3) throws IOException {
        this.output.writeSFixed64(i3, j3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeSFixed64List(int i3, List<Long> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.output.writeSFixed64(i3, list.get(i4).longValue());
                i4++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeSFixed64SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeSFixed64SizeNoTag += CodedOutputStream.computeSFixed64SizeNoTag(list.get(i5).longValue());
        }
        this.output.writeUInt32NoTag(iComputeSFixed64SizeNoTag);
        while (i4 < list.size()) {
            this.output.writeSFixed64NoTag(list.get(i4).longValue());
            i4++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeSInt32(int i3, int i4) throws IOException {
        this.output.writeSInt32(i3, i4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeSInt32List(int i3, List<Integer> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.output.writeSInt32(i3, list.get(i4).intValue());
                i4++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeSInt32SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(list.get(i5).intValue());
        }
        this.output.writeUInt32NoTag(iComputeSInt32SizeNoTag);
        while (i4 < list.size()) {
            this.output.writeSInt32NoTag(list.get(i4).intValue());
            i4++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeSInt64(int i3, long j3) throws IOException {
        this.output.writeSInt64(i3, j3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeSInt64List(int i3, List<Long> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.output.writeSInt64(i3, list.get(i4).longValue());
                i4++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeSInt64SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(list.get(i5).longValue());
        }
        this.output.writeUInt32NoTag(iComputeSInt64SizeNoTag);
        while (i4 < list.size()) {
            this.output.writeSInt64NoTag(list.get(i4).longValue());
            i4++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeStartGroup(int i3) throws IOException {
        this.output.writeTag(i3, 3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeString(int i3, String str) throws IOException {
        this.output.writeString(i3, str);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeStringList(int i3, List<String> list) throws IOException {
        int i4 = 0;
        if (!(list instanceof LazyStringList)) {
            while (i4 < list.size()) {
                this.output.writeString(i3, list.get(i4));
                i4++;
            }
        } else {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i4 < list.size()) {
                writeLazyString(i3, lazyStringList.getRaw(i4));
                i4++;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeUInt32(int i3, int i4) throws IOException {
        this.output.writeUInt32(i3, i4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeUInt32List(int i3, List<Integer> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.output.writeUInt32(i3, list.get(i4).intValue());
                i4++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeUInt32SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(list.get(i5).intValue());
        }
        this.output.writeUInt32NoTag(iComputeUInt32SizeNoTag);
        while (i4 < list.size()) {
            this.output.writeUInt32NoTag(list.get(i4).intValue());
            i4++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeUInt64(int i3, long j3) throws IOException {
        this.output.writeUInt64(i3, j3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeUInt64List(int i3, List<Long> list, boolean z2) throws IOException {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.output.writeUInt64(i3, list.get(i4).longValue());
                i4++;
            }
            return;
        }
        this.output.writeTag(i3, 2);
        int iComputeUInt64SizeNoTag = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(list.get(i5).longValue());
        }
        this.output.writeUInt32NoTag(iComputeUInt64SizeNoTag);
        while (i4 < list.size()) {
            this.output.writeUInt64NoTag(list.get(i4).longValue());
            i4++;
        }
    }
}
