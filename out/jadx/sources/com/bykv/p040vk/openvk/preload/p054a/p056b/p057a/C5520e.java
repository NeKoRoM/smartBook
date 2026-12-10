package com.bykv.p040vk.openvk.preload.p054a.p056b.p057a;

import com.bykv.p040vk.openvk.preload.p054a.C5555i;
import com.bykv.p040vk.openvk.preload.p054a.C5559m;
import com.bykv.p040vk.openvk.preload.p054a.C5560n;
import com.bykv.p040vk.openvk.preload.p054a.C5562p;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.EnumC5548b;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5520e extends C5547a {

    /* JADX INFO: renamed from: c */
    private static final Reader f62337c = new Reader() { // from class: com.bykv.vk.openvk.preload.a.b.a.e.1
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public final int read(char[] cArr, int i3, int i4) throws IOException {
            throw new AssertionError();
        }
    };

    /* JADX INFO: renamed from: d */
    private static final Object f62338d = new Object();

    /* JADX INFO: renamed from: e */
    private Object[] f62339e;

    /* JADX INFO: renamed from: f */
    private int f62340f;

    /* JADX INFO: renamed from: g */
    private String[] f62341g;

    /* JADX INFO: renamed from: h */
    private int[] f62342h;

    /* JADX INFO: renamed from: s */
    private Object m55795s() {
        Object[] objArr = this.f62339e;
        int i3 = this.f62340f - 1;
        this.f62340f = i3;
        Object obj = objArr[i3];
        objArr[i3] = null;
        return obj;
    }

    /* JADX INFO: renamed from: t */
    private String m55796t() {
        return " at path " + mo55814p();
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    /* JADX INFO: renamed from: a */
    public final void mo55797a() throws IOException {
        m55798a(EnumC5548b.BEGIN_ARRAY);
        m55799a(((C5555i) m55805g()).iterator());
        this.f62342h[this.f62340f - 1] = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m55798a(EnumC5548b enumC5548b) throws IOException {
        if (mo55804f() == enumC5548b) {
            return;
        }
        throw new IllegalStateException("Expected " + enumC5548b + " but was " + mo55804f() + m55796t());
    }

    /* JADX INFO: renamed from: a */
    public final void m55799a(Object obj) {
        int i3 = this.f62340f;
        Object[] objArr = this.f62339e;
        if (i3 == objArr.length) {
            int i4 = i3 * 2;
            this.f62339e = Arrays.copyOf(objArr, i4);
            this.f62342h = Arrays.copyOf(this.f62342h, i4);
            this.f62341g = (String[]) Arrays.copyOf(this.f62341g, i4);
        }
        Object[] objArr2 = this.f62339e;
        int i5 = this.f62340f;
        this.f62340f = i5 + 1;
        objArr2[i5] = obj;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    /* JADX INFO: renamed from: b */
    public final void mo55800b() throws IOException {
        m55798a(EnumC5548b.END_ARRAY);
        m55795s();
        m55795s();
        int i3 = this.f62340f;
        if (i3 > 0) {
            int[] iArr = this.f62342h;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    /* JADX INFO: renamed from: c */
    public final void mo55801c() throws IOException {
        m55798a(EnumC5548b.BEGIN_OBJECT);
        m55799a(((C5560n) m55805g()).f62638a.entrySet().iterator());
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f62339e = new Object[]{f62338d};
        this.f62340f = 1;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    /* JADX INFO: renamed from: d */
    public final void mo55802d() throws IOException {
        m55798a(EnumC5548b.END_OBJECT);
        m55795s();
        m55795s();
        int i3 = this.f62340f;
        if (i3 > 0) {
            int[] iArr = this.f62342h;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    /* JADX INFO: renamed from: e */
    public final boolean mo55803e() throws IOException {
        EnumC5548b enumC5548bMo55804f = mo55804f();
        return (enumC5548bMo55804f == EnumC5548b.END_OBJECT || enumC5548bMo55804f == EnumC5548b.END_ARRAY) ? false : true;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    /* JADX INFO: renamed from: f */
    public final EnumC5548b mo55804f() throws IOException {
        while (this.f62340f != 0) {
            Object objM55805g = m55805g();
            if (!(objM55805g instanceof Iterator)) {
                if (objM55805g instanceof C5560n) {
                    return EnumC5548b.BEGIN_OBJECT;
                }
                if (objM55805g instanceof C5555i) {
                    return EnumC5548b.BEGIN_ARRAY;
                }
                if (!(objM55805g instanceof C5562p)) {
                    if (objM55805g instanceof C5559m) {
                        return EnumC5548b.NULL;
                    }
                    if (objM55805g == f62338d) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                    throw new AssertionError();
                }
                Object obj = ((C5562p) objM55805g).f62639a;
                if (obj instanceof String) {
                    return EnumC5548b.STRING;
                }
                if (obj instanceof Boolean) {
                    return EnumC5548b.BOOLEAN;
                }
                if (obj instanceof Number) {
                    return EnumC5548b.NUMBER;
                }
                throw new AssertionError();
            }
            boolean z2 = this.f62339e[this.f62340f - 2] instanceof C5560n;
            Iterator it = (Iterator) objM55805g;
            if (!it.hasNext()) {
                return z2 ? EnumC5548b.END_OBJECT : EnumC5548b.END_ARRAY;
            }
            if (z2) {
                return EnumC5548b.NAME;
            }
            m55799a(it.next());
        }
        return EnumC5548b.END_DOCUMENT;
    }

    /* JADX INFO: renamed from: g */
    public final Object m55805g() {
        return this.f62339e[this.f62340f - 1];
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    /* JADX INFO: renamed from: h */
    public final String mo55806h() throws IOException {
        m55798a(EnumC5548b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m55805g()).next();
        String str = (String) entry.getKey();
        this.f62341g[this.f62340f - 1] = str;
        m55799a(entry.getValue());
        return str;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    /* JADX INFO: renamed from: i */
    public final String mo55807i() throws IOException {
        EnumC5548b enumC5548bMo55804f = mo55804f();
        EnumC5548b enumC5548b = EnumC5548b.STRING;
        if (enumC5548bMo55804f != enumC5548b && enumC5548bMo55804f != EnumC5548b.NUMBER) {
            throw new IllegalStateException("Expected " + enumC5548b + " but was " + enumC5548bMo55804f + m55796t());
        }
        String strMo55959b = ((C5562p) m55795s()).mo55959b();
        int i3 = this.f62340f;
        if (i3 > 0) {
            int[] iArr = this.f62342h;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
        return strMo55959b;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    /* JADX INFO: renamed from: j */
    public final boolean mo55808j() throws IOException {
        m55798a(EnumC5548b.BOOLEAN);
        boolean zMo55963f = ((C5562p) m55795s()).mo55963f();
        int i3 = this.f62340f;
        if (i3 > 0) {
            int[] iArr = this.f62342h;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
        return zMo55963f;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    /* JADX INFO: renamed from: k */
    public final void mo55809k() throws IOException {
        m55798a(EnumC5548b.NULL);
        m55795s();
        int i3 = this.f62340f;
        if (i3 > 0) {
            int[] iArr = this.f62342h;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    /* JADX INFO: renamed from: l */
    public final double mo55810l() throws IOException {
        EnumC5548b enumC5548bMo55804f = mo55804f();
        EnumC5548b enumC5548b = EnumC5548b.NUMBER;
        if (enumC5548bMo55804f != enumC5548b && enumC5548bMo55804f != EnumC5548b.STRING) {
            throw new IllegalStateException("Expected " + enumC5548b + " but was " + enumC5548bMo55804f + m55796t());
        }
        double dMo55960c = ((C5562p) m55805g()).mo55960c();
        if (!this.f62556a && (Double.isNaN(dMo55960c) || Double.isInfinite(dMo55960c))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: ".concat(String.valueOf(dMo55960c)));
        }
        m55795s();
        int i3 = this.f62340f;
        if (i3 > 0) {
            int[] iArr = this.f62342h;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
        return dMo55960c;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    /* JADX INFO: renamed from: m */
    public final long mo55811m() throws IOException {
        EnumC5548b enumC5548bMo55804f = mo55804f();
        EnumC5548b enumC5548b = EnumC5548b.NUMBER;
        if (enumC5548bMo55804f != enumC5548b && enumC5548bMo55804f != EnumC5548b.STRING) {
            throw new IllegalStateException("Expected " + enumC5548b + " but was " + enumC5548bMo55804f + m55796t());
        }
        long jMo55961d = ((C5562p) m55805g()).mo55961d();
        m55795s();
        int i3 = this.f62340f;
        if (i3 > 0) {
            int[] iArr = this.f62342h;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
        return jMo55961d;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    /* JADX INFO: renamed from: n */
    public final int mo55812n() throws IOException {
        EnumC5548b enumC5548bMo55804f = mo55804f();
        EnumC5548b enumC5548b = EnumC5548b.NUMBER;
        if (enumC5548bMo55804f != enumC5548b && enumC5548bMo55804f != EnumC5548b.STRING) {
            throw new IllegalStateException("Expected " + enumC5548b + " but was " + enumC5548bMo55804f + m55796t());
        }
        int iMo55962e = ((C5562p) m55805g()).mo55962e();
        m55795s();
        int i3 = this.f62340f;
        if (i3 > 0) {
            int[] iArr = this.f62342h;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
        return iMo55962e;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    /* JADX INFO: renamed from: o */
    public final void mo55813o() throws IOException {
        if (mo55804f() == EnumC5548b.NAME) {
            mo55806h();
            this.f62341g[this.f62340f - 2] = "null";
        } else {
            m55795s();
            int i3 = this.f62340f;
            if (i3 > 0) {
                this.f62341g[i3 - 1] = "null";
            }
        }
        int i4 = this.f62340f;
        if (i4 > 0) {
            int[] iArr = this.f62342h;
            int i5 = i4 - 1;
            iArr[i5] = iArr[i5] + 1;
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    /* JADX INFO: renamed from: p */
    public final String mo55814p() {
        StringBuilder sb = new StringBuilder("$");
        int i3 = 0;
        while (i3 < this.f62340f) {
            Object[] objArr = this.f62339e;
            Object obj = objArr[i3];
            if (obj instanceof C5555i) {
                i3++;
                if (objArr[i3] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.f62342h[i3]);
                    sb.append(']');
                }
            } else if (obj instanceof C5560n) {
                i3++;
                if (objArr[i3] instanceof Iterator) {
                    sb.append('.');
                    String str = this.f62341g[i3];
                    if (str != null) {
                        sb.append(str);
                    }
                }
            }
            i3++;
        }
        return sb.toString();
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a
    public final String toString() {
        return C5520e.class.getSimpleName();
    }
}
