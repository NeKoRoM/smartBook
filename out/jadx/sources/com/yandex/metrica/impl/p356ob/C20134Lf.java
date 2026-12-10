package com.yandex.metrica.impl.p356ob;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Lf */
/* JADX INFO: loaded from: classes6.dex */
public final class C20134Lf extends AbstractC20603e {

    /* JADX INFO: renamed from: l */
    private static byte[] f145601l;

    /* JADX INFO: renamed from: m */
    private static volatile boolean f145602m;

    /* JADX INFO: renamed from: b */
    public C20259Qf f145603b;

    /* JADX INFO: renamed from: c */
    public C20059If f145604c;

    /* JADX INFO: renamed from: d */
    public String f145605d;

    /* JADX INFO: renamed from: e */
    public int f145606e;

    /* JADX INFO: renamed from: f */
    public C20209Of[] f145607f;

    /* JADX INFO: renamed from: g */
    public int f145608g;

    /* JADX INFO: renamed from: h */
    public a f145609h;

    /* JADX INFO: renamed from: i */
    public byte[] f145610i;

    /* JADX INFO: renamed from: j */
    public byte[] f145611j;

    /* JADX INFO: renamed from: k */
    public C20109Kf[] f145612k;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Lf$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public byte[] f145613b;

        /* JADX INFO: renamed from: c */
        public C20184Nf f145614c;

