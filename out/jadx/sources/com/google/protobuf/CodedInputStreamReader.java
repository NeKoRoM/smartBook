package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@CheckReturnValue
final class CodedInputStreamReader implements Reader {

    /* JADX INFO: renamed from: a */
    private final CodedInputStream f93751a;

    /* JADX INFO: renamed from: b */
    private int f93752b;

    /* JADX INFO: renamed from: c */
    private int f93753c;

    /* JADX INFO: renamed from: d */
    private int f93754d = 0;

    /* JADX INFO: renamed from: com.google.protobuf.CodedInputStreamReader$1 */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class C124041 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f93755a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f93755a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93755a[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93755a[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93755a[WireFormat.FieldType.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f93755a[WireFormat.FieldType.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f93755a[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f93755a[WireFormat.FieldType.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f93755a[WireFormat.FieldType.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f93755a[WireFormat.FieldType.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f93755a[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f93755a[WireFormat.FieldType.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f93755a[WireFormat.FieldType.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f93755a[WireFormat.FieldType.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f93755a[WireFormat.FieldType.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f93755a[WireFormat.FieldType.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f93755a[WireFormat.FieldType.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f93755a[WireFormat.FieldType.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private CodedInputStreamReader(CodedInputStream codedInputStream) {
        CodedInputStream codedInputStream2 = (CodedInputStream) Internal.checkNotNull(codedInputStream, "input");
        this.f93751a = codedInputStream2;
        codedInputStream2.wrapper = this;
    }

    /* JADX INFO: renamed from: h */
    public static CodedInputStreamReader m88261h(CodedInputStream codedInputStream) {
        CodedInputStreamReader codedInputStreamReader = codedInputStream.wrapper;
        return codedInputStreamReader != null ? codedInputStreamReader : new CodedInputStreamReader(codedInputStream);
    }

    /* JADX INFO: renamed from: i */
    private void m88262i(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        int i3 = this.f93753c;
        this.f93753c = WireFormat.makeTag(WireFormat.getTagFieldNumber(this.f93752b), 4);
        try {
            schema.mo88539c(obj, this, extensionRegistryLite);
            if (this.f93752b != this.f93753c) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            this.f93753c = i3;
        } catch (Throwable th) {
            this.f93753c = i3;
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m88263j(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int uInt32 = this.f93751a.readUInt32();
        CodedInputStream codedInputStream = this.f93751a;
        if (codedInputStream.recursionDepth >= codedInputStream.recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iPushLimit = codedInputStream.pushLimit(uInt32);
        this.f93751a.recursionDepth++;
        schema.mo88539c(obj, this, extensionRegistryLite);
        this.f93751a.checkLastTagWas(0);
        CodedInputStream codedInputStream2 = this.f93751a;
        codedInputStream2.recursionDepth--;
        codedInputStream2.popLimit(iPushLimit);
    }

    /* JADX INFO: renamed from: k */
    private Object m88264k(WireFormat.FieldType fieldType, Class cls, ExtensionRegistryLite extensionRegistryLite) {
        switch (C124041.f93755a[fieldType.ordinal()]) {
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
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    /* JADX INFO: renamed from: l */
    private Object m88265l(Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        Object objNewInstance = schema.newInstance();
        m88262i(objNewInstance, schema, extensionRegistryLite);
        schema.makeImmutable(objNewInstance);
        return objNewInstance;
    }

    /* JADX INFO: renamed from: m */
    private Object m88266m(Schema schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        Object objNewInstance = schema.newInstance();
        m88263j(objNewInstance, schema, extensionRegistryLite);
        schema.makeImmutable(objNewInstance);
        return objNewInstance;
    }

    /* JADX INFO: renamed from: o */
    private void m88267o(int i3) throws InvalidProtocolBufferException {
        if (this.f93751a.getTotalBytesRead() != i3) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    /* JADX INFO: renamed from: p */
    private void m88268p(int i3) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if (WireFormat.getTagWireType(this.f93752b) != i3) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    /* JADX INFO: renamed from: q */
    private void m88269q(int i3) throws InvalidProtocolBufferException {
        if ((i3 & 3) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    /* JADX INFO: renamed from: r */
    private void m88270r(int i3) throws InvalidProtocolBufferException {
        if ((i3 & 7) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    @Override // com.google.protobuf.Reader
    /* JADX INFO: renamed from: a */
    public void mo88059a(Map map, MapEntryLite.Metadata metadata, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        m88268p(2);
        int iPushLimit = this.f93751a.pushLimit(this.f93751a.readUInt32());
        Object objM88264k = metadata.f93885b;
        Object objM88264k2 = metadata.f93887d;
        while (true) {
            try {
                int fieldNumber = getFieldNumber();
                if (fieldNumber == Integer.MAX_VALUE || this.f93751a.isAtEnd()) {
                    break;
                }
                if (fieldNumber == 1) {
                    objM88264k = m88264k(metadata.f93884a, null, null);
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
                    objM88264k2 = m88264k(metadata.f93886c, metadata.f93887d.getClass(), extensionRegistryLite);
                }
            } catch (Throwable th) {
                this.f93751a.popLimit(iPushLimit);
                throw th;
            }
        }
        map.put(objM88264k, objM88264k2);
        this.f93751a.popLimit(iPushLimit);
    }

    @Override // com.google.protobuf.Reader
    /* JADX INFO: renamed from: b */
    public void mo88060b(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(3);
        m88262i(obj, schema, extensionRegistryLite);
    }

    @Override // com.google.protobuf.Reader
    /* JADX INFO: renamed from: c */
    public void mo88061c(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        m88268p(2);
        m88263j(obj, schema, extensionRegistryLite);
    }

    @Override // com.google.protobuf.Reader
    /* JADX INFO: renamed from: d */
    public void mo88062d(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int tag;
        if (WireFormat.getTagWireType(this.f93752b) != 3) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int i3 = this.f93752b;
        do {
            list.add(m88265l(schema, extensionRegistryLite));
            if (this.f93751a.isAtEnd() || this.f93754d != 0) {
                return;
            } else {
                tag = this.f93751a.readTag();
            }
        } while (tag == i3);
        this.f93754d = tag;
    }

    @Override // com.google.protobuf.Reader
    /* JADX INFO: renamed from: e */
    public void mo88063e(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int tag;
        if (WireFormat.getTagWireType(this.f93752b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int i3 = this.f93752b;
        do {
            list.add(m88266m(schema, extensionRegistryLite));
            if (this.f93751a.isAtEnd() || this.f93754d != 0) {
                return;
            } else {
                tag = this.f93751a.readTag();
            }
        } while (tag == i3);
        this.f93754d = tag;
    }

    @Override // com.google.protobuf.Reader
    /* JADX INFO: renamed from: f */
    public Object mo88064f(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(3);
        return m88265l(Protobuf.m88553a().m88555c(cls), extensionRegistryLite);
    }

    @Override // com.google.protobuf.Reader
    /* JADX INFO: renamed from: g */
    public Object mo88065g(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(2);
        return m88266m(Protobuf.m88553a().m88555c(cls), extensionRegistryLite);
    }

    @Override // com.google.protobuf.Reader
    public int getFieldNumber() {
        int i3 = this.f93754d;
        if (i3 != 0) {
            this.f93752b = i3;
            this.f93754d = 0;
        } else {
            this.f93752b = this.f93751a.readTag();
        }
        int i4 = this.f93752b;
        if (i4 == 0 || i4 == this.f93753c) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.getTagFieldNumber(i4);
    }

    @Override // com.google.protobuf.Reader
    public int getTag() {
        return this.f93752b;
    }

    /* JADX INFO: renamed from: n */
    public void m88271n(List list, boolean z2) throws IOException {
        int tag;
        int tag2;
        if (WireFormat.getTagWireType(this.f93752b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        if (!(list instanceof LazyStringList) || z2) {
            do {
                list.add(z2 ? readStringRequireUtf8() : readString());
                if (this.f93751a.isAtEnd()) {
                    return;
                } else {
                    tag = this.f93751a.readTag();
                }
            } while (tag == this.f93752b);
            this.f93754d = tag;
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        do {
            lazyStringList.add(readBytes());
            if (this.f93751a.isAtEnd()) {
                return;
            } else {
                tag2 = this.f93751a.readTag();
            }
        } while (tag2 == this.f93752b);
        this.f93754d = tag2;
    }

    @Override // com.google.protobuf.Reader
    public boolean readBool() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(0);
        return this.f93751a.readBool();
    }

    @Override // com.google.protobuf.Reader
    public void readBoolList(List list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof BooleanArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f93752b);
            if (tagWireType == 0) {
                do {
                    list.add(Boolean.valueOf(this.f93751a.readBool()));
                    if (this.f93751a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f93751a.readTag();
                    }
                } while (tag == this.f93752b);
                this.f93754d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
            do {
                list.add(Boolean.valueOf(this.f93751a.readBool()));
            } while (this.f93751a.getTotalBytesRead() < totalBytesRead);
            m88267o(totalBytesRead);
            return;
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f93752b);
        if (tagWireType2 == 0) {
            do {
                booleanArrayList.addBoolean(this.f93751a.readBool());
                if (this.f93751a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f93751a.readTag();
                }
            } while (tag2 == this.f93752b);
            this.f93754d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
        do {
            booleanArrayList.addBoolean(this.f93751a.readBool());
        } while (this.f93751a.getTotalBytesRead() < totalBytesRead2);
        m88267o(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public ByteString readBytes() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(2);
        return this.f93751a.readBytes();
    }

    @Override // com.google.protobuf.Reader
    public void readBytesList(List list) throws IOException {
        int tag;
        if (WireFormat.getTagWireType(this.f93752b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(readBytes());
            if (this.f93751a.isAtEnd()) {
                return;
            } else {
                tag = this.f93751a.readTag();
            }
        } while (tag == this.f93752b);
        this.f93754d = tag;
    }

    @Override // com.google.protobuf.Reader
    public double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(1);
        return this.f93751a.readDouble();
    }

    @Override // com.google.protobuf.Reader
    public void readDoubleList(List list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof DoubleArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f93752b);
            if (tagWireType == 1) {
                do {
                    list.add(Double.valueOf(this.f93751a.readDouble()));
                    if (this.f93751a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f93751a.readTag();
                    }
                } while (tag == this.f93752b);
                this.f93754d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int uInt32 = this.f93751a.readUInt32();
            m88270r(uInt32);
            int totalBytesRead = this.f93751a.getTotalBytesRead() + uInt32;
            do {
                list.add(Double.valueOf(this.f93751a.readDouble()));
            } while (this.f93751a.getTotalBytesRead() < totalBytesRead);
            return;
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f93752b);
        if (tagWireType2 == 1) {
            do {
                doubleArrayList.addDouble(this.f93751a.readDouble());
                if (this.f93751a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f93751a.readTag();
                }
            } while (tag2 == this.f93752b);
            this.f93754d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int uInt33 = this.f93751a.readUInt32();
        m88270r(uInt33);
        int totalBytesRead2 = this.f93751a.getTotalBytesRead() + uInt33;
        do {
            doubleArrayList.addDouble(this.f93751a.readDouble());
        } while (this.f93751a.getTotalBytesRead() < totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public int readEnum() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(0);
        return this.f93751a.readEnum();
    }

    @Override // com.google.protobuf.Reader
    public void readEnumList(List list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof IntArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f93752b);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(this.f93751a.readEnum()));
                    if (this.f93751a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f93751a.readTag();
                    }
                } while (tag == this.f93752b);
                this.f93754d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
            do {
                list.add(Integer.valueOf(this.f93751a.readEnum()));
            } while (this.f93751a.getTotalBytesRead() < totalBytesRead);
            m88267o(totalBytesRead);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f93752b);
        if (tagWireType2 == 0) {
            do {
                intArrayList.addInt(this.f93751a.readEnum());
                if (this.f93751a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f93751a.readTag();
                }
            } while (tag2 == this.f93752b);
            this.f93754d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
        do {
            intArrayList.addInt(this.f93751a.readEnum());
        } while (this.f93751a.getTotalBytesRead() < totalBytesRead2);
        m88267o(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public int readFixed32() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(5);
        return this.f93751a.readFixed32();
    }

    @Override // com.google.protobuf.Reader
    public void readFixed32List(List list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof IntArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f93752b);
            if (tagWireType == 2) {
                int uInt32 = this.f93751a.readUInt32();
                m88269q(uInt32);
                int totalBytesRead = this.f93751a.getTotalBytesRead() + uInt32;
                do {
                    list.add(Integer.valueOf(this.f93751a.readFixed32()));
                } while (this.f93751a.getTotalBytesRead() < totalBytesRead);
                return;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.f93751a.readFixed32()));
                if (this.f93751a.isAtEnd()) {
                    return;
                } else {
                    tag = this.f93751a.readTag();
                }
            } while (tag == this.f93752b);
            this.f93754d = tag;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f93752b);
        if (tagWireType2 == 2) {
            int uInt33 = this.f93751a.readUInt32();
            m88269q(uInt33);
            int totalBytesRead2 = this.f93751a.getTotalBytesRead() + uInt33;
            do {
                intArrayList.addInt(this.f93751a.readFixed32());
            } while (this.f93751a.getTotalBytesRead() < totalBytesRead2);
            return;
        }
        if (tagWireType2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            intArrayList.addInt(this.f93751a.readFixed32());
            if (this.f93751a.isAtEnd()) {
                return;
            } else {
                tag2 = this.f93751a.readTag();
            }
        } while (tag2 == this.f93752b);
        this.f93754d = tag2;
    }

    @Override // com.google.protobuf.Reader
    public long readFixed64() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(1);
        return this.f93751a.readFixed64();
    }

    @Override // com.google.protobuf.Reader
    public void readFixed64List(List list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof LongArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f93752b);
            if (tagWireType == 1) {
                do {
                    list.add(Long.valueOf(this.f93751a.readFixed64()));
                    if (this.f93751a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f93751a.readTag();
                    }
                } while (tag == this.f93752b);
                this.f93754d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int uInt32 = this.f93751a.readUInt32();
            m88270r(uInt32);
            int totalBytesRead = this.f93751a.getTotalBytesRead() + uInt32;
            do {
                list.add(Long.valueOf(this.f93751a.readFixed64()));
            } while (this.f93751a.getTotalBytesRead() < totalBytesRead);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f93752b);
        if (tagWireType2 == 1) {
            do {
                longArrayList.addLong(this.f93751a.readFixed64());
                if (this.f93751a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f93751a.readTag();
                }
            } while (tag2 == this.f93752b);
            this.f93754d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int uInt33 = this.f93751a.readUInt32();
        m88270r(uInt33);
        int totalBytesRead2 = this.f93751a.getTotalBytesRead() + uInt33;
        do {
            longArrayList.addLong(this.f93751a.readFixed64());
        } while (this.f93751a.getTotalBytesRead() < totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(5);
        return this.f93751a.readFloat();
    }

    @Override // com.google.protobuf.Reader
    public void readFloatList(List list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof FloatArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f93752b);
            if (tagWireType == 2) {
                int uInt32 = this.f93751a.readUInt32();
                m88269q(uInt32);
                int totalBytesRead = this.f93751a.getTotalBytesRead() + uInt32;
                do {
                    list.add(Float.valueOf(this.f93751a.readFloat()));
                } while (this.f93751a.getTotalBytesRead() < totalBytesRead);
                return;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Float.valueOf(this.f93751a.readFloat()));
                if (this.f93751a.isAtEnd()) {
                    return;
                } else {
                    tag = this.f93751a.readTag();
                }
            } while (tag == this.f93752b);
            this.f93754d = tag;
            return;
        }
        FloatArrayList floatArrayList = (FloatArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f93752b);
        if (tagWireType2 == 2) {
            int uInt33 = this.f93751a.readUInt32();
            m88269q(uInt33);
            int totalBytesRead2 = this.f93751a.getTotalBytesRead() + uInt33;
            do {
                floatArrayList.addFloat(this.f93751a.readFloat());
            } while (this.f93751a.getTotalBytesRead() < totalBytesRead2);
            return;
        }
        if (tagWireType2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            floatArrayList.addFloat(this.f93751a.readFloat());
            if (this.f93751a.isAtEnd()) {
                return;
            } else {
                tag2 = this.f93751a.readTag();
            }
        } while (tag2 == this.f93752b);
        this.f93754d = tag2;
    }

    @Override // com.google.protobuf.Reader
    public int readInt32() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(0);
        return this.f93751a.readInt32();
    }

    @Override // com.google.protobuf.Reader
    public void readInt32List(List list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof IntArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f93752b);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(this.f93751a.readInt32()));
                    if (this.f93751a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f93751a.readTag();
                    }
                } while (tag == this.f93752b);
                this.f93754d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
            do {
                list.add(Integer.valueOf(this.f93751a.readInt32()));
            } while (this.f93751a.getTotalBytesRead() < totalBytesRead);
            m88267o(totalBytesRead);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f93752b);
        if (tagWireType2 == 0) {
            do {
                intArrayList.addInt(this.f93751a.readInt32());
                if (this.f93751a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f93751a.readTag();
                }
            } while (tag2 == this.f93752b);
            this.f93754d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
        do {
            intArrayList.addInt(this.f93751a.readInt32());
        } while (this.f93751a.getTotalBytesRead() < totalBytesRead2);
        m88267o(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public long readInt64() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(0);
        return this.f93751a.readInt64();
    }

    @Override // com.google.protobuf.Reader
    public void readInt64List(List list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof LongArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f93752b);
            if (tagWireType == 0) {
                do {
                    list.add(Long.valueOf(this.f93751a.readInt64()));
                    if (this.f93751a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f93751a.readTag();
                    }
                } while (tag == this.f93752b);
                this.f93754d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
            do {
                list.add(Long.valueOf(this.f93751a.readInt64()));
            } while (this.f93751a.getTotalBytesRead() < totalBytesRead);
            m88267o(totalBytesRead);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f93752b);
        if (tagWireType2 == 0) {
            do {
                longArrayList.addLong(this.f93751a.readInt64());
                if (this.f93751a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f93751a.readTag();
                }
            } while (tag2 == this.f93752b);
            this.f93754d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
        do {
            longArrayList.addLong(this.f93751a.readInt64());
        } while (this.f93751a.getTotalBytesRead() < totalBytesRead2);
        m88267o(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public int readSFixed32() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(5);
        return this.f93751a.readSFixed32();
    }

    @Override // com.google.protobuf.Reader
    public void readSFixed32List(List list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof IntArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f93752b);
            if (tagWireType == 2) {
                int uInt32 = this.f93751a.readUInt32();
                m88269q(uInt32);
                int totalBytesRead = this.f93751a.getTotalBytesRead() + uInt32;
                do {
                    list.add(Integer.valueOf(this.f93751a.readSFixed32()));
                } while (this.f93751a.getTotalBytesRead() < totalBytesRead);
                return;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.f93751a.readSFixed32()));
                if (this.f93751a.isAtEnd()) {
                    return;
                } else {
                    tag = this.f93751a.readTag();
                }
            } while (tag == this.f93752b);
            this.f93754d = tag;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f93752b);
        if (tagWireType2 == 2) {
            int uInt33 = this.f93751a.readUInt32();
            m88269q(uInt33);
            int totalBytesRead2 = this.f93751a.getTotalBytesRead() + uInt33;
            do {
                intArrayList.addInt(this.f93751a.readSFixed32());
            } while (this.f93751a.getTotalBytesRead() < totalBytesRead2);
            return;
        }
        if (tagWireType2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            intArrayList.addInt(this.f93751a.readSFixed32());
            if (this.f93751a.isAtEnd()) {
                return;
            } else {
                tag2 = this.f93751a.readTag();
            }
        } while (tag2 == this.f93752b);
        this.f93754d = tag2;
    }

    @Override // com.google.protobuf.Reader
    public long readSFixed64() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(1);
        return this.f93751a.readSFixed64();
    }

    @Override // com.google.protobuf.Reader
    public void readSFixed64List(List list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof LongArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f93752b);
            if (tagWireType == 1) {
                do {
                    list.add(Long.valueOf(this.f93751a.readSFixed64()));
                    if (this.f93751a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f93751a.readTag();
                    }
                } while (tag == this.f93752b);
                this.f93754d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int uInt32 = this.f93751a.readUInt32();
            m88270r(uInt32);
            int totalBytesRead = this.f93751a.getTotalBytesRead() + uInt32;
            do {
                list.add(Long.valueOf(this.f93751a.readSFixed64()));
            } while (this.f93751a.getTotalBytesRead() < totalBytesRead);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f93752b);
        if (tagWireType2 == 1) {
            do {
                longArrayList.addLong(this.f93751a.readSFixed64());
                if (this.f93751a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f93751a.readTag();
                }
            } while (tag2 == this.f93752b);
            this.f93754d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int uInt33 = this.f93751a.readUInt32();
        m88270r(uInt33);
        int totalBytesRead2 = this.f93751a.getTotalBytesRead() + uInt33;
        do {
            longArrayList.addLong(this.f93751a.readSFixed64());
        } while (this.f93751a.getTotalBytesRead() < totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public int readSInt32() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(0);
        return this.f93751a.readSInt32();
    }

    @Override // com.google.protobuf.Reader
    public void readSInt32List(List list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof IntArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f93752b);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(this.f93751a.readSInt32()));
                    if (this.f93751a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f93751a.readTag();
                    }
                } while (tag == this.f93752b);
                this.f93754d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
            do {
                list.add(Integer.valueOf(this.f93751a.readSInt32()));
            } while (this.f93751a.getTotalBytesRead() < totalBytesRead);
            m88267o(totalBytesRead);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f93752b);
        if (tagWireType2 == 0) {
            do {
                intArrayList.addInt(this.f93751a.readSInt32());
                if (this.f93751a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f93751a.readTag();
                }
            } while (tag2 == this.f93752b);
            this.f93754d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
        do {
            intArrayList.addInt(this.f93751a.readSInt32());
        } while (this.f93751a.getTotalBytesRead() < totalBytesRead2);
        m88267o(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public long readSInt64() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(0);
        return this.f93751a.readSInt64();
    }

    @Override // com.google.protobuf.Reader
    public void readSInt64List(List list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof LongArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f93752b);
            if (tagWireType == 0) {
                do {
                    list.add(Long.valueOf(this.f93751a.readSInt64()));
                    if (this.f93751a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f93751a.readTag();
                    }
                } while (tag == this.f93752b);
                this.f93754d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
            do {
                list.add(Long.valueOf(this.f93751a.readSInt64()));
            } while (this.f93751a.getTotalBytesRead() < totalBytesRead);
            m88267o(totalBytesRead);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f93752b);
        if (tagWireType2 == 0) {
            do {
                longArrayList.addLong(this.f93751a.readSInt64());
                if (this.f93751a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f93751a.readTag();
                }
            } while (tag2 == this.f93752b);
            this.f93754d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
        do {
            longArrayList.addLong(this.f93751a.readSInt64());
        } while (this.f93751a.getTotalBytesRead() < totalBytesRead2);
        m88267o(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public String readString() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(2);
        return this.f93751a.readString();
    }

    @Override // com.google.protobuf.Reader
    public void readStringList(List list) throws IOException {
        m88271n(list, false);
    }

    @Override // com.google.protobuf.Reader
    public void readStringListRequireUtf8(List list) throws IOException {
        m88271n(list, true);
    }

    @Override // com.google.protobuf.Reader
    public String readStringRequireUtf8() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(2);
        return this.f93751a.readStringRequireUtf8();
    }

    @Override // com.google.protobuf.Reader
    public int readUInt32() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(0);
        return this.f93751a.readUInt32();
    }

    @Override // com.google.protobuf.Reader
    public void readUInt32List(List list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof IntArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f93752b);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(this.f93751a.readUInt32()));
                    if (this.f93751a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f93751a.readTag();
                    }
                } while (tag == this.f93752b);
                this.f93754d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
            do {
                list.add(Integer.valueOf(this.f93751a.readUInt32()));
            } while (this.f93751a.getTotalBytesRead() < totalBytesRead);
            m88267o(totalBytesRead);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f93752b);
        if (tagWireType2 == 0) {
            do {
                intArrayList.addInt(this.f93751a.readUInt32());
                if (this.f93751a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f93751a.readTag();
                }
            } while (tag2 == this.f93752b);
            this.f93754d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
        do {
            intArrayList.addInt(this.f93751a.readUInt32());
        } while (this.f93751a.getTotalBytesRead() < totalBytesRead2);
        m88267o(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public long readUInt64() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m88268p(0);
        return this.f93751a.readUInt64();
    }

    @Override // com.google.protobuf.Reader
    public void readUInt64List(List list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof LongArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f93752b);
            if (tagWireType == 0) {
                do {
                    list.add(Long.valueOf(this.f93751a.readUInt64()));
                    if (this.f93751a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f93751a.readTag();
                    }
                } while (tag == this.f93752b);
                this.f93754d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
            do {
                list.add(Long.valueOf(this.f93751a.readUInt64()));
            } while (this.f93751a.getTotalBytesRead() < totalBytesRead);
            m88267o(totalBytesRead);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f93752b);
        if (tagWireType2 == 0) {
            do {
                longArrayList.addLong(this.f93751a.readUInt64());
                if (this.f93751a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f93751a.readTag();
                }
            } while (tag2 == this.f93752b);
            this.f93754d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f93751a.getTotalBytesRead() + this.f93751a.readUInt32();
        do {
            longArrayList.addLong(this.f93751a.readUInt64());
        } while (this.f93751a.getTotalBytesRead() < totalBytesRead2);
        m88267o(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public boolean skipField() {
        int i3;
        if (this.f93751a.isAtEnd() || (i3 = this.f93752b) == this.f93753c) {
            return false;
        }
        return this.f93751a.skipField(i3);
    }
}
