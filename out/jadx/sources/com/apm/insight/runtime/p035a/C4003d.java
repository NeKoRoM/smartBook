package com.apm.insight.runtime.p035a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.apm.insight.C3915c;
import com.apm.insight.runtime.C4026p;
import com.applovin.sdk.AppLovinEventTypes;

/* JADX INFO: renamed from: com.apm.insight.runtime.a.d */
/* JADX INFO: loaded from: classes13.dex */
class C4003d {

    /* JADX INFO: renamed from: a */
    private int f52356a;

    /* JADX INFO: renamed from: com.apm.insight.runtime.a.d$a */
    /* JADX INFO: loaded from: classes14.dex */
    private class a extends BroadcastReceiver {
        private a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                    C4003d.this.f52356a = (int) ((intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, 0) * 100.0f) / intent.getIntExtra("scale", 100));
                }
            } catch (Throwable unused) {
            }
        }
    }

    C4003d(final Context context) {
        C4026p.m45415b().m45466a(new Runnable() { // from class: com.apm.insight.runtime.a.d.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C4003d.this.m45294a(context);
                } catch (Throwable th) {
                    C3915c.m44529a().m44537a("NPTH_CATCH", th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m45294a(Context context) {
        context.registerReceiver(new a(), new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    /* JADX INFO: renamed from: a */
    public int m45296a() {
        return this.f52356a;
    }
}
