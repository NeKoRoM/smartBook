package com.google.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes10.dex */
@CheckReturnValue
final class SchemaUtil {

    /* JADX INFO: renamed from: a */
    private static final Class f93955a = m88585B();

    /* JADX INFO: renamed from: b */
    private static final UnknownFieldSchema f93956b = m88586C();

    /* JADX INFO: renamed from: c */
    private static final UnknownFieldSchema f93957c = new UnknownFieldSetLiteSchema();

    /* JADX INFO: renamed from: A */
    static Object m88584A(Object obj, int i3, List list, Internal.EnumVerifier enumVerifier, Object obj2, UnknownFieldSchema unknownFieldSchema) {
        if (enumVerifier == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                Integer num = (Integer) list.get(i5);
                int iIntValue = num.intValue();
                if (enumVerifier.isInRange(iIntValue)) {
                    if (i5 != i4) {
                        list.set(i4, num);
                    }
                    i4++;
                } else {
                    obj2 = m88593J(obj, i3, iIntValue, obj2, unknownFieldSchema);
                }
            }
            if (i4 != size) {
                list.subList(i4, size).clear();
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!enumVerifier.isInRange(iIntValue2)) {
                    obj2 = m88593J(obj, i3, iIntValue2, obj2, unknownFieldSchema);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    /* JADX INFO: renamed from: B */
    private static Class m88585B() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: C */
    private static UnknownFieldSchema m88586C() {
        try {
            Class clsM88587D = m88587D();
            if (clsM88587D == null) {
                return null;
            }
            return (UnknownFieldSchema) clsM88587D.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: D */
    private static Class m88587D() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    static void m88588E(ExtensionSchema extensionSchema, Object obj, Object obj2) {
        FieldSet fieldSetMo88318c = extensionSchema.mo88318c(obj2);
        if (fieldSetMo88318c.m88383r()) {
            return;
        }
        extensionSchema.mo88319d(obj).m88388z(fieldSetMo88318c);
    }

    /* JADX INFO: renamed from: F */
    static void m88589F(MapFieldSchema mapFieldSchema, Object obj, Object obj2, long j3) {
        UnsafeUtil.m88743Y(obj, j3, mapFieldSchema.mergeFrom(UnsafeUtil.m88726H(obj, j3), UnsafeUtil.m88726H(obj2, j3)));
    }

    /* JADX INFO: renamed from: G */
    static void m88590G(UnknownFieldSchema unknownFieldSchema, Object obj, Object obj2) {
        unknownFieldSchema.mo88693p(obj, unknownFieldSchema.mo88689k(unknownFieldSchema.mo88685g(obj), unknownFieldSchema.mo88685g(obj2)));
    }

    /* JADX INFO: renamed from: H */
    public static void m88591H(Class cls) {
        Class cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = f93955a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    /* JADX INFO: renamed from: I */
    static boolean m88592I(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: renamed from: J */
    static Object m88593J(Object obj, int i3, int i4, Object obj2, UnknownFieldSchema unknownFieldSchema) {
        if (obj2 == null) {
            obj2 = unknownFieldSchema.mo88684f(obj);
        }
        unknownFieldSchema.mo88683e(obj2, i3, i4);
        return obj2;
    }

    /* JADX INFO: renamed from: K */
    public static UnknownFieldSchema m88594K() {
        return f93956b;
    }

    /* JADX INFO: renamed from: L */
    public static UnknownFieldSchema m88595L() {
        return f93957c;
    }

    /* JADX INFO: renamed from: M */
    public static void m88596M(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeBoolList(i3, list, z2);
    }

    /* JADX INFO: renamed from: N */
    public static void m88597N(int i3, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeBytesList(i3, list);
    }

    /* JADX INFO: renamed from: O */
    public static void m88598O(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeDoubleList(i3, list, z2);
    }

    /* JADX INFO: renamed from: P */
    public static void m88599P(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeEnumList(i3, list, z2);
    }

    /* JADX INFO: renamed from: Q */
    public static void m88600Q(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeFixed32List(i3, list, z2);
    }

    /* JADX INFO: renamed from: R */
    public static void m88601R(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeFixed64List(i3, list, z2);
    }

    /* JADX INFO: renamed from: S */
    public static void m88602S(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeFloatList(i3, list, z2);
    }

    /* JADX INFO: renamed from: T */
    public static void m88603T(int i3, List list, Writer writer, Schema schema) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo88099d(i3, list, schema);
    }

    /* JADX INFO: renamed from: U */
    public static void m88604U(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeInt32List(i3, list, z2);
    }

    /* JADX INFO: renamed from: V */
    public static void m88605V(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeInt64List(i3, list, z2);
    }

    /* JADX INFO: renamed from: W */
    public static void m88606W(int i3, List list, Writer writer, Schema schema) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo88098b(i3, list, schema);
    }

    /* JADX INFO: renamed from: X */
    public static void m88607X(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSFixed32List(i3, list, z2);
    }

    /* JADX INFO: renamed from: Y */
    public static void m88608Y(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSFixed64List(i3, list, z2);
    }

    /* JADX INFO: renamed from: Z */
    public static void m88609Z(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSInt32List(i3, list, z2);
    }

    /* JADX INFO: renamed from: a */
    static int m88610a(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z2 ? CodedOutputStream.computeTagSize(i3) + CodedOutputStream.computeLengthDelimitedFieldSize(size) : size * CodedOutputStream.computeBoolSize(i3, true);
    }

    /* JADX INFO: renamed from: a0 */
    public static void m88611a0(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSInt64List(i3, list, z2);
    }

    /* JADX INFO: renamed from: b */
    static int m88612b(List list) {
        return list.size();
    }

    /* JADX INFO: renamed from: b0 */
    public static void m88613b0(int i3, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeStringList(i3, list);
    }

    /* JADX INFO: renamed from: c */
    static int m88614c(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeTagSize = size * CodedOutputStream.computeTagSize(i3);
        for (int i4 = 0; i4 < list.size(); i4++) {
            iComputeTagSize += CodedOutputStream.computeBytesSizeNoTag((ByteString) list.get(i4));
        }
        return iComputeTagSize;
    }

    /* JADX INFO: renamed from: c0 */
    public static void m88615c0(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeUInt32List(i3, list, z2);
    }

    /* JADX INFO: renamed from: d */
    static int m88616d(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM88618e = m88618e(list);
        return z2 ? CodedOutputStream.computeTagSize(i3) + CodedOutputStream.computeLengthDelimitedFieldSize(iM88618e) : iM88618e + (size * CodedOutputStream.computeTagSize(i3));
    }

    /* JADX INFO: renamed from: d0 */
    public static void m88617d0(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeUInt64List(i3, list, z2);
    }

    /* JADX INFO: renamed from: e */
    static int m88618e(List list) {
        int iComputeEnumSizeNoTag;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iComputeEnumSizeNoTag = 0;
            while (i3 < size) {
                iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(intArrayList.getInt(i3));
                i3++;
            }
        } else {
            iComputeEnumSizeNoTag = 0;
            while (i3 < size) {
                iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iComputeEnumSizeNoTag;
    }

    /* JADX INFO: renamed from: f */
    static int m88619f(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z2 ? CodedOutputStream.computeTagSize(i3) + CodedOutputStream.computeLengthDelimitedFieldSize(size * 4) : size * CodedOutputStream.computeFixed32Size(i3, 0);
    }

    /* JADX INFO: renamed from: g */
    static int m88620g(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: h */
    static int m88621h(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z2 ? CodedOutputStream.computeTagSize(i3) + CodedOutputStream.computeLengthDelimitedFieldSize(size * 8) : size * CodedOutputStream.computeFixed64Size(i3, 0L);
    }

    /* JADX INFO: renamed from: i */
    static int m88622i(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: j */
    static int m88623j(int i3, List list, Schema schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeGroupSize = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iComputeGroupSize += CodedOutputStream.computeGroupSize(i3, (MessageLite) list.get(i4), schema);
        }
        return iComputeGroupSize;
    }

    /* JADX INFO: renamed from: k */
    static int m88624k(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM88625l = m88625l(list);
        return z2 ? CodedOutputStream.computeTagSize(i3) + CodedOutputStream.computeLengthDelimitedFieldSize(iM88625l) : iM88625l + (size * CodedOutputStream.computeTagSize(i3));
    }

    /* JADX INFO: renamed from: l */
    static int m88625l(List list) {
        int iComputeInt32SizeNoTag;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iComputeInt32SizeNoTag = 0;
            while (i3 < size) {
                iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(intArrayList.getInt(i3));
                i3++;
            }
        } else {
            iComputeInt32SizeNoTag = 0;
            while (i3 < size) {
                iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iComputeInt32SizeNoTag;
    }

    /* JADX INFO: renamed from: m */
    static int m88626m(int i3, List list, boolean z2) {
        if (list.size() == 0) {
            return 0;
        }
        int iM88627n = m88627n(list);
        return z2 ? CodedOutputStream.computeTagSize(i3) + CodedOutputStream.computeLengthDelimitedFieldSize(iM88627n) : iM88627n + (list.size() * CodedOutputStream.computeTagSize(i3));
    }

    /* JADX INFO: renamed from: n */
    static int m88627n(List list) {
        int iComputeInt64SizeNoTag;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            iComputeInt64SizeNoTag = 0;
            while (i3 < size) {
                iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(longArrayList.getLong(i3));
                i3++;
            }
        } else {
            iComputeInt64SizeNoTag = 0;
            while (i3 < size) {
                iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(((Long) list.get(i3)).longValue());
                i3++;
            }
        }
        return iComputeInt64SizeNoTag;
    }

    /* JADX INFO: renamed from: o */
    static int m88628o(int i3, Object obj, Schema schema) {
        return obj instanceof LazyFieldLite ? CodedOutputStream.computeLazyFieldSize(i3, (LazyFieldLite) obj) : CodedOutputStream.computeMessageSize(i3, (MessageLite) obj, schema);
    }

    /* JADX INFO: renamed from: p */
    static int m88629p(int i3, List list, Schema schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeTagSize = CodedOutputStream.computeTagSize(i3) * size;
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = list.get(i4);
            iComputeTagSize += obj instanceof LazyFieldLite ? CodedOutputStream.computeLazyFieldSizeNoTag((LazyFieldLite) obj) : CodedOutputStream.computeMessageSizeNoTag((MessageLite) obj, schema);
        }
        return iComputeTagSize;
    }

    /* JADX INFO: renamed from: q */
    static int m88630q(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM88631r = m88631r(list);
        return z2 ? CodedOutputStream.computeTagSize(i3) + CodedOutputStream.computeLengthDelimitedFieldSize(iM88631r) : iM88631r + (size * CodedOutputStream.computeTagSize(i3));
    }

    /* JADX INFO: renamed from: r */
    static int m88631r(List list) {
        int iComputeSInt32SizeNoTag;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iComputeSInt32SizeNoTag = 0;
            while (i3 < size) {
                iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(intArrayList.getInt(i3));
                i3++;
            }
        } else {
            iComputeSInt32SizeNoTag = 0;
            while (i3 < size) {
                iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iComputeSInt32SizeNoTag;
    }

    /* JADX INFO: renamed from: s */
    static int m88632s(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM88633t = m88633t(list);
        return z2 ? CodedOutputStream.computeTagSize(i3) + CodedOutputStream.computeLengthDelimitedFieldSize(iM88633t) : iM88633t + (size * CodedOutputStream.computeTagSize(i3));
    }

    /* JADX INFO: renamed from: t */
    static int m88633t(List list) {
        int iComputeSInt64SizeNoTag;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            iComputeSInt64SizeNoTag = 0;
            while (i3 < size) {
                iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(longArrayList.getLong(i3));
                i3++;
            }
        } else {
            iComputeSInt64SizeNoTag = 0;
            while (i3 < size) {
                iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(((Long) list.get(i3)).longValue());
                i3++;
            }
        }
        return iComputeSInt64SizeNoTag;
    }

    /* JADX INFO: renamed from: u */
    static int m88634u(int i3, List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        int iComputeTagSize = CodedOutputStream.computeTagSize(i3) * size;
        if (list instanceof LazyStringList) {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i4 < size) {
                Object raw = lazyStringList.getRaw(i4);
                iComputeTagSize += raw instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) raw) : CodedOutputStream.computeStringSizeNoTag((String) raw);
                i4++;
            }
        } else {
            while (i4 < size) {
                Object obj = list.get(i4);
                iComputeTagSize += obj instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) obj) : CodedOutputStream.computeStringSizeNoTag((String) obj);
                i4++;
            }
        }
        return iComputeTagSize;
    }

