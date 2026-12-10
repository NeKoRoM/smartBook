package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d3 */
/* JADX INFO: loaded from: classes9.dex */
public class C20580d3 implements InterfaceC19971F2 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final List<InterfaceC20340Tm<Context, Intent, Void>> f147165a;

    /* JADX INFO: renamed from: b */
    private boolean f147166b;

    /* JADX INFO: renamed from: c */
    private boolean f147167c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final Context f147168d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20739j0 f147169e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d3$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a implements InterfaceC20315Sm<Context, Intent> {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20315Sm
        /* JADX INFO: renamed from: a */
        public void mo130629a(Context context, Intent intent) {
            C20580d3.m131914a(C20580d3.this, context, intent);
        }
    }

    public C20580d3(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(context, interfaceExecutorC21005sn, new C20739j0.a());
    }

    @VisibleForTesting
    C20580d3(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C20739j0.a aVar) {
        this.f147165a = new ArrayList();
        this.f147166b = false;
        this.f147167c = false;
        this.f147168d = context;
        this.f147169e = aVar.m132293a(new C20923pm(new a(), interfaceExecutorC21005sn));
    }

    /* JADX INFO: renamed from: a */
    static void m131914a(C20580d3 c20580d3, Context context, Intent intent) {
        synchronized (c20580d3) {
            Iterator<InterfaceC20340Tm<Context, Intent, Void>> it = c20580d3.f147165a.iterator();
            while (it.hasNext()) {
                it.next().mo130154a(context, intent);
            }
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19971F2
    /* JADX INFO: renamed from: a */
    public synchronized void mo130194a() {
        this.f147167c = true;
        if (!this.f147165a.isEmpty()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
            this.f147169e.m132291a(this.f147168d, intentFilter);
            this.f147166b = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m131915a(@NonNull InterfaceC20340Tm<Context, Intent, Void> interfaceC20340Tm) {
        this.f147165a.add(interfaceC20340Tm);
        if (this.f147167c && !this.f147166b) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
            this.f147169e.m132291a(this.f147168d, intentFilter);
            this.f147166b = true;
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19971F2
    /* JADX INFO: renamed from: b */
    public synchronized void mo130196b() {
        this.f147167c = false;
        if (this.f147166b) {
            this.f147169e.m132292a(this.f147168d);
            this.f147166b = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m131916b(@NonNull InterfaceC20340Tm<Context, Intent, Void> interfaceC20340Tm) {
        this.f147165a.remove(interfaceC20340Tm);
        if (this.f147165a.isEmpty() && this.f147166b) {
            this.f147169e.m132292a(this.f147168d);
            this.f147166b = false;
        }
    }
}
