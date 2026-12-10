package androidx.content.preferences.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class SchemaUtil {

    /* JADX INFO: renamed from: a */
    private static final Class f37042a = m29961B();

    /* JADX INFO: renamed from: b */
    private static final UnknownFieldSchema f37043b = m29962C(false);

    /* JADX INFO: renamed from: c */
    private static final UnknownFieldSchema f37044c = m29962C(true);

    /* JADX INFO: renamed from: d */
    private static final UnknownFieldSchema f37045d = new UnknownFieldSetLiteSchema();

    /* JADX INFO: renamed from: A */
    static Object m29960A(int i3, List list, Internal.EnumVerifier enumVerifier, Object obj, UnknownFieldSchema unknownFieldSchema) {
        if (enumVerifier == null) {
            return obj;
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
                    obj = m29971L(i3, iIntValue, obj, unknownFieldSchema);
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
                    obj = m29971L(i3, iIntValue2, obj, unknownFieldSchema);
                    it.remove();
                }
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: B */
    private static Class m29961B() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: C */
    private static UnknownFieldSchema m29962C(boolean z2) {
        try {
            Class clsM29963D = m29963D();
            if (clsM29963D == null) {
                return null;
            }
            return (UnknownFieldSchema) clsM29963D.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z2));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: D */
    private static Class m29963D() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    static void m29964E(ExtensionSchema extensionSchema, Object obj, Object obj2) {
        FieldSet fieldSetMo29627c = extensionSchema.mo29627c(obj2);
        if (fieldSetMo29627c.m29676m()) {
            return;
        }
        extensionSchema.mo29628d(obj).m29681t(fieldSetMo29627c);
    }

    /* JADX INFO: renamed from: F */
    static void m29965F(MapFieldSchema mapFieldSchema, Object obj, Object obj2, long j3) {
        UnsafeUtil.m30142V(obj, j3, mapFieldSchema.mergeFrom(UnsafeUtil.m30126F(obj, j3), UnsafeUtil.m30126F(obj2, j3)));
    }

    /* JADX INFO: renamed from: G */
    static void m29966G(UnknownFieldSchema unknownFieldSchema, Object obj, Object obj2) {
        unknownFieldSchema.mo30076p(obj, unknownFieldSchema.mo30071k(unknownFieldSchema.mo30067g(obj), unknownFieldSchema.mo30067g(obj2)));
    }

    /* JADX INFO: renamed from: H */
    public static UnknownFieldSchema m29967H() {
        return f37043b;
    }

    /* JADX INFO: renamed from: I */
    public static UnknownFieldSchema m29968I() {
        return f37044c;
    }

    /* JADX INFO: renamed from: J */
    public static void m29969J(Class cls) {
        Class cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = f37042a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    /* JADX INFO: renamed from: K */
    static boolean m29970K(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: renamed from: L */
    static Object m29971L(int i3, int i4, Object obj, UnknownFieldSchema unknownFieldSchema) {
        if (obj == null) {
            obj = unknownFieldSchema.mo30074n();
        }
        unknownFieldSchema.mo30065e(obj, i3, i4);
        return obj;
    }

    /* JADX INFO: renamed from: M */
    public static UnknownFieldSchema m29972M() {
        return f37045d;
    }

    /* JADX INFO: renamed from: N */
    public static void m29973N(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeBoolList(i3, list, z2);
    }

    /* JADX INFO: renamed from: O */
    public static void m29974O(int i3, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeBytesList(i3, list);
    }

    /* JADX INFO: renamed from: P */
    public static void m29975P(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeDoubleList(i3, list, z2);
    }

    /* JADX INFO: renamed from: Q */
    public static void m29976Q(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeEnumList(i3, list, z2);
    }

    /* JADX INFO: renamed from: R */
    public static void m29977R(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeFixed32List(i3, list, z2);
    }

    /* JADX INFO: renamed from: S */
    public static void m29978S(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeFixed64List(i3, list, z2);
    }

    /* JADX INFO: renamed from: T */
    public static void m29979T(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeFloatList(i3, list, z2);
    }

    /* JADX INFO: renamed from: U */
    public static void m29980U(int i3, List list, Writer writer, Schema schema) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo29212d(i3, list, schema);
    }

    /* JADX INFO: renamed from: V */
    public static void m29981V(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeInt32List(i3, list, z2);
    }

    /* JADX INFO: renamed from: W */
    public static void m29982W(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeInt64List(i3, list, z2);
    }

    /* JADX INFO: renamed from: X */
    public static void m29983X(int i3, List list, Writer writer, Schema schema) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo29213f(i3, list, schema);
    }

    /* JADX INFO: renamed from: Y */
    public static void m29984Y(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSFixed32List(i3, list, z2);
    }

    /* JADX INFO: renamed from: Z */
    public static void m29985Z(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSFixed64List(i3, list, z2);
    }

    /* JADX INFO: renamed from: a */
    static int m29986a(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z2 ? CodedOutputStream.m29514d0(i3) + CodedOutputStream.m29495K(size) : size * CodedOutputStream.m29522l(i3, true);
    }

    /* JADX INFO: renamed from: a0 */
    public static void m29987a0(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSInt32List(i3, list, z2);
    }

    /* JADX INFO: renamed from: b */
    static int m29988b(List list) {
        return list.size();
    }

    /* JADX INFO: renamed from: b0 */
    public static void m29989b0(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSInt64List(i3, list, z2);
    }

    /* JADX INFO: renamed from: c */
    static int m29990c(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM29514d0 = size * CodedOutputStream.m29514d0(i3);
        for (int i4 = 0; i4 < list.size(); i4++) {
            iM29514d0 += CodedOutputStream.m29528p((ByteString) list.get(i4));
        }
        return iM29514d0;
    }

    /* JADX INFO: renamed from: c0 */
    public static void m29991c0(int i3, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeStringList(i3, list);
    }

    /* JADX INFO: renamed from: d */
    static int m29992d(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM29994e = m29994e(list);
        return z2 ? CodedOutputStream.m29514d0(i3) + CodedOutputStream.m29495K(iM29994e) : iM29994e + (size * CodedOutputStream.m29514d0(i3));
    }

    /* JADX INFO: renamed from: d0 */
    public static void m29993d0(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeUInt32List(i3, list, z2);
    }

    /* JADX INFO: renamed from: e */
    static int m29994e(List list) {
        int iM29533t;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iM29533t = 0;
            while (i3 < size) {
                iM29533t += CodedOutputStream.m29533t(intArrayList.getInt(i3));
                i3++;
            }
        } else {
            iM29533t = 0;
            while (i3 < size) {
                iM29533t += CodedOutputStream.m29533t(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iM29533t;
    }

    /* JADX INFO: renamed from: e0 */
    public static void m29995e0(int i3, List list, Writer writer, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeUInt64List(i3, list, z2);
    }

    /* JADX INFO: renamed from: f */
    static int m29996f(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z2 ? CodedOutputStream.m29514d0(i3) + CodedOutputStream.m29495K(size * 4) : size * CodedOutputStream.m29534u(i3, 0);
    }

    /* JADX INFO: renamed from: g */
    static int m29997g(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: h */
    static int m29998h(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z2 ? CodedOutputStream.m29514d0(i3) + CodedOutputStream.m29495K(size * 8) : size * CodedOutputStream.m29536w(i3, 0L);
    }

    /* JADX INFO: renamed from: i */
    static int m29999i(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: j */
    static int m30000j(int i3, List list, Schema schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM29485A = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iM29485A += CodedOutputStream.m29485A(i3, (MessageLite) list.get(i4), schema);
        }
        return iM29485A;
    }

    /* JADX INFO: renamed from: k */
    static int m30001k(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM30002l = m30002l(list);
        return z2 ? CodedOutputStream.m29514d0(i3) + CodedOutputStream.m29495K(iM30002l) : iM30002l + (size * CodedOutputStream.m29514d0(i3));
    }

    /* JADX INFO: renamed from: l */
    static int m30002l(List list) {
        int iM29489E;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iM29489E = 0;
            while (i3 < size) {
                iM29489E += CodedOutputStream.m29489E(intArrayList.getInt(i3));
                i3++;
            }
        } else {
            iM29489E = 0;
            while (i3 < size) {
                iM29489E += CodedOutputStream.m29489E(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iM29489E;
    }

    /* JADX INFO: renamed from: m */
    static int m30003m(int i3, List list, boolean z2) {
        if (list.size() == 0) {
            return 0;
        }
        int iM30004n = m30004n(list);
        return z2 ? CodedOutputStream.m29514d0(i3) + CodedOutputStream.m29495K(iM30004n) : iM30004n + (list.size() * CodedOutputStream.m29514d0(i3));
    }

    /* JADX INFO: renamed from: n */
    static int m30004n(List list) {
        int iM29491G;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            iM29491G = 0;
            while (i3 < size) {
                iM29491G += CodedOutputStream.m29491G(longArrayList.getLong(i3));
                i3++;
            }
        } else {
            iM29491G = 0;
            while (i3 < size) {
                iM29491G += CodedOutputStream.m29491G(((Long) list.get(i3)).longValue());
                i3++;
            }
        }
        return iM29491G;
    }

    /* JADX INFO: renamed from: o */
    static int m30005o(int i3, Object obj, Schema schema) {
        return obj instanceof LazyFieldLite ? CodedOutputStream.m29493I(i3, (LazyFieldLite) obj) : CodedOutputStream.m29498N(i3, (MessageLite) obj, schema);
    }

    /* JADX INFO: renamed from: p */
    static int m30006p(int i3, List list, Schema schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM29514d0 = CodedOutputStream.m29514d0(i3) * size;
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = list.get(i4);
            iM29514d0 += obj instanceof LazyFieldLite ? CodedOutputStream.m29494J((LazyFieldLite) obj) : CodedOutputStream.m29500P((MessageLite) obj, schema);
        }
        return iM29514d0;
    }

    /* JADX INFO: renamed from: q */
    static int m30007q(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM30008r = m30008r(list);
        return z2 ? CodedOutputStream.m29514d0(i3) + CodedOutputStream.m29495K(iM30008r) : iM30008r + (size * CodedOutputStream.m29514d0(i3));
    }

    /* JADX INFO: renamed from: r */
    static int m30008r(List list) {
        int iM29509Y;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iM29509Y = 0;
            while (i3 < size) {
                iM29509Y += CodedOutputStream.m29509Y(intArrayList.getInt(i3));
                i3++;
            }
        } else {
            iM29509Y = 0;
            while (i3 < size) {
                iM29509Y += CodedOutputStream.m29509Y(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iM29509Y;
    }

    /* JADX INFO: renamed from: s */
    static int m30009s(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM30010t = m30010t(list);
        return z2 ? CodedOutputStream.m29514d0(i3) + CodedOutputStream.m29495K(iM30010t) : iM30010t + (size * CodedOutputStream.m29514d0(i3));
    }

    /* JADX INFO: renamed from: t */
    static int m30010t(List list) {
        int iM29511a0;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            iM29511a0 = 0;
            while (i3 < size) {
                iM29511a0 += CodedOutputStream.m29511a0(longArrayList.getLong(i3));
                i3++;
            }
        } else {
            iM29511a0 = 0;
            while (i3 < size) {
                iM29511a0 += CodedOutputStream.m29511a0(((Long) list.get(i3)).longValue());
                i3++;
            }
        }
        return iM29511a0;
    }

    /* JADX INFO: renamed from: u */
    static int m30011u(int i3, List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        int iM29514d0 = CodedOutputStream.m29514d0(i3) * size;
        if (list instanceof LazyStringList) {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i4 < size) {
                Object raw = lazyStringList.getRaw(i4);
                iM29514d0 += raw instanceof ByteString ? CodedOutputStream.m29528p((ByteString) raw) : CodedOutputStream.m29513c0((String) raw);
                i4++;
            }
        } else {
            while (i4 < size) {
                Object obj = list.get(i4);
                iM29514d0 += obj instanceof ByteString ? CodedOutputStream.m29528p((ByteString) obj) : CodedOutputStream.m29513c0((String) obj);
                i4++;
            }
        }
        return iM29514d0;
    }

    /* JADX INFO: renamed from: v */
    static int m30012v(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM30013w = m30013w(list);
        return z2 ? CodedOutputStream.m29514d0(i3) + CodedOutputStream.m29495K(iM30013w) : iM30013w + (size * CodedOutputStream.m29514d0(i3));
    }

    /* JADX INFO: renamed from: w */
    static int m30013w(List list) {
        int iM29516f0;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iM29516f0 = 0;
            while (i3 < size) {
                iM29516f0 += CodedOutputStream.m29516f0(intArrayList.getInt(i3));
                i3++;
            }
        } else {
            iM29516f0 = 0;
            while (i3 < size) {
                iM29516f0 += CodedOutputStream.m29516f0(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iM29516f0;
    }

    /* JADX INFO: renamed from: x */
    static int m30014x(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM30015y = m30015y(list);
        return z2 ? CodedOutputStream.m29514d0(i3) + CodedOutputStream.m29495K(iM30015y) : iM30015y + (size * CodedOutputStream.m29514d0(i3));
    }

    /* JADX INFO: renamed from: y */
    static int m30015y(List list) {
        int iM29518h0;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            iM29518h0 = 0;
            while (i3 < size) {
                iM29518h0 += CodedOutputStream.m29518h0(longArrayList.getLong(i3));
                i3++;
            }
        } else {
            iM29518h0 = 0;
            while (i3 < size) {
                iM29518h0 += CodedOutputStream.m29518h0(((Long) list.get(i3)).longValue());
                i3++;
            }
        }
        return iM29518h0;
    }

    /* JADX INFO: renamed from: z */
    static Object m30016z(int i3, List list, Internal.EnumLiteMap enumLiteMap, Object obj, UnknownFieldSchema unknownFieldSchema) {
        if (enumLiteMap == null) {
            return obj;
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
                    obj = m29971L(i3, iIntValue, obj, unknownFieldSchema);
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
                    obj = m29971L(i3, iIntValue2, obj, unknownFieldSchema);
                    it.remove();
                }
            }
        }
        return obj;
    }
}
