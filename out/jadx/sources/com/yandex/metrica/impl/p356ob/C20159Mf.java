package com.yandex.metrica.impl.p356ob;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Mf */
/* JADX INFO: loaded from: classes6.dex */
public final class C20159Mf extends AbstractC20603e {

    /* JADX INFO: renamed from: m */
    private static byte[] f145695m;

    /* JADX INFO: renamed from: n */
    private static volatile boolean f145696n;

    /* JADX INFO: renamed from: b */
    public C20259Qf f145697b;

    /* JADX INFO: renamed from: c */
    public C20059If f145698c;

    /* JADX INFO: renamed from: d */
    public String f145699d;

    /* JADX INFO: renamed from: e */
    public int f145700e;

    /* JADX INFO: renamed from: f */
    public C20209Of[] f145701f;

    /* JADX INFO: renamed from: g */
    public String f145702g;

    /* JADX INFO: renamed from: h */
    public int f145703h;

    /* JADX INFO: renamed from: i */
    public a f145704i;

    /* JADX INFO: renamed from: j */
    public byte[] f145705j;

    /* JADX INFO: renamed from: k */
    public byte[] f145706k;

    /* JADX INFO: renamed from: l */
    public C20109Kf[] f145707l;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Mf$a */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public String f145708b;

        public a() {
            m130800b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            return C20520b.m131807a(1, this.f145708b);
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
                    this.f145708b = c20492a.m131767k();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131824b(1, this.f145708b);
        }

