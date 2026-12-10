package com.google.protobuf;

import com.applovin.exoplayer2.common.base.Ascii;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
final class ArrayDecoders {

    /* JADX INFO: renamed from: a */
    private static volatile int f93648a = 100;

    /* JADX INFO: renamed from: com.google.protobuf.ArrayDecoders$1 */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class C123951 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f93649a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f93649a = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93649a[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93649a[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93649a[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f93649a[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f93649a[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f93649a[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f93649a[WireFormat.FieldType.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f93649a[WireFormat.FieldType.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f93649a[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f93649a[WireFormat.FieldType.BOOL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f93649a[WireFormat.FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f93649a[WireFormat.FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f93649a[WireFormat.FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f93649a[WireFormat.FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f93649a[WireFormat.FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f93649a[WireFormat.FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f93649a[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    static final class Registers {

        /* JADX INFO: renamed from: a */
        public int f93650a;

        /* JADX INFO: renamed from: b */
        public long f93651b;

        /* JADX INFO: renamed from: c */
        public Object f93652c;

        /* JADX INFO: renamed from: d */
        public final ExtensionRegistryLite f93653d;

        /* JADX INFO: renamed from: e */
        public int f93654e;

        Registers(ExtensionRegistryLite extensionRegistryLite) {
            extensionRegistryLite.getClass();
            this.f93653d = extensionRegistryLite;
        }
    }

    /* JADX INFO: renamed from: A */
    static int m87996A(byte[] bArr, int i3, Internal.ProtobufList protobufList, Registers registers) throws InvalidProtocolBufferException {
        LongArrayList longArrayList = (LongArrayList) protobufList;
        int iM88005J = m88005J(bArr, i3, registers);
        int i4 = registers.f93650a + iM88005J;
        while (iM88005J < i4) {
            iM88005J = m88008M(bArr, iM88005J, registers);
            longArrayList.addLong(registers.f93651b);
        }
        if (iM88005J == i4) {
            return iM88005J;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* JADX INFO: renamed from: B */
    static int m87997B(int i3, byte[] bArr, int i4, int i5, Internal.ProtobufList protobufList, Registers registers) {
        IntArrayList intArrayList = (IntArrayList) protobufList;
        int iM88005J = m88005J(bArr, i4, registers);
        intArrayList.addInt(CodedInputStream.decodeZigZag32(registers.f93650a));
        while (iM88005J < i5) {
            int iM88005J2 = m88005J(bArr, iM88005J, registers);
            if (i3 != registers.f93650a) {
                break;
            }
            iM88005J = m88005J(bArr, iM88005J2, registers);
            intArrayList.addInt(CodedInputStream.decodeZigZag32(registers.f93650a));
        }
        return iM88005J;
    }

    /* JADX INFO: renamed from: C */
    static int m87998C(int i3, byte[] bArr, int i4, int i5, Internal.ProtobufList protobufList, Registers registers) {
        LongArrayList longArrayList = (LongArrayList) protobufList;
        int iM88008M = m88008M(bArr, i4, registers);
        longArrayList.addLong(CodedInputStream.decodeZigZag64(registers.f93651b));
        while (iM88008M < i5) {
            int iM88005J = m88005J(bArr, iM88008M, registers);
            if (i3 != registers.f93650a) {
                break;
            }
            iM88008M = m88008M(bArr, iM88005J, registers);
            longArrayList.addLong(CodedInputStream.decodeZigZag64(registers.f93651b));
        }
        return iM88008M;
    }

    /* JADX INFO: renamed from: D */
    static int m87999D(byte[] bArr, int i3, Registers registers) throws InvalidProtocolBufferException {
        int iM88005J = m88005J(bArr, i3, registers);
        int i4 = registers.f93650a;
        if (i4 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i4 == 0) {
            registers.f93652c = "";
            return iM88005J;
        }
        registers.f93652c = new String(bArr, iM88005J, i4, Internal.UTF_8);
        return iM88005J + i4;
    }

    /* JADX INFO: renamed from: E */
    static int m88000E(int i3, byte[] bArr, int i4, int i5, Internal.ProtobufList protobufList, Registers registers) throws InvalidProtocolBufferException {
        int iM88005J = m88005J(bArr, i4, registers);
        int i6 = registers.f93650a;
        if (i6 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i6 == 0) {
            protobufList.add("");
        } else {
            protobufList.add(new String(bArr, iM88005J, i6, Internal.UTF_8));
            iM88005J += i6;
        }
        while (iM88005J < i5) {
            int iM88005J2 = m88005J(bArr, iM88005J, registers);
            if (i3 != registers.f93650a) {
                break;
            }
            iM88005J = m88005J(bArr, iM88005J2, registers);
            int i7 = registers.f93650a;
            if (i7 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i7 == 0) {
                protobufList.add("");
            } else {
                protobufList.add(new String(bArr, iM88005J, i7, Internal.UTF_8));
                iM88005J += i7;
            }
        }
        return iM88005J;
    }

    /* JADX INFO: renamed from: F */
    static int m88001F(int i3, byte[] bArr, int i4, int i5, Internal.ProtobufList protobufList, Registers registers) throws InvalidProtocolBufferException {
        int iM88005J = m88005J(bArr, i4, registers);
        int i6 = registers.f93650a;
        if (i6 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i6 == 0) {
            protobufList.add("");
        } else {
            int i7 = iM88005J + i6;
            if (!Utf8.m88817u(bArr, iM88005J, i7)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            protobufList.add(new String(bArr, iM88005J, i6, Internal.UTF_8));
            iM88005J = i7;
        }
        while (iM88005J < i5) {
            int iM88005J2 = m88005J(bArr, iM88005J, registers);
            if (i3 != registers.f93650a) {
                break;
            }
            iM88005J = m88005J(bArr, iM88005J2, registers);
            int i8 = registers.f93650a;
            if (i8 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i8 == 0) {
                protobufList.add("");
            } else {
                int i9 = iM88005J + i8;
                if (!Utf8.m88817u(bArr, iM88005J, i9)) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                protobufList.add(new String(bArr, iM88005J, i8, Internal.UTF_8));
                iM88005J = i9;
            }
        }
        return iM88005J;
    }

    /* JADX INFO: renamed from: G */
    static int m88002G(byte[] bArr, int i3, Registers registers) throws InvalidProtocolBufferException {
        int iM88005J = m88005J(bArr, i3, registers);
        int i4 = registers.f93650a;
        if (i4 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i4 == 0) {
            registers.f93652c = "";
            return iM88005J;
        }
        registers.f93652c = Utf8.m88804h(bArr, iM88005J, i4);
        return iM88005J + i4;
    }

    /* JADX INFO: renamed from: H */
    static int m88003H(int i3, byte[] bArr, int i4, int i5, UnknownFieldSetLite unknownFieldSetLite, Registers registers) throws InvalidProtocolBufferException {
        if (WireFormat.getTagFieldNumber(i3) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int tagWireType = WireFormat.getTagWireType(i3);
        if (tagWireType == 0) {
            int iM88008M = m88008M(bArr, i4, registers);
            unknownFieldSetLite.storeField(i3, Long.valueOf(registers.f93651b));
            return iM88008M;
        }
        if (tagWireType == 1) {
            unknownFieldSetLite.storeField(i3, Long.valueOf(m88023k(bArr, i4)));
            return i4 + 8;
        }
        if (tagWireType == 2) {
            int iM88005J = m88005J(bArr, i4, registers);
            int i6 = registers.f93650a;
            if (i6 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i6 > bArr.length - iM88005J) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i6 == 0) {
                unknownFieldSetLite.storeField(i3, ByteString.EMPTY);
            } else {
                unknownFieldSetLite.storeField(i3, ByteString.copyFrom(bArr, iM88005J, i6));
            }
            return iM88005J + i6;
        }
        if (tagWireType != 3) {
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidTag();
            }
            unknownFieldSetLite.storeField(i3, Integer.valueOf(m88021i(bArr, i4)));
            return i4 + 4;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        int i7 = (i3 & (-8)) | 4;
        int i8 = registers.f93654e + 1;
        registers.f93654e = i8;
        m88013a(i8);
        int i9 = 0;
        while (i4 < i5) {
            int iM88005J2 = m88005J(bArr, i4, registers);
            int i10 = registers.f93650a;
            if (i10 == i7) {
                i9 = i10;
                i4 = iM88005J2;
                break;
            }
            i9 = i10;
            i4 = m88003H(i10, bArr, iM88005J2, i5, unknownFieldSetLiteNewInstance, registers);
        }
        registers.f93654e--;
        if (i4 > i5 || i9 != i7) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        unknownFieldSetLite.storeField(i3, unknownFieldSetLiteNewInstance);
        return i4;
    }

    /* JADX INFO: renamed from: I */
    static int m88004I(int i3, byte[] bArr, int i4, Registers registers) {
        int i5 = i3 & 127;
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            registers.f93650a = i5 | (b3 << 7);
            return i6;
        }
        int i7 = i5 | ((b3 & Ascii.DEL) << 7);
        int i8 = i4 + 2;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            registers.f93650a = i7 | (b4 << Ascii.f52490SO);
            return i8;
        }
        int i9 = i7 | ((b4 & Ascii.DEL) << 14);
        int i10 = i4 + 3;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            registers.f93650a = i9 | (b5 << Ascii.NAK);
            return i10;
        }
        int i11 = i9 | ((b5 & Ascii.DEL) << 21);
        int i12 = i4 + 4;
        byte b6 = bArr[i10];
        if (b6 >= 0) {
            registers.f93650a = i11 | (b6 << Ascii.f52483FS);
            return i12;
        }
        int i13 = i11 | ((b6 & Ascii.DEL) << 28);
        while (true) {
            int i14 = i12 + 1;
            if (bArr[i12] >= 0) {
                registers.f93650a = i13;
                return i14;
            }
            i12 = i14;
        }
    }

    /* JADX INFO: renamed from: J */
    static int m88005J(byte[] bArr, int i3, Registers registers) {
        int i4 = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 < 0) {
            return m88004I(b3, bArr, i4, registers);
        }
        registers.f93650a = b3;
        return i4;
    }

    /* JADX INFO: renamed from: K */
    static int m88006K(int i3, byte[] bArr, int i4, int i5, Internal.ProtobufList protobufList, Registers registers) {
        IntArrayList intArrayList = (IntArrayList) protobufList;
        int iM88005J = m88005J(bArr, i4, registers);
        intArrayList.addInt(registers.f93650a);
        while (iM88005J < i5) {
            int iM88005J2 = m88005J(bArr, iM88005J, registers);
            if (i3 != registers.f93650a) {
                break;
            }
            iM88005J = m88005J(bArr, iM88005J2, registers);
            intArrayList.addInt(registers.f93650a);
        }
        return iM88005J;
    }

    /* JADX INFO: renamed from: L */
    static int m88007L(long j3, byte[] bArr, int i3, Registers registers) {
        int i4 = i3 + 1;
        byte b3 = bArr[i3];
        long j4 = (j3 & 127) | (((long) (b3 & Ascii.DEL)) << 7);
        int i5 = 7;
        while (b3 < 0) {
            int i6 = i4 + 1;
            byte b4 = bArr[i4];
            i5 += 7;
            j4 |= ((long) (b4 & Ascii.DEL)) << i5;
            i4 = i6;
            b3 = b4;
        }
        registers.f93651b = j4;
        return i4;
    }

    /* JADX INFO: renamed from: M */
    static int m88008M(byte[] bArr, int i3, Registers registers) {
        int i4 = i3 + 1;
        long j3 = bArr[i3];
        if (j3 < 0) {
            return m88007L(j3, bArr, i4, registers);
        }
        registers.f93651b = j3;
        return i4;
    }

    /* JADX INFO: renamed from: N */
    static int m88009N(int i3, byte[] bArr, int i4, int i5, Internal.ProtobufList protobufList, Registers registers) {
        LongArrayList longArrayList = (LongArrayList) protobufList;
        int iM88008M = m88008M(bArr, i4, registers);
        longArrayList.addLong(registers.f93651b);
        while (iM88008M < i5) {
            int iM88005J = m88005J(bArr, iM88008M, registers);
            if (i3 != registers.f93650a) {
                break;
            }
            iM88008M = m88008M(bArr, iM88005J, registers);
            longArrayList.addLong(registers.f93651b);
        }
        return iM88008M;
    }

    /* JADX INFO: renamed from: O */
    static int m88010O(Object obj, Schema schema, byte[] bArr, int i3, int i4, int i5, Registers registers) throws InvalidProtocolBufferException {
        MessageSchema messageSchema = (MessageSchema) schema;
        int i6 = registers.f93654e + 1;
        registers.f93654e = i6;
        m88013a(i6);
        int iM88536X = messageSchema.m88536X(obj, bArr, i3, i4, i5, registers);
        registers.f93654e--;
        registers.f93652c = obj;
        return iM88536X;
    }

    /* JADX INFO: renamed from: P */
    static int m88011P(Object obj, Schema schema, byte[] bArr, int i3, int i4, Registers registers) throws InvalidProtocolBufferException {
        int iM88004I = i3 + 1;
        int i5 = bArr[i3];
        if (i5 < 0) {
            iM88004I = m88004I(i5, bArr, iM88004I, registers);
            i5 = registers.f93650a;
        }
        int i6 = iM88004I;
        if (i5 < 0 || i5 > i4 - i6) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i7 = registers.f93654e + 1;
        registers.f93654e = i7;
        m88013a(i7);
        int i8 = i5 + i6;
        schema.mo88538b(obj, bArr, i6, i8, registers);
        registers.f93654e--;
        registers.f93652c = obj;
        return i8;
    }

    /* JADX INFO: renamed from: Q */
    static int m88012Q(int i3, byte[] bArr, int i4, int i5, Registers registers) throws InvalidProtocolBufferException {
        if (WireFormat.getTagFieldNumber(i3) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int tagWireType = WireFormat.getTagWireType(i3);
        if (tagWireType == 0) {
            return m88008M(bArr, i4, registers);
        }
        if (tagWireType == 1) {
            return i4 + 8;
        }
        if (tagWireType == 2) {
            return m88005J(bArr, i4, registers) + registers.f93650a;
        }
        if (tagWireType != 3) {
            if (tagWireType == 5) {
                return i4 + 4;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }
        int i6 = (i3 & (-8)) | 4;
        int i7 = 0;
        while (i4 < i5) {
            i4 = m88005J(bArr, i4, registers);
            i7 = registers.f93650a;
            if (i7 == i6) {
                break;
            }
            i4 = m88012Q(i7, bArr, i4, i5, registers);
        }
        if (i4 > i5 || i7 != i6) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i4;
    }

    /* JADX INFO: renamed from: a */
    private static void m88013a(int i3) throws InvalidProtocolBufferException {
        if (i3 >= f93648a) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
    }

    /* JADX INFO: renamed from: b */
    static int m88014b(int i3, byte[] bArr, int i4, int i5, Internal.ProtobufList protobufList, Registers registers) {
        BooleanArrayList booleanArrayList = (BooleanArrayList) protobufList;
        int iM88008M = m88008M(bArr, i4, registers);
        booleanArrayList.addBoolean(registers.f93651b != 0);
        while (iM88008M < i5) {
            int iM88005J = m88005J(bArr, iM88008M, registers);
            if (i3 != registers.f93650a) {
                break;
            }
            iM88008M = m88008M(bArr, iM88005J, registers);
            booleanArrayList.addBoolean(registers.f93651b != 0);
        }
        return iM88008M;
    }

    /* JADX INFO: renamed from: c */
    static int m88015c(byte[] bArr, int i3, Registers registers) throws InvalidProtocolBufferException {
        int iM88005J = m88005J(bArr, i3, registers);
        int i4 = registers.f93650a;
        if (i4 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i4 > bArr.length - iM88005J) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i4 == 0) {
            registers.f93652c = ByteString.EMPTY;
            return iM88005J;
        }
        registers.f93652c = ByteString.copyFrom(bArr, iM88005J, i4);
        return iM88005J + i4;
    }

    /* JADX INFO: renamed from: d */
    static int m88016d(int i3, byte[] bArr, int i4, int i5, Internal.ProtobufList protobufList, Registers registers) throws InvalidProtocolBufferException {
        int iM88005J = m88005J(bArr, i4, registers);
        int i6 = registers.f93650a;
        if (i6 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i6 > bArr.length - iM88005J) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i6 == 0) {
            protobufList.add(ByteString.EMPTY);
        } else {
            protobufList.add(ByteString.copyFrom(bArr, iM88005J, i6));
            iM88005J += i6;
        }
        while (iM88005J < i5) {
            int iM88005J2 = m88005J(bArr, iM88005J, registers);
            if (i3 != registers.f93650a) {
                break;
            }
            iM88005J = m88005J(bArr, iM88005J2, registers);
            int i7 = registers.f93650a;
            if (i7 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i7 > bArr.length - iM88005J) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i7 == 0) {
                protobufList.add(ByteString.EMPTY);
            } else {
                protobufList.add(ByteString.copyFrom(bArr, iM88005J, i7));
                iM88005J += i7;
            }
        }
        return iM88005J;
    }

    /* JADX INFO: renamed from: e */
    static double m88017e(byte[] bArr, int i3) {
        return Double.longBitsToDouble(m88023k(bArr, i3));
    }

    /* JADX INFO: renamed from: f */
    static int m88018f(int i3, byte[] bArr, int i4, int i5, Internal.ProtobufList protobufList, Registers registers) {
        DoubleArrayList doubleArrayList = (DoubleArrayList) protobufList;
        doubleArrayList.addDouble(m88017e(bArr, i4));
        int i6 = i4 + 8;
        while (i6 < i5) {
            int iM88005J = m88005J(bArr, i6, registers);
            if (i3 != registers.f93650a) {
                break;
            }
            doubleArrayList.addDouble(m88017e(bArr, iM88005J));
            i6 = iM88005J + 8;
        }
        return i6;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: g */
    static int m88019g(int i3, byte[] bArr, int i4, int i5, GeneratedMessageLite.ExtendableMessage extendableMessage, GeneratedMessageLite.GeneratedExtension generatedExtension, UnknownFieldSchema unknownFieldSchema, Registers registers) throws InvalidProtocolBufferException {
        FieldSet<GeneratedMessageLite.ExtensionDescriptor> fieldSet = extendableMessage.extensions;
        int i6 = i3 >>> 3;
        if (generatedExtension.descriptor.isRepeated() && generatedExtension.descriptor.isPacked()) {
            switch (C123951.f93649a[generatedExtension.getLiteType().ordinal()]) {
                case 1:
                    DoubleArrayList doubleArrayList = new DoubleArrayList();
                    int iM88032t = m88032t(bArr, i4, doubleArrayList, registers);
                    fieldSet.m88371D(generatedExtension.descriptor, doubleArrayList);
                    return iM88032t;
                case 2:
                    FloatArrayList floatArrayList = new FloatArrayList();
                    int iM88035w = m88035w(bArr, i4, floatArrayList, registers);
                    fieldSet.m88371D(generatedExtension.descriptor, floatArrayList);
                    return iM88035w;
                case 3:
                case 4:
                    LongArrayList longArrayList = new LongArrayList();
                    int iM87996A = m87996A(bArr, i4, longArrayList, registers);
                    fieldSet.m88371D(generatedExtension.descriptor, longArrayList);
                    return iM87996A;
                case 5:
                case 6:
                    IntArrayList intArrayList = new IntArrayList();
                    int iM88038z = m88038z(bArr, i4, intArrayList, registers);
                    fieldSet.m88371D(generatedExtension.descriptor, intArrayList);
                    return iM88038z;
                case 7:
                case 8:
                    LongArrayList longArrayList2 = new LongArrayList();
                    int iM88034v = m88034v(bArr, i4, longArrayList2, registers);
                    fieldSet.m88371D(generatedExtension.descriptor, longArrayList2);
                    return iM88034v;
                case 9:
                case 10:
                    IntArrayList intArrayList2 = new IntArrayList();
                    int iM88033u = m88033u(bArr, i4, intArrayList2, registers);
                    fieldSet.m88371D(generatedExtension.descriptor, intArrayList2);
                    return iM88033u;
                case 11:
                    BooleanArrayList booleanArrayList = new BooleanArrayList();
                    int iM88031s = m88031s(bArr, i4, booleanArrayList, registers);
                    fieldSet.m88371D(generatedExtension.descriptor, booleanArrayList);
                    return iM88031s;
                case 12:
                    IntArrayList intArrayList3 = new IntArrayList();
                    int iM88036x = m88036x(bArr, i4, intArrayList3, registers);
                    fieldSet.m88371D(generatedExtension.descriptor, intArrayList3);
                    return iM88036x;
                case 13:
                    LongArrayList longArrayList3 = new LongArrayList();
                    int iM88037y = m88037y(bArr, i4, longArrayList3, registers);
                    fieldSet.m88371D(generatedExtension.descriptor, longArrayList3);
                    return iM88037y;
                case 14:
                    IntArrayList intArrayList4 = new IntArrayList();
                    int iM88038z2 = m88038z(bArr, i4, intArrayList4, registers);
                    SchemaUtil.m88639z(extendableMessage, i6, intArrayList4, generatedExtension.descriptor.getEnumType(), null, unknownFieldSchema);
                    fieldSet.m88371D(generatedExtension.descriptor, intArrayList4);
                    return iM88038z2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + generatedExtension.descriptor.getLiteType());
            }
        }
        Object objValueOf = null;
        if (generatedExtension.getLiteType() == WireFormat.FieldType.ENUM) {
            i4 = m88005J(bArr, i4, registers);
            if (generatedExtension.descriptor.getEnumType().findValueByNumber(registers.f93650a) == null) {
                SchemaUtil.m88593J(extendableMessage, i6, registers.f93650a, null, unknownFieldSchema);
                return i4;
            }
            objValueOf = Integer.valueOf(registers.f93650a);
        } else {
            switch (C123951.f93649a[generatedExtension.getLiteType().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(m88017e(bArr, i4));
                    i4 += 8;
                    break;
                case 2:
                    objValueOf = Float.valueOf(m88025m(bArr, i4));
                    i4 += 4;
                    break;
                case 3:
                case 4:
                    i4 = m88008M(bArr, i4, registers);
                    objValueOf = Long.valueOf(registers.f93651b);
                    break;
                case 5:
                case 6:
                    i4 = m88005J(bArr, i4, registers);
                    objValueOf = Integer.valueOf(registers.f93650a);
                    break;
                case 7:
                case 8:
                    objValueOf = Long.valueOf(m88023k(bArr, i4));
                    i4 += 8;
                    break;
                case 9:
                case 10:
                    objValueOf = Integer.valueOf(m88021i(bArr, i4));
                    i4 += 4;
                    break;
                case 11:
                    i4 = m88008M(bArr, i4, registers);
                    objValueOf = Boolean.valueOf(registers.f93651b != 0);
                    break;
                case 12:
                    i4 = m88005J(bArr, i4, registers);
                    objValueOf = Integer.valueOf(CodedInputStream.decodeZigZag32(registers.f93650a));
                    break;
                case 13:
                    i4 = m88008M(bArr, i4, registers);
                    objValueOf = Long.valueOf(CodedInputStream.decodeZigZag64(registers.f93651b));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i4 = m88015c(bArr, i4, registers);
                    objValueOf = registers.f93652c;
                    break;
                case 16:
                    i4 = m87999D(bArr, i4, registers);
                    objValueOf = registers.f93652c;
                    break;
                case 17:
                    int i7 = (i6 << 3) | 4;
                    Schema schemaM88555c = Protobuf.m88553a().m88555c(generatedExtension.getMessageDefaultInstance().getClass());
                    if (generatedExtension.isRepeated()) {
                        int iM88027o = m88027o(schemaM88555c, bArr, i4, i5, i7, registers);
                        fieldSet.m88373a(generatedExtension.descriptor, registers.f93652c);
                        return iM88027o;
                    }
                    Object objM88377j = fieldSet.m88377j(generatedExtension.descriptor);
                    if (objM88377j == null) {
                        objM88377j = schemaM88555c.newInstance();
                        fieldSet.m88371D(generatedExtension.descriptor, objM88377j);
                    }
                    return m88010O(objM88377j, schemaM88555c, bArr, i4, i5, i7, registers);
                case 18:
                    Schema schemaM88555c2 = Protobuf.m88553a().m88555c(generatedExtension.getMessageDefaultInstance().getClass());
                    if (generatedExtension.isRepeated()) {
                        int iM88029q = m88029q(schemaM88555c2, bArr, i4, i5, registers);
                        fieldSet.m88373a(generatedExtension.descriptor, registers.f93652c);
                        return iM88029q;
                    }
                    Object objM88377j2 = fieldSet.m88377j(generatedExtension.descriptor);
                    if (objM88377j2 == null) {
                        objM88377j2 = schemaM88555c2.newInstance();
                        fieldSet.m88371D(generatedExtension.descriptor, objM88377j2);
                    }
                    return m88011P(objM88377j2, schemaM88555c2, bArr, i4, i5, registers);
            }
        }
        if (generatedExtension.isRepeated()) {
            fieldSet.m88373a(generatedExtension.descriptor, objValueOf);
        } else {
            fieldSet.m88371D(generatedExtension.descriptor, objValueOf);
        }
        return i4;
    }

    /* JADX INFO: renamed from: h */
    static int m88020h(int i3, byte[] bArr, int i4, int i5, Object obj, MessageLite messageLite, UnknownFieldSchema unknownFieldSchema, Registers registers) {
        GeneratedMessageLite.GeneratedExtension generatedExtensionFindLiteExtensionByNumber = registers.f93653d.findLiteExtensionByNumber(messageLite, i3 >>> 3);
        if (generatedExtensionFindLiteExtensionByNumber == null) {
            return m88003H(i3, bArr, i4, i5, MessageSchema.m88521q(obj), registers);
        }
        GeneratedMessageLite.ExtendableMessage extendableMessage = (GeneratedMessageLite.ExtendableMessage) obj;
        extendableMessage.ensureExtensionsAreMutable();
        return m88019g(i3, bArr, i4, i5, extendableMessage, generatedExtensionFindLiteExtensionByNumber, unknownFieldSchema, registers);
    }

    /* JADX INFO: renamed from: i */
    static int m88021i(byte[] bArr, int i3) {
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: j */
    static int m88022j(int i3, byte[] bArr, int i4, int i5, Internal.ProtobufList protobufList, Registers registers) {
        IntArrayList intArrayList = (IntArrayList) protobufList;
        intArrayList.addInt(m88021i(bArr, i4));
        int i6 = i4 + 4;
        while (i6 < i5) {
            int iM88005J = m88005J(bArr, i6, registers);
            if (i3 != registers.f93650a) {
                break;
            }
            intArrayList.addInt(m88021i(bArr, iM88005J));
            i6 = iM88005J + 4;
        }
        return i6;
    }

    /* JADX INFO: renamed from: k */
    static long m88023k(byte[] bArr, int i3) {
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: l */
    static int m88024l(int i3, byte[] bArr, int i4, int i5, Internal.ProtobufList protobufList, Registers registers) {
        LongArrayList longArrayList = (LongArrayList) protobufList;
        longArrayList.addLong(m88023k(bArr, i4));
        int i6 = i4 + 8;
        while (i6 < i5) {
            int iM88005J = m88005J(bArr, i6, registers);
            if (i3 != registers.f93650a) {
                break;
            }
            longArrayList.addLong(m88023k(bArr, iM88005J));
            i6 = iM88005J + 8;
        }
        return i6;
    }

    /* JADX INFO: renamed from: m */
    static float m88025m(byte[] bArr, int i3) {
        return Float.intBitsToFloat(m88021i(bArr, i3));
    }

    /* JADX INFO: renamed from: n */
    static int m88026n(int i3, byte[] bArr, int i4, int i5, Internal.ProtobufList protobufList, Registers registers) {
        FloatArrayList floatArrayList = (FloatArrayList) protobufList;
        floatArrayList.addFloat(m88025m(bArr, i4));
        int i6 = i4 + 4;
        while (i6 < i5) {
            int iM88005J = m88005J(bArr, i6, registers);
            if (i3 != registers.f93650a) {
                break;
            }
            floatArrayList.addFloat(m88025m(bArr, iM88005J));
            i6 = iM88005J + 4;
        }
        return i6;
    }

    /* JADX INFO: renamed from: o */
    static int m88027o(Schema schema, byte[] bArr, int i3, int i4, int i5, Registers registers) throws InvalidProtocolBufferException {
        Object objNewInstance = schema.newInstance();
        int iM88010O = m88010O(objNewInstance, schema, bArr, i3, i4, i5, registers);
        schema.makeImmutable(objNewInstance);
        registers.f93652c = objNewInstance;
        return iM88010O;
    }

    /* JADX INFO: renamed from: p */
    static int m88028p(Schema schema, int i3, byte[] bArr, int i4, int i5, Internal.ProtobufList protobufList, Registers registers) throws InvalidProtocolBufferException {
        int i6 = (i3 & (-8)) | 4;
        int iM88027o = m88027o(schema, bArr, i4, i5, i6, registers);
        protobufList.add(registers.f93652c);
        while (iM88027o < i5) {
            int iM88005J = m88005J(bArr, iM88027o, registers);
            if (i3 != registers.f93650a) {
                break;
            }
            iM88027o = m88027o(schema, bArr, iM88005J, i5, i6, registers);
            protobufList.add(registers.f93652c);
        }
        return iM88027o;
    }

    /* JADX INFO: renamed from: q */
    static int m88029q(Schema schema, byte[] bArr, int i3, int i4, Registers registers) throws InvalidProtocolBufferException {
        Object objNewInstance = schema.newInstance();
        int iM88011P = m88011P(objNewInstance, schema, bArr, i3, i4, registers);
        schema.makeImmutable(objNewInstance);
        registers.f93652c = objNewInstance;
        return iM88011P;
    }

    /* JADX INFO: renamed from: r */
    static int m88030r(Schema schema, int i3, byte[] bArr, int i4, int i5, Internal.ProtobufList protobufList, Registers registers) throws InvalidProtocolBufferException {
        int iM88029q = m88029q(schema, bArr, i4, i5, registers);
        protobufList.add(registers.f93652c);
        while (iM88029q < i5) {
            int iM88005J = m88005J(bArr, iM88029q, registers);
            if (i3 != registers.f93650a) {
                break;
            }
            iM88029q = m88029q(schema, bArr, iM88005J, i5, registers);
            protobufList.add(registers.f93652c);
        }
        return iM88029q;
    }

    /* JADX INFO: renamed from: s */
    static int m88031s(byte[] bArr, int i3, Internal.ProtobufList protobufList, Registers registers) throws InvalidProtocolBufferException {
        BooleanArrayList booleanArrayList = (BooleanArrayList) protobufList;
        int iM88005J = m88005J(bArr, i3, registers);
        int i4 = registers.f93650a + iM88005J;
        while (iM88005J < i4) {
            iM88005J = m88008M(bArr, iM88005J, registers);
            booleanArrayList.addBoolean(registers.f93651b != 0);
        }
        if (iM88005J == i4) {
            return iM88005J;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* JADX INFO: renamed from: t */
    static int m88032t(byte[] bArr, int i3, Internal.ProtobufList protobufList, Registers registers) throws InvalidProtocolBufferException {
        DoubleArrayList doubleArrayList = (DoubleArrayList) protobufList;
        int iM88005J = m88005J(bArr, i3, registers);
        int i4 = registers.f93650a + iM88005J;
        while (iM88005J < i4) {
            doubleArrayList.addDouble(m88017e(bArr, iM88005J));
            iM88005J += 8;
        }
        if (iM88005J == i4) {
            return iM88005J;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* JADX INFO: renamed from: u */
    static int m88033u(byte[] bArr, int i3, Internal.ProtobufList protobufList, Registers registers) throws InvalidProtocolBufferException {
        IntArrayList intArrayList = (IntArrayList) protobufList;
        int iM88005J = m88005J(bArr, i3, registers);
        int i4 = registers.f93650a + iM88005J;
        while (iM88005J < i4) {
            intArrayList.addInt(m88021i(bArr, iM88005J));
            iM88005J += 4;
        }
        if (iM88005J == i4) {
            return iM88005J;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* JADX INFO: renamed from: v */
    static int m88034v(byte[] bArr, int i3, Internal.ProtobufList protobufList, Registers registers) throws InvalidProtocolBufferException {
        LongArrayList longArrayList = (LongArrayList) protobufList;
        int iM88005J = m88005J(bArr, i3, registers);
        int i4 = registers.f93650a + iM88005J;
        while (iM88005J < i4) {
            longArrayList.addLong(m88023k(bArr, iM88005J));
            iM88005J += 8;
        }
        if (iM88005J == i4) {
            return iM88005J;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* JADX INFO: renamed from: w */
    static int m88035w(byte[] bArr, int i3, Internal.ProtobufList protobufList, Registers registers) throws InvalidProtocolBufferException {
        FloatArrayList floatArrayList = (FloatArrayList) protobufList;
        int iM88005J = m88005J(bArr, i3, registers);
        int i4 = registers.f93650a + iM88005J;
        while (iM88005J < i4) {
            floatArrayList.addFloat(m88025m(bArr, iM88005J));
            iM88005J += 4;
        }
        if (iM88005J == i4) {
            return iM88005J;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* JADX INFO: renamed from: x */
    static int m88036x(byte[] bArr, int i3, Internal.ProtobufList protobufList, Registers registers) throws InvalidProtocolBufferException {
        IntArrayList intArrayList = (IntArrayList) protobufList;
        int iM88005J = m88005J(bArr, i3, registers);
        int i4 = registers.f93650a + iM88005J;
        while (iM88005J < i4) {
            iM88005J = m88005J(bArr, iM88005J, registers);
            intArrayList.addInt(CodedInputStream.decodeZigZag32(registers.f93650a));
        }
        if (iM88005J == i4) {
            return iM88005J;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* JADX INFO: renamed from: y */
    static int m88037y(byte[] bArr, int i3, Internal.ProtobufList protobufList, Registers registers) throws InvalidProtocolBufferException {
        LongArrayList longArrayList = (LongArrayList) protobufList;
        int iM88005J = m88005J(bArr, i3, registers);
        int i4 = registers.f93650a + iM88005J;
        while (iM88005J < i4) {
            iM88005J = m88008M(bArr, iM88005J, registers);
            longArrayList.addLong(CodedInputStream.decodeZigZag64(registers.f93651b));
        }
        if (iM88005J == i4) {
            return iM88005J;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* JADX INFO: renamed from: z */
    static int m88038z(byte[] bArr, int i3, Internal.ProtobufList protobufList, Registers registers) throws InvalidProtocolBufferException {
        IntArrayList intArrayList = (IntArrayList) protobufList;
        int iM88005J = m88005J(bArr, i3, registers);
        int i4 = registers.f93650a + iM88005J;
        while (iM88005J < i4) {
            iM88005J = m88005J(bArr, iM88005J, registers);
            intArrayList.addInt(registers.f93650a);
        }
        if (iM88005J == i4) {
            return iM88005J;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }
}
