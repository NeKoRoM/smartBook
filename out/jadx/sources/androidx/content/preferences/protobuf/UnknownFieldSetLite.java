package androidx.content.preferences.protobuf;

import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public final class UnknownFieldSetLite {

    /* JADX INFO: renamed from: f */
    private static final UnknownFieldSetLite f37090f = new UnknownFieldSetLite(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    private int f37091a;

    /* JADX INFO: renamed from: b */
    private int[] f37092b;

    /* JADX INFO: renamed from: c */
    private Object[] f37093c;

    /* JADX INFO: renamed from: d */
    private int f37094d;

    /* JADX INFO: renamed from: e */
    private boolean f37095e;

    private UnknownFieldSetLite() {
        this(0, new int[8], new Object[8], true);
    }

    private UnknownFieldSetLite(int i3, int[] iArr, Object[] objArr, boolean z2) {
        this.f37094d = -1;
        this.f37091a = i3;
        this.f37092b = iArr;
        this.f37093c = objArr;
        this.f37095e = z2;
    }

    /* JADX INFO: renamed from: b */
    private void m30081b() {
        int i3 = this.f37091a;
        int[] iArr = this.f37092b;
        if (i3 == iArr.length) {
            int i4 = i3 + (i3 < 4 ? 8 : i3 >> 1);
            this.f37092b = Arrays.copyOf(iArr, i4);
            this.f37093c = Arrays.copyOf(this.f37093c, i4);
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m30082c(int[] iArr, int[] iArr2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (iArr[i4] != iArr2[i4]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m30083d(Object[] objArr, Object[] objArr2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (!objArr[i4].equals(objArr2[i4])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static UnknownFieldSetLite m30084e() {
        return f37090f;
    }

    /* JADX INFO: renamed from: h */
    private static int m30085h(int[] iArr, int i3) {
        int i4 = 17;
        for (int i5 = 0; i5 < i3; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        return i4;
    }

    /* JADX INFO: renamed from: i */
    private static int m30086i(Object[] objArr, int i3) {
        int iHashCode = 17;
        for (int i4 = 0; i4 < i3; i4++) {
            iHashCode = (iHashCode * 31) + objArr[i4].hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: k */
    static UnknownFieldSetLite m30087k(UnknownFieldSetLite unknownFieldSetLite, UnknownFieldSetLite unknownFieldSetLite2) {
        int i3 = unknownFieldSetLite.f37091a + unknownFieldSetLite2.f37091a;
        int[] iArrCopyOf = Arrays.copyOf(unknownFieldSetLite.f37092b, i3);
        System.arraycopy(unknownFieldSetLite2.f37092b, 0, iArrCopyOf, unknownFieldSetLite.f37091a, unknownFieldSetLite2.f37091a);
        Object[] objArrCopyOf = Arrays.copyOf(unknownFieldSetLite.f37093c, i3);
        System.arraycopy(unknownFieldSetLite2.f37093c, 0, objArrCopyOf, unknownFieldSetLite.f37091a, unknownFieldSetLite2.f37091a);
        return new UnknownFieldSetLite(i3, iArrCopyOf, objArrCopyOf, true);
    }

    /* JADX INFO: renamed from: l */
    static UnknownFieldSetLite m30088l() {
        return new UnknownFieldSetLite();
    }

    /* JADX INFO: renamed from: p */
    private static void m30089p(int i3, Object obj, Writer writer) {
        int iM30261a = WireFormat.m30261a(i3);
        int iM30262b = WireFormat.m30262b(i3);
        if (iM30262b == 0) {
            writer.writeInt64(iM30261a, ((Long) obj).longValue());
            return;
        }
        if (iM30262b == 1) {
            writer.writeFixed64(iM30261a, ((Long) obj).longValue());
            return;
        }
        if (iM30262b == 2) {
            writer.mo29245a(iM30261a, (ByteString) obj);
            return;
        }
        if (iM30262b != 3) {
            if (iM30262b != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.m29765d());
            }
            writer.writeFixed32(iM30261a, ((Integer) obj).intValue());
        } else if (writer.fieldOrder() == Writer.FieldOrder.ASCENDING) {
            writer.writeStartGroup(iM30261a);
            ((UnknownFieldSetLite) obj).m30097q(writer);
            writer.writeEndGroup(iM30261a);
        } else {
            writer.writeEndGroup(iM30261a);
            ((UnknownFieldSetLite) obj).m30097q(writer);
            writer.writeStartGroup(iM30261a);
        }
    }

    /* JADX INFO: renamed from: a */
    void m30090a() {
        if (!this.f37095e) {
            throw new UnsupportedOperationException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UnknownFieldSetLite)) {
            return false;
        }
        UnknownFieldSetLite unknownFieldSetLite = (UnknownFieldSetLite) obj;
        int i3 = this.f37091a;
        return i3 == unknownFieldSetLite.f37091a && m30082c(this.f37092b, unknownFieldSetLite.f37092b, i3) && m30083d(this.f37093c, unknownFieldSetLite.f37093c, this.f37091a);
    }

    /* JADX INFO: renamed from: f */
    public int m30091f() {
        int iM29517g0;
        int i3 = this.f37094d;
        if (i3 != -1) {
            return i3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.f37091a; i5++) {
            int i6 = this.f37092b[i5];
            int iM30261a = WireFormat.m30261a(i6);
            int iM30262b = WireFormat.m30262b(i6);
            if (iM30262b == 0) {
                iM29517g0 = CodedOutputStream.m29517g0(iM30261a, ((Long) this.f37093c[i5]).longValue());
            } else if (iM30262b == 1) {
                iM29517g0 = CodedOutputStream.m29536w(iM30261a, ((Long) this.f37093c[i5]).longValue());
            } else if (iM30262b == 2) {
                iM29517g0 = CodedOutputStream.m29526o(iM30261a, (ByteString) this.f37093c[i5]);
            } else if (iM30262b == 3) {
                iM29517g0 = (CodedOutputStream.m29514d0(iM30261a) * 2) + ((UnknownFieldSetLite) this.f37093c[i5]).m30091f();
            } else {
                if (iM30262b != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.m29765d());
                }
                iM29517g0 = CodedOutputStream.m29534u(iM30261a, ((Integer) this.f37093c[i5]).intValue());
            }
            i4 += iM29517g0;
        }
        this.f37094d = i4;
        return i4;
    }

    /* JADX INFO: renamed from: g */
    public int m30092g() {
        int i3 = this.f37094d;
        if (i3 != -1) {
            return i3;
        }
        int iM29502R = 0;
        for (int i4 = 0; i4 < this.f37091a; i4++) {
            iM29502R += CodedOutputStream.m29502R(WireFormat.m30261a(this.f37092b[i4]), (ByteString) this.f37093c[i4]);
        }
        this.f37094d = iM29502R;
        return iM29502R;
    }

    public int hashCode() {
        int i3 = this.f37091a;
        return ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + i3) * 31) + m30085h(this.f37092b, i3)) * 31) + m30086i(this.f37093c, this.f37091a);
    }

    /* JADX INFO: renamed from: j */
    public void m30093j() {
        this.f37095e = false;
    }

    /* JADX INFO: renamed from: m */
    final void m30094m(StringBuilder sb, int i3) {
        for (int i4 = 0; i4 < this.f37091a; i4++) {
            MessageLiteToString.m29857c(sb, i3, String.valueOf(WireFormat.m30261a(this.f37092b[i4])), this.f37093c[i4]);
        }
    }

    /* JADX INFO: renamed from: n */
    void m30095n(int i3, Object obj) {
        m30090a();
        m30081b();
        int[] iArr = this.f37092b;
        int i4 = this.f37091a;
        iArr[i4] = i3;
        this.f37093c[i4] = obj;
        this.f37091a = i4 + 1;
    }

    /* JADX INFO: renamed from: o */
    void m30096o(Writer writer) {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            for (int i3 = this.f37091a - 1; i3 >= 0; i3--) {
                writer.writeMessageSetItem(WireFormat.m30261a(this.f37092b[i3]), this.f37093c[i3]);
            }
            return;
        }
        for (int i4 = 0; i4 < this.f37091a; i4++) {
            writer.writeMessageSetItem(WireFormat.m30261a(this.f37092b[i4]), this.f37093c[i4]);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m30097q(Writer writer) {
        if (this.f37091a == 0) {
            return;
        }
        if (writer.fieldOrder() == Writer.FieldOrder.ASCENDING) {
            for (int i3 = 0; i3 < this.f37091a; i3++) {
                m30089p(this.f37092b[i3], this.f37093c[i3], writer);
            }
            return;
        }
        for (int i4 = this.f37091a - 1; i4 >= 0; i4--) {
            m30089p(this.f37092b[i4], this.f37093c[i4], writer);
        }
    }
}