    /* JADX INFO: renamed from: v */
    static int m88635v(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM88636w = m88636w(list);
        return z2 ? CodedOutputStream.computeTagSize(i3) + CodedOutputStream.computeLengthDelimitedFieldSize(iM88636w) : iM88636w + (size * CodedOutputStream.computeTagSize(i3));
    }

    /* JADX INFO: renamed from: w */
    static int m88636w(List list) {
        int iComputeUInt32SizeNoTag;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iComputeUInt32SizeNoTag = 0;
            while (i3 < size) {
                iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(intArrayList.getInt(i3));
                i3++;
            }
        } else {
            iComputeUInt32SizeNoTag = 0;
            while (i3 < size) {
                iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iComputeUInt32SizeNoTag;
    }

    /* JADX INFO: renamed from: x */
    static int m88637x(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM88638y = m88638y(list);
        return z2 ? CodedOutputStream.computeTagSize(i3) + CodedOutputStream.computeLengthDelimitedFieldSize(iM88638y) : iM88638y + (size * CodedOutputStream.computeTagSize(i3));
    }

    /* JADX INFO: renamed from: y */
    static int m88638y(List list) {
        int iComputeUInt64SizeNoTag;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            iComputeUInt64SizeNoTag = 0;
            while (i3 < size) {
                iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(longArrayList.getLong(i3));
                i3++;
            }
        } else {
            iComputeUInt64SizeNoTag = 0;
            while (i3 < size) {
                iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(((Long) list.get(i3)).longValue());
                i3++;
            }
        }
        return iComputeUInt64SizeNoTag;
    }

    /* JADX INFO: renamed from: z */
    static Object m88639z(Object obj, int i3, List list, Internal.EnumLiteMap enumLiteMap, Object obj2, UnknownFieldSchema unknownFieldSchema) {
        if (enumLiteMap == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                Integer num = (Integer) list.get(i5);
                int iIntValue = num.intValue();
                if (enumLiteMap.findValueByNumber(iIntValue) != null) {
                    if (i5 != i4) {
                        list.set(i4, num);
                    }
                    i4++;
                } else {
                    obj2 = m88593J(obj, i3, iIntValue, obj2, unknownFieldSchema);
                }
            }
            if (i4 != size) {
                list.subList(i4, size).clear();
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (enumLiteMap.findValueByNumber(iIntValue2) == null) {
                    obj2 = m88593J(obj, i3, iIntValue2, obj2, unknownFieldSchema);
                    it.remove();
                }
            }
        }
        return obj2;
    }
}