        /* JADX INFO: renamed from: b */
        public a m130800b() {
            this.f145708b = "";
            this.f147241a = -1;
            return this;
        }
    }

    public C20159Mf() {
        if (!f145696n) {
            synchronized (C20548c.f147122a) {
                try {
                    if (!f145696n) {
                        f145695m = C20548c.m131876a("JVM");
                        f145696n = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        m130799b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        C20259Qf c20259Qf = this.f145697b;
        int i3 = 0;
        int iM131806a = c20259Qf != null ? C20520b.m131806a(1, c20259Qf) : 0;
        C20059If c20059If = this.f145698c;
        if (c20059If != null) {
            iM131806a += C20520b.m131806a(2, c20059If);
        }
        if (!this.f145699d.equals("")) {
            iM131806a += C20520b.m131807a(3, this.f145699d);
        }
        int i4 = this.f145700e;
        if (i4 != -1) {
            iM131806a += C20520b.m131804a(4, i4);
        }
        C20209Of[] c20209OfArr = this.f145701f;
        if (c20209OfArr != null && c20209OfArr.length > 0) {
            int i5 = 0;
            while (true) {
                C20209Of[] c20209OfArr2 = this.f145701f;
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
        if (!this.f145702g.equals("")) {
            iM131806a += C20520b.m131807a(6, this.f145702g);
        }
        int i6 = this.f145703h;
        if (i6 != 0) {
            iM131806a += C20520b.m131804a(7, i6);
        }
        a aVar = this.f145704i;
        if (aVar != null) {
            iM131806a += C20520b.m131806a(8, aVar);
        }
        if (!Arrays.equals(this.f145705j, f145695m)) {
            iM131806a += C20520b.m131809a(9, this.f145705j);
        }
        if (!Arrays.equals(this.f145706k, C20657g.f147417d)) {
            iM131806a += C20520b.m131809a(10, this.f145706k);
        }
        C20109Kf[] c20109KfArr = this.f145707l;
        if (c20109KfArr != null && c20109KfArr.length > 0) {
            while (true) {
                C20109Kf[] c20109KfArr2 = this.f145707l;
                if (i3 >= c20109KfArr2.length) {
                    break;
                }
                C20109Kf c20109Kf = c20109KfArr2[i3];
                if (c20109Kf != null) {
                    iM131806a += C20520b.m131806a(11, c20109Kf);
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
                    if (this.f145697b == null) {
                        this.f145697b = new C20259Qf();
                    }
                    c20492a.m131751a(this.f145697b);
                    break;
                case 18:
                    if (this.f145698c == null) {
                        this.f145698c = new C20059If();
                    }
                    c20492a.m131751a(this.f145698c);
                    break;
                case 26:
                    this.f145699d = c20492a.m131767k();
                    break;
                case 32:
                    int iM131764h = c20492a.m131764h();
                    if (iM131764h == -1 || iM131764h == 0 || iM131764h == 1) {
                        this.f145700e = iM131764h;
                    }
                    break;
                case 42:
                    int iM132135a = C20657g.m132135a(c20492a, 42);
                    C20209Of[] c20209OfArr = this.f145701f;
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
                    this.f145701f = c20209OfArr2;
                    break;
                case 50:
                    this.f145702g = c20492a.m131767k();
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    int iM131764h2 = c20492a.m131764h();
                    if (iM131764h2 == 0 || iM131764h2 == 1) {
                        this.f145703h = iM131764h2;
                    }
                    break;
                case 66:
                    if (this.f145704i == null) {
                        this.f145704i = new a();
                    }
                    c20492a.m131751a(this.f145704i);
                    break;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                    this.f145705j = c20492a.m131756d();
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                    this.f145706k = c20492a.m131756d();
                    break;
                case 90:
                    int iM132135a2 = C20657g.m132135a(c20492a, 90);
                    C20109Kf[] c20109KfArr = this.f145707l;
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
                    this.f145707l = c20109KfArr2;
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
        C20259Qf c20259Qf = this.f145697b;
        if (c20259Qf != null) {
            c20520b.m131823b(1, c20259Qf);
        }
        C20059If c20059If = this.f145698c;
        if (c20059If != null) {
            c20520b.m131823b(2, c20059If);
        }
        if (!this.f145699d.equals("")) {
            c20520b.m131824b(3, this.f145699d);
        }
        int i3 = this.f145700e;
        if (i3 != -1) {
            c20520b.m131830d(4, i3);
        }
        C20209Of[] c20209OfArr = this.f145701f;
        int i4 = 0;
        if (c20209OfArr != null && c20209OfArr.length > 0) {
            int i5 = 0;
            while (true) {
                C20209Of[] c20209OfArr2 = this.f145701f;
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
        if (!this.f145702g.equals("")) {
            c20520b.m131824b(6, this.f145702g);
        }
        int i6 = this.f145703h;
        if (i6 != 0) {
            c20520b.m131830d(7, i6);
        }
        a aVar = this.f145704i;
        if (aVar != null) {
            c20520b.m131823b(8, aVar);
        }
        if (!Arrays.equals(this.f145705j, f145695m)) {
            c20520b.m131826b(9, this.f145705j);
        }
        if (!Arrays.equals(this.f145706k, C20657g.f147417d)) {
            c20520b.m131826b(10, this.f145706k);
        }
        C20109Kf[] c20109KfArr = this.f145707l;
        if (c20109KfArr == null || c20109KfArr.length <= 0) {
            return;
        }
        while (true) {
            C20109Kf[] c20109KfArr2 = this.f145707l;
            if (i4 >= c20109KfArr2.length) {
                return;
            }
            C20109Kf c20109Kf = c20109KfArr2[i4];
            if (c20109Kf != null) {
                c20520b.m131823b(11, c20109Kf);
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C20159Mf m130799b() {
        this.f145697b = null;
        this.f145698c = null;
        this.f145699d = "";
        this.f145700e = -1;
        this.f145701f = C20209Of.m130875c();
        this.f145702g = "";
        this.f145703h = 0;
        this.f145704i = null;
        this.f145705j = (byte[]) f145695m.clone();
        this.f145706k = C20657g.f147417d;
        this.f145707l = C20109Kf.m130652c();
        this.f147241a = -1;
        return this;
    }
}
