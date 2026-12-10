package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fb */
/* JADX INFO: loaded from: classes2.dex */
public final class C24102fb {

    /* JADX INFO: renamed from: a */
    public final C24120g2 f164793a = new C24120g2();

    /* JADX INFO: renamed from: b */
    public final C24309n6 f164794b = new C24309n6();

    /* JADX INFO: renamed from: c */
    public C24533vm f164795c;

    /* JADX INFO: renamed from: d */
    public boolean f164796d;

    /* JADX INFO: renamed from: e */
    public boolean f164797e;

    /* JADX INFO: renamed from: a */
    public final synchronized void m145134a() {
        this.f164794b.f165373a.clear();
        this.f164796d = false;
        this.f164797e = false;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145135a(Context context, AppMetricaConfig appMetricaConfig, InterfaceC23728Qa interfaceC23728Qa) {
        if (this.f164797e) {
            return;
        }
        CollectionsKt.m151062G(this.f164794b.f165373a, new InterfaceC23390Ca[]{this.f164793a.m145159a(context, appMetricaConfig, interfaceC23728Qa)});
        this.f164797e = true;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m145136b() {
        if (this.f164796d) {
            return;
        }
        C24309n6 c24309n6 = this.f164794b;
        ArrayList arrayList = C24385q4.m145682i().f165558i.f165147a;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        c24309n6.f165373a.addAll(arrayList2);
        this.f164796d = true;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m145137c() {
        try {
            if (this.f164795c != null) {
                return;
            }
            C23695P1 c23695p1 = new C23695P1(this.f164794b);
            this.f164795c = new C24533vm(c23695p1);
            C24507um c24507um = new C24507um();
            c24507um.f165849a.add(c23695p1);
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null) {
                c24507um.f165849a.add(defaultUncaughtExceptionHandler);
            }
            Thread.setDefaultUncaughtExceptionHandler(c24507um);
        } catch (Throwable th) {
            throw th;
        }
    }
}
