package androidx.content.preferences.protobuf;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
final class CodedOutputStreamWriter implements Writer {

    /* JADX INFO: renamed from: a */
    private final CodedOutputStream f36723a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.CodedOutputStreamWriter$1 */
    static /* synthetic */ class C21961 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f36724a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f36724a = iArr;
            try {
                iArr[WireFormat.FieldType.f37150l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36724a[WireFormat.FieldType.f37149k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36724a[WireFormat.FieldType.f37147i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36724a[WireFormat.FieldType.f37157s.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36724a[WireFormat.FieldType.f37159u.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36724a[WireFormat.FieldType.f37155q.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36724a[WireFormat.FieldType.f37148j.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f36724a[WireFormat.FieldType.f37145g.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f36724a[WireFormat.FieldType.f37158t.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f36724a[WireFormat.FieldType.f37160v.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f36724a[WireFormat.FieldType.f37146h.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f36724a[WireFormat.FieldType.f37151m.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private CodedOutputStreamWriter(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) Internal.m29748b(codedOutputStream, "output");
        this.f36723a = codedOutputStream2;
        codedOutputStream2.f36701a = this;
    }

    /* JADX INFO: renamed from: g */
    public static CodedOutputStreamWriter m29598g(CodedOutputStream codedOutputStream) {
        CodedOutputStreamWriter codedOutputStreamWriter = codedOutputStream.f36701a;
        return codedOutputStreamWriter != null ? codedOutputStreamWriter : new CodedOutputStreamWriter(codedOutputStream);
    }

    /* JADX INFO: renamed from: h */
    private void m29599h(int i3, boolean z2, Object obj, MapEntryLite.Metadata metadata) {
        this.f36723a.mo29557R0(i3, 2);
        this.f36723a.mo29558S0(MapEntryLite.m29834b(metadata, Boolean.valueOf(z2), obj));
        MapEntryLite.m29836e(this.f36723a, metadata, Boolean.valueOf(z2), obj);
    }

    /* JADX INFO: renamed from: i */
    private void m29600i(int i3, MapEntryLite.Metadata metadata, Map map) {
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
            this.f36723a.mo29557R0(i3, 2);
            this.f36723a.mo29558S0(MapEntryLite.m29834b(metadata, Integer.valueOf(i6), obj));
            MapEntryLite.m29836e(this.f36723a, metadata, Integer.valueOf(i6), obj);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m29601j(int i3, MapEntryLite.Metadata metadata, Map map) {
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
            this.f36723a.mo29557R0(i3, 2);
            this.f36723a.mo29558S0(MapEntryLite.m29834b(metadata, Long.valueOf(j3), obj));
            MapEntryLite.m29836e(this.f36723a, metadata, Long.valueOf(j3), obj);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m29602k(int i3, MapEntryLite.Metadata metadata, Map map) {
        switch (C21961.f36724a[metadata.f36964a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    m29599h(i3, false, obj, metadata);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    m29599h(i3, true, obj2, metadata);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                m29600i(i3, metadata, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                m29601j(i3, metadata, map);
                return;
            case 12:
                m29603l(i3, metadata, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + metadata.f36964a);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m29603l(int i3, MapEntryLite.Metadata metadata, Map map) {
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
            this.f36723a.mo29557R0(i3, 2);
            this.f36723a.mo29558S0(MapEntryLite.m29834b(metadata, str, obj));
            MapEntryLite.m29836e(this.f36723a, metadata, str, obj);
        }
    }

    /* JADX INFO: renamed from: m */
    private void m29604m(int i3, Object obj) {
        if (obj instanceof String) {
            this.f36723a.writeString(i3, (String) obj);
        } else {
            this.f36723a.mo29560a(i3, (ByteString) obj);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    /* JADX INFO: renamed from: a */
    public void mo29245a(int i3, ByteString byteString) {
        this.f36723a.mo29560a(i3, byteString);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    /* JADX INFO: renamed from: b */
    public void mo29246b(int i3, Object obj, Schema schema) {
        this.f36723a.mo29548I0(i3, (MessageLite) obj, schema);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    /* JADX INFO: renamed from: c */
    public void mo29211c(int i3, MapEntryLite.Metadata metadata, Map map) {
        if (this.f36723a.m29564m0()) {
            m29602k(i3, metadata, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f36723a.mo29557R0(i3, 2);
            this.f36723a.mo29558S0(MapEntryLite.m29834b(metadata, entry.getKey(), entry.getValue()));
            MapEntryLite.m29836e(this.f36723a, metadata, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    /* JADX INFO: renamed from: d */
    public void mo29212d(int i3, List list, Schema schema) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            mo29249e(i3, list.get(i4), schema);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    /* JADX INFO: renamed from: e */
    public void mo29249e(int i3, Object obj, Schema schema) {
        this.f36723a.m29542C0(i3, (MessageLite) obj, schema);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    /* JADX INFO: renamed from: f */
    public void mo29213f(int i3, List list, Schema schema) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            mo29246b(i3, list.get(i4), schema);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public Writer.FieldOrder fieldOrder() {
        return Writer.FieldOrder.ASCENDING;
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeBool(int i3, boolean z2) {
        this.f36723a.writeBool(i3, z2);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeBoolList(int i3, List list, boolean z2) {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f36723a.writeBool(i3, ((Boolean) list.get(i4)).booleanValue());
                i4++;
            }
            return;
        }
        this.f36723a.mo29557R0(i3, 2);
        int iM29523m = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM29523m += CodedOutputStream.m29523m(((Boolean) list.get(i5)).booleanValue());
        }
        this.f36723a.mo29558S0(iM29523m);
        while (i4 < list.size()) {
            this.f36723a.m29567s0(((Boolean) list.get(i4)).booleanValue());
            i4++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeBytesList(int i3, List list) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            this.f36723a.mo29560a(i3, (ByteString) list.get(i4));
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeDouble(int i3, double d3) {
        this.f36723a.writeDouble(i3, d3);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeDoubleList(int i3, List list, boolean z2) {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f36723a.writeDouble(i3, ((Double) list.get(i4)).doubleValue());
                i4++;
            }
            return;
        }
        this.f36723a.mo29557R0(i3, 2);
        int iM29531r = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM29531r += CodedOutputStream.m29531r(((Double) list.get(i5)).doubleValue());
        }
        this.f36723a.mo29558S0(iM29531r);
        while (i4 < list.size()) {
            this.f36723a.m29571w0(((Double) list.get(i4)).doubleValue());
            i4++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeEndGroup(int i3) {
        this.f36723a.mo29557R0(i3, 4);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeEnum(int i3, int i4) {
        this.f36723a.writeEnum(i3, i4);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeEnumList(int i3, List list, boolean z2) {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f36723a.writeEnum(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        this.f36723a.mo29557R0(i3, 2);
        int iM29533t = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM29533t += CodedOutputStream.m29533t(((Integer) list.get(i5)).intValue());
        }
        this.f36723a.mo29558S0(iM29533t);
        while (i4 < list.size()) {
            this.f36723a.m29572x0(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeFixed32(int i3, int i4) {
        this.f36723a.writeFixed32(i3, i4);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeFixed32List(int i3, List list, boolean z2) {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f36723a.writeFixed32(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        this.f36723a.mo29557R0(i3, 2);
        int iM29535v = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM29535v += CodedOutputStream.m29535v(((Integer) list.get(i5)).intValue());
        }
        this.f36723a.mo29558S0(iM29535v);
        while (i4 < list.size()) {
            this.f36723a.mo29573y0(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeFixed64(int i3, long j3) {
        this.f36723a.writeFixed64(i3, j3);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeFixed64List(int i3, List list, boolean z2) {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f36723a.writeFixed64(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        this.f36723a.mo29557R0(i3, 2);
        int iM29537x = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM29537x += CodedOutputStream.m29537x(((Long) list.get(i5)).longValue());
        }
        this.f36723a.mo29558S0(iM29537x);
        while (i4 < list.size()) {
            this.f36723a.mo29574z0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeFloat(int i3, float f3) {
        this.f36723a.writeFloat(i3, f3);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeFloatList(int i3, List list, boolean z2) {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f36723a.writeFloat(i3, ((Float) list.get(i4)).floatValue());
                i4++;
            }
            return;
        }
        this.f36723a.mo29557R0(i3, 2);
        int iM29539z = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM29539z += CodedOutputStream.m29539z(((Float) list.get(i5)).floatValue());
        }
        this.f36723a.mo29558S0(iM29539z);
        while (i4 < list.size()) {
            this.f36723a.m29540A0(((Float) list.get(i4)).floatValue());
            i4++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeInt32(int i3, int i4) {
        this.f36723a.writeInt32(i3, i4);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeInt32List(int i3, List list, boolean z2) {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f36723a.writeInt32(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        this.f36723a.mo29557R0(i3, 2);
        int iM29489E = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM29489E += CodedOutputStream.m29489E(((Integer) list.get(i5)).intValue());
        }
        this.f36723a.mo29558S0(iM29489E);
        while (i4 < list.size()) {
            this.f36723a.mo29545F0(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeInt64(int i3, long j3) {
        this.f36723a.writeInt64(i3, j3);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeInt64List(int i3, List list, boolean z2) {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f36723a.writeInt64(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        this.f36723a.mo29557R0(i3, 2);
        int iM29491G = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM29491G += CodedOutputStream.m29491G(((Long) list.get(i5)).longValue());
        }
        this.f36723a.mo29558S0(iM29491G);
        while (i4 < list.size()) {
            this.f36723a.m29546G0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeMessage(int i3, Object obj) {
        this.f36723a.mo29547H0(i3, (MessageLite) obj);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeMessageSetItem(int i3, Object obj) {
        if (obj instanceof ByteString) {
            this.f36723a.mo29551L0(i3, (ByteString) obj);
        } else {
            this.f36723a.mo29550K0(i3, (MessageLite) obj);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeSFixed32(int i3, int i4) {
        this.f36723a.writeSFixed32(i3, i4);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeSFixed32List(int i3, List list, boolean z2) {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f36723a.writeSFixed32(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        this.f36723a.mo29557R0(i3, 2);
        int iM29505U = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM29505U += CodedOutputStream.m29505U(((Integer) list.get(i5)).intValue());
        }
        this.f36723a.mo29558S0(iM29505U);
        while (i4 < list.size()) {
            this.f36723a.m29552M0(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeSFixed64(int i3, long j3) {
        this.f36723a.writeSFixed64(i3, j3);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeSFixed64List(int i3, List list, boolean z2) {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f36723a.writeSFixed64(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        this.f36723a.mo29557R0(i3, 2);
        int iM29507W = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM29507W += CodedOutputStream.m29507W(((Long) list.get(i5)).longValue());
        }
        this.f36723a.mo29558S0(iM29507W);
        while (i4 < list.size()) {
            this.f36723a.m29553N0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeSInt32(int i3, int i4) {
        this.f36723a.writeSInt32(i3, i4);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeSInt32List(int i3, List list, boolean z2) {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f36723a.writeSInt32(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        this.f36723a.mo29557R0(i3, 2);
        int iM29509Y = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM29509Y += CodedOutputStream.m29509Y(((Integer) list.get(i5)).intValue());
        }
        this.f36723a.mo29558S0(iM29509Y);
        while (i4 < list.size()) {
            this.f36723a.m29554O0(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeSInt64(int i3, long j3) {
        this.f36723a.writeSInt64(i3, j3);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeSInt64List(int i3, List list, boolean z2) {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f36723a.writeSInt64(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        this.f36723a.mo29557R0(i3, 2);
        int iM29511a0 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM29511a0 += CodedOutputStream.m29511a0(((Long) list.get(i5)).longValue());
        }
        this.f36723a.mo29558S0(iM29511a0);
        while (i4 < list.size()) {
            this.f36723a.m29555P0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeStartGroup(int i3) {
        this.f36723a.mo29557R0(i3, 3);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeString(int i3, String str) {
        this.f36723a.writeString(i3, str);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeStringList(int i3, List list) {
        int i4 = 0;
        if (!(list instanceof LazyStringList)) {
            while (i4 < list.size()) {
                this.f36723a.writeString(i3, (String) list.get(i4));
                i4++;
            }
        } else {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i4 < list.size()) {
                m29604m(i3, lazyStringList.getRaw(i4));
                i4++;
            }
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeUInt32(int i3, int i4) {
        this.f36723a.writeUInt32(i3, i4);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeUInt32List(int i3, List list, boolean z2) {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f36723a.writeUInt32(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        this.f36723a.mo29557R0(i3, 2);
        int iM29516f0 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM29516f0 += CodedOutputStream.m29516f0(((Integer) list.get(i5)).intValue());
        }
        this.f36723a.mo29558S0(iM29516f0);
        while (i4 < list.size()) {
            this.f36723a.mo29558S0(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeUInt64(int i3, long j3) {
        this.f36723a.writeUInt64(i3, j3);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public void writeUInt64List(int i3, List list, boolean z2) {
        int i4 = 0;
        if (!z2) {
            while (i4 < list.size()) {
                this.f36723a.writeUInt64(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        this.f36723a.mo29557R0(i3, 2);
        int iM29518h0 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM29518h0 += CodedOutputStream.m29518h0(((Long) list.get(i5)).longValue());
        }
        this.f36723a.mo29558S0(iM29518h0);
        while (i4 < list.size()) {
            this.f36723a.mo29559T0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }
}
