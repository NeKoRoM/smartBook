package com.google.protobuf;

import com.google.protobuf.FieldSet.FieldDescriptorLite;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
final class FieldSet<T extends FieldDescriptorLite<T>> {

    /* JADX INFO: renamed from: d */
    private static final FieldSet f93820d = new FieldSet(true);

    /* JADX INFO: renamed from: a */
    private final SmallSortedMap f93821a;

    /* JADX INFO: renamed from: b */
    private boolean f93822b;

    /* JADX INFO: renamed from: c */
    private boolean f93823c;

    /* JADX INFO: renamed from: com.google.protobuf.FieldSet$1 */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class C124251 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f93824a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f93825b;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f93825b = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93825b[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93825b[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93825b[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f93825b[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f93825b[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f93825b[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f93825b[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f93825b[WireFormat.FieldType.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f93825b[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f93825b[WireFormat.FieldType.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f93825b[WireFormat.FieldType.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f93825b[WireFormat.FieldType.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f93825b[WireFormat.FieldType.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f93825b[WireFormat.FieldType.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f93825b[WireFormat.FieldType.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f93825b[WireFormat.FieldType.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f93825b[WireFormat.FieldType.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            f93824a = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f93824a[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f93824a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f93824a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f93824a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f93824a[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f93824a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f93824a[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f93824a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class Builder<T extends FieldDescriptorLite<T>> {
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface FieldDescriptorLite<T extends FieldDescriptorLite<T>> extends Comparable<T> {
        Internal.EnumLiteMap<?> getEnumType();

        WireFormat.JavaType getLiteJavaType();

        WireFormat.FieldType getLiteType();

        int getNumber();

        MessageLite.Builder internalMergeFrom(MessageLite.Builder builder, MessageLite messageLite);

        boolean isPacked();

        boolean isRepeated();
    }

    private FieldSet() {
        this.f93821a = SmallSortedMap.m88649t(16);
    }

    private FieldSet(SmallSortedMap smallSortedMap) {
        this.f93821a = smallSortedMap;
        m88387y();
    }

    private FieldSet(boolean z2) {
        this(SmallSortedMap.m88649t(0));
        m88387y();
    }

    /* JADX INFO: renamed from: A */
    private void m88354A(Map.Entry entry) {
        FieldDescriptorLite fieldDescriptorLite = (FieldDescriptorLite) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof LazyField) {
            value = ((LazyField) value).getValue();
        }
        if (fieldDescriptorLite.isRepeated()) {
            Object objM88377j = m88377j(fieldDescriptorLite);
            if (objM88377j == null) {
                objM88377j = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM88377j).add(m88361d(it.next()));
            }
            this.f93821a.put(fieldDescriptorLite, objM88377j);
            return;
        }
        if (fieldDescriptorLite.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
            this.f93821a.put(fieldDescriptorLite, m88361d(value));
            return;
        }
        Object objM88377j2 = m88377j(fieldDescriptorLite);
        if (objM88377j2 == null) {
            this.f93821a.put(fieldDescriptorLite, m88361d(value));
        } else {
            this.f93821a.put(fieldDescriptorLite, fieldDescriptorLite.internalMergeFrom(((MessageLite) objM88377j2).toBuilder(), (MessageLite) value).build());
        }
    }

    /* JADX INFO: renamed from: B */
    public static FieldSet m88355B() {
        return new FieldSet();
    }

    /* JADX INFO: renamed from: C */
    public static Object m88356C(CodedInputStream codedInputStream, WireFormat.FieldType fieldType, boolean z2) {
        return z2 ? WireFormat.readPrimitiveField(codedInputStream, fieldType, WireFormat.Utf8Validation.STRICT) : WireFormat.readPrimitiveField(codedInputStream, fieldType, WireFormat.Utf8Validation.LOOSE);
    }

    /* JADX INFO: renamed from: F */
    private void m88357F(FieldDescriptorLite fieldDescriptorLite, Object obj) {
        if (!m88370w(fieldDescriptorLite.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(fieldDescriptorLite.getNumber()), fieldDescriptorLite.getLiteType().getJavaType(), obj.getClass().getName()));
        }
    }

    /* JADX INFO: renamed from: G */
    static void m88358G(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i3, Object obj) {
        if (fieldType == WireFormat.FieldType.GROUP) {
            codedOutputStream.writeGroup(i3, (MessageLite) obj);
        } else {
            codedOutputStream.writeTag(i3, m88367p(fieldType, false));
            m88359H(codedOutputStream, fieldType, obj);
        }
    }

    /* JADX INFO: renamed from: H */
    static void m88359H(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) throws IOException {
        switch (C124251.f93825b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.writeDoubleNoTag(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.writeFloatNoTag(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.writeInt64NoTag(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.writeUInt64NoTag(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.writeInt32NoTag(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.writeFixed64NoTag(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.writeFixed32NoTag(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.writeBoolNoTag(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.writeGroupNoTag((MessageLite) obj);
                break;
            case 10:
                codedOutputStream.writeMessageNoTag((MessageLite) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.writeStringNoTag((String) obj);
                } else {
                    codedOutputStream.writeBytesNoTag((ByteString) obj);
                }
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.writeByteArrayNoTag((byte[]) obj);
                } else {
                    codedOutputStream.writeBytesNoTag((ByteString) obj);
                }
                break;
            case 13:
                codedOutputStream.writeUInt32NoTag(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.writeSFixed32NoTag(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.writeSFixed64NoTag(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.writeSInt32NoTag(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.writeSInt64NoTag(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof Internal.EnumLite)) {
                    codedOutputStream.writeEnumNoTag(((Integer) obj).intValue());
                } else {
                    codedOutputStream.writeEnumNoTag(((Internal.EnumLite) obj).getNumber());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: I */
    public static void m88360I(FieldDescriptorLite fieldDescriptorLite, Object obj, CodedOutputStream codedOutputStream) {
        WireFormat.FieldType liteType = fieldDescriptorLite.getLiteType();
        int number = fieldDescriptorLite.getNumber();
        if (!fieldDescriptorLite.isRepeated()) {
            if (obj instanceof LazyField) {
                m88358G(codedOutputStream, liteType, number, ((LazyField) obj).getValue());
                return;
            } else {
                m88358G(codedOutputStream, liteType, number, obj);
                return;
            }
        }
        List list = (List) obj;
        if (!fieldDescriptorLite.isPacked()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m88358G(codedOutputStream, liteType, number, it.next());
            }
        } else {
            if (list.isEmpty()) {
                return;
            }
            codedOutputStream.writeTag(number, 2);
            Iterator it2 = list.iterator();
            int iM88363f = 0;
            while (it2.hasNext()) {
                iM88363f += m88363f(liteType, it2.next());
            }
            codedOutputStream.writeUInt32NoTag(iM88363f);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                m88359H(codedOutputStream, liteType, it3.next());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static Object m88361d(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: e */
    static int m88362e(WireFormat.FieldType fieldType, int i3, Object obj) {
        int iComputeTagSize = CodedOutputStream.computeTagSize(i3);
        if (fieldType == WireFormat.FieldType.GROUP) {
            iComputeTagSize *= 2;
        }
        return iComputeTagSize + m88363f(fieldType, obj);
    }

    /* JADX INFO: renamed from: f */
    static int m88363f(WireFormat.FieldType fieldType, Object obj) {
        switch (C124251.f93825b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.computeDoubleSizeNoTag(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.computeFloatSizeNoTag(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.computeInt64SizeNoTag(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.computeUInt64SizeNoTag(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.computeInt32SizeNoTag(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.computeFixed64SizeNoTag(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.computeFixed32SizeNoTag(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.computeBoolSizeNoTag(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.computeGroupSizeNoTag((MessageLite) obj);
            case 10:
                return obj instanceof LazyField ? CodedOutputStream.computeLazyFieldSizeNoTag((LazyField) obj) : CodedOutputStream.computeMessageSizeNoTag((MessageLite) obj);
            case 11:
                return obj instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) obj) : CodedOutputStream.computeStringSizeNoTag((String) obj);
            case 12:
                return obj instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) obj) : CodedOutputStream.computeByteArraySizeNoTag((byte[]) obj);
            case 13:
                return CodedOutputStream.computeUInt32SizeNoTag(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.computeSFixed32SizeNoTag(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.computeSFixed64SizeNoTag(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.computeSInt32SizeNoTag(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.computeSInt64SizeNoTag(((Long) obj).longValue());
            case 18:
                return obj instanceof Internal.EnumLite ? CodedOutputStream.computeEnumSizeNoTag(((Internal.EnumLite) obj).getNumber()) : CodedOutputStream.computeEnumSizeNoTag(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m88364g(FieldDescriptorLite fieldDescriptorLite, Object obj) {
        WireFormat.FieldType liteType = fieldDescriptorLite.getLiteType();
        int number = fieldDescriptorLite.getNumber();
        if (!fieldDescriptorLite.isRepeated()) {
            return m88362e(liteType, number, obj);
        }
        List list = (List) obj;
        int iM88362e = 0;
        if (!fieldDescriptorLite.isPacked()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iM88362e += m88362e(liteType, number, it.next());
            }
            return iM88362e;
        }
        if (list.isEmpty()) {
            return 0;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iM88362e += m88363f(liteType, it2.next());
        }
        return CodedOutputStream.computeTagSize(number) + iM88362e + CodedOutputStream.computeUInt32SizeNoTag(iM88362e);
    }

    /* JADX INFO: renamed from: i */
    public static FieldSet m88365i() {
        return f93820d;
    }

    /* JADX INFO: renamed from: l */
    private int m88366l(Map.Entry entry) {
        FieldDescriptorLite fieldDescriptorLite = (FieldDescriptorLite) entry.getKey();
        Object value = entry.getValue();
        if (fieldDescriptorLite.getLiteJavaType() != WireFormat.JavaType.MESSAGE || fieldDescriptorLite.isRepeated() || fieldDescriptorLite.isPacked()) {
            return m88364g(fieldDescriptorLite, value);
        }
        return value instanceof LazyField ? CodedOutputStream.computeLazyFieldMessageSetExtensionSize(((FieldDescriptorLite) entry.getKey()).getNumber(), (LazyField) value) : CodedOutputStream.computeMessageSetExtensionSize(((FieldDescriptorLite) entry.getKey()).getNumber(), (MessageLite) value);
    }

    /* JADX INFO: renamed from: p */
    static int m88367p(WireFormat.FieldType fieldType, boolean z2) {
        if (z2) {
            return 2;
        }
        return fieldType.getWireType();
    }

    /* JADX INFO: renamed from: u */
    private static boolean m88368u(Map.Entry entry) {
        FieldDescriptorLite fieldDescriptorLite = (FieldDescriptorLite) entry.getKey();
        if (fieldDescriptorLite.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        if (!fieldDescriptorLite.isRepeated()) {
            return m88369v(entry.getValue());
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!m88369v(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    private static boolean m88369v(Object obj) {
        if (obj instanceof MessageLiteOrBuilder) {
            return ((MessageLiteOrBuilder) obj).isInitialized();
        }
        if (obj instanceof LazyField) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: renamed from: w */
    private static boolean m88370w(WireFormat.FieldType fieldType, Object obj) {
        Internal.checkNotNull(obj);
        switch (C124251.f93824a[fieldType.getJavaType().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof ByteString) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof Internal.EnumLite);
            case 9:
                return (obj instanceof MessageLite) || (obj instanceof LazyField);
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: D */
    public void m88371D(FieldDescriptorLite fieldDescriptorLite, Object obj) {
        if (!fieldDescriptorLite.isRepeated()) {
            m88357F(fieldDescriptorLite, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m88357F(fieldDescriptorLite, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof LazyField) {
            this.f93823c = true;
        }
        this.f93821a.put(fieldDescriptorLite, obj);
    }

    /* JADX INFO: renamed from: E */
    public void m88372E(FieldDescriptorLite fieldDescriptorLite, int i3, Object obj) {
        if (!fieldDescriptorLite.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objM88377j = m88377j(fieldDescriptorLite);
        if (objM88377j == null) {
            throw new IndexOutOfBoundsException();
        }
        m88357F(fieldDescriptorLite, obj);
        ((List) objM88377j).set(i3, obj);
    }

    /* JADX INFO: renamed from: a */
    public void m88373a(FieldDescriptorLite fieldDescriptorLite, Object obj) {
        List arrayList;
        if (!fieldDescriptorLite.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m88357F(fieldDescriptorLite, obj);
        Object objM88377j = m88377j(fieldDescriptorLite);
        if (objM88377j == null) {
            arrayList = new ArrayList();
            this.f93821a.put(fieldDescriptorLite, arrayList);
        } else {
            arrayList = (List) objM88377j;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b */
    public void m88374b(FieldDescriptorLite fieldDescriptorLite) {
        this.f93821a.remove(fieldDescriptorLite);
        if (this.f93821a.isEmpty()) {
            this.f93823c = false;
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public FieldSet clone() {
        FieldSet fieldSetM88355B = m88355B();
        for (int i3 = 0; i3 < this.f93821a.m88653l(); i3++) {
            Map.Entry entryM88652k = this.f93821a.m88652k(i3);
            fieldSetM88355B.m88371D((FieldDescriptorLite) entryM88652k.getKey(), entryM88652k.getValue());
        }
        for (Map.Entry entry : this.f93821a.m88655o()) {
            fieldSetM88355B.m88371D((FieldDescriptorLite) entry.getKey(), entry.getValue());
        }
        fieldSetM88355B.f93823c = this.f93823c;
        return fieldSetM88355B;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FieldSet) {
            return this.f93821a.equals(((FieldSet) obj).f93821a);
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    Iterator m88376h() {
        return this.f93823c ? new LazyField.LazyIterator(this.f93821a.m88651i().iterator()) : this.f93821a.m88651i().iterator();
    }

    public int hashCode() {
        return this.f93821a.hashCode();
    }

    /* JADX INFO: renamed from: j */
    public Object m88377j(FieldDescriptorLite fieldDescriptorLite) {
        Object obj = this.f93821a.get(fieldDescriptorLite);
        return obj instanceof LazyField ? ((LazyField) obj).getValue() : obj;
    }

    /* JADX INFO: renamed from: k */
    public int m88378k() {
        int iM88366l = 0;
        for (int i3 = 0; i3 < this.f93821a.m88653l(); i3++) {
            iM88366l += m88366l(this.f93821a.m88652k(i3));
        }
        Iterator it = this.f93821a.m88655o().iterator();
        while (it.hasNext()) {
            iM88366l += m88366l((Map.Entry) it.next());
        }
        return iM88366l;
    }

    /* JADX INFO: renamed from: m */
    public Object m88379m(FieldDescriptorLite fieldDescriptorLite, int i3) {
        if (!fieldDescriptorLite.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objM88377j = m88377j(fieldDescriptorLite);
        if (objM88377j != null) {
            return ((List) objM88377j).get(i3);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: n */
    public int m88380n(FieldDescriptorLite fieldDescriptorLite) {
        if (!fieldDescriptorLite.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objM88377j = m88377j(fieldDescriptorLite);
        if (objM88377j == null) {
            return 0;
        }
        return ((List) objM88377j).size();
    }

    /* JADX INFO: renamed from: o */
    public int m88381o() {
        int iM88364g = 0;
        for (int i3 = 0; i3 < this.f93821a.m88653l(); i3++) {
            Map.Entry entryM88652k = this.f93821a.m88652k(i3);
            iM88364g += m88364g((FieldDescriptorLite) entryM88652k.getKey(), entryM88652k.getValue());
        }
        for (Map.Entry entry : this.f93821a.m88655o()) {
            iM88364g += m88364g((FieldDescriptorLite) entry.getKey(), entry.getValue());
        }
        return iM88364g;
    }

    /* JADX INFO: renamed from: q */
    public boolean m88382q(FieldDescriptorLite fieldDescriptorLite) {
        if (fieldDescriptorLite.isRepeated()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f93821a.get(fieldDescriptorLite) != null;
    }

    /* JADX INFO: renamed from: r */
    boolean m88383r() {
        return this.f93821a.isEmpty();
    }

    /* JADX INFO: renamed from: s */
    public boolean m88384s() {
        return this.f93822b;
    }

    /* JADX INFO: renamed from: t */
    public boolean m88385t() {
        for (int i3 = 0; i3 < this.f93821a.m88653l(); i3++) {
            if (!m88368u(this.f93821a.m88652k(i3))) {
                return false;
            }
        }
        Iterator it = this.f93821a.m88655o().iterator();
        while (it.hasNext()) {
            if (!m88368u((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: x */
    public Iterator m88386x() {
        return this.f93823c ? new LazyField.LazyIterator(this.f93821a.entrySet().iterator()) : this.f93821a.entrySet().iterator();
    }

    /* JADX INFO: renamed from: y */
    public void m88387y() {
        if (this.f93822b) {
            return;
        }
        for (int i3 = 0; i3 < this.f93821a.m88653l(); i3++) {
            Map.Entry entryM88652k = this.f93821a.m88652k(i3);
            if (entryM88652k.getValue() instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) entryM88652k.getValue()).makeImmutable();
            }
        }
        this.f93821a.mo88657r();
        this.f93822b = true;
    }

    /* JADX INFO: renamed from: z */
    public void m88388z(FieldSet fieldSet) {
        for (int i3 = 0; i3 < fieldSet.f93821a.m88653l(); i3++) {
            m88354A(fieldSet.f93821a.m88652k(i3));
        }
        Iterator it = fieldSet.f93821a.m88655o().iterator();
        while (it.hasNext()) {
            m88354A((Map.Entry) it.next());
        }
    }
}
