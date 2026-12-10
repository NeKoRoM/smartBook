package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.telephony.CellInfo;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jk */
/* JADX INFO: loaded from: classes6.dex */
class C20759jk extends AbstractC20287Rj {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final TelephonyManager f147755a;

    /* JADX INFO: renamed from: b */
    private PhoneStateListener f147756b;

    /* JADX INFO: renamed from: c */
    private boolean f147757c;

    /* JADX INFO: renamed from: d */
    private C20262Qi f147758d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private C20355Uc f147759e;

    /* JADX INFO: renamed from: f */
    private final C20193O<C19864Ak> f147760f;

    /* JADX INFO: renamed from: g */
    private final C20193O<Collection<C20387Vj>> f147761g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final InterfaceExecutorC21005sn f147762h;

    /* JADX INFO: renamed from: i */
    private final Context f147763i;

    /* JADX INFO: renamed from: j */
    private final C20437Xj f147764j;

    /* JADX INFO: renamed from: k */
    private final C21083vk f147765k;

    /* JADX INFO: renamed from: l */
    private final C20312Sj f147766l;

    /* JADX INFO: renamed from: m */
    @NonNull
    private final C20807le f147767m;

    /* JADX INFO: renamed from: n */
    @NonNull
    private C20645fe f147768n;

    /* JADX INFO: renamed from: o */
    @NonNull
    private InterfaceC20840mk f147769o;

    /* JADX INFO: renamed from: p */
    @NonNull
    private final InterfaceC20672ge f147770p;

    /* JADX INFO: renamed from: q */
    @NonNull
    private final C19972F3 f147771q;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jk$a */
    /* JADX INFO: loaded from: classes4.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20759jk.this.f147756b = new d(C20759jk.this, null);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jk$b */
    /* JADX INFO: loaded from: classes3.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C20759jk.this.f147757c) {
                return;
            }
            C20759jk.this.f147757c = true;
            if (C20759jk.this.f147756b == null || C20759jk.this.f147755a == null) {
                return;
            }
            try {
                C20759jk.this.f147755a.listen(C20759jk.this.f147756b, 256);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jk$c */
    /* JADX INFO: loaded from: classes8.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C20759jk.this.f147757c) {
                C20759jk.this.f147757c = false;
                C20759jk.this.f147771q.m130233a(C20759jk.this);
                if (C20759jk.this.f147756b == null || C20759jk.this.f147755a == null) {
                    return;
                }
                try {
                    C20759jk.this.f147755a.listen(C20759jk.this.f147756b, 0);
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jk$d */
    /* JADX INFO: loaded from: classes.dex */
    private class d extends PhoneStateListener {
        private d() {
        }

        /* synthetic */ d(C20759jk c20759jk, a aVar) {
            this();
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            super.onSignalStrengthsChanged(signalStrength);
            C20759jk.m132382a(C20759jk.this, signalStrength);
        }
    }

    protected C20759jk(@NonNull Context context, @NonNull C20807le c20807le, @NonNull C20645fe c20645fe, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull InterfaceC20840mk interfaceC20840mk, @NonNull C20495a2 c20495a2, @NonNull C19972F3 c19972f3) {
        TelephonyManager telephonyManager;
        this.f147757c = false;
        C20782kg.c cVar = C20193O.f145789e;
        long j3 = cVar.f147938b;
        this.f147760f = new C20193O<>(j3, j3 * 2);
        long j4 = cVar.f147938b;
        this.f147761g = new C20193O<>(j4, 2 * j4);
        this.f147763i = context;
        try {
            telephonyManager = (TelephonyManager) context.getSystemService("phone");
        } catch (Throwable unused) {
            telephonyManager = null;
        }
        this.f147755a = telephonyManager;
        this.f147770p = m132381a(c20645fe, c20495a2);
        this.f147762h = interfaceExecutorC21005sn;
        ((C20978rn) interfaceExecutorC21005sn).execute(new a());
        this.f147764j = new C20437Xj(this, c20645fe);
        this.f147765k = new C21083vk(this, c20645fe);
        this.f147766l = new C20312Sj(this);
        this.f147767m = c20807le;
        this.f147768n = c20645fe;
        this.f147769o = interfaceC20840mk;
        this.f147771q = c19972f3;
    }

    protected C20759jk(@NonNull Context context, @NonNull C20807le c20807le, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(context, c20807le, new C20645fe(c20807le.m132575a()), interfaceExecutorC21005sn, C20345U2.m131417a(17) ? new C20337Tj() : new C20362Uj(), new C20495a2(), C19972F3.m130230a());
    }

