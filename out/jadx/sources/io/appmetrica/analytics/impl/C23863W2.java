package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.W2 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23863W2 implements InterfaceC24530vj {

    /* JADX INFO: renamed from: a */
    public final ArrayList f163989a;

    /* JADX INFO: renamed from: b */
    public Intent f163990b;

    /* JADX INFO: renamed from: c */
    public final Context f163991c;

    /* JADX INFO: renamed from: d */
    public final C23579K5 f163992d;

    public C23863W2(@NonNull Context context, @NonNull ICommonExecutor iCommonExecutor) {
        this(context, iCommonExecutor, 0);
    }

    public C23863W2(Context context, ICommonExecutor iCommonExecutor, int i3) {
        this.f163989a = new ArrayList();
        this.f163990b = null;
        this.f163991c = context;
        this.f163992d = AbstractC23555J5.m144278a(new C23332A2(new C23839V2(this), iCommonExecutor));
    }

    /* JADX INFO: renamed from: a */
    public final Intent m144679a() {
        Intent intentRegisterReceiver;
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        C23579K5 c23579k5 = this.f163992d;
        Context context = this.f163991c;
        synchronized (c23579k5) {
            try {
                intentRegisterReceiver = context.registerReceiver(c23579k5.f163481a, intentFilter);
                try {
                    c23579k5.f163482b = true;
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                intentRegisterReceiver = null;
            }
        }
        return intentRegisterReceiver;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final synchronized Intent m144680a(@NonNull Consumer<Intent> consumer) {
        this.f163989a.add(consumer);
        return this.f163990b;
    }

    /* JADX INFO: renamed from: b */
    public final void m144681b() {
        this.f163990b = null;
        C23579K5 c23579k5 = this.f163992d;
        Context context = this.f163991c;
        synchronized (c23579k5) {
            if (c23579k5.f163482b) {
                try {
                    context.unregisterReceiver(c23579k5.f163481a);
                    c23579k5.f163482b = false;
                } catch (Throwable unused) {
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24530vj
    public final synchronized void onCreate() {
        Intent intentM144679a = m144679a();
        this.f163990b = intentM144679a;
        Iterator it = this.f163989a.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).consume(intentM144679a);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24530vj
    public final synchronized void onDestroy() {
        this.f163990b = null;
        m144681b();
        Iterator it = this.f163989a.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).consume(null);
        }
    }
}
