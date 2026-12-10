package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite;

/* JADX INFO: loaded from: classes10.dex */
final class FieldSet<FieldDescriptorType extends FieldDescriptorLite<FieldDescriptorType>> {

    /* JADX INFO: renamed from: d */
    private static final FieldSet f178916d = new FieldSet(true);

    /* JADX INFO: renamed from: b */
    private boolean f178918b;

    /* JADX INFO: renamed from: c */
    private boolean f178919c = false;

    /* JADX INFO: renamed from: a */
    private final SmallSortedMap f178917a = SmallSortedMap.m156001p(16);

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.FieldSet$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C250321 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f178920a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f178921b;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f178921b = iArr;
            try {
                iArr[WireFormat.FieldType.f179006d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f178921b[WireFormat.FieldType.f179007f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f178921b[WireFormat.FieldType.f179008g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f178921b[WireFormat.FieldType.f179009h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f178921b[WireFormat.FieldType.f179010i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f178921b[WireFormat.FieldType.f179011j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f178921b[WireFormat.FieldType.f179012k.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f178921b[WireFormat.FieldType.f179013l.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f178921b[WireFormat.FieldType.f179014m.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f178921b[WireFormat.FieldType.f179017p.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f178921b[WireFormat.FieldType.f179018q.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f178921b[WireFormat.FieldType.f179020s.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f178921b[WireFormat.FieldType.f179021t.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f178921b[WireFormat.FieldType.f179022u.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f178921b[WireFormat.FieldType.f179023v.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f178921b[WireFormat.FieldType.f179015n.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f178921b[WireFormat.FieldType.f179016o.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f178921b[WireFormat.FieldType.f179019r.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            f178920a = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f178920a[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f178920a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f178920a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f178920a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f178920a[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f178920a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f178920a[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f178920a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface FieldDescriptorLite<T extends FieldDescriptorLite<T>> extends Comparable<T> {
        WireFormat.JavaType getLiteJavaType();

        WireFormat.FieldType getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();

        /* JADX INFO: renamed from: z */
        MessageLite.Builder mo155913z(MessageLite.Builder builder, MessageLite messageLite);
    }

    private FieldSet() {
    }

    private FieldSet(boolean z2) {
        m155910q();
    }

    /* JADX INFO: renamed from: c */
    private Object m155887c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    private static int m155888d(WireFormat.FieldType fieldType, int i3, Object obj) {
        int iM155808D = CodedOutputStream.m155808D(i3);
        if (fieldType == WireFormat.FieldType.f179015n) {
            iM155808D *= 2;
        }
        return iM155808D + m155889e(fieldType, obj);
    }

    /* JADX INFO: renamed from: e */
    private static int m155889e(WireFormat.FieldType fieldType, Object obj) {
        switch (C250321.f178921b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.m155821g(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.m155827m(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.m155831q(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.m155810F(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.m155830p(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.m155825k(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.m155824j(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.m155816b(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.m155807C((String) obj);
            case 10:
                return obj instanceof ByteString ? CodedOutputStream.m155819e((ByteString) obj) : CodedOutputStream.m155817c((byte[]) obj);
            case 11:
                return CodedOutputStream.m155809E(((Integer) obj).intValue());
            case 12:
                return CodedOutputStream.m155838x(((Integer) obj).intValue());
            case 13:
                return CodedOutputStream.m155839y(((Long) obj).longValue());
            case 14:
                return CodedOutputStream.m155840z(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.m155806B(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.m155828n((MessageLite) obj);
            case 17:
                return obj instanceof LazyField ? CodedOutputStream.m155832r((LazyField) obj) : CodedOutputStream.m155834t((MessageLite) obj);
            case 18:
                return obj instanceof Internal.EnumLite ? CodedOutputStream.m155823i(((Internal.EnumLite) obj).getNumber()) : CodedOutputStream.m155823i(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m155890f(FieldDescriptorLite fieldDescriptorLite, Object obj) {
        WireFormat.FieldType liteType = fieldDescriptorLite.getLiteType();
        int number = fieldDescriptorLite.getNumber();
        if (!fieldDescriptorLite.isRepeated()) {
            return m155888d(liteType, number, obj);
        }
        int iM155888d = 0;
        if (fieldDescriptorLite.isPacked()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iM155888d += m155889e(liteType, it.next());
            }
            return CodedOutputStream.m155808D(number) + iM155888d + CodedOutputStream.m155836v(iM155888d);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iM155888d += m155888d(liteType, number, it2.next());
        }
        return iM155888d;
    }

    /* JADX INFO: renamed from: g */
    public static FieldSet m155891g() {
        return f178916d;
    }

    /* JADX INFO: renamed from: l */
    static int m155892l(WireFormat.FieldType fieldType, boolean z2) {
        if (z2) {
            return 2;
        }
        return fieldType.m156038b();
    }

    /* JADX INFO: renamed from: o */
    private boolean m155893o(Map.Entry entry) {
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

    /* JADX INFO: renamed from: s */
    private void m155894s(Map.Entry entry) {
        FieldDescriptorLite fieldDescriptorLite = (FieldDescriptorLite) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof LazyField) {
            value = ((LazyField) value).m155959e();
        }
        if (fieldDescriptorLite.isRepeated()) {
            Object objM155903h = m155903h(fieldDescriptorLite);
            if (objM155903h == null) {
                objM155903h = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM155903h).add(m155887c(it.next()));
            }
            this.f178917a.put(fieldDescriptorLite, objM155903h);
            return;
        }
        if (fieldDescriptorLite.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
            this.f178917a.put(fieldDescriptorLite, m155887c(value));
            return;
        }
        Object objM155903h2 = m155903h(fieldDescriptorLite);
        if (objM155903h2 == null) {
            this.f178917a.put(fieldDescriptorLite, m155887c(value));
        } else {
            this.f178917a.put(fieldDescriptorLite, fieldDescriptorLite.mo155913z(((MessageLite) objM155903h2).toBuilder(), (MessageLite) value).build());
        }
    }

    /* JADX INFO: renamed from: t */
    public static FieldSet m155895t() {
        return new FieldSet();
    }

    /* JADX INFO: renamed from: u */
    public static Object m155896u(CodedInputStream codedInputStream, WireFormat.FieldType fieldType, boolean z2) {
        switch (C250321.f178921b[fieldType.ordinal()]) {
            case 1:
                return Double.valueOf(codedInputStream.m155792m());
            case 2:
                return Float.valueOf(codedInputStream.m155796q());
            case 3:
                return Long.valueOf(codedInputStream.m155799t());
            case 4:
                return Long.valueOf(codedInputStream.m155781M());
            case 5:
                return Integer.valueOf(codedInputStream.m155798s());
            case 6:
                return Long.valueOf(codedInputStream.m155795p());
            case 7:
                return Integer.valueOf(codedInputStream.m155794o());
            case 8:
                return Boolean.valueOf(codedInputStream.m155790k());
            case 9:
                return z2 ? codedInputStream.m155778J() : codedInputStream.m155777I();
            case 10:
                return codedInputStream.m155791l();
            case 11:
                return Integer.valueOf(codedInputStream.m155780L());
            case 12:
                return Integer.valueOf(codedInputStream.m155773E());
            case 13:
                return Long.valueOf(codedInputStream.m155774F());
            case 14:
                return Integer.valueOf(codedInputStream.m155775G());
            case 15:
                return Long.valueOf(codedInputStream.m155776H());
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX INFO: renamed from: w */
    private static void m155897w(WireFormat.FieldType fieldType, Object obj) {
        obj.getClass();
        boolean z2 = true;
        boolean z3 = false;
        switch (C250321.f178920a[fieldType.m156037a().ordinal()]) {
            case 1:
                z3 = obj instanceof Integer;
                break;
            case 2:
                z3 = obj instanceof Long;
                break;
            case 3:
                z3 = obj instanceof Float;
                break;
            case 4:
                z3 = obj instanceof Double;
                break;
            case 5:
                z3 = obj instanceof Boolean;
                break;
            case 6:
                z3 = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof ByteString) && !(obj instanceof byte[])) {
                    z2 = false;
                }
                z3 = z2;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof Internal.EnumLite)) {
                    z2 = false;
                }
                z3 = z2;
                break;
            case 9:
                if (!(obj instanceof MessageLite) && !(obj instanceof LazyField)) {
                    z2 = false;
                }
                z3 = z2;
                break;
        }
        if (!z3) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    /* JADX INFO: renamed from: x */
    private static void m155898x(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i3, Object obj) throws IOException {
        if (fieldType == WireFormat.FieldType.f179015n) {
            codedOutputStream.m155855Y(i3, (MessageLite) obj);
        } else {
            codedOutputStream.m155879w0(i3, m155892l(fieldType, false));
            m155899y(codedOutputStream, fieldType, obj);
        }
    }

    /* JADX INFO: renamed from: y */
    private static void m155899y(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) throws IOException {
        switch (C250321.f178921b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.m155848R(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.m155854X(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.m155859c0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.m155882z0(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.m155858b0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.m155852V(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.m155851U(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.m155843M(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.m155878v0((String) obj);
                break;
            case 10:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.m155844N((byte[]) obj);
                } else {
                    codedOutputStream.m155846P((ByteString) obj);
                }
                break;
            case 11:
                codedOutputStream.m155881y0(((Integer) obj).intValue());
                break;
            case 12:
                codedOutputStream.m155873q0(((Integer) obj).intValue());
                break;
            case 13:
                codedOutputStream.m155874r0(((Long) obj).longValue());
                break;
            case 14:
                codedOutputStream.m155875s0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.m155877u0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.m155856Z((MessageLite) obj);
                break;
            case 17:
                codedOutputStream.m155861e0((MessageLite) obj);
                break;
            case 18:
                if (!(obj instanceof Internal.EnumLite)) {
                    codedOutputStream.m155850T(((Integer) obj).intValue());
                } else {
                    codedOutputStream.m155850T(((Internal.EnumLite) obj).getNumber());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m155900z(FieldDescriptorLite fieldDescriptorLite, Object obj, CodedOutputStream codedOutputStream) throws IOException {
        WireFormat.FieldType liteType = fieldDescriptorLite.getLiteType();
        int number = fieldDescriptorLite.getNumber();
        if (!fieldDescriptorLite.isRepeated()) {
            if (obj instanceof LazyField) {
                m155898x(codedOutputStream, liteType, number, ((LazyField) obj).m155959e());
                return;
            } else {
                m155898x(codedOutputStream, liteType, number, obj);
                return;
            }
        }
        List list = (List) obj;
        if (!fieldDescriptorLite.isPacked()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m155898x(codedOutputStream, liteType, number, it.next());
            }
            return;
        }
        codedOutputStream.m155879w0(number, 2);
        Iterator it2 = list.iterator();
        int iM155889e = 0;
        while (it2.hasNext()) {
            iM155889e += m155889e(liteType, it2.next());
        }
        codedOutputStream.m155871o0(iM155889e);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            m155899y(codedOutputStream, liteType, it3.next());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m155901a(FieldDescriptorLite fieldDescriptorLite, Object obj) {
        List arrayList;
        if (!fieldDescriptorLite.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m155897w(fieldDescriptorLite.getLiteType(), obj);
        Object objM155903h = m155903h(fieldDescriptorLite);
        if (objM155903h == null) {
            arrayList = new ArrayList();
            this.f178917a.put(fieldDescriptorLite, arrayList);
        } else {
            arrayList = (List) objM155903h;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FieldSet clone() {
        FieldSet fieldSetM155895t = m155895t();
        for (int i3 = 0; i3 < this.f178917a.m156004j(); i3++) {
            Map.Entry entryM156003i = this.f178917a.m156003i(i3);
            fieldSetM155895t.m155912v((FieldDescriptorLite) entryM156003i.getKey(), entryM156003i.getValue());
        }
        for (Map.Entry entry : this.f178917a.m156005k()) {
            fieldSetM155895t.m155912v((FieldDescriptorLite) entry.getKey(), entry.getValue());
        }
        fieldSetM155895t.f178919c = this.f178919c;
        return fieldSetM155895t;
    }

    /* JADX INFO: renamed from: h */
    public Object m155903h(FieldDescriptorLite fieldDescriptorLite) {
        Object obj = this.f178917a.get(fieldDescriptorLite);
        return obj instanceof LazyField ? ((LazyField) obj).m155959e() : obj;
    }

    /* JADX INFO: renamed from: i */
    public Object m155904i(FieldDescriptorLite fieldDescriptorLite, int i3) {
        if (!fieldDescriptorLite.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objM155903h = m155903h(fieldDescriptorLite);
        if (objM155903h != null) {
            return ((List) objM155903h).get(i3);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: j */
    public int m155905j(FieldDescriptorLite fieldDescriptorLite) {
        if (!fieldDescriptorLite.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objM155903h = m155903h(fieldDescriptorLite);
        if (objM155903h == null) {
            return 0;
        }
        return ((List) objM155903h).size();
    }

    /* JADX INFO: renamed from: k */
    public int m155906k() {
        int iM155890f = 0;
        for (int i3 = 0; i3 < this.f178917a.m156004j(); i3++) {
            Map.Entry entryM156003i = this.f178917a.m156003i(i3);
            iM155890f += m155890f((FieldDescriptorLite) entryM156003i.getKey(), entryM156003i.getValue());
        }
        for (Map.Entry entry : this.f178917a.m156005k()) {
            iM155890f += m155890f((FieldDescriptorLite) entry.getKey(), entry.getValue());
        }
        return iM155890f;
    }

    /* JADX INFO: renamed from: m */
    public boolean m155907m(FieldDescriptorLite fieldDescriptorLite) {
        if (fieldDescriptorLite.isRepeated()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f178917a.get(fieldDescriptorLite) != null;
    }

    /* JADX INFO: renamed from: n */
    public boolean m155908n() {
        for (int i3 = 0; i3 < this.f178917a.m156004j(); i3++) {
            if (!m155893o(this.f178917a.m156003i(i3))) {
                return false;
            }
        }
        Iterator it = this.f178917a.m156005k().iterator();
        while (it.hasNext()) {
            if (!m155893o((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public Iterator m155909p() {
        return this.f178919c ? new LazyField.LazyIterator(this.f178917a.entrySet().iterator()) : this.f178917a.entrySet().iterator();
    }

    /* JADX INFO: renamed from: q */
    public void m155910q() {
        if (this.f178918b) {
            return;
        }
        this.f178917a.mo156007o();
        this.f178918b = true;
    }

    /* JADX INFO: renamed from: r */
    public void m155911r(FieldSet fieldSet) {
        for (int i3 = 0; i3 < fieldSet.f178917a.m156004j(); i3++) {
            m155894s(fieldSet.f178917a.m156003i(i3));
        }
        Iterator it = fieldSet.f178917a.m156005k().iterator();
        while (it.hasNext()) {
            m155894s((Map.Entry) it.next());
        }
    }

    /* JADX INFO: renamed from: v */
    public void m155912v(FieldDescriptorLite fieldDescriptorLite, Object obj) {
        if (!fieldDescriptorLite.isRepeated()) {
            m155897w(fieldDescriptorLite.getLiteType(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m155897w(fieldDescriptorLite.getLiteType(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof LazyField) {
            this.f178919c = true;
        }
        this.f178917a.put(fieldDescriptorLite, obj);
    }
}
