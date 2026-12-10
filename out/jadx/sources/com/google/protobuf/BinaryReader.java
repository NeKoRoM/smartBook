package com.google.protobuf;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@CheckReturnValue
abstract class BinaryReader implements Reader {

    /* JADX INFO: renamed from: com.google.protobuf.BinaryReader$1 */
    static /* synthetic */ class C123961 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f93655a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f93655a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93655a[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93655a[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93655a[WireFormat.FieldType.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f93655a[WireFormat.FieldType.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f93655a[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f93655a[WireFormat.FieldType.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f93655a[WireFormat.FieldType.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f93655a[WireFormat.FieldType.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f93655a[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f93655a[WireFormat.FieldType.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f93655a[WireFormat.FieldType.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f93655a[WireFormat.FieldType.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f93655a[WireFormat.FieldType.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f93655a[WireFormat.FieldType.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f93655a[WireFormat.FieldType.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f93655a[WireFormat.FieldType.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private static final class SafeHeapReader extends BinaryReader {

        /* JADX INFO: renamed from: a */
        private final boolean f93656a;

        /* JADX INFO: renamed from: b */
        private final byte[] f93657b;

        /* JADX INFO: renamed from: c */
        private int f93658c;

        /* JADX INFO: renamed from: d */
        private int f93659d;

        /* JADX INFO: renamed from: e */
        private int f93660e;

        /* JADX INFO: renamed from: f */
        private int f93661f;

        /* JADX INFO: renamed from: A */
        private void m88039A() throws InvalidProtocolBufferException {
            int i3 = this.f93659d;
            int i4 = this.f93658c;
            if (i3 - i4 >= 10) {
                byte[] bArr = this.f93657b;
                int i5 = 0;
                while (i5 < 10) {
                    int i6 = i4 + 1;
                    if (bArr[i4] >= 0) {
                        this.f93658c = i6;
                        return;
                    } else {
                        i5++;
                        i4 = i6;
                    }
                }
            }
            m88040B();
        }

        /* JADX INFO: renamed from: B */
        private void m88040B() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                if (m88044i() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* JADX INFO: renamed from: C */
        private void m88041C(int i3) throws InvalidProtocolBufferException {
            m88054v(i3);
            if ((i3 & 3) != 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        }

        /* JADX INFO: renamed from: D */
        private void m88042D(int i3) throws InvalidProtocolBufferException {
            m88054v(i3);
            if ((i3 & 7) != 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        }

        /* JADX INFO: renamed from: h */
        private boolean m88043h() {
            return this.f93658c == this.f93659d;
        }

        /* JADX INFO: renamed from: i */
        private byte m88044i() throws InvalidProtocolBufferException {
            int i3 = this.f93658c;
            if (i3 == this.f93659d) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f93657b;
            this.f93658c = i3 + 1;
            return bArr[i3];
        }

        /* JADX INFO: renamed from: j */
        private Object m88045j(WireFormat.FieldType fieldType, Class cls, ExtensionRegistryLite extensionRegistryLite) {
            switch (C123961.f93655a[fieldType.ordinal()]) {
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
                    return mo88065g(cls, extensionRegistryLite);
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

        /* JADX INFO: renamed from: k */
        private Object m88046k(Schema schema, ExtensionRegistryLite extensionRegistryLite) {
            Object objNewInstance = schema.newInstance();
            mo88060b(objNewInstance, schema, extensionRegistryLite);
            schema.makeImmutable(objNewInstance);
            return objNewInstance;
        }

        /* JADX INFO: renamed from: l */
        private int m88047l() throws InvalidProtocolBufferException {
            m88054v(4);
            return m88048m();
        }

        /* JADX INFO: renamed from: m */
        private int m88048m() {
            int i3 = this.f93658c;
            byte[] bArr = this.f93657b;
            this.f93658c = i3 + 4;
            return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: n */
        private long m88049n() throws InvalidProtocolBufferException {
            m88054v(8);
            return m88050o();
        }

        /* JADX INFO: renamed from: o */
        private long m88050o() {
            int i3 = this.f93658c;
            byte[] bArr = this.f93657b;
            this.f93658c = i3 + 8;
            return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: p */
        private Object m88051p(Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Object objNewInstance = schema.newInstance();
            mo88061c(objNewInstance, schema, extensionRegistryLite);
            schema.makeImmutable(objNewInstance);
            return objNewInstance;
        }

        /* JADX INFO: renamed from: s */
        private int m88052s() throws InvalidProtocolBufferException {
            int i3;
            int i4 = this.f93658c;
            int i5 = this.f93659d;
            if (i5 == i4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f93657b;
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.f93658c = i6;
                return b3;
            }
            if (i5 - i6 < 9) {
                return (int) m88053u();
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
                                                throw InvalidProtocolBufferException.malformedVarint();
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
            this.f93658c = i7;
            return i3;
        }

        /* JADX INFO: renamed from: u */
        private long m88053u() throws InvalidProtocolBufferException {
            long j3 = 0;
            for (int i3 = 0; i3 < 64; i3 += 7) {
                byte bM88044i = m88044i();
                j3 |= ((long) (bM88044i & Ascii.DEL)) << i3;
                if ((bM88044i & 128) == 0) {
                    return j3;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* JADX INFO: renamed from: v */
        private void m88054v(int i3) throws InvalidProtocolBufferException {
            if (i3 < 0 || i3 > this.f93659d - this.f93658c) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        /* JADX INFO: renamed from: w */
        private void m88055w(int i3) throws InvalidProtocolBufferException {
            if (this.f93658c != i3) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        /* JADX INFO: renamed from: x */
        private void m88056x(int i3) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (WireFormat.getTagWireType(this.f93660e) != i3) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }

        /* JADX INFO: renamed from: y */
        private void m88057y(int i3) throws InvalidProtocolBufferException {
            m88054v(i3);
            this.f93658c += i3;
        }

        /* JADX INFO: renamed from: z */
        private void m88058z() throws InvalidProtocolBufferException {
            int i3 = this.f93661f;
            this.f93661f = WireFormat.makeTag(WireFormat.getTagFieldNumber(this.f93660e), 4);
            while (getFieldNumber() != Integer.MAX_VALUE && skipField()) {
            }
            if (this.f93660e != this.f93661f) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            this.f93661f = i3;
        }

        @Override // com.google.protobuf.Reader
        /* JADX INFO: renamed from: a */
        public void mo88059a(Map map, MapEntryLite.Metadata metadata, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            m88056x(2);
            int iM88052s = m88052s();
            m88054v(iM88052s);
            int i3 = this.f93659d;
            this.f93659d = this.f93658c + iM88052s;
            try {
                Object objM88045j = metadata.f93885b;
                Object objM88045j2 = metadata.f93887d;
                while (true) {
                    int fieldNumber = getFieldNumber();
                    if (fieldNumber == Integer.MAX_VALUE) {
                        map.put(objM88045j, objM88045j2);
                        this.f93659d = i3;
                        return;
                    } else if (fieldNumber == 1) {
                        objM88045j = m88045j(metadata.f93884a, null, null);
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
                        objM88045j2 = m88045j(metadata.f93886c, metadata.f93887d.getClass(), extensionRegistryLite);
                    }
                }
            } catch (Throwable th) {
                this.f93659d = i3;
                throw th;
            }
        }

        @Override // com.google.protobuf.Reader
        /* JADX INFO: renamed from: b */
        public void mo88060b(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
            int i3 = this.f93661f;
            this.f93661f = WireFormat.makeTag(WireFormat.getTagFieldNumber(this.f93660e), 4);
            try {
                schema.mo88539c(obj, this, extensionRegistryLite);
                if (this.f93660e != this.f93661f) {
                    throw InvalidProtocolBufferException.parseFailure();
                }
                this.f93661f = i3;
            } catch (Throwable th) {
                this.f93661f = i3;
                throw th;
            }
        }

        @Override // com.google.protobuf.Reader
        /* JADX INFO: renamed from: c */
        public void mo88061c(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            int iM88052s = m88052s();
            m88054v(iM88052s);
            int i3 = this.f93659d;
            int i4 = this.f93658c + iM88052s;
            this.f93659d = i4;
            try {
                schema.mo88539c(obj, this, extensionRegistryLite);
                if (this.f93658c != i4) {
                    throw InvalidProtocolBufferException.parseFailure();
                }
                this.f93659d = i3;
            } catch (Throwable th) {
                this.f93659d = i3;
                throw th;
            }
        }

        @Override // com.google.protobuf.Reader
        /* JADX INFO: renamed from: d */
        public void mo88062d(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i3;
            if (WireFormat.getTagWireType(this.f93660e) != 3) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int i4 = this.f93660e;
            do {
                list.add(m88046k(schema, extensionRegistryLite));
                if (m88043h()) {
                    return;
                } else {
                    i3 = this.f93658c;
                }
            } while (m88052s() == i4);
            this.f93658c = i3;
        }

        @Override // com.google.protobuf.Reader
        /* JADX INFO: renamed from: e */
        public void mo88063e(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i3;
            if (WireFormat.getTagWireType(this.f93660e) != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int i4 = this.f93660e;
            do {
                list.add(m88051p(schema, extensionRegistryLite));
                if (m88043h()) {
                    return;
                } else {
                    i3 = this.f93658c;
                }
            } while (m88052s() == i4);
            this.f93658c = i3;
        }

        @Override // com.google.protobuf.Reader
        /* JADX INFO: renamed from: f */
        public Object mo88064f(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(3);
            return m88046k(Protobuf.m88553a().m88555c(cls), extensionRegistryLite);
        }

        @Override // com.google.protobuf.Reader
        /* JADX INFO: renamed from: g */
        public Object mo88065g(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(2);
            return m88051p(Protobuf.m88553a().m88555c(cls), extensionRegistryLite);
        }

        @Override // com.google.protobuf.Reader
        public int getFieldNumber() throws InvalidProtocolBufferException {
            if (m88043h()) {
                return Integer.MAX_VALUE;
            }
            int iM88052s = m88052s();
            this.f93660e = iM88052s;
            if (iM88052s == this.f93661f) {
                return Integer.MAX_VALUE;
            }
            return WireFormat.getTagFieldNumber(iM88052s);
        }

        @Override // com.google.protobuf.Reader
        public int getTag() {
            return this.f93660e;
        }

        /* JADX INFO: renamed from: q */
        public String m88066q(boolean z2) throws InvalidProtocolBufferException {
            m88056x(2);
            int iM88052s = m88052s();
            if (iM88052s == 0) {
                return "";
            }
            m88054v(iM88052s);
            if (z2) {
                byte[] bArr = this.f93657b;
                int i3 = this.f93658c;
                if (!Utf8.m88817u(bArr, i3, i3 + iM88052s)) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
            }
            String str = new String(this.f93657b, this.f93658c, iM88052s, Internal.UTF_8);
            this.f93658c += iM88052s;
            return str;
        }

        /* JADX INFO: renamed from: r */
        public void m88067r(List list, boolean z2) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i3;
            int i4;
            if (WireFormat.getTagWireType(this.f93660e) != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            if (!(list instanceof LazyStringList) || z2) {
                do {
                    list.add(m88066q(z2));
                    if (m88043h()) {
                        return;
                    } else {
                        i3 = this.f93658c;
                    }
                } while (m88052s() == this.f93660e);
                this.f93658c = i3;
                return;
            }
            LazyStringList lazyStringList = (LazyStringList) list;
            do {
                lazyStringList.add(readBytes());
                if (m88043h()) {
                    return;
                } else {
                    i4 = this.f93658c;
                }
            } while (m88052s() == this.f93660e);
            this.f93658c = i4;
        }

        @Override // com.google.protobuf.Reader
        public boolean readBool() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(0);
            return m88052s() != 0;
        }

        @Override // com.google.protobuf.Reader
        public void readBoolList(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof BooleanArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f93660e);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iM88052s = this.f93658c + m88052s();
                    while (this.f93658c < iM88052s) {
                        list.add(Boolean.valueOf(m88052s() != 0));
                    }
                    m88055w(iM88052s);
                    return;
                }
                do {
                    list.add(Boolean.valueOf(readBool()));
                    if (m88043h()) {
                        return;
                    } else {
                        i3 = this.f93658c;
                    }
                } while (m88052s() == this.f93660e);
                this.f93658c = i3;
                return;
            }
            BooleanArrayList booleanArrayList = (BooleanArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f93660e);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iM88052s2 = this.f93658c + m88052s();
                while (this.f93658c < iM88052s2) {
                    booleanArrayList.addBoolean(m88052s() != 0);
                }
                m88055w(iM88052s2);
                return;
            }
            do {
                booleanArrayList.addBoolean(readBool());
                if (m88043h()) {
                    return;
                } else {
                    i4 = this.f93658c;
                }
            } while (m88052s() == this.f93660e);
            this.f93658c = i4;
        }

        @Override // com.google.protobuf.Reader
        public ByteString readBytes() throws InvalidProtocolBufferException {
            m88056x(2);
            int iM88052s = m88052s();
            if (iM88052s == 0) {
                return ByteString.EMPTY;
            }
            m88054v(iM88052s);
            ByteString byteStringWrap = this.f93656a ? ByteString.wrap(this.f93657b, this.f93658c, iM88052s) : ByteString.copyFrom(this.f93657b, this.f93658c, iM88052s);
            this.f93658c += iM88052s;
            return byteStringWrap;
        }

        @Override // com.google.protobuf.Reader
        public void readBytesList(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i3;
            if (WireFormat.getTagWireType(this.f93660e) != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(readBytes());
                if (m88043h()) {
                    return;
                } else {
                    i3 = this.f93658c;
                }
            } while (m88052s() == this.f93660e);
            this.f93658c = i3;
        }

        @Override // com.google.protobuf.Reader
        public double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(1);
            return Double.longBitsToDouble(m88049n());
        }

        @Override // com.google.protobuf.Reader
        public void readDoubleList(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof DoubleArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f93660e);
                if (tagWireType == 1) {
                    do {
                        list.add(Double.valueOf(readDouble()));
                        if (m88043h()) {
                            return;
                        } else {
                            i3 = this.f93658c;
                        }
                    } while (m88052s() == this.f93660e);
                    this.f93658c = i3;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iM88052s = m88052s();
                m88042D(iM88052s);
                int i5 = this.f93658c + iM88052s;
                while (this.f93658c < i5) {
                    list.add(Double.valueOf(Double.longBitsToDouble(m88050o())));
                }
                return;
            }
            DoubleArrayList doubleArrayList = (DoubleArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f93660e);
            if (tagWireType2 == 1) {
                do {
                    doubleArrayList.addDouble(readDouble());
                    if (m88043h()) {
                        return;
                    } else {
                        i4 = this.f93658c;
                    }
                } while (m88052s() == this.f93660e);
                this.f93658c = i4;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iM88052s2 = m88052s();
            m88042D(iM88052s2);
            int i6 = this.f93658c + iM88052s2;
            while (this.f93658c < i6) {
                doubleArrayList.addDouble(Double.longBitsToDouble(m88050o()));
            }
        }

        @Override // com.google.protobuf.Reader
        public int readEnum() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(0);
            return m88052s();
        }

        @Override // com.google.protobuf.Reader
        public void readEnumList(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof IntArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f93660e);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iM88052s = this.f93658c + m88052s();
                    while (this.f93658c < iM88052s) {
                        list.add(Integer.valueOf(m88052s()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(readEnum()));
                    if (m88043h()) {
                        return;
                    } else {
                        i3 = this.f93658c;
                    }
                } while (m88052s() == this.f93660e);
                this.f93658c = i3;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f93660e);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iM88052s2 = this.f93658c + m88052s();
                while (this.f93658c < iM88052s2) {
                    intArrayList.addInt(m88052s());
                }
                return;
            }
            do {
                intArrayList.addInt(readEnum());
                if (m88043h()) {
                    return;
                } else {
                    i4 = this.f93658c;
                }
            } while (m88052s() == this.f93660e);
            this.f93658c = i4;
        }

        @Override // com.google.protobuf.Reader
        public int readFixed32() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(5);
            return m88047l();
        }

        @Override // com.google.protobuf.Reader
        public void readFixed32List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof IntArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f93660e);
                if (tagWireType == 2) {
                    int iM88052s = m88052s();
                    m88041C(iM88052s);
                    int i5 = this.f93658c + iM88052s;
                    while (this.f93658c < i5) {
                        list.add(Integer.valueOf(m88048m()));
                    }
                    return;
                }
                if (tagWireType != 5) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    list.add(Integer.valueOf(readFixed32()));
                    if (m88043h()) {
                        return;
                    } else {
                        i3 = this.f93658c;
                    }
                } while (m88052s() == this.f93660e);
                this.f93658c = i3;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f93660e);
            if (tagWireType2 == 2) {
                int iM88052s2 = m88052s();
                m88041C(iM88052s2);
                int i6 = this.f93658c + iM88052s2;
                while (this.f93658c < i6) {
                    intArrayList.addInt(m88048m());
                }
                return;
            }
            if (tagWireType2 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                intArrayList.addInt(readFixed32());
                if (m88043h()) {
                    return;
                } else {
                    i4 = this.f93658c;
                }
            } while (m88052s() == this.f93660e);
            this.f93658c = i4;
        }

        @Override // com.google.protobuf.Reader
        public long readFixed64() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(1);
            return m88049n();
        }

        @Override // com.google.protobuf.Reader
        public void readFixed64List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof LongArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f93660e);
                if (tagWireType == 1) {
                    do {
                        list.add(Long.valueOf(readFixed64()));
                        if (m88043h()) {
                            return;
                        } else {
                            i3 = this.f93658c;
                        }
                    } while (m88052s() == this.f93660e);
                    this.f93658c = i3;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iM88052s = m88052s();
                m88042D(iM88052s);
                int i5 = this.f93658c + iM88052s;
                while (this.f93658c < i5) {
                    list.add(Long.valueOf(m88050o()));
                }
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f93660e);
            if (tagWireType2 == 1) {
                do {
                    longArrayList.addLong(readFixed64());
                    if (m88043h()) {
                        return;
                    } else {
                        i4 = this.f93658c;
                    }
                } while (m88052s() == this.f93660e);
                this.f93658c = i4;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iM88052s2 = m88052s();
            m88042D(iM88052s2);
            int i6 = this.f93658c + iM88052s2;
            while (this.f93658c < i6) {
                longArrayList.addLong(m88050o());
            }
        }

        @Override // com.google.protobuf.Reader
        public float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(5);
            return Float.intBitsToFloat(m88047l());
        }

        @Override // com.google.protobuf.Reader
        public void readFloatList(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof FloatArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f93660e);
                if (tagWireType == 2) {
                    int iM88052s = m88052s();
                    m88041C(iM88052s);
                    int i5 = this.f93658c + iM88052s;
                    while (this.f93658c < i5) {
                        list.add(Float.valueOf(Float.intBitsToFloat(m88048m())));
                    }
                    return;
                }
                if (tagWireType != 5) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    list.add(Float.valueOf(readFloat()));
                    if (m88043h()) {
                        return;
                    } else {
                        i3 = this.f93658c;
                    }
                } while (m88052s() == this.f93660e);
                this.f93658c = i3;
                return;
            }
            FloatArrayList floatArrayList = (FloatArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f93660e);
            if (tagWireType2 == 2) {
                int iM88052s2 = m88052s();
                m88041C(iM88052s2);
                int i6 = this.f93658c + iM88052s2;
                while (this.f93658c < i6) {
                    floatArrayList.addFloat(Float.intBitsToFloat(m88048m()));
                }
                return;
            }
            if (tagWireType2 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                floatArrayList.addFloat(readFloat());
                if (m88043h()) {
                    return;
                } else {
                    i4 = this.f93658c;
                }
            } while (m88052s() == this.f93660e);
            this.f93658c = i4;
        }

        @Override // com.google.protobuf.Reader
        public int readInt32() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(0);
            return m88052s();
        }

        @Override // com.google.protobuf.Reader
        public void readInt32List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof IntArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f93660e);
                if (tagWireType == 0) {
                    do {
                        list.add(Integer.valueOf(readInt32()));
                        if (m88043h()) {
                            return;
                        } else {
                            i3 = this.f93658c;
                        }
                    } while (m88052s() == this.f93660e);
                    this.f93658c = i3;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iM88052s = this.f93658c + m88052s();
                while (this.f93658c < iM88052s) {
                    list.add(Integer.valueOf(m88052s()));
                }
                m88055w(iM88052s);
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f93660e);
            if (tagWireType2 == 0) {
                do {
                    intArrayList.addInt(readInt32());
                    if (m88043h()) {
                        return;
                    } else {
                        i4 = this.f93658c;
                    }
                } while (m88052s() == this.f93660e);
                this.f93658c = i4;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iM88052s2 = this.f93658c + m88052s();
            while (this.f93658c < iM88052s2) {
                intArrayList.addInt(m88052s());
            }
            m88055w(iM88052s2);
        }

        @Override // com.google.protobuf.Reader
        public long readInt64() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(0);
            return m88068t();
        }

        @Override // com.google.protobuf.Reader
        public void readInt64List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof LongArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f93660e);
                if (tagWireType == 0) {
                    do {
                        list.add(Long.valueOf(readInt64()));
                        if (m88043h()) {
                            return;
                        } else {
                            i3 = this.f93658c;
                        }
                    } while (m88052s() == this.f93660e);
                    this.f93658c = i3;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iM88052s = this.f93658c + m88052s();
                while (this.f93658c < iM88052s) {
                    list.add(Long.valueOf(m88068t()));
                }
                m88055w(iM88052s);
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f93660e);
            if (tagWireType2 == 0) {
                do {
                    longArrayList.addLong(readInt64());
                    if (m88043h()) {
                        return;
                    } else {
                        i4 = this.f93658c;
                    }
                } while (m88052s() == this.f93660e);
                this.f93658c = i4;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iM88052s2 = this.f93658c + m88052s();
            while (this.f93658c < iM88052s2) {
                longArrayList.addLong(m88068t());
            }
            m88055w(iM88052s2);
        }

        @Override // com.google.protobuf.Reader
        public int readSFixed32() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(5);
            return m88047l();
        }

        @Override // com.google.protobuf.Reader
        public void readSFixed32List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof IntArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f93660e);
                if (tagWireType == 2) {
                    int iM88052s = m88052s();
                    m88041C(iM88052s);
                    int i5 = this.f93658c + iM88052s;
                    while (this.f93658c < i5) {
                        list.add(Integer.valueOf(m88048m()));
                    }
                    return;
                }
                if (tagWireType != 5) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    list.add(Integer.valueOf(readSFixed32()));
                    if (m88043h()) {
                        return;
                    } else {
                        i3 = this.f93658c;
                    }
                } while (m88052s() == this.f93660e);
                this.f93658c = i3;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f93660e);
            if (tagWireType2 == 2) {
                int iM88052s2 = m88052s();
                m88041C(iM88052s2);
                int i6 = this.f93658c + iM88052s2;
                while (this.f93658c < i6) {
                    intArrayList.addInt(m88048m());
                }
                return;
            }
            if (tagWireType2 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                intArrayList.addInt(readSFixed32());
                if (m88043h()) {
                    return;
                } else {
                    i4 = this.f93658c;
                }
            } while (m88052s() == this.f93660e);
            this.f93658c = i4;
        }

        @Override // com.google.protobuf.Reader
        public long readSFixed64() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(1);
            return m88049n();
        }