    protected C20759jk(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(context, new C20807le(), interfaceExecutorC21005sn);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static InterfaceC20672ge m132381a(@NonNull C20645fe c20645fe, @NonNull C20495a2 c20495a2) {
        return C20345U2.m131417a(29) ? c20495a2.m131771c(c20645fe) : c20495a2.m131770b(c20645fe);
    }

    /* JADX INFO: renamed from: a */
    static void m132382a(C20759jk c20759jk, SignalStrength signalStrength) {
        C20387Vj c20387VjM130046b;
        int evdoDbm;
        synchronized (c20759jk) {
            try {
                if (!c20759jk.f147760f.m130856b() && !c20759jk.f147760f.m130858d() && (c20387VjM130046b = c20759jk.f147760f.m130853a().m130046b()) != null) {
                    if (signalStrength.isGsm()) {
                        int gsmSignalStrength = signalStrength.getGsmSignalStrength();
                        evdoDbm = 99 == gsmSignalStrength ? -1 : (gsmSignalStrength * 2) - 113;
                    } else {
                        int cdmaDbm = signalStrength.getCdmaDbm();
                        evdoDbm = signalStrength.getEvdoDbm();
                        if (-120 == evdoDbm) {
                            evdoDbm = cdmaDbm;
                        } else if (-120 != cdmaDbm) {
                            evdoDbm = Math.min(cdmaDbm, evdoDbm);
                        }
                    }
                    c20387VjM130046b.m131502a(Integer.valueOf(evdoDbm));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20287Rj
    /* JADX INFO: renamed from: a */
    public synchronized void mo131255a() {
        ((C20978rn) this.f147762h).execute(new b());
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20287Rj
    /* JADX INFO: renamed from: a */
    public synchronized void mo131256a(InterfaceC19889Bk interfaceC19889Bk) {
        if (interfaceC19889Bk != null) {
            interfaceC19889Bk.mo130011a(m132391g());
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20287Rj
    /* JADX INFO: renamed from: a */
    public void mo131257a(@NonNull C20262Qi c20262Qi) {
        this.f147758d = c20262Qi;
        this.f147767m.m132576a(c20262Qi);
        this.f147768n.m132113a(this.f147767m.m132575a());
        this.f147769o.mo131128a(c20262Qi.m131054f());
        if (c20262Qi.m131052d() != null) {
            this.f147760f.m130854a(c20262Qi.m131052d().f148468a, c20262Qi.m131052d().f148468a * 2);
            this.f147761g.m130854a(c20262Qi.m131052d().f148468a, c20262Qi.m131052d().f148468a * 2);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20380Vc
    /* JADX INFO: renamed from: a */
    public synchronized void mo131480a(@Nullable C20355Uc c20355Uc) {
        this.f147759e = c20355Uc;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20287Rj
    /* JADX INFO: renamed from: a */
    public synchronized void mo131258a(InterfaceC20412Wj interfaceC20412Wj) {
        List listUnmodifiableList;
        List<CellInfo> allCellInfo;
        if (interfaceC20412Wj != null) {
            try {
                synchronized (this) {
                    try {
                        if (this.f147761g.m130856b() || this.f147761g.m130858d()) {
                            C20193O<Collection<C20387Vj>> c20193o = this.f147761g;
                            ArrayList arrayList = new ArrayList();
                            List list = null;
                            if (C20345U2.m131417a(17) && this.f147770p.mo131607a(this.f147763i)) {
                                synchronized (this) {
                                    C20355Uc c20355Uc = this.f147759e;
                                    if (c20355Uc != null && c20355Uc.f146407k) {
                                        TelephonyManager telephonyManager = this.f147755a;
                                        if (telephonyManager != null) {
                                            try {
                                                allCellInfo = telephonyManager.getAllCellInfo();
                                            } catch (Throwable unused) {
                                                allCellInfo = null;
                                            }
                                        } else {
                                            allCellInfo = null;
                                        }
                                        if (!C20345U2.m131423b(allCellInfo)) {
                                            for (int i3 = 0; i3 < allCellInfo.size(); i3++) {
                                                C20387Vj c20387VjMo131373a = this.f147769o.mo131373a(allCellInfo.get(i3));
                                                if (c20387VjMo131373a != null) {
                                                    arrayList.add(c20387VjMo131373a);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (arrayList.size() < 1) {
                                C20387Vj c20387VjM130046b = m132391g().m130046b();
                                if (c20387VjM130046b != null) {
                                    listUnmodifiableList = Collections.unmodifiableList(Collections.singletonList(c20387VjM130046b));
                                }
                                c20193o.m130855a(list);
                            } else {
                                listUnmodifiableList = Collections.unmodifiableList(arrayList);
                            }
                            list = listUnmodifiableList;
                            c20193o.m130855a(list);
                        }
                        interfaceC20412Wj.mo130949a(this.f147761g.m130853a());
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20287Rj
    /* JADX INFO: renamed from: a */
    public void mo131259a(boolean z2) {
        this.f147767m.m132577a(z2);
        this.f147768n.m132113a(this.f147767m.m132575a());
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20287Rj
    /* JADX INFO: renamed from: b */
    public synchronized void mo131260b() {
        ((C20978rn) this.f147762h).execute(new c());
    }

    /* JADX INFO: renamed from: c */
    synchronized boolean m132387c() {
        C20355Uc c20355Uc;
        c20355Uc = this.f147759e;
        return c20355Uc != null && c20355Uc.f146408l;
    }

    /* JADX INFO: renamed from: d */
    synchronized boolean m132388d() {
        C20262Qi c20262Qi;
        boolean z2;
        synchronized (this) {
            c20262Qi = this.f147758d;
            z2 = false;
        }
        return z2;
        if ((c20262Qi != null) && c20262Qi.m131054f().f148685t) {
            z2 = true;
        }
        return z2;
    }

    /* JADX INFO: renamed from: e */
    public Context m132389e() {
        return this.f147763i;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public TelephonyManager m132390f() {
        return this.f147755a;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: g */
    synchronized C19864Ak m132391g() {
        C20387Vj c20387VjM130046b;
        try {
            if (this.f147760f.m130856b() || this.f147760f.m130858d()) {
                C19864Ak c19864Ak = new C19864Ak(this.f147764j, this.f147765k, this.f147766l);
                C20387Vj c20387VjM130046b2 = c19864Ak.m130046b();
                if (c20387VjM130046b2 != null && c20387VjM130046b2.m131517p() == null && !this.f147760f.m130856b() && (c20387VjM130046b = this.f147760f.m130853a().m130046b()) != null) {
                    c19864Ak.m130046b().m131502a(c20387VjM130046b.m131517p());
                }
                this.f147760f.m130855a(c19864Ak);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f147760f.m130853a();
    }
}
