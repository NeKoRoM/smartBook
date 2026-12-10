package com.applovin.impl;

import android.net.Uri;
import java.io.EOFException;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.q2 */
/* JADX INFO: loaded from: classes6.dex */
public final class C4861q2 implements InterfaceC5354zh {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4750n8 f57488a;

    /* JADX INFO: renamed from: b */
    private InterfaceC4501j8 f57489b;

    /* JADX INFO: renamed from: c */
    private InterfaceC4538k8 f57490c;

    public C4861q2(InterfaceC4750n8 interfaceC4750n8) {
        this.f57488a = interfaceC4750n8;
    }

    @Override // com.applovin.impl.InterfaceC5354zh
    /* JADX INFO: renamed from: a */
    public int mo50801a(C5132th c5132th) {
        return ((InterfaceC4501j8) AbstractC4198b1.m46363a(this.f57489b)).mo47009a((InterfaceC4538k8) AbstractC4198b1.m46363a(this.f57490c), c5132th);
    }

    @Override // com.applovin.impl.InterfaceC5354zh
    /* JADX INFO: renamed from: a */
    public void mo50802a() {
        InterfaceC4501j8 interfaceC4501j8 = this.f57489b;
        if (interfaceC4501j8 != null) {
            interfaceC4501j8.mo47010a();
            this.f57489b = null;
        }
        this.f57490c = null;
    }

    @Override // com.applovin.impl.InterfaceC5354zh
    /* JADX INFO: renamed from: a */
    public void mo50803a(long j3, long j4) {
        ((InterfaceC4501j8) AbstractC4198b1.m46363a(this.f57489b)).mo47011a(j3, j4);
    }

    @Override // com.applovin.impl.InterfaceC5354zh
    /* JADX INFO: renamed from: a */
    public void mo50804a(InterfaceC4351f5 interfaceC4351f5, Uri uri, Map map, long j3, long j4, InterfaceC4575l8 interfaceC4575l8) throws C4921rp {
        C4125a6 c4125a6 = new C4125a6(interfaceC4351f5, j3, j4);
        this.f57490c = c4125a6;
        if (this.f57489b != null) {
            return;
        }
        InterfaceC4501j8[] interfaceC4501j8ArrMo46399a = this.f57488a.mo46399a(uri, map);
        if (interfaceC4501j8ArrMo46399a.length == 1) {
            this.f57489b = interfaceC4501j8ArrMo46399a[0];
        } else {
            for (InterfaceC4501j8 interfaceC4501j8 : interfaceC4501j8ArrMo46399a) {
                try {
                    if (interfaceC4501j8.mo47013a(c4125a6)) {
                        this.f57489b = interfaceC4501j8;
                        AbstractC4198b1.m46369b(true);
                        c4125a6.mo45807b();
                        break;
                    }
                    AbstractC4198b1.m46369b(this.f57489b != null || c4125a6.mo45814f() == j3);
                    c4125a6.mo45807b();
                } catch (EOFException unused) {
                    AbstractC4198b1.m46369b(this.f57489b != null || c4125a6.mo45814f() == j3);
                    c4125a6.mo45807b();
                } catch (Throwable th) {
                    AbstractC4198b1.m46369b(this.f57489b != null || c4125a6.mo45814f() == j3);
                    c4125a6.mo45807b();
                    throw th;
                }
            }
            if (this.f57489b == null) {
                throw new C4921rp("None of the available extractors (" + AbstractC5288xp.m53971b(interfaceC4501j8ArrMo46399a) + ") could read the stream.", (Uri) AbstractC4198b1.m46363a(uri));
            }
        }
        this.f57489b.mo47012a(interfaceC4575l8);
    }

    @Override // com.applovin.impl.InterfaceC5354zh
    /* JADX INFO: renamed from: b */
    public long mo50805b() {
        InterfaceC4538k8 interfaceC4538k8 = this.f57490c;
        if (interfaceC4538k8 != null) {
            return interfaceC4538k8.mo45814f();
        }
        return -1L;
    }

    @Override // com.applovin.impl.InterfaceC5354zh
    /* JADX INFO: renamed from: c */
    public void mo50806c() {
        InterfaceC4501j8 interfaceC4501j8 = this.f57489b;
        if (interfaceC4501j8 instanceof C4757nf) {
            ((C4757nf) interfaceC4501j8).m50267c();
        }
    }
}
