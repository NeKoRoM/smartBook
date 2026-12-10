package androidx.content.preferences.protobuf;

import androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
final class FieldSet<T extends FieldDescriptorLite<T>> {

    /* JADX INFO: renamed from: d */
    private static final FieldSet f36793d = new FieldSet(true);

    /* JADX INFO: renamed from: a */
    private final SmallSortedMap f36794a;

    /* JADX INFO: renamed from: b */
    private boolean f36795b;

    /* JADX INFO: renamed from: c */
    private boolean f36796c;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.FieldSet$1 */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class C22081 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f36797a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f36798b;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f36798b = iArr;
            try {
                iArr[WireFormat.FieldType.f37143d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36798b[WireFormat.FieldType.f37144f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36798b[WireFormat.FieldType.f37145g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36798b[WireFormat.FieldType.f37146h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36798b[WireFormat.FieldType.f37147i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36798b[WireFormat.FieldType.f37148j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36798b[WireFormat.FieldType.f37149k.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f36798b[WireFormat.FieldType.f37150l.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f36798b[WireFormat.FieldType.f37152n.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f36798b[WireFormat.FieldType.f37153o.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f36798b[WireFormat.FieldType.f37151m.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f36798b[WireFormat.FieldType.f37154p.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f36798b[WireFormat.FieldType.f37155q.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f36798b[WireFormat.FieldType.f37157s.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f36798b[WireFormat.FieldType.f37158t.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f36798b[WireFormat.FieldType.f37159u.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f36798b[WireFormat.FieldType.f37160v.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f36798b[WireFormat.FieldType.f37156r.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            f36797a = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f36797a[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f36797a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f36797a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f36797a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f36797a[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f36797a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f36797a[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f36797a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class Builder<T extends FieldDescriptorLite<T>> {
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface FieldDescriptorLite<T extends FieldDescriptorLite<T>> extends Comparable<T> {
        WireFormat.JavaType getLiteJavaType();

        WireFormat.FieldType getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();

        /* JADX INFO: renamed from: o */
        MessageLite.Builder mo29683o(MessageLite.Builder builder, MessageLite messageLite);
    }

    private FieldSet() {
        this.f36794a = SmallSortedMap.m30026t(16);
    }

    private FieldSet(SmallSortedMap smallSortedMap) {
        this.f36794a = smallSortedMap;
        m29680s();
    }

    private FieldSet(boolean z2) {
        this(SmallSortedMap.m30026t(0));
        m29680s();
    }

    /* JADX INFO: renamed from: c */
    private static Object m29657c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    static int m29658d(WireFormat.FieldType fieldType, int i3, Object obj) {
        int iM29514d0 = CodedOutputStream.m29514d0(i3);
        if (fieldType == WireFormat.FieldType.f37152n) {
            iM29514d0 *= 2;
        }
        return iM29514d0 + m29659e(fieldType, obj);
    }

    /* JADX INFO: renamed from: e */
    static int m29659e(WireFormat.FieldType fieldType, Object obj) {
        switch (C22081.f36798b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.m29531r(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.m29539z(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.m29491G(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.m29518h0(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.m29489E(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.m29537x(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.m29535v(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.m29523m(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.m29486B((MessageLite) obj);
            case 10:
                return obj instanceof LazyField ? CodedOutputStream.m29494J((LazyField) obj) : CodedOutputStream.m29499O((MessageLite) obj);
            case 11:
                return obj instanceof ByteString ? CodedOutputStream.m29528p((ByteString) obj) : CodedOutputStream.m29513c0((String) obj);
            case 12:
                return obj instanceof ByteString ? CodedOutputStream.m29528p((ByteString) obj) : CodedOutputStream.m29524n((byte[]) obj);
            case 13:
                return CodedOutputStream.m29516f0(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.m29505U(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.m29507W(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.m29509Y(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.m29511a0(((Long) obj).longValue());
            case 18:
                return obj instanceof Internal.EnumLite ? CodedOutputStream.m29533t(((Internal.EnumLite) obj).getNumber()) : CodedOutputStream.m29533t(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m29660f(FieldDescriptorLite fieldDescriptorLite, Object obj) {
        WireFormat.FieldType liteType = fieldDescriptorLite.getLiteType();
        int number = fieldDescriptorLite.getNumber();
        if (!fieldDescriptorLite.isRepeated()) {
            return m29658d(liteType, number, obj);
        }
        int iM29658d = 0;
        if (fieldDescriptorLite.isPacked()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iM29658d += m29659e(liteType, it.next());
            }
            return CodedOutputStream.m29514d0(number) + iM29658d + CodedOutputStream.m29503S(iM29658d);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iM29658d += m29658d(liteType, number, it2.next());
        }
        return iM29658d;
    }

    /* JADX INFO: renamed from: j */
    private int m29661j(Map.Entry entry) {
        FieldDescriptorLite fieldDescriptorLite = (FieldDescriptorLite) entry.getKey();
        Object value = entry.getValue();
        if (fieldDescriptorLite.getLiteJavaType() != WireFormat.JavaType.MESSAGE || fieldDescriptorLite.isRepeated() || fieldDescriptorLite.isPacked()) {
            return m29660f(fieldDescriptorLite, value);
        }
        return value instanceof LazyField ? CodedOutputStream.m29492H(((FieldDescriptorLite) entry.getKey()).getNumber(), (LazyField) value) : CodedOutputStream.m29496L(((FieldDescriptorLite) entry.getKey()).getNumber(), (MessageLite) value);
    }

    /* JADX INFO: renamed from: l */
    static int m29662l(WireFormat.FieldType fieldType, boolean z2) {
        if (z2) {
            return 2;
        }
        return fieldType.m30265b();
    }

    /* JADX INFO: renamed from: p */
    private static boolean m29663p(Map.Entry entry) {
        FieldDescriptorLite fieldDescriptorLite = (FieldDescriptorLite) entry.getKey();
        if (fieldDescriptorLite.getLiteJavaType() == WireFormat.JavaType.MESSAGE) {
            if (fieldDescriptorLite.isRepeated()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((MessageLite) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof MessageLite)) {
                    if (value instanceof LazyField) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((MessageLite) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    private static boolean m29664q(WireFormat.FieldType fieldType, Object obj) {
        Internal.m29747a(obj);
        switch (C22081.f36797a[fieldType.m30264a().ordinal()]) {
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

    /* JADX INFO: renamed from: u */
    private void m29665u(Map.Entry entry) {
        FieldDescriptorLite fieldDescriptorLite = (FieldDescriptorLite) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof LazyField) {
            value = ((LazyField) value).m29776f();
        }
        if (fieldDescriptorLite.isRepeated()) {
            Object objM29673h = m29673h(fieldDescriptorLite);
            if (objM29673h == null) {
                objM29673h = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM29673h).add(m29657c(it.next()));
            }
            this.f36794a.put(fieldDescriptorLite, objM29673h);
            return;
        }
        if (fieldDescriptorLite.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
            this.f36794a.put(fieldDescriptorLite, m29657c(value));
            return;
        }
        Object objM29673h2 = m29673h(fieldDescriptorLite);
        if (objM29673h2 == null) {
            this.f36794a.put(fieldDescriptorLite, m29657c(value));
        } else {
            this.f36794a.put(fieldDescriptorLite, fieldDescriptorLite.mo29683o(((MessageLite) objM29673h2).toBuilder(), (MessageLite) value).build());
        }
    }

    /* JADX INFO: renamed from: v */
    public static FieldSet m29666v() {
        return new FieldSet();
    }

    /* JADX INFO: renamed from: x */
    private void m29667x(WireFormat.FieldType fieldType, Object obj) {
        if (!m29664q(fieldType, obj)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    /* JADX INFO: renamed from: y */
    static void m29668y(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i3, Object obj) {
        if (fieldType == WireFormat.FieldType.f37152n) {
            codedOutputStream.m29541B0(i3, (MessageLite) obj);
        } else {
            codedOutputStream.mo29557R0(i3, m29662l(fieldType, false));
            m29669z(codedOutputStream, fieldType, obj);
        }
    }

    /* JADX INFO: renamed from: z */
    static void m29669z(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) {
        switch (C22081.f36798b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.m29571w0(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.m29540A0(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.m29546G0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.mo29559T0(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.mo29545F0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.mo29574z0(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.mo29573y0(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.m29567s0(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.m29543D0((MessageLite) obj);
                break;
            case 10:
                codedOutputStream.mo29549J0((MessageLite) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.mo29556Q0((String) obj);
                } else {
                    codedOutputStream.mo29570v0((ByteString) obj);
                }
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.m29568t0((byte[]) obj);
                } else {
                    codedOutputStream.mo29570v0((ByteString) obj);
                }
                break;
            case 13:
                codedOutputStream.mo29558S0(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.m29552M0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.m29553N0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.m29554O0(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.m29555P0(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof Internal.EnumLite)) {
                    codedOutputStream.m29572x0(((Integer) obj).intValue());
                } else {
                    codedOutputStream.m29572x0(((Internal.EnumLite) obj).getNumber());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m29670a(FieldDescriptorLite fieldDescriptorLite, Object obj) {
        List arrayList;
        if (!fieldDescriptorLite.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m29667x(fieldDescriptorLite.getLiteType(), obj);
        Object objM29673h = m29673h(fieldDescriptorLite);
        if (objM29673h == null) {
            arrayList = new ArrayList();
            this.f36794a.put(fieldDescriptorLite, arrayList);
        } else {
            arrayList = (List) objM29673h;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FieldSet clone() {
        FieldSet fieldSetM29666v = m29666v();
        for (int i3 = 0; i3 < this.f36794a.m30030l(); i3++) {
            Map.Entry entryM30029k = this.f36794a.m30029k(i3);
            fieldSetM29666v.m29682w((FieldDescriptorLite) entryM30029k.getKey(), entryM30029k.getValue());
        }
        for (Map.Entry entry : this.f36794a.m30032o()) {
            fieldSetM29666v.m29682w((FieldDescriptorLite) entry.getKey(), entry.getValue());
        }
        fieldSetM29666v.f36796c = this.f36796c;
        return fieldSetM29666v;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FieldSet) {
            return this.f36794a.equals(((FieldSet) obj).f36794a);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    Iterator m29672g() {
        return this.f36796c ? new LazyField.LazyIterator(this.f36794a.m30028i().iterator()) : this.f36794a.m30028i().iterator();
    }

    /* JADX INFO: renamed from: h */
    public Object m29673h(FieldDescriptorLite fieldDescriptorLite) {
        Object obj = this.f36794a.get(fieldDescriptorLite);
        return obj instanceof LazyField ? ((LazyField) obj).m29776f() : obj;
    }

    public int hashCode() {
        return this.f36794a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public int m29674i() {
        int iM29661j = 0;
        for (int i3 = 0; i3 < this.f36794a.m30030l(); i3++) {
            iM29661j += m29661j(this.f36794a.m30029k(i3));
        }
        Iterator it = this.f36794a.m30032o().iterator();
        while (it.hasNext()) {
            iM29661j += m29661j((Map.Entry) it.next());
        }
        return iM29661j;
    }

    /* JADX INFO: renamed from: k */
    public int m29675k() {
        int iM29660f = 0;
        for (int i3 = 0; i3 < this.f36794a.m30030l(); i3++) {
            Map.Entry entryM30029k = this.f36794a.m30029k(i3);
            iM29660f += m29660f((FieldDescriptorLite) entryM30029k.getKey(), entryM30029k.getValue());
        }
        for (Map.Entry entry : this.f36794a.m30032o()) {
            iM29660f += m29660f((FieldDescriptorLite) entry.getKey(), entry.getValue());
        }
        return iM29660f;
    }

    /* JADX INFO: renamed from: m */
    boolean m29676m() {
        return this.f36794a.isEmpty();
    }

    /* JADX INFO: renamed from: n */
    public boolean m29677n() {
        return this.f36795b;
    }

    /* JADX INFO: renamed from: o */
    public boolean m29678o() {
        for (int i3 = 0; i3 < this.f36794a.m30030l(); i3++) {
            if (!m29663p(this.f36794a.m30029k(i3))) {
                return false;
            }
        }
        Iterator it = this.f36794a.m30032o().iterator();
        while (it.hasNext()) {
            if (!m29663p((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public Iterator m29679r() {
        return this.f36796c ? new LazyField.LazyIterator(this.f36794a.entrySet().iterator()) : this.f36794a.entrySet().iterator();
    }

    /* JADX INFO: renamed from: s */
    public void m29680s() {
        if (this.f36795b) {
            return;
        }
        this.f36794a.mo30034r();
        this.f36795b = true;
    }

    /* JADX INFO: renamed from: t */
    public void m29681t(FieldSet fieldSet) {
        for (int i3 = 0; i3 < fieldSet.f36794a.m30030l(); i3++) {
            m29665u(fieldSet.f36794a.m30029k(i3));
        }
        Iterator it = fieldSet.f36794a.m30032o().iterator();
        while (it.hasNext()) {
            m29665u((Map.Entry) it.next());
        }
    }

    /* JADX INFO: renamed from: w */
    public void m29682w(FieldDescriptorLite fieldDescriptorLite, Object obj) {
        if (!fieldDescriptorLite.isRepeated()) {
            m29667x(fieldDescriptorLite.getLiteType(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m29667x(fieldDescriptorLite.getLiteType(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof LazyField) {
            this.f36796c = true;
        }
        this.f36794a.put(fieldDescriptorLite, obj);
    }
}
