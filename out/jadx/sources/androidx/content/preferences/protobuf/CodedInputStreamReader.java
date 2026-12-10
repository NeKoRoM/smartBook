package androidx.content.preferences.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class CodedInputStreamReader implements Reader {

    /* JADX INFO: renamed from: a */
    private final CodedInputStream f36694a;

    /* JADX INFO: renamed from: b */
    private int f36695b;

    /* JADX INFO: renamed from: c */
    private int f36696c;

    /* JADX INFO: renamed from: d */
    private int f36697d = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.CodedInputStreamReader$1 */
    static /* synthetic */ class C21941 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f36698a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f36698a = iArr;
            try {
                iArr[WireFormat.FieldType.f37150l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36698a[WireFormat.FieldType.f37154p.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36698a[WireFormat.FieldType.f37143d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36698a[WireFormat.FieldType.f37156r.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36698a[WireFormat.FieldType.f37149k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36698a[WireFormat.FieldType.f37148j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36698a[WireFormat.FieldType.f37144f.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f36698a[WireFormat.FieldType.f37147i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f36698a[WireFormat.FieldType.f37145g.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f36698a[WireFormat.FieldType.f37153o.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f36698a[WireFormat.FieldType.f37157s.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f36698a[WireFormat.FieldType.f37158t.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f36698a[WireFormat.FieldType.f37159u.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f36698a[WireFormat.FieldType.f37160v.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f36698a[WireFormat.FieldType.f37151m.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f36698a[WireFormat.FieldType.f37155q.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f36698a[WireFormat.FieldType.f37146h.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private CodedInputStreamReader(CodedInputStream codedInputStream) {
        CodedInputStream codedInputStream2 = (CodedInputStream) Internal.m29748b(codedInputStream, "input");
        this.f36694a = codedInputStream2;
        codedInputStream2.f36647d = this;
    }

    /* JADX INFO: renamed from: h */
    public static CodedInputStreamReader m29476h(CodedInputStream codedInputStream) {
        CodedInputStreamReader codedInputStreamReader = codedInputStream.f36647d;
        return codedInputStreamReader != null ? codedInputStreamReader : new CodedInputStreamReader(codedInputStream);
    }

    /* JADX INFO: renamed from: i */
    private Object m29477i(WireFormat.FieldType fieldType, Class cls, ExtensionRegistryLite extensionRegistryLite) {
        switch (C21941.f36698a[fieldType.ordinal()]) {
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

    /* JADX INFO: renamed from: j */
    private Object m29478j(Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        int i3 = this.f36696c;
        this.f36696c = WireFormat.m30263c(WireFormat.m30261a(this.f36695b), 4);
        try {
            Object objNewInstance = schema.newInstance();
            schema.mo29920b(objNewInstance, this, extensionRegistryLite);
            schema.makeImmutable(objNewInstance);
            if (this.f36695b != this.f36696c) {
                throw InvalidProtocolBufferException.m29768g();
            }
            this.f36696c = i3;
            return objNewInstance;
        } catch (Throwable th) {
            this.f36696c = i3;
            throw th;
        }
    }

    /* JADX INFO: renamed from: k */
    private Object m29479k(Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int iMo29389D = this.f36694a.mo29389D();
        CodedInputStream codedInputStream = this.f36694a;
        if (codedInputStream.f36644a >= codedInputStream.f36645b) {
            throw InvalidProtocolBufferException.m29769i();
        }
        int iMo29396m = codedInputStream.mo29396m(iMo29389D);
        Object objNewInstance = schema.newInstance();
        this.f36694a.f36644a++;
        schema.mo29920b(objNewInstance, this, extensionRegistryLite);
        schema.makeImmutable(objNewInstance);
        this.f36694a.mo29392a(0);
        CodedInputStream codedInputStream2 = this.f36694a;
        codedInputStream2.f36644a--;
        codedInputStream2.mo29395l(iMo29396m);
        return objNewInstance;
    }

    /* JADX INFO: renamed from: m */
    private void m29480m(int i3) throws InvalidProtocolBufferException {
        if (this.f36694a.mo29393d() != i3) {
            throw InvalidProtocolBufferException.m29771m();
        }
    }

    /* JADX INFO: renamed from: n */
    private void m29481n(int i3) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if (WireFormat.m30262b(this.f36695b) != i3) {
            throw InvalidProtocolBufferException.m29765d();
        }
    }

    /* JADX INFO: renamed from: o */
    private void m29482o(int i3) throws InvalidProtocolBufferException {
        if ((i3 & 3) != 0) {
            throw InvalidProtocolBufferException.m29768g();
        }
    }

    /* JADX INFO: renamed from: p */
    private void m29483p(int i3) throws InvalidProtocolBufferException {
        if ((i3 & 7) != 0) {
            throw InvalidProtocolBufferException.m29768g();
        }
    }

    @Override // androidx.content.preferences.protobuf.Reader
    /* JADX INFO: renamed from: a */
    public Object mo29171a(Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(3);
        return m29478j(schema, extensionRegistryLite);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    /* JADX INFO: renamed from: b */
    public Object mo29172b(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(2);
        return m29479k(Protobuf.m29937a().m29940d(cls), extensionRegistryLite);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    /* JADX INFO: renamed from: c */
    public Object mo29173c(Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(2);
        return m29479k(schema, extensionRegistryLite);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    /* JADX INFO: renamed from: d */
    public void mo29174d(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iMo29388C;
        if (WireFormat.m30262b(this.f36695b) != 2) {
            throw InvalidProtocolBufferException.m29765d();
        }
        int i3 = this.f36695b;
        do {
            list.add(m29479k(schema, extensionRegistryLite));
            if (this.f36694a.mo29394e() || this.f36697d != 0) {
                return;
            } else {
                iMo29388C = this.f36694a.mo29388C();
            }
        } while (iMo29388C == i3);
        this.f36697d = iMo29388C;
    }

    @Override // androidx.content.preferences.protobuf.Reader
    /* JADX INFO: renamed from: e */
    public Object mo29175e(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(3);
        return m29478j(Protobuf.m29937a().m29940d(cls), extensionRegistryLite);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    /* JADX INFO: renamed from: f */
    public void mo29176f(Map map, MapEntryLite.Metadata metadata, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(2);
        int iMo29396m = this.f36694a.mo29396m(this.f36694a.mo29389D());
        Object objM29477i = metadata.f36965b;
        Object objM29477i2 = metadata.f36967d;
        while (true) {
            try {
                int fieldNumber = getFieldNumber();
                if (fieldNumber == Integer.MAX_VALUE || this.f36694a.mo29394e()) {
                    break;
                }
                if (fieldNumber == 1) {
                    objM29477i = m29477i(metadata.f36964a, null, null);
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
                    objM29477i2 = m29477i(metadata.f36966c, metadata.f36967d.getClass(), extensionRegistryLite);
                }
            } catch (Throwable th) {
                this.f36694a.mo29395l(iMo29396m);
                throw th;
            }
        }
        map.put(objM29477i, objM29477i2);
        this.f36694a.mo29395l(iMo29396m);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    /* JADX INFO: renamed from: g */
    public void mo29177g(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iMo29388C;
        if (WireFormat.m30262b(this.f36695b) != 3) {
            throw InvalidProtocolBufferException.m29765d();
        }
        int i3 = this.f36695b;
        do {
            list.add(m29478j(schema, extensionRegistryLite));
            if (this.f36694a.mo29394e() || this.f36697d != 0) {
                return;
            } else {
                iMo29388C = this.f36694a.mo29388C();
            }
        } while (iMo29388C == i3);
        this.f36697d = iMo29388C;
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public int getFieldNumber() {
        int i3 = this.f36697d;
        if (i3 != 0) {
            this.f36695b = i3;
            this.f36697d = 0;
        } else {
            this.f36695b = this.f36694a.mo29388C();
        }
        int i4 = this.f36695b;
        if (i4 == 0 || i4 == this.f36696c) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.m30261a(i4);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public int getTag() {
        return this.f36695b;
    }

    /* JADX INFO: renamed from: l */
    public void m29484l(List list, boolean z2) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iMo29388C;
        int iMo29388C2;
        if (WireFormat.m30262b(this.f36695b) != 2) {
            throw InvalidProtocolBufferException.m29765d();
        }
        if (!(list instanceof LazyStringList) || z2) {
            do {
                list.add(z2 ? readStringRequireUtf8() : readString());
                if (this.f36694a.mo29394e()) {
                    return;
                } else {
                    iMo29388C = this.f36694a.mo29388C();
                }
            } while (iMo29388C == this.f36695b);
            this.f36697d = iMo29388C;
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        do {
            lazyStringList.mo29799t(readBytes());
            if (this.f36694a.mo29394e()) {
                return;
            } else {
                iMo29388C2 = this.f36694a.mo29388C();
            }
        } while (iMo29388C2 == this.f36695b);
        this.f36697d = iMo29388C2;
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public boolean readBool() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(0);
        return this.f36694a.mo29397n();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readBoolList(List list) throws InvalidProtocolBufferException {
        int iMo29388C;
        int iMo29388C2;
        if (!(list instanceof BooleanArrayList)) {
            int iM30262b = WireFormat.m30262b(this.f36695b);
            if (iM30262b == 0) {
                do {
                    list.add(Boolean.valueOf(this.f36694a.mo29397n()));
                    if (this.f36694a.mo29394e()) {
                        return;
                    } else {
                        iMo29388C = this.f36694a.mo29388C();
                    }
                } while (iMo29388C == this.f36695b);
                this.f36697d = iMo29388C;
                return;
            }
            if (iM30262b != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iMo29393d = this.f36694a.mo29393d() + this.f36694a.mo29389D();
            do {
                list.add(Boolean.valueOf(this.f36694a.mo29397n()));
            } while (this.f36694a.mo29393d() < iMo29393d);
            m29480m(iMo29393d);
            return;
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) list;
        int iM30262b2 = WireFormat.m30262b(this.f36695b);
        if (iM30262b2 == 0) {
            do {
                booleanArrayList.addBoolean(this.f36694a.mo29397n());
                if (this.f36694a.mo29394e()) {
                    return;
                } else {
                    iMo29388C2 = this.f36694a.mo29388C();
                }
            } while (iMo29388C2 == this.f36695b);
            this.f36697d = iMo29388C2;
            return;
        }
        if (iM30262b2 != 2) {
            throw InvalidProtocolBufferException.m29765d();
        }
        int iMo29393d2 = this.f36694a.mo29393d() + this.f36694a.mo29389D();
        do {
            booleanArrayList.addBoolean(this.f36694a.mo29397n());
        } while (this.f36694a.mo29393d() < iMo29393d2);
        m29480m(iMo29393d2);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public ByteString readBytes() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(2);
        return this.f36694a.mo29398o();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readBytesList(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iMo29388C;
        if (WireFormat.m30262b(this.f36695b) != 2) {
            throw InvalidProtocolBufferException.m29765d();
        }
        do {
            list.add(readBytes());
            if (this.f36694a.mo29394e()) {
                return;
            } else {
                iMo29388C = this.f36694a.mo29388C();
            }
        } while (iMo29388C == this.f36695b);
        this.f36697d = iMo29388C;
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(1);
        return this.f36694a.mo29399p();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readDoubleList(List list) throws InvalidProtocolBufferException {
        int iMo29388C;
        int iMo29388C2;
        if (!(list instanceof DoubleArrayList)) {
            int iM30262b = WireFormat.m30262b(this.f36695b);
            if (iM30262b == 1) {
                do {
                    list.add(Double.valueOf(this.f36694a.mo29399p()));
                    if (this.f36694a.mo29394e()) {
                        return;
                    } else {
                        iMo29388C = this.f36694a.mo29388C();
                    }
                } while (iMo29388C == this.f36695b);
                this.f36697d = iMo29388C;
                return;
            }
            if (iM30262b != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iMo29389D = this.f36694a.mo29389D();
            m29483p(iMo29389D);
            int iMo29393d = this.f36694a.mo29393d() + iMo29389D;
            do {
                list.add(Double.valueOf(this.f36694a.mo29399p()));
            } while (this.f36694a.mo29393d() < iMo29393d);
            return;
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) list;
        int iM30262b2 = WireFormat.m30262b(this.f36695b);
        if (iM30262b2 == 1) {
            do {
                doubleArrayList.addDouble(this.f36694a.mo29399p());
                if (this.f36694a.mo29394e()) {
                    return;
                } else {
                    iMo29388C2 = this.f36694a.mo29388C();
                }
            } while (iMo29388C2 == this.f36695b);
            this.f36697d = iMo29388C2;
            return;
        }
        if (iM30262b2 != 2) {
            throw InvalidProtocolBufferException.m29765d();
        }
        int iMo29389D2 = this.f36694a.mo29389D();
        m29483p(iMo29389D2);
        int iMo29393d2 = this.f36694a.mo29393d() + iMo29389D2;
        do {
            doubleArrayList.addDouble(this.f36694a.mo29399p());
        } while (this.f36694a.mo29393d() < iMo29393d2);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public int readEnum() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(0);
        return this.f36694a.mo29400q();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readEnumList(List list) throws InvalidProtocolBufferException {
        int iMo29388C;
        int iMo29388C2;
        if (!(list instanceof IntArrayList)) {
            int iM30262b = WireFormat.m30262b(this.f36695b);
            if (iM30262b == 0) {
                do {
                    list.add(Integer.valueOf(this.f36694a.mo29400q()));
                    if (this.f36694a.mo29394e()) {
                        return;
                    } else {
                        iMo29388C = this.f36694a.mo29388C();
                    }
                } while (iMo29388C == this.f36695b);
                this.f36697d = iMo29388C;
                return;
            }
            if (iM30262b != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iMo29393d = this.f36694a.mo29393d() + this.f36694a.mo29389D();
            do {
                list.add(Integer.valueOf(this.f36694a.mo29400q()));
            } while (this.f36694a.mo29393d() < iMo29393d);
            m29480m(iMo29393d);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM30262b2 = WireFormat.m30262b(this.f36695b);
        if (iM30262b2 == 0) {
            do {
                intArrayList.addInt(this.f36694a.mo29400q());
                if (this.f36694a.mo29394e()) {
                    return;
                } else {
                    iMo29388C2 = this.f36694a.mo29388C();
                }
            } while (iMo29388C2 == this.f36695b);
            this.f36697d = iMo29388C2;
            return;
        }
        if (iM30262b2 != 2) {
            throw InvalidProtocolBufferException.m29765d();
        }
        int iMo29393d2 = this.f36694a.mo29393d() + this.f36694a.mo29389D();
        do {
            intArrayList.addInt(this.f36694a.mo29400q());
        } while (this.f36694a.mo29393d() < iMo29393d2);
        m29480m(iMo29393d2);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public int readFixed32() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(5);
        return this.f36694a.mo29401r();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readFixed32List(List list) throws InvalidProtocolBufferException {
        int iMo29388C;
        int iMo29388C2;
        if (!(list instanceof IntArrayList)) {
            int iM30262b = WireFormat.m30262b(this.f36695b);
            if (iM30262b == 2) {
                int iMo29389D = this.f36694a.mo29389D();
                m29482o(iMo29389D);
                int iMo29393d = this.f36694a.mo29393d() + iMo29389D;
                do {
                    list.add(Integer.valueOf(this.f36694a.mo29401r()));
                } while (this.f36694a.mo29393d() < iMo29393d);
                return;
            }
            if (iM30262b != 5) {
                throw InvalidProtocolBufferException.m29765d();
            }
            do {
                list.add(Integer.valueOf(this.f36694a.mo29401r()));
                if (this.f36694a.mo29394e()) {
                    return;
                } else {
                    iMo29388C = this.f36694a.mo29388C();
                }
            } while (iMo29388C == this.f36695b);
            this.f36697d = iMo29388C;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM30262b2 = WireFormat.m30262b(this.f36695b);
        if (iM30262b2 == 2) {
            int iMo29389D2 = this.f36694a.mo29389D();
            m29482o(iMo29389D2);
            int iMo29393d2 = this.f36694a.mo29393d() + iMo29389D2;
            do {
                intArrayList.addInt(this.f36694a.mo29401r());
            } while (this.f36694a.mo29393d() < iMo29393d2);
            return;
        }
        if (iM30262b2 != 5) {
            throw InvalidProtocolBufferException.m29765d();
        }
        do {
            intArrayList.addInt(this.f36694a.mo29401r());
            if (this.f36694a.mo29394e()) {
                return;
            } else {
                iMo29388C2 = this.f36694a.mo29388C();
            }
        } while (iMo29388C2 == this.f36695b);
        this.f36697d = iMo29388C2;
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public long readFixed64() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(1);
        return this.f36694a.mo29402s();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readFixed64List(List list) throws InvalidProtocolBufferException {
        int iMo29388C;
        int iMo29388C2;
        if (!(list instanceof LongArrayList)) {
            int iM30262b = WireFormat.m30262b(this.f36695b);
            if (iM30262b == 1) {
                do {
                    list.add(Long.valueOf(this.f36694a.mo29402s()));
                    if (this.f36694a.mo29394e()) {
                        return;
                    } else {
                        iMo29388C = this.f36694a.mo29388C();
                    }
                } while (iMo29388C == this.f36695b);
                this.f36697d = iMo29388C;
                return;
            }
            if (iM30262b != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iMo29389D = this.f36694a.mo29389D();
            m29483p(iMo29389D);
            int iMo29393d = this.f36694a.mo29393d() + iMo29389D;
            do {
                list.add(Long.valueOf(this.f36694a.mo29402s()));
            } while (this.f36694a.mo29393d() < iMo29393d);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iM30262b2 = WireFormat.m30262b(this.f36695b);
        if (iM30262b2 == 1) {
            do {
                longArrayList.addLong(this.f36694a.mo29402s());
                if (this.f36694a.mo29394e()) {
                    return;
                } else {
                    iMo29388C2 = this.f36694a.mo29388C();
                }
            } while (iMo29388C2 == this.f36695b);
            this.f36697d = iMo29388C2;
            return;
        }
        if (iM30262b2 != 2) {
            throw InvalidProtocolBufferException.m29765d();
        }
        int iMo29389D2 = this.f36694a.mo29389D();
        m29483p(iMo29389D2);
        int iMo29393d2 = this.f36694a.mo29393d() + iMo29389D2;
        do {
            longArrayList.addLong(this.f36694a.mo29402s());
        } while (this.f36694a.mo29393d() < iMo29393d2);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(5);
        return this.f36694a.mo29403t();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readFloatList(List list) throws InvalidProtocolBufferException {
        int iMo29388C;
        int iMo29388C2;
        if (!(list instanceof FloatArrayList)) {
            int iM30262b = WireFormat.m30262b(this.f36695b);
            if (iM30262b == 2) {
                int iMo29389D = this.f36694a.mo29389D();
                m29482o(iMo29389D);
                int iMo29393d = this.f36694a.mo29393d() + iMo29389D;
                do {
                    list.add(Float.valueOf(this.f36694a.mo29403t()));
                } while (this.f36694a.mo29393d() < iMo29393d);
                return;
            }
            if (iM30262b != 5) {
                throw InvalidProtocolBufferException.m29765d();
            }
            do {
                list.add(Float.valueOf(this.f36694a.mo29403t()));
                if (this.f36694a.mo29394e()) {
                    return;
                } else {
                    iMo29388C = this.f36694a.mo29388C();
                }
            } while (iMo29388C == this.f36695b);
            this.f36697d = iMo29388C;
            return;
        }
        FloatArrayList floatArrayList = (FloatArrayList) list;
        int iM30262b2 = WireFormat.m30262b(this.f36695b);
        if (iM30262b2 == 2) {
            int iMo29389D2 = this.f36694a.mo29389D();
            m29482o(iMo29389D2);
            int iMo29393d2 = this.f36694a.mo29393d() + iMo29389D2;
            do {
                floatArrayList.addFloat(this.f36694a.mo29403t());
            } while (this.f36694a.mo29393d() < iMo29393d2);
            return;
        }
        if (iM30262b2 != 5) {
            throw InvalidProtocolBufferException.m29765d();
        }
        do {
            floatArrayList.addFloat(this.f36694a.mo29403t());
            if (this.f36694a.mo29394e()) {
                return;
            } else {
                iMo29388C2 = this.f36694a.mo29388C();
            }
        } while (iMo29388C2 == this.f36695b);
        this.f36697d = iMo29388C2;
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public int readInt32() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(0);
        return this.f36694a.mo29404u();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readInt32List(List list) throws InvalidProtocolBufferException {
        int iMo29388C;
        int iMo29388C2;
        if (!(list instanceof IntArrayList)) {
            int iM30262b = WireFormat.m30262b(this.f36695b);
            if (iM30262b == 0) {
                do {
                    list.add(Integer.valueOf(this.f36694a.mo29404u()));
                    if (this.f36694a.mo29394e()) {
                        return;
                    } else {
                        iMo29388C = this.f36694a.mo29388C();
                    }
                } while (iMo29388C == this.f36695b);
                this.f36697d = iMo29388C;
                return;
            }
            if (iM30262b != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iMo29393d = this.f36694a.mo29393d() + this.f36694a.mo29389D();
            do {
                list.add(Integer.valueOf(this.f36694a.mo29404u()));
            } while (this.f36694a.mo29393d() < iMo29393d);
            m29480m(iMo29393d);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM30262b2 = WireFormat.m30262b(this.f36695b);
        if (iM30262b2 == 0) {
            do {
                intArrayList.addInt(this.f36694a.mo29404u());
                if (this.f36694a.mo29394e()) {
                    return;
                } else {
                    iMo29388C2 = this.f36694a.mo29388C();
                }
            } while (iMo29388C2 == this.f36695b);
            this.f36697d = iMo29388C2;
            return;
        }
        if (iM30262b2 != 2) {
            throw InvalidProtocolBufferException.m29765d();
        }
        int iMo29393d2 = this.f36694a.mo29393d() + this.f36694a.mo29389D();
        do {
            intArrayList.addInt(this.f36694a.mo29404u());
        } while (this.f36694a.mo29393d() < iMo29393d2);
        m29480m(iMo29393d2);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public long readInt64() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(0);
        return this.f36694a.mo29405v();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readInt64List(List list) throws InvalidProtocolBufferException {
        int iMo29388C;
        int iMo29388C2;
        if (!(list instanceof LongArrayList)) {
            int iM30262b = WireFormat.m30262b(this.f36695b);
            if (iM30262b == 0) {
                do {
                    list.add(Long.valueOf(this.f36694a.mo29405v()));
                    if (this.f36694a.mo29394e()) {
                        return;
                    } else {
                        iMo29388C = this.f36694a.mo29388C();
                    }
                } while (iMo29388C == this.f36695b);
                this.f36697d = iMo29388C;
                return;
            }
            if (iM30262b != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iMo29393d = this.f36694a.mo29393d() + this.f36694a.mo29389D();
            do {
                list.add(Long.valueOf(this.f36694a.mo29405v()));
            } while (this.f36694a.mo29393d() < iMo29393d);
            m29480m(iMo29393d);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iM30262b2 = WireFormat.m30262b(this.f36695b);
        if (iM30262b2 == 0) {
            do {
                longArrayList.addLong(this.f36694a.mo29405v());
                if (this.f36694a.mo29394e()) {
                    return;
                } else {
                    iMo29388C2 = this.f36694a.mo29388C();
                }
            } while (iMo29388C2 == this.f36695b);
            this.f36697d = iMo29388C2;
            return;
        }
        if (iM30262b2 != 2) {
            throw InvalidProtocolBufferException.m29765d();
        }
        int iMo29393d2 = this.f36694a.mo29393d() + this.f36694a.mo29389D();
        do {
            longArrayList.addLong(this.f36694a.mo29405v());
        } while (this.f36694a.mo29393d() < iMo29393d2);
        m29480m(iMo29393d2);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public int readSFixed32() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(5);
        return this.f36694a.mo29406w();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readSFixed32List(List list) throws InvalidProtocolBufferException {
        int iMo29388C;
        int iMo29388C2;
        if (!(list instanceof IntArrayList)) {
            int iM30262b = WireFormat.m30262b(this.f36695b);
            if (iM30262b == 2) {
                int iMo29389D = this.f36694a.mo29389D();
                m29482o(iMo29389D);
                int iMo29393d = this.f36694a.mo29393d() + iMo29389D;
                do {
                    list.add(Integer.valueOf(this.f36694a.mo29406w()));
                } while (this.f36694a.mo29393d() < iMo29393d);
                return;
            }
            if (iM30262b != 5) {
                throw InvalidProtocolBufferException.m29765d();
            }
            do {
                list.add(Integer.valueOf(this.f36694a.mo29406w()));
                if (this.f36694a.mo29394e()) {
                    return;
                } else {
                    iMo29388C = this.f36694a.mo29388C();
                }
            } while (iMo29388C == this.f36695b);
            this.f36697d = iMo29388C;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM30262b2 = WireFormat.m30262b(this.f36695b);
        if (iM30262b2 == 2) {
            int iMo29389D2 = this.f36694a.mo29389D();
            m29482o(iMo29389D2);
            int iMo29393d2 = this.f36694a.mo29393d() + iMo29389D2;
            do {
                intArrayList.addInt(this.f36694a.mo29406w());
            } while (this.f36694a.mo29393d() < iMo29393d2);
            return;
        }
        if (iM30262b2 != 5) {
            throw InvalidProtocolBufferException.m29765d();
        }
        do {
            intArrayList.addInt(this.f36694a.mo29406w());
            if (this.f36694a.mo29394e()) {
                return;
            } else {
                iMo29388C2 = this.f36694a.mo29388C();
            }
        } while (iMo29388C2 == this.f36695b);
        this.f36697d = iMo29388C2;
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public long readSFixed64() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(1);
        return this.f36694a.mo29407x();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readSFixed64List(List list) throws InvalidProtocolBufferException {
        int iMo29388C;
        int iMo29388C2;
        if (!(list instanceof LongArrayList)) {
            int iM30262b = WireFormat.m30262b(this.f36695b);
            if (iM30262b == 1) {
                do {
                    list.add(Long.valueOf(this.f36694a.mo29407x()));
                    if (this.f36694a.mo29394e()) {
                        return;
                    } else {
                        iMo29388C = this.f36694a.mo29388C();
                    }
                } while (iMo29388C == this.f36695b);
                this.f36697d = iMo29388C;
                return;
            }
            if (iM30262b != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iMo29389D = this.f36694a.mo29389D();
            m29483p(iMo29389D);
            int iMo29393d = this.f36694a.mo29393d() + iMo29389D;
            do {
                list.add(Long.valueOf(this.f36694a.mo29407x()));
            } while (this.f36694a.mo29393d() < iMo29393d);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iM30262b2 = WireFormat.m30262b(this.f36695b);
        if (iM30262b2 == 1) {
            do {
                longArrayList.addLong(this.f36694a.mo29407x());
                if (this.f36694a.mo29394e()) {
                    return;
                } else {
                    iMo29388C2 = this.f36694a.mo29388C();
                }
            } while (iMo29388C2 == this.f36695b);
            this.f36697d = iMo29388C2;
            return;
        }
        if (iM30262b2 != 2) {
            throw InvalidProtocolBufferException.m29765d();
        }
        int iMo29389D2 = this.f36694a.mo29389D();
        m29483p(iMo29389D2);
        int iMo29393d2 = this.f36694a.mo29393d() + iMo29389D2;
        do {
            longArrayList.addLong(this.f36694a.mo29407x());
        } while (this.f36694a.mo29393d() < iMo29393d2);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public int readSInt32() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(0);
        return this.f36694a.mo29408y();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readSInt32List(List list) throws InvalidProtocolBufferException {
        int iMo29388C;
        int iMo29388C2;
        if (!(list instanceof IntArrayList)) {
            int iM30262b = WireFormat.m30262b(this.f36695b);
            if (iM30262b == 0) {
                do {
                    list.add(Integer.valueOf(this.f36694a.mo29408y()));
                    if (this.f36694a.mo29394e()) {
                        return;
                    } else {
                        iMo29388C = this.f36694a.mo29388C();
                    }
                } while (iMo29388C == this.f36695b);
                this.f36697d = iMo29388C;
                return;
            }
            if (iM30262b != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iMo29393d = this.f36694a.mo29393d() + this.f36694a.mo29389D();
            do {
                list.add(Integer.valueOf(this.f36694a.mo29408y()));
            } while (this.f36694a.mo29393d() < iMo29393d);
            m29480m(iMo29393d);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM30262b2 = WireFormat.m30262b(this.f36695b);
        if (iM30262b2 == 0) {
            do {
                intArrayList.addInt(this.f36694a.mo29408y());
                if (this.f36694a.mo29394e()) {
                    return;
                } else {
                    iMo29388C2 = this.f36694a.mo29388C();
                }
            } while (iMo29388C2 == this.f36695b);
            this.f36697d = iMo29388C2;
            return;
        }
        if (iM30262b2 != 2) {
            throw InvalidProtocolBufferException.m29765d();
        }
        int iMo29393d2 = this.f36694a.mo29393d() + this.f36694a.mo29389D();
        do {
            intArrayList.addInt(this.f36694a.mo29408y());
        } while (this.f36694a.mo29393d() < iMo29393d2);
        m29480m(iMo29393d2);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public long readSInt64() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(0);
        return this.f36694a.mo29409z();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readSInt64List(List list) throws InvalidProtocolBufferException {
        int iMo29388C;
        int iMo29388C2;
        if (!(list instanceof LongArrayList)) {
            int iM30262b = WireFormat.m30262b(this.f36695b);
            if (iM30262b == 0) {
                do {
                    list.add(Long.valueOf(this.f36694a.mo29409z()));
                    if (this.f36694a.mo29394e()) {
                        return;
                    } else {
                        iMo29388C = this.f36694a.mo29388C();
                    }
                } while (iMo29388C == this.f36695b);
                this.f36697d = iMo29388C;
                return;
            }
            if (iM30262b != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iMo29393d = this.f36694a.mo29393d() + this.f36694a.mo29389D();
            do {
                list.add(Long.valueOf(this.f36694a.mo29409z()));
            } while (this.f36694a.mo29393d() < iMo29393d);
            m29480m(iMo29393d);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iM30262b2 = WireFormat.m30262b(this.f36695b);
        if (iM30262b2 == 0) {
            do {
                longArrayList.addLong(this.f36694a.mo29409z());
                if (this.f36694a.mo29394e()) {
                    return;
                } else {
                    iMo29388C2 = this.f36694a.mo29388C();
                }
            } while (iMo29388C2 == this.f36695b);
            this.f36697d = iMo29388C2;
            return;
        }
        if (iM30262b2 != 2) {
            throw InvalidProtocolBufferException.m29765d();
        }
        int iMo29393d2 = this.f36694a.mo29393d() + this.f36694a.mo29389D();
        do {
            longArrayList.addLong(this.f36694a.mo29409z());
        } while (this.f36694a.mo29393d() < iMo29393d2);
        m29480m(iMo29393d2);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public String readString() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(2);
        return this.f36694a.mo29386A();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readStringList(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29484l(list, false);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readStringListRequireUtf8(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29484l(list, true);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public String readStringRequireUtf8() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(2);
        return this.f36694a.mo29387B();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public int readUInt32() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(0);
        return this.f36694a.mo29389D();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readUInt32List(List list) throws InvalidProtocolBufferException {
        int iMo29388C;
        int iMo29388C2;
        if (!(list instanceof IntArrayList)) {
            int iM30262b = WireFormat.m30262b(this.f36695b);
            if (iM30262b == 0) {
                do {
                    list.add(Integer.valueOf(this.f36694a.mo29389D()));
                    if (this.f36694a.mo29394e()) {
                        return;
                    } else {
                        iMo29388C = this.f36694a.mo29388C();
                    }
                } while (iMo29388C == this.f36695b);
                this.f36697d = iMo29388C;
                return;
            }
            if (iM30262b != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iMo29393d = this.f36694a.mo29393d() + this.f36694a.mo29389D();
            do {
                list.add(Integer.valueOf(this.f36694a.mo29389D()));
            } while (this.f36694a.mo29393d() < iMo29393d);
            m29480m(iMo29393d);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM30262b2 = WireFormat.m30262b(this.f36695b);
        if (iM30262b2 == 0) {
            do {
                intArrayList.addInt(this.f36694a.mo29389D());
                if (this.f36694a.mo29394e()) {
                    return;
                } else {
                    iMo29388C2 = this.f36694a.mo29388C();
                }
            } while (iMo29388C2 == this.f36695b);
            this.f36697d = iMo29388C2;
            return;
        }
        if (iM30262b2 != 2) {
            throw InvalidProtocolBufferException.m29765d();
        }
        int iMo29393d2 = this.f36694a.mo29393d() + this.f36694a.mo29389D();
        do {
            intArrayList.addInt(this.f36694a.mo29389D());
        } while (this.f36694a.mo29393d() < iMo29393d2);
        m29480m(iMo29393d2);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public long readUInt64() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m29481n(0);
        return this.f36694a.mo29390E();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public void readUInt64List(List list) throws InvalidProtocolBufferException {
        int iMo29388C;
        int iMo29388C2;
        if (!(list instanceof LongArrayList)) {
            int iM30262b = WireFormat.m30262b(this.f36695b);
            if (iM30262b == 0) {
                do {
                    list.add(Long.valueOf(this.f36694a.mo29390E()));
                    if (this.f36694a.mo29394e()) {
                        return;
                    } else {
                        iMo29388C = this.f36694a.mo29388C();
                    }
                } while (iMo29388C == this.f36695b);
                this.f36697d = iMo29388C;
                return;
            }
            if (iM30262b != 2) {
                throw InvalidProtocolBufferException.m29765d();
            }
            int iMo29393d = this.f36694a.mo29393d() + this.f36694a.mo29389D();
            do {
                list.add(Long.valueOf(this.f36694a.mo29390E()));
            } while (this.f36694a.mo29393d() < iMo29393d);
            m29480m(iMo29393d);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iM30262b2 = WireFormat.m30262b(this.f36695b);
        if (iM30262b2 == 0) {
            do {
                longArrayList.addLong(this.f36694a.mo29390E());
                if (this.f36694a.mo29394e()) {
                    return;
                } else {
                    iMo29388C2 = this.f36694a.mo29388C();
                }
            } while (iMo29388C2 == this.f36695b);
            this.f36697d = iMo29388C2;
            return;
        }
        if (iM30262b2 != 2) {
            throw InvalidProtocolBufferException.m29765d();
        }
        int iMo29393d2 = this.f36694a.mo29393d() + this.f36694a.mo29389D();
        do {
            longArrayList.addLong(this.f36694a.mo29390E());
        } while (this.f36694a.mo29393d() < iMo29393d2);
        m29480m(iMo29393d2);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public boolean skipField() {
        int i3;
        if (this.f36694a.mo29394e() || (i3 = this.f36695b) == this.f36696c) {
            return false;
        }
        return this.f36694a.mo29391F(i3);
    }
}
