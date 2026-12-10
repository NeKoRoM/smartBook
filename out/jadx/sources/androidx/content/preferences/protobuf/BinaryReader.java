package androidx.content.preferences.protobuf;

import com.applovin.exoplayer2.common.base.Ascii;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class BinaryReader implements Reader {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.BinaryReader$1 */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class C21861 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f36583a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f36583a = iArr;
            try {
                iArr[WireFormat.FieldType.f37150l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36583a[WireFormat.FieldType.f37154p.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36583a[WireFormat.FieldType.f37143d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36583a[WireFormat.FieldType.f37156r.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36583a[WireFormat.FieldType.f37149k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36583a[WireFormat.FieldType.f37148j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36583a[WireFormat.FieldType.f37144f.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f36583a[WireFormat.FieldType.f37147i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f36583a[WireFormat.FieldType.f37145g.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f36583a[WireFormat.FieldType.f37153o.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f36583a[WireFormat.FieldType.f37157s.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f36583a[WireFormat.FieldType.f37158t.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f36583a[WireFormat.FieldType.f37159u.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f36583a[WireFormat.FieldType.f37160v.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f36583a[WireFormat.FieldType.f37151m.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f36583a[WireFormat.FieldType.f37155q.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f36583a[WireFormat.FieldType.f37146h.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class SafeHeapReader extends BinaryReader {

        /* JADX INFO: renamed from: a */
        private final boolean f36584a;

        /* JADX INFO: renamed from: b */
        private final byte[] f36585b;

        /* JADX INFO: renamed from: c */
        private int f36586c;

        /* JADX INFO: renamed from: d */
        private final int f36587d;

        /* JADX INFO: renamed from: e */
        private int f36588e;

        /* JADX INFO: renamed from: f */
        private int f36589f;

        /* JADX INFO: renamed from: g */
        private int f36590g;

        public SafeHeapReader(ByteBuffer byteBuffer, boolean z2) {
            super(null);
            this.f36584a = z2;
            this.f36585b = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            this.f36586c = iArrayOffset;
            this.f36587d = iArrayOffset;
            this.f36588e = byteBuffer.arrayOffset() + byteBuffer.limit();
        }

        /* JADX INFO: renamed from: A */
        private void m29151A() throws InvalidProtocolBufferException {
            int i3 = this.f36590g;
            this.f36590g = WireFormat.m30263c(WireFormat.m30261a(this.f36589f), 4);
            while (getFieldNumber() != Integer.MAX_VALUE && skipField()) {
            }
            if (this.f36589f != this.f36590g) {
                throw InvalidProtocolBufferException.m29768g();
            }
            this.f36590g = i3;
        }

        /* JADX INFO: renamed from: B */
        private void m29152B() throws InvalidProtocolBufferException {
            int i3 = this.f36588e;
            int i4 = this.f36586c;
            if (i3 - i4 >= 10) {
                byte[] bArr = this.f36585b;
                int i5 = 0;
                while (i5 < 10) {
                    int i6 = i4 + 1;
                    if (bArr[i4] >= 0) {
                        this.f36586c = i6;
                        return;
                    } else {
                        i5++;
                        i4 = i6;
                    }
                }
            }
            m29153C();
        }

        /* JADX INFO: renamed from: C */
        private void m29153C() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                if (m29157j() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m29766e();
        }

        /* JADX INFO: renamed from: D */
        private void m29154D(int i3) throws InvalidProtocolBufferException {
            m29167w(i3);
            if ((i3 & 3) != 0) {
                throw InvalidProtocolBufferException.m29768g();
            }
        }

        /* JADX INFO: renamed from: E */
        private void m29155E(int i3) throws InvalidProtocolBufferException {
            m29167w(i3);
            if ((i3 & 7) != 0) {
                throw InvalidProtocolBufferException.m29768g();
            }
        }

        /* JADX INFO: renamed from: i */
        private boolean m29156i() {
            return this.f36586c == this.f36588e;
        }

        /* JADX INFO: renamed from: j */
        private byte m29157j() throws InvalidProtocolBufferException {
            int i3 = this.f36586c;
            if (i3 == this.f36588e) {
                throw InvalidProtocolBufferException.m29771m();
            }
            byte[] bArr = this.f36585b;
            this.f36586c = i3 + 1;
            return bArr[i3];
        }

        /* JADX INFO: renamed from: k */
        private Object m29158k(WireFormat.FieldType fieldType, Class cls, ExtensionRegistryLite extensionRegistryLite) {
            switch (C21861.f36583a[fieldType.ordinal()]) {
                case 1:
                    return Boolean.valueOf(readBool());
                case 2:
                    return readBytes();
                case 3:
                    return Double.valueOf(readDouble());
                case 4:
                    return Integer.valueOf(readEnum());
                case 5:
                    return Integer.valueOf(readFixed32());
                case 6:
                    return Long.valueOf(readFixed64());
                case 7:
                    return Float.valueOf(readFloat());
                case 8:
                    return Integer.valueOf(readInt32());
                case 9:
                    return Long.valueOf(readInt64());
                case 10:
                    return mo29172b(cls, extensionRegistryLite);
                case 11:
                    return Integer.valueOf(readSFixed32());
                case 12:
                    return Long.valueOf(readSFixed64());
                case 13:
                    return Integer.valueOf(readSInt32());
                case 14:
                    return Long.valueOf(readSInt64());
                case 15:
                    return readStringRequireUtf8();
                case 16:
                    return Integer.valueOf(readUInt32());
                case 17:
                    return Long.valueOf(readUInt64());
                default:
                    throw new RuntimeException("unsupported field type.");
            }
        }

        /* JADX INFO: renamed from: l */
        private Object m29159l(Schema schema, ExtensionRegistryLite extensionRegistryLite) {
            int i3 = this.f36590g;
            this.f36590g = WireFormat.m30263c(WireFormat.m30261a(this.f36589f), 4);
            try {
                Object objNewInstance = schema.newInstance();
                schema.mo29920b(objNewInstance, this, extensionRegistryLite);
                schema.makeImmutable(objNewInstance);
                if (this.f36589f != this.f36590g) {
                    throw InvalidProtocolBufferException.m29768g();
                }
                this.f36590g = i3;
                return objNewInstance;
            } catch (Throwable th) {
                this.f36590g = i3;
                throw th;
            }
        }

        /* JADX INFO: renamed from: m */
        private int m29160m() throws InvalidProtocolBufferException {
            m29167w(4);
            return m29161n();
        }

        /* JADX INFO: renamed from: n */
        private int m29161n() {
            int i3 = this.f36586c;
            byte[] bArr = this.f36585b;
            this.f36586c = i3 + 4;
            return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: o */
        private long m29162o() throws InvalidProtocolBufferException {
            m29167w(8);
            return m29163p();
        }

        /* JADX INFO: renamed from: p */
        private long m29163p() {
            int i3 = this.f36586c;
            byte[] bArr = this.f36585b;
            this.f36586c = i3 + 8;
            return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: q */
        private Object m29164q(Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            int iM29165t = m29165t();
            m29167w(iM29165t);
            int i3 = this.f36588e;
            int i4 = this.f36586c + iM29165t;
            this.f36588e = i4;
            try {
                Object objNewInstance = schema.newInstance();
                schema.mo29920b(objNewInstance, this, extensionRegistryLite);
                schema.makeImmutable(objNewInstance);
                if (this.f36586c != i4) {
                    throw InvalidProtocolBufferException.m29768g();
                }
                this.f36588e = i3;
                return objNewInstance;
            } catch (Throwable th) {
                this.f36588e = i3;
                throw th;
            }
        }

        /* JADX INFO: renamed from: t */
        private int m29165t() throws InvalidProtocolBufferException {
            int i3;
            int i4 = this.f36586c;
            int i5 = this.f36588e;
            if (i5 == i4) {
                throw InvalidProtocolBufferException.m29771m();
            }
            byte[] bArr = this.f36585b;
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.f36586c = i6;
                return b3;
            }
            if (i5 - i6 < 9) {
                return (int) m29166v();
            }
            int i7 = i4 + 2;
            int i8 = (bArr[i6] << 7) ^ b3;
            if (i8 < 0) {
                i3 = i8 ^ (-128);
            } else {
                int i9 = i4 + 3;
                int i10 = (bArr[i7] << Ascii.f52490SO) ^ i8;
                if (i10 >= 0) {
                    i3 = i10 ^ 16256;
                } else {
                    int i11 = i4 + 4;
                    int i12 = i10 ^ (bArr[i9] << Ascii.NAK);
                    if (i12 < 0) {
                        i3 = (-2080896) ^ i12;
                    } else {
                        i9 = i4 + 5;
                        byte b4 = bArr[i11];
                        int i13 = (i12 ^ (b4 << Ascii.f52483FS)) ^ 266354560;
                        if (b4 < 0) {
                            i11 = i4 + 6;
                            if (bArr[i9] < 0) {
                                i9 = i4 + 7;
                                if (bArr[i11] < 0) {
                                    i11 = i4 + 8;
                                    if (bArr[i9] < 0) {
                                        i9 = i4 + 9;
                                        if (bArr[i11] < 0) {
                                            int i14 = i4 + 10;
                                            if (bArr[i9] < 0) {
                                                throw InvalidProtocolBufferException.m29766e();
                                            }
                                            i7 = i14;
                                            i3 = i13;
                                        }
                                    }
                                }
                            }
                            i3 = i13;
                        }
                        i3 = i13;
                    }
                    i7 = i11;
                }
                i7 = i9;
            }
            this.f36586c = i7;
            return i3;
        }

        /* JADX INFO: renamed from: v */
        private long m29166v() throws InvalidProtocolBufferException {
            long j3 = 0;
            for (int i3 = 0; i3 < 64; i3 += 7) {
                byte bM29157j = m29157j();
                j3 |= ((long) (bM29157j & Ascii.DEL)) << i3;
                if ((bM29157j & 128) == 0) {
                    return j3;
                }
            }
            throw InvalidProtocolBufferException.m29766e();
        }

        /* JADX INFO: renamed from: w */
        private void m29167w(int i3) throws InvalidProtocolBufferException {
            if (i3 < 0 || i3 > this.f36588e - this.f36586c) {
                throw InvalidProtocolBufferException.m29771m();
            }
        }

        /* JADX INFO: renamed from: x */
        private void m29168x(int i3) throws InvalidProtocolBufferException {
            if (this.f36586c != i3) {
                throw InvalidProtocolBufferException.m29771m();
            }
        }

        /* JADX INFO: renamed from: y */
        private void m29169y(int i3) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (WireFormat.m30262b(this.f36589f) != i3) {
                throw InvalidProtocolBufferException.m29765d();
            }
        }

        /* JADX INFO: renamed from: z */
        private void m29170z(int i3) throws InvalidProtocolBufferException {
            m29167w(i3);
            this.f36586c += i3;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        /* JADX INFO: renamed from: a */
        public Object mo29171a(Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(3);
            return m29159l(schema, extensionRegistryLite);
        }

        @Override // androidx.content.preferences.protobuf.Reader
        /* JADX INFO: renamed from: b */
        public Object mo29172b(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(2);
            return m29164q(Protobuf.m29937a().m29940d(cls), extensionRegistryLite);
        }

        @Override // androidx.content.preferences.protobuf.Reader
        /* JADX INFO: renamed from: c */
        public Object mo29173c(Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(2);
            return m29164q(schema, extensionRegistryLite);
        }

        @Override // androidx.content.preferences.protobuf.Reader
        /* JADX INFO: renamed from: d */
        public void mo29174d(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i3;
            if (WireFormat.m30262b(this.f36589f) != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int i4 = this.f36589f;
            do {
                list.add(m29164q(schema, extensionRegistryLite));
                if (m29156i()) {
                    return;
                } else {
                    i3 = this.f36586c;
                }
            } while (m29165t() == i4);
            this.f36586c = i3;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        /* JADX INFO: renamed from: e */
        public Object mo29175e(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(3);
            return m29159l(Protobuf.m29937a().m29940d(cls), extensionRegistryLite);
        }

        @Override // androidx.content.preferences.protobuf.Reader
        /* JADX INFO: renamed from: f */
        public void mo29176f(Map map, MapEntryLite.Metadata metadata, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            m29169y(2);
            int iM29165t = m29165t();
            m29167w(iM29165t);
            int i3 = this.f36588e;
            this.f36588e = this.f36586c + iM29165t;
            try {
                Object objM29158k = metadata.f36965b;
                Object objM29158k2 = metadata.f36967d;
                while (true) {
                    int fieldNumber = getFieldNumber();
                    if (fieldNumber == Integer.MAX_VALUE) {
                        map.put(objM29158k, objM29158k2);
                        this.f36588e = i3;
                        return;
                    } else if (fieldNumber == 1) {
                        objM29158k = m29158k(metadata.f36964a, null, null);
                    } else if (fieldNumber != 2) {
                        try {
                            if (!skipField()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                            if (!skipField()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        }
                    } else {
                        objM29158k2 = m29158k(metadata.f36966c, metadata.f36967d.getClass(), extensionRegistryLite);
                    }
                }
            } catch (Throwable th) {
                this.f36588e = i3;
                throw th;
            }
        }

        @Override // androidx.content.preferences.protobuf.Reader
        /* JADX INFO: renamed from: g */
        public void mo29177g(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i3;
            if (WireFormat.m30262b(this.f36589f) != 3) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int i4 = this.f36589f;
            do {
                list.add(m29159l(schema, extensionRegistryLite));
                if (m29156i()) {
                    return;
                } else {
                    i3 = this.f36586c;
                }
            } while (m29165t() == i4);
            this.f36586c = i3;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public int getFieldNumber() throws InvalidProtocolBufferException {
            if (m29156i()) {
                return Integer.MAX_VALUE;
            }
            int iM29165t = m29165t();
            this.f36589f = iM29165t;
            if (iM29165t == this.f36590g) {
                return Integer.MAX_VALUE;
            }
            return WireFormat.m30261a(iM29165t);
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public int getTag() {
            return this.f36589f;
        }

        /* JADX INFO: renamed from: r */
        public String m29178r(boolean z2) throws InvalidProtocolBufferException {
            m29169y(2);
            int iM29165t = m29165t();
            if (iM29165t == 0) {
                return "";
            }
            m29167w(iM29165t);
            if (z2) {
                byte[] bArr = this.f36585b;
                int i3 = this.f36586c;
                if (!Utf8.m30214u(bArr, i3, i3 + iM29165t)) {
                    throw InvalidProtocolBufferException.m29764c();
                }
            }
            String str = new String(this.f36585b, this.f36586c, iM29165t, Internal.f36896a);
            this.f36586c += iM29165t;
            return str;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public boolean readBool() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(0);
            return m29165t() != 0;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readBoolList(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof BooleanArrayList)) {
                int iM30262b = WireFormat.m30262b(this.f36589f);
                if (iM30262b != 0) {
                    if (iM30262b != 2) {
                        throw InvalidProtocolBufferException.m29765d();
                    }
                    int iM29165t = this.f36586c + m29165t();
                    while (this.f36586c < iM29165t) {
                        list.add(Boolean.valueOf(m29165t() != 0));
                    }
                    m29168x(iM29165t);
                    return;
                }
                do {
                    list.add(Boolean.valueOf(readBool()));
                    if (m29156i()) {
                        return;
                    } else {
                        i3 = this.f36586c;
                    }
                } while (m29165t() == this.f36589f);
                this.f36586c = i3;
                return;
            }
            BooleanArrayList booleanArrayList = (BooleanArrayList) list;
            int iM30262b2 = WireFormat.m30262b(this.f36589f);
            if (iM30262b2 != 0) {
                if (iM30262b2 != 2) {
                    throw InvalidProtocolBufferException.m29765d();
                }
                int iM29165t2 = this.f36586c + m29165t();
                while (this.f36586c < iM29165t2) {
                    booleanArrayList.addBoolean(m29165t() != 0);
                }
                m29168x(iM29165t2);
                return;
            }
            do {
                booleanArrayList.addBoolean(readBool());
                if (m29156i()) {
                    return;
                } else {
                    i4 = this.f36586c;
                }
            } while (m29165t() == this.f36589f);
            this.f36586c = i4;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public ByteString readBytes() throws InvalidProtocolBufferException {
            m29169y(2);
            int iM29165t = m29165t();
            if (iM29165t == 0) {
                return ByteString.f36625c;
            }
            m29167w(iM29165t);
            ByteString byteStringM29341L = this.f36584a ? ByteString.m29341L(this.f36585b, this.f36586c, iM29165t) : ByteString.m29346j(this.f36585b, this.f36586c, iM29165t);
            this.f36586c += iM29165t;
            return byteStringM29341L;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readBytesList(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i3;
            if (WireFormat.m30262b(this.f36589f) != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            do {
                list.add(readBytes());
                if (m29156i()) {
                    return;
                } else {
                    i3 = this.f36586c;
                }
            } while (m29165t() == this.f36589f);
            this.f36586c = i3;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(1);
            return Double.longBitsToDouble(m29162o());
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readDoubleList(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof DoubleArrayList)) {
                int iM30262b = WireFormat.m30262b(this.f36589f);
                if (iM30262b == 1) {
                    do {
                        list.add(Double.valueOf(readDouble()));
                        if (m29156i()) {
                            return;
                        } else {
                            i3 = this.f36586c;
                        }
                    } while (m29165t() == this.f36589f);
                    this.f36586c = i3;
                    return;
                }
                if (iM30262b != 2) {
                    throw InvalidProtocolBufferException.m29765d();
                }
                int iM29165t = m29165t();
                m29155E(iM29165t);
                int i5 = this.f36586c + iM29165t;
                while (this.f36586c < i5) {
                    list.add(Double.valueOf(Double.longBitsToDouble(m29163p())));
                }
                return;
            }
            DoubleArrayList doubleArrayList = (DoubleArrayList) list;
            int iM30262b2 = WireFormat.m30262b(this.f36589f);
            if (iM30262b2 == 1) {
                do {
                    doubleArrayList.addDouble(readDouble());
                    if (m29156i()) {
                        return;
                    } else {
                        i4 = this.f36586c;
                    }
                } while (m29165t() == this.f36589f);
                this.f36586c = i4;
                return;
            }
            if (iM30262b2 != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iM29165t2 = m29165t();
            m29155E(iM29165t2);
            int i6 = this.f36586c + iM29165t2;
            while (this.f36586c < i6) {
                doubleArrayList.addDouble(Double.longBitsToDouble(m29163p()));
            }
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public int readEnum() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(0);
            return m29165t();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readEnumList(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof IntArrayList)) {
                int iM30262b = WireFormat.m30262b(this.f36589f);
                if (iM30262b != 0) {
                    if (iM30262b != 2) {
                        throw InvalidProtocolBufferException.m29765d();
                    }
                    int iM29165t = this.f36586c + m29165t();
                    while (this.f36586c < iM29165t) {
                        list.add(Integer.valueOf(m29165t()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(readEnum()));
                    if (m29156i()) {
                        return;
                    } else {
                        i3 = this.f36586c;
                    }
                } while (m29165t() == this.f36589f);
                this.f36586c = i3;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int iM30262b2 = WireFormat.m30262b(this.f36589f);
            if (iM30262b2 != 0) {
                if (iM30262b2 != 2) {
                    throw InvalidProtocolBufferException.m29765d();
                }
                int iM29165t2 = this.f36586c + m29165t();
                while (this.f36586c < iM29165t2) {
                    intArrayList.addInt(m29165t());
                }
                return;
            }
            do {
                intArrayList.addInt(readEnum());
                if (m29156i()) {
                    return;
                } else {
                    i4 = this.f36586c;
                }
            } while (m29165t() == this.f36589f);
            this.f36586c = i4;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public int readFixed32() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(5);
            return m29160m();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readFixed32List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof IntArrayList)) {
                int iM30262b = WireFormat.m30262b(this.f36589f);
                if (iM30262b == 2) {
                    int iM29165t = m29165t();
                    m29154D(iM29165t);
                    int i5 = this.f36586c + iM29165t;
                    while (this.f36586c < i5) {
                        list.add(Integer.valueOf(m29161n()));
                    }
                    return;
                }
                if (iM30262b != 5) {
                    throw InvalidProtocolBufferException.m29765d();
                }
                do {
                    list.add(Integer.valueOf(readFixed32()));
                    if (m29156i()) {
                        return;
                    } else {
                        i3 = this.f36586c;
                    }
                } while (m29165t() == this.f36589f);
                this.f36586c = i3;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int iM30262b2 = WireFormat.m30262b(this.f36589f);
            if (iM30262b2 == 2) {
                int iM29165t2 = m29165t();
                m29154D(iM29165t2);
                int i6 = this.f36586c + iM29165t2;
                while (this.f36586c < i6) {
                    intArrayList.addInt(m29161n());
                }
                return;
            }
            if (iM30262b2 != 5) {
                throw InvalidProtocolBufferException.m29765d();
            }
            do {
                intArrayList.addInt(readFixed32());
                if (m29156i()) {
                    return;
                } else {
                    i4 = this.f36586c;
                }
            } while (m29165t() == this.f36589f);
            this.f36586c = i4;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public long readFixed64() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(1);
            return m29162o();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readFixed64List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof LongArrayList)) {
                int iM30262b = WireFormat.m30262b(this.f36589f);
                if (iM30262b == 1) {
                    do {
                        list.add(Long.valueOf(readFixed64()));
                        if (m29156i()) {
                            return;
                        } else {
                            i3 = this.f36586c;
                        }
                    } while (m29165t() == this.f36589f);
                    this.f36586c = i3;
                    return;
                }
                if (iM30262b != 2) {
                    throw InvalidProtocolBufferException.m29765d();
                }
                int iM29165t = m29165t();
                m29155E(iM29165t);
                int i5 = this.f36586c + iM29165t;
                while (this.f36586c < i5) {
                    list.add(Long.valueOf(m29163p()));
                }
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int iM30262b2 = WireFormat.m30262b(this.f36589f);
            if (iM30262b2 == 1) {
                do {
                    longArrayList.addLong(readFixed64());
                    if (m29156i()) {
                        return;
                    } else {
                        i4 = this.f36586c;
                    }
                } while (m29165t() == this.f36589f);
                this.f36586c = i4;
                return;
            }
            if (iM30262b2 != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iM29165t2 = m29165t();
            m29155E(iM29165t2);
            int i6 = this.f36586c + iM29165t2;
            while (this.f36586c < i6) {
                longArrayList.addLong(m29163p());
            }
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(5);
            return Float.intBitsToFloat(m29160m());
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readFloatList(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof FloatArrayList)) {
                int iM30262b = WireFormat.m30262b(this.f36589f);
                if (iM30262b == 2) {
                    int iM29165t = m29165t();
                    m29154D(iM29165t);
                    int i5 = this.f36586c + iM29165t;
                    while (this.f36586c < i5) {
                        list.add(Float.valueOf(Float.intBitsToFloat(m29161n())));
                    }
                    return;
                }
                if (iM30262b != 5) {
                    throw InvalidProtocolBufferException.m29765d();
                }
                do {
                    list.add(Float.valueOf(readFloat()));
                    if (m29156i()) {
                        return;
                    } else {
                        i3 = this.f36586c;
                    }
                } while (m29165t() == this.f36589f);
                this.f36586c = i3;
                return;
            }
            FloatArrayList floatArrayList = (FloatArrayList) list;
            int iM30262b2 = WireFormat.m30262b(this.f36589f);
            if (iM30262b2 == 2) {
                int iM29165t2 = m29165t();
                m29154D(iM29165t2);
                int i6 = this.f36586c + iM29165t2;
                while (this.f36586c < i6) {
                    floatArrayList.addFloat(Float.intBitsToFloat(m29161n()));
                }
                return;
            }
            if (iM30262b2 != 5) {
                throw InvalidProtocolBufferException.m29765d();
            }
            do {
                floatArrayList.addFloat(readFloat());
                if (m29156i()) {
                    return;
                } else {
                    i4 = this.f36586c;
                }
            } while (m29165t() == this.f36589f);
            this.f36586c = i4;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public int readInt32() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(0);
            return m29165t();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readInt32List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof IntArrayList)) {
                int iM30262b = WireFormat.m30262b(this.f36589f);
                if (iM30262b == 0) {
                    do {
                        list.add(Integer.valueOf(readInt32()));
                        if (m29156i()) {
                            return;
                        } else {
                            i3 = this.f36586c;
                        }
                    } while (m29165t() == this.f36589f);
                    this.f36586c = i3;
                    return;
                }
                if (iM30262b != 2) {
                    throw InvalidProtocolBufferException.m29765d();
                }
                int iM29165t = this.f36586c + m29165t();
                while (this.f36586c < iM29165t) {
                    list.add(Integer.valueOf(m29165t()));
                }
                m29168x(iM29165t);
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int iM30262b2 = WireFormat.m30262b(this.f36589f);
            if (iM30262b2 == 0) {
                do {
                    intArrayList.addInt(readInt32());
                    if (m29156i()) {
                        return;
                    } else {
                        i4 = this.f36586c;
                    }
                } while (m29165t() == this.f36589f);
                this.f36586c = i4;
                return;
            }
            if (iM30262b2 != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iM29165t2 = this.f36586c + m29165t();
            while (this.f36586c < iM29165t2) {
                intArrayList.addInt(m29165t());
            }
            m29168x(iM29165t2);
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public long readInt64() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(0);
            return m29180u();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readInt64List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof LongArrayList)) {
                int iM30262b = WireFormat.m30262b(this.f36589f);
                if (iM30262b == 0) {
                    do {
                        list.add(Long.valueOf(readInt64()));
                        if (m29156i()) {
                            return;
                        } else {
                            i3 = this.f36586c;
                        }
                    } while (m29165t() == this.f36589f);
                    this.f36586c = i3;
                    return;
                }
                if (iM30262b != 2) {
                    throw InvalidProtocolBufferException.m29765d();
                }
                int iM29165t = this.f36586c + m29165t();
                while (this.f36586c < iM29165t) {
                    list.add(Long.valueOf(m29180u()));
                }
                m29168x(iM29165t);
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int iM30262b2 = WireFormat.m30262b(this.f36589f);
            if (iM30262b2 == 0) {
                do {
                    longArrayList.addLong(readInt64());
                    if (m29156i()) {
                        return;
                    } else {
                        i4 = this.f36586c;
                    }
                } while (m29165t() == this.f36589f);
                this.f36586c = i4;
                return;
            }
            if (iM30262b2 != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iM29165t2 = this.f36586c + m29165t();
            while (this.f36586c < iM29165t2) {
                longArrayList.addLong(m29180u());
            }
            m29168x(iM29165t2);
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public int readSFixed32() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(5);
            return m29160m();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readSFixed32List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof IntArrayList)) {
                int iM30262b = WireFormat.m30262b(this.f36589f);
                if (iM30262b == 2) {
                    int iM29165t = m29165t();
                    m29154D(iM29165t);
                    int i5 = this.f36586c + iM29165t;
                    while (this.f36586c < i5) {
                        list.add(Integer.valueOf(m29161n()));
                    }
                    return;
                }
                if (iM30262b != 5) {
                    throw InvalidProtocolBufferException.m29765d();
                }
                do {
                    list.add(Integer.valueOf(readSFixed32()));
                    if (m29156i()) {
                        return;
                    } else {
                        i3 = this.f36586c;
                    }
                } while (m29165t() == this.f36589f);
                this.f36586c = i3;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int iM30262b2 = WireFormat.m30262b(this.f36589f);
            if (iM30262b2 == 2) {
                int iM29165t2 = m29165t();
                m29154D(iM29165t2);
                int i6 = this.f36586c + iM29165t2;
                while (this.f36586c < i6) {
                    intArrayList.addInt(m29161n());
                }
                return;
            }
            if (iM30262b2 != 5) {
                throw InvalidProtocolBufferException.m29765d();
            }
            do {
                intArrayList.addInt(readSFixed32());
                if (m29156i()) {
                    return;
                } else {
                    i4 = this.f36586c;
                }
            } while (m29165t() == this.f36589f);
            this.f36586c = i4;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public long readSFixed64() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(1);
            return m29162o();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readSFixed64List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof LongArrayList)) {
                int iM30262b = WireFormat.m30262b(this.f36589f);
                if (iM30262b == 1) {
                    do {
                        list.add(Long.valueOf(readSFixed64()));
                        if (m29156i()) {
                            return;
                        } else {
                            i3 = this.f36586c;
                        }
                    } while (m29165t() == this.f36589f);
                    this.f36586c = i3;
                    return;
                }
                if (iM30262b != 2) {
                    throw InvalidProtocolBufferException.m29765d();
                }
                int iM29165t = m29165t();
                m29155E(iM29165t);
                int i5 = this.f36586c + iM29165t;
                while (this.f36586c < i5) {
                    list.add(Long.valueOf(m29163p()));
                }
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int iM30262b2 = WireFormat.m30262b(this.f36589f);
            if (iM30262b2 == 1) {
                do {
                    longArrayList.addLong(readSFixed64());
                    if (m29156i()) {
                        return;
                    } else {
                        i4 = this.f36586c;
                    }
                } while (m29165t() == this.f36589f);
                this.f36586c = i4;
                return;
            }
            if (iM30262b2 != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iM29165t2 = m29165t();
            m29155E(iM29165t2);
            int i6 = this.f36586c + iM29165t2;
            while (this.f36586c < i6) {
                longArrayList.addLong(m29163p());
            }
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public int readSInt32() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(0);
            return CodedInputStream.m29378b(m29165t());
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readSInt32List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof IntArrayList)) {
                int iM30262b = WireFormat.m30262b(this.f36589f);
                if (iM30262b != 0) {
                    if (iM30262b != 2) {
                        throw InvalidProtocolBufferException.m29765d();
                    }
                    int iM29165t = this.f36586c + m29165t();
                    while (this.f36586c < iM29165t) {
                        list.add(Integer.valueOf(CodedInputStream.m29378b(m29165t())));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(readSInt32()));
                    if (m29156i()) {
                        return;
                    } else {
                        i3 = this.f36586c;
                    }
                } while (m29165t() == this.f36589f);
                this.f36586c = i3;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int iM30262b2 = WireFormat.m30262b(this.f36589f);
            if (iM30262b2 != 0) {
                if (iM30262b2 != 2) {
                    throw InvalidProtocolBufferException.m29765d();
                }
                int iM29165t2 = this.f36586c + m29165t();
                while (this.f36586c < iM29165t2) {
                    intArrayList.addInt(CodedInputStream.m29378b(m29165t()));
                }
                return;
            }
            do {
                intArrayList.addInt(readSInt32());
                if (m29156i()) {
                    return;
                } else {
                    i4 = this.f36586c;
                }
            } while (m29165t() == this.f36589f);
            this.f36586c = i4;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public long readSInt64() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(0);
            return CodedInputStream.m29379c(m29180u());
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readSInt64List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof LongArrayList)) {
                int iM30262b = WireFormat.m30262b(this.f36589f);
                if (iM30262b != 0) {
                    if (iM30262b != 2) {
                        throw InvalidProtocolBufferException.m29765d();
                    }
                    int iM29165t = this.f36586c + m29165t();
                    while (this.f36586c < iM29165t) {
                        list.add(Long.valueOf(CodedInputStream.m29379c(m29180u())));
                    }
                    return;
                }
                do {
                    list.add(Long.valueOf(readSInt64()));
                    if (m29156i()) {
                        return;
                    } else {
                        i3 = this.f36586c;
                    }
                } while (m29165t() == this.f36589f);
                this.f36586c = i3;
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int iM30262b2 = WireFormat.m30262b(this.f36589f);
            if (iM30262b2 != 0) {
                if (iM30262b2 != 2) {
                    throw InvalidProtocolBufferException.m29765d();
                }
                int iM29165t2 = this.f36586c + m29165t();
                while (this.f36586c < iM29165t2) {
                    longArrayList.addLong(CodedInputStream.m29379c(m29180u()));
                }
                return;
            }
            do {
                longArrayList.addLong(readSInt64());
                if (m29156i()) {
                    return;
                } else {
                    i4 = this.f36586c;
                }
            } while (m29165t() == this.f36589f);
            this.f36586c = i4;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public String readString() {
            return m29178r(false);
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readStringList(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29179s(list, false);
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readStringListRequireUtf8(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29179s(list, true);
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public String readStringRequireUtf8() {
            return m29178r(true);
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public int readUInt32() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(0);
            return m29165t();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readUInt32List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof IntArrayList)) {
                int iM30262b = WireFormat.m30262b(this.f36589f);
                if (iM30262b != 0) {
                    if (iM30262b != 2) {
                        throw InvalidProtocolBufferException.m29765d();
                    }
                    int iM29165t = this.f36586c + m29165t();
                    while (this.f36586c < iM29165t) {
                        list.add(Integer.valueOf(m29165t()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(readUInt32()));
                    if (m29156i()) {
                        return;
                    } else {
                        i3 = this.f36586c;
                    }
                } while (m29165t() == this.f36589f);
                this.f36586c = i3;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int iM30262b2 = WireFormat.m30262b(this.f36589f);
            if (iM30262b2 != 0) {
                if (iM30262b2 != 2) {
                    throw InvalidProtocolBufferException.m29765d();
                }
                int iM29165t2 = this.f36586c + m29165t();
                while (this.f36586c < iM29165t2) {
                    intArrayList.addInt(m29165t());
                }
                return;
            }
            do {
                intArrayList.addInt(readUInt32());
                if (m29156i()) {
                    return;
                } else {
                    i4 = this.f36586c;
                }
            } while (m29165t() == this.f36589f);
            this.f36586c = i4;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public long readUInt64() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m29169y(0);
            return m29180u();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public void readUInt64List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof LongArrayList)) {
                int iM30262b = WireFormat.m30262b(this.f36589f);
                if (iM30262b == 0) {
                    do {
                        list.add(Long.valueOf(readUInt64()));
                        if (m29156i()) {
                            return;
                        } else {
                            i3 = this.f36586c;
                        }
                    } while (m29165t() == this.f36589f);
                    this.f36586c = i3;
                    return;
                }
                if (iM30262b != 2) {
                    throw InvalidProtocolBufferException.m29765d();
                }
                int iM29165t = this.f36586c + m29165t();
                while (this.f36586c < iM29165t) {
                    list.add(Long.valueOf(m29180u()));
                }
                m29168x(iM29165t);
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int iM30262b2 = WireFormat.m30262b(this.f36589f);
            if (iM30262b2 == 0) {
                do {
                    longArrayList.addLong(readUInt64());
                    if (m29156i()) {
                        return;
                    } else {
                        i4 = this.f36586c;
                    }
                } while (m29165t() == this.f36589f);
                this.f36586c = i4;
                return;
            }
            if (iM30262b2 != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iM29165t2 = this.f36586c + m29165t();
            while (this.f36586c < iM29165t2) {
                longArrayList.addLong(m29180u());
            }
            m29168x(iM29165t2);
        }

        /* JADX INFO: renamed from: s */
        public void m29179s(List list, boolean z2) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i3;
            int i4;
            if (WireFormat.m30262b(this.f36589f) != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            if (!(list instanceof LazyStringList) || z2) {
                do {
                    list.add(m29178r(z2));
                    if (m29156i()) {
                        return;
                    } else {
                        i3 = this.f36586c;
                    }
                } while (m29165t() == this.f36589f);
                this.f36586c = i3;
                return;
            }
            LazyStringList lazyStringList = (LazyStringList) list;
            do {
                lazyStringList.mo29799t(readBytes());
                if (m29156i()) {
                    return;
                } else {
                    i4 = this.f36586c;
                }
            } while (m29165t() == this.f36589f);
            this.f36586c = i4;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public boolean skipField() throws InvalidProtocolBufferException {
            int i3;
            if (m29156i() || (i3 = this.f36589f) == this.f36590g) {
                return false;
            }
            int iM30262b = WireFormat.m30262b(i3);
            if (iM30262b == 0) {
                m29152B();
                return true;
            }
            if (iM30262b == 1) {
                m29170z(8);
                return true;
            }
            if (iM30262b == 2) {
                m29170z(m29165t());
                return true;
            }
            if (iM30262b == 3) {
                m29151A();
                return true;
            }
            if (iM30262b != 5) {
                throw InvalidProtocolBufferException.m29765d();
            }
            m29170z(4);
            return true;
        }

        /* JADX INFO: renamed from: u */
        public long m29180u() throws InvalidProtocolBufferException {
            long j3;
            long j4;
            long j5;
            int i3 = this.f36586c;
            int i4 = this.f36588e;
            if (i4 == i3) {
                throw InvalidProtocolBufferException.m29771m();
            }
            byte[] bArr = this.f36585b;
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f36586c = i5;
                return b3;
            }
            if (i4 - i5 < 9) {
                return m29166v();
            }
            int i6 = i3 + 2;
            int i7 = (bArr[i5] << 7) ^ b3;
            if (i7 < 0) {
                j3 = i7 ^ (-128);
            } else {
                int i8 = i3 + 3;
                int i9 = (bArr[i6] << Ascii.f52490SO) ^ i7;
                if (i9 >= 0) {
                    j3 = i9 ^ 16256;
                    i6 = i8;
                } else {
                    int i10 = i3 + 4;
                    int i11 = i9 ^ (bArr[i8] << Ascii.NAK);
                    if (i11 < 0) {
                        long j6 = (-2080896) ^ i11;
                        i6 = i10;
                        j3 = j6;
                    } else {
                        long j7 = i11;
                        i6 = i3 + 5;
                        long j8 = j7 ^ (((long) bArr[i10]) << 28);
                        if (j8 >= 0) {
                            j5 = 266354560;
                        } else {
                            int i12 = i3 + 6;
                            long j9 = j8 ^ (((long) bArr[i6]) << 35);
                            if (j9 < 0) {
                                j4 = -34093383808L;
                            } else {
                                i6 = i3 + 7;
                                j8 = j9 ^ (((long) bArr[i12]) << 42);
                                if (j8 >= 0) {
                                    j5 = 4363953127296L;
                                } else {
                                    i12 = i3 + 8;
                                    j9 = j8 ^ (((long) bArr[i6]) << 49);
                                    if (j9 < 0) {
                                        j4 = -558586000294016L;
                                    } else {
                                        i6 = i3 + 9;
                                        long j10 = (j9 ^ (((long) bArr[i12]) << 56)) ^ 71499008037633920L;
                                        if (j10 < 0) {
                                            int i13 = i3 + 10;
                                            if (bArr[i6] < 0) {
                                                throw InvalidProtocolBufferException.m29766e();
                                            }
                                            i6 = i13;
                                        }
                                        j3 = j10;
                                    }
                                }
                            }
                            j3 = j9 ^ j4;
                            i6 = i12;
                        }
                        j3 = j8 ^ j5;
                    }
                }
            }
            this.f36586c = i6;
            return j3;
        }
    }

    private BinaryReader() {
    }

    /* synthetic */ BinaryReader(C21861 c21861) {
        this();
    }

    /* JADX INFO: renamed from: h */
    public static BinaryReader m29150h(ByteBuffer byteBuffer, boolean z2) {
        if (byteBuffer.hasArray()) {
            return new SafeHeapReader(byteBuffer, z2);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }
}