        public a() {
            m130714b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131809a = !Arrays.equals(this.f145613b, C20657g.f147417d) ? C20520b.m131809a(1, this.f145613b) : 0;
            C20184Nf c20184Nf = this.f145614c;
            return c20184Nf != null ? iM131809a + C20520b.m131806a(2, c20184Nf) : iM131809a;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public AbstractC20603e mo130517a(C20492a c20492a) throws IOException {
            while (true) {
                int iM131768l = c20492a.m131768l();
                if (iM131768l == 0) {
                    break;
                }
                if (iM131768l == 10) {
                    this.f145613b = c20492a.m131756d();
                } else if (iM131768l == 18) {
                    if (this.f145614c == null) {
                        this.f145614c = new C20184Nf();
                    }
                    c20492a.m131751a(this.f145614c);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            if (!Arrays.equals(this.f145613b, C20657g.f147417d)) {
                c20520b.m131826b(1, this.f145613b);
            }
            C20184Nf c20184Nf = this.f145614c;
            if (c20184Nf != null) {
                c20520b.m131823b(2, c20184Nf);
            }
        }

        /* JADX INFO: renamed from: b */
        public a m130714b() {
            this.f145613b = C20657g.f147417d;
            this.f145614c = null;
            this.f147241a = -1;
            return this;
        }
    }

    public C20134Lf() {
        if (!f145602m) {
            synchronized (C20548c.f147122a) {
                try {
                    if (!f145602m) {
                        f145601l = C20548c.m131876a("JVM");
                        f145602m = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        m130713b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        C20259Qf c20259Qf = this.f145603b;
        int i3 = 0;
        int iM131806a = c20259Qf != null ? C20520b.m131806a(1, c20259Qf) : 0;
        C20059If c20059If = this.f145604c;
        if (c20059If != null) {
            iM131806a += C20520b.m131806a(2, c20059If);
        }
        if (!this.f145605d.equals("")) {
            iM131806a += C20520b.m131807a(3, this.f145605d);
        }
        int i4 = this.f145606e;
        if (i4 != -1) {
            iM131806a += C20520b.m131804a(4, i4);
        }
        C20209Of[] c20209OfArr = this.f145607f;
        if (c20209OfArr != null && c20209OfArr.length > 0) {
            int i5 = 0;
            while (true) {
                C20209Of[] c20209OfArr2 = this.f145607f;
                if (i5 >= c20209OfArr2.length) {
                    break;
                }
                C20209Of c20209Of = c20209OfArr2[i5];
                if (c20209Of != null) {
                    iM131806a += C20520b.m131806a(5, c20209Of);
                }
                i5++;
            }
        }
        int i6 = this.f145608g;
        if (i6 != 0) {
            iM131806a += C20520b.m131804a(6, i6);
        }
        a aVar = this.f145609h;
        if (aVar != null) {
            iM131806a += C20520b.m131806a(7, aVar);
        }
        if (!Arrays.equals(this.f145610i, f145601l)) {
            iM131806a += C20520b.m131809a(8, this.f145610i);
        }
        if (!Arrays.equals(this.f145611j, C20657g.f147417d)) {
            iM131806a += C20520b.m131809a(9, this.f145611j);
        }
        C20109Kf[] c20109KfArr = this.f145612k;
        if (c20109KfArr != null && c20109KfArr.length > 0) {
            while (true) {
                C20109Kf[] c20109KfArr2 = this.f145612k;
                if (i3 >= c20109KfArr2.length) {
                    break;
                }
                C20109Kf c20109Kf = c20109KfArr2[i3];
                if (c20109Kf != null) {
                    iM131806a += C20520b.m131806a(10, c20109Kf);
                }
                i3++;
            }
        }
        return iM131806a;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public AbstractC20603e mo130517a(C20492a c20492a) throws IOException {
        while (true) {
            int iM131768l = c20492a.m131768l();
            switch (iM131768l) {
                case 0:
                    break;
                case 10:
                    if (this.f145603b == null) {
                        this.f145603b = new C20259Qf();
                    }
                    c20492a.m131751a(this.f145603b);
                    break;
                case 18:
                    if (this.f145604c == null) {
                        this.f145604c = new C20059If();
                    }
                    c20492a.m131751a(this.f145604c);
                    break;
                case 26:
                    this.f145605d = c20492a.m131767k();
                    break;
                case 32:
                    int iM131764h = c20492a.m131764h();
                    if (iM131764h == -1 || iM131764h == 0 || iM131764h == 1) {
                        this.f145606e = iM131764h;
                    }
                    break;
                case 42:
                    int iM132135a = C20657g.m132135a(c20492a, 42);
                    C20209Of[] c20209OfArr = this.f145607f;
                    int length = c20209OfArr == null ? 0 : c20209OfArr.length;
                    int i3 = iM132135a + length;
                    C20209Of[] c20209OfArr2 = new C20209Of[i3];
                    if (length != 0) {
                        System.arraycopy(c20209OfArr, 0, c20209OfArr2, 0, length);
                    }
                    while (length < i3 - 1) {
                        C20209Of c20209Of = new C20209Of();
                        c20209OfArr2[length] = c20209Of;
                        c20492a.m131751a(c20209Of);
                        c20492a.m131768l();
                        length++;
                    }
                    C20209Of c20209Of2 = new C20209Of();
                    c20209OfArr2[length] = c20209Of2;
                    c20492a.m131751a(c20209Of2);
                    this.f145607f = c20209OfArr2;
                    break;
                case 48:
                    int iM131764h2 = c20492a.m131764h();
                    if (iM131764h2 == 0 || iM131764h2 == 1) {
                        this.f145608g = iM131764h2;
                    }
                    break;
                case 58:
                    if (this.f145609h == null) {
                        this.f145609h = new a();
                    }
                    c20492a.m131751a(this.f145609h);
                    break;
                case 66:
                    this.f145610i = c20492a.m131756d();
                    break;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                    this.f145611j = c20492a.m131756d();
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                    int iM132135a2 = C20657g.m132135a(c20492a, 82);
                    C20109Kf[] c20109KfArr = this.f145612k;
                    int length2 = c20109KfArr == null ? 0 : c20109KfArr.length;
                    int i4 = iM132135a2 + length2;
                    C20109Kf[] c20109KfArr2 = new C20109Kf[i4];
                    if (length2 != 0) {
                        System.arraycopy(c20109KfArr, 0, c20109KfArr2, 0, length2);
                    }
                    while (length2 < i4 - 1) {
                        C20109Kf c20109Kf = new C20109Kf();
                        c20109KfArr2[length2] = c20109Kf;
                        c20492a.m131751a(c20109Kf);
                        c20492a.m131768l();
                        length2++;
                    }
                    C20109Kf c20109Kf2 = new C20109Kf();
                    c20109KfArr2[length2] = c20109Kf2;
                    c20492a.m131751a(c20109Kf2);
                    this.f145612k = c20109KfArr2;
                    break;
                default:
                    if (!c20492a.m131761f(iM131768l)) {
                    }
                    break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        C20259Qf c20259Qf = this.f145603b;
        if (c20259Qf != null) {
            c20520b.m131823b(1, c20259Qf);
        }
        C20059If c20059If = this.f145604c;
        if (c20059If != null) {
            c20520b.m131823b(2, c20059If);
        }
        if (!this.f145605d.equals("")) {
            c20520b.m131824b(3, this.f145605d);
        }
        int i3 = this.f145606e;
        if (i3 != -1) {
            c20520b.m131830d(4, i3);
        }
        C20209Of[] c20209OfArr = this.f145607f;
        int i4 = 0;
        if (c20209OfArr != null && c20209OfArr.length > 0) {
            int i5 = 0;
            while (true) {
                C20209Of[] c20209OfArr2 = this.f145607f;
                if (i5 >= c20209OfArr2.length) {
                    break;
                }
                C20209Of c20209Of = c20209OfArr2[i5];
                if (c20209Of != null) {
                    c20520b.m131823b(5, c20209Of);
                }
                i5++;
            }
        }
        int i6 = this.f145608g;
        if (i6 != 0) {
            c20520b.m131830d(6, i6);
        }
        a aVar = this.f145609h;
        if (aVar != null) {
            c20520b.m131823b(7, aVar);
        }
        if (!Arrays.equals(this.f145610i, f145601l)) {
            c20520b.m131826b(8, this.f145610i);
        }
        if (!Arrays.equals(this.f145611j, C20657g.f147417d)) {
            c20520b.m131826b(9, this.f145611j);
        }
        C20109Kf[] c20109KfArr = this.f145612k;
        if (c20109KfArr == null || c20109KfArr.length <= 0) {
            return;
        }
        while (true) {
            C20109Kf[] c20109KfArr2 = this.f145612k;
            if (i4 >= c20109KfArr2.length) {
                return;
            }
            C20109Kf c20109Kf = c20109KfArr2[i4];
            if (c20109Kf != null) {
                c20520b.m131823b(10, c20109Kf);
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C20134Lf m130713b() {
        this.f145603b = null;
        this.f145604c = null;
        this.f145605d = "";
        this.f145606e = -1;
        this.f145607f = C20209Of.m130875c();
        this.f145608g = 0;
        this.f145609h = null;
        this.f145610i = (byte[]) f145601l.clone();
        this.f145611j = C20657g.f147417d;
        this.f145612k = C20109Kf.m130652c();
        this.f147241a = -1;
        return this;
    }
}