        @Override // com.google.protobuf.Reader
        public void readSFixed64List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof LongArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f93660e);
                if (tagWireType == 1) {
                    do {
                        list.add(Long.valueOf(readSFixed64()));
                        if (m88043h()) {
                            return;
                        } else {
                            i3 = this.f93658c;
                        }
                    } while (m88052s() == this.f93660e);
                    this.f93658c = i3;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iM88052s = m88052s();
                m88042D(iM88052s);
                int i5 = this.f93658c + iM88052s;
                while (this.f93658c < i5) {
                    list.add(Long.valueOf(m88050o()));
                }
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f93660e);
            if (tagWireType2 == 1) {
                do {
                    longArrayList.addLong(readSFixed64());
                    if (m88043h()) {
                        return;
                    } else {
                        i4 = this.f93658c;
                    }
                } while (m88052s() == this.f93660e);
                this.f93658c = i4;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iM88052s2 = m88052s();
            m88042D(iM88052s2);
            int i6 = this.f93658c + iM88052s2;
            while (this.f93658c < i6) {
                longArrayList.addLong(m88050o());
            }
        }

        @Override // com.google.protobuf.Reader
        public int readSInt32() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(0);
            return CodedInputStream.decodeZigZag32(m88052s());
        }

        @Override // com.google.protobuf.Reader
        public void readSInt32List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof IntArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f93660e);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iM88052s = this.f93658c + m88052s();
                    while (this.f93658c < iM88052s) {
                        list.add(Integer.valueOf(CodedInputStream.decodeZigZag32(m88052s())));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(readSInt32()));
                    if (m88043h()) {
                        return;
                    } else {
                        i3 = this.f93658c;
                    }
                } while (m88052s() == this.f93660e);
                this.f93658c = i3;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f93660e);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iM88052s2 = this.f93658c + m88052s();
                while (this.f93658c < iM88052s2) {
                    intArrayList.addInt(CodedInputStream.decodeZigZag32(m88052s()));
                }
                return;
            }
            do {
                intArrayList.addInt(readSInt32());
                if (m88043h()) {
                    return;
                } else {
                    i4 = this.f93658c;
                }
            } while (m88052s() == this.f93660e);
            this.f93658c = i4;
        }

        @Override // com.google.protobuf.Reader
        public long readSInt64() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(0);
            return CodedInputStream.decodeZigZag64(m88068t());
        }

        @Override // com.google.protobuf.Reader
        public void readSInt64List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof LongArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f93660e);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iM88052s = this.f93658c + m88052s();
                    while (this.f93658c < iM88052s) {
                        list.add(Long.valueOf(CodedInputStream.decodeZigZag64(m88068t())));
                    }
                    return;
                }
                do {
                    list.add(Long.valueOf(readSInt64()));
                    if (m88043h()) {
                        return;
                    } else {
                        i3 = this.f93658c;
                    }
                } while (m88052s() == this.f93660e);
                this.f93658c = i3;
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f93660e);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iM88052s2 = this.f93658c + m88052s();
                while (this.f93658c < iM88052s2) {
                    longArrayList.addLong(CodedInputStream.decodeZigZag64(m88068t()));
                }
                return;
            }
            do {
                longArrayList.addLong(readSInt64());
                if (m88043h()) {
                    return;
                } else {
                    i4 = this.f93658c;
                }
            } while (m88052s() == this.f93660e);
            this.f93658c = i4;
        }

        @Override // com.google.protobuf.Reader
        public String readString() {
            return m88066q(false);
        }

        @Override // com.google.protobuf.Reader
        public void readStringList(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88067r(list, false);
        }

        @Override // com.google.protobuf.Reader
        public void readStringListRequireUtf8(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88067r(list, true);
        }

        @Override // com.google.protobuf.Reader
        public String readStringRequireUtf8() {
            return m88066q(true);
        }

        @Override // com.google.protobuf.Reader
        public int readUInt32() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(0);
            return m88052s();
        }

        @Override // com.google.protobuf.Reader
        public void readUInt32List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof IntArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f93660e);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iM88052s = this.f93658c + m88052s();
                    while (this.f93658c < iM88052s) {
                        list.add(Integer.valueOf(m88052s()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(readUInt32()));
                    if (m88043h()) {
                        return;
                    } else {
                        i3 = this.f93658c;
                    }
                } while (m88052s() == this.f93660e);
                this.f93658c = i3;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f93660e);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iM88052s2 = this.f93658c + m88052s();
                while (this.f93658c < iM88052s2) {
                    intArrayList.addInt(m88052s());
                }
                return;
            }
            do {
                intArrayList.addInt(readUInt32());
                if (m88043h()) {
                    return;
                } else {
                    i4 = this.f93658c;
                }
            } while (m88052s() == this.f93660e);
            this.f93658c = i4;
        }

        @Override // com.google.protobuf.Reader
        public long readUInt64() throws InvalidProtocolBufferException.InvalidWireTypeException {
            m88056x(0);
            return m88068t();
        }

        @Override // com.google.protobuf.Reader
        public void readUInt64List(List list) throws InvalidProtocolBufferException {
            int i3;
            int i4;
            if (!(list instanceof LongArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f93660e);
                if (tagWireType == 0) {
                    do {
                        list.add(Long.valueOf(readUInt64()));
                        if (m88043h()) {
                            return;
                        } else {
                            i3 = this.f93658c;
                        }
                    } while (m88052s() == this.f93660e);
                    this.f93658c = i3;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iM88052s = this.f93658c + m88052s();
                while (this.f93658c < iM88052s) {
                    list.add(Long.valueOf(m88068t()));
                }
                m88055w(iM88052s);
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f93660e);
            if (tagWireType2 == 0) {
                do {
                    longArrayList.addLong(readUInt64());
                    if (m88043h()) {
                        return;
                    } else {
                        i4 = this.f93658c;
                    }
                } while (m88052s() == this.f93660e);
                this.f93658c = i4;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iM88052s2 = this.f93658c + m88052s();
            while (this.f93658c < iM88052s2) {
                longArrayList.addLong(m88068t());
            }
            m88055w(iM88052s2);
        }

        @Override // com.google.protobuf.Reader
        public boolean skipField() throws InvalidProtocolBufferException {
            int i3;
            if (m88043h() || (i3 = this.f93660e) == this.f93661f) {
                return false;
            }
            int tagWireType = WireFormat.getTagWireType(i3);
            if (tagWireType == 0) {
                m88039A();
                return true;
            }
            if (tagWireType == 1) {
                m88057y(8);
                return true;
            }
            if (tagWireType == 2) {
                m88057y(m88052s());
                return true;
            }
            if (tagWireType == 3) {
                m88058z();
                return true;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            m88057y(4);
            return true;
        }

        /* JADX INFO: renamed from: t */
        public long m88068t() throws InvalidProtocolBufferException {
            long j3;
            long j4;
            long j5;
            int i3 = this.f93658c;
            int i4 = this.f93659d;
            if (i4 == i3) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f93657b;
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f93658c = i5;
                return b3;
            }
            if (i4 - i5 < 9) {
                return m88053u();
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
                                                throw InvalidProtocolBufferException.malformedVarint();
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
            this.f93658c = i6;
            return j3;
        }
    }
}
