package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Context;
import io.appmetrica.analytics.IReporter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.I5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C23531I5 {

    /* JADX INFO: renamed from: a */
    public final C24354p f163369a;

    /* JADX INFO: renamed from: b */
    public final IReporter f163370b;

    /* JADX INFO: renamed from: c */
    public Context f163371c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC24302n f163372d;

    public C23531I5(C24354p c24354p) {
        this(c24354p, 0);
    }

    public /* synthetic */ C23531I5(C24354p c24354p, int i3) {
        this(c24354p, AbstractC24226k1.m145354a());
    }

    public C23531I5(C24354p c24354p, IReporter iReporter) {
        this.f163369a = c24354p;
        this.f163370b = iReporter;
        this.f163372d = new InterfaceC24302n() { // from class: io.appmetrica.analytics.impl.go
            @Override // io.appmetrica.analytics.impl.InterfaceC24302n
            /* JADX INFO: renamed from: a */
            public final void mo144576a(Activity activity, EnumC24276m enumC24276m) {
                C23531I5.m144242a(this.f164927a, activity, enumC24276m);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static final void m144242a(C23531I5 c23531i5, Activity activity, EnumC24276m enumC24276m) {
        int iOrdinal = enumC24276m.ordinal();
        if (iOrdinal == 1) {
            c23531i5.f163370b.resumeSession();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            c23531i5.f163370b.pauseSession();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m144243a(Context context) {
        if (this.f163371c == null) {
            Context applicationContext = context.getApplicationContext();
            this.f163369a.m145647a(applicationContext);
            this.f163369a.m145648a(this.f163372d, EnumC24276m.RESUMED, EnumC24276m.PAUSED);
            this.f163371c = applicationContext;
        }
    }
}
