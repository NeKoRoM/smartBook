package io.appmetrica.analytics.impl;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.M1 */
/* JADX INFO: loaded from: classes7.dex */
public final class C23623M1 {

    /* JADX INFO: renamed from: a */
    public final C24287ma f163552a = new C24287ma();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f163553b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f163554c = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public static int m144357a(Intent intent) {
        Uri data = intent.getData();
        if (data != null && data.getPath().equals("/client")) {
            try {
                return Integer.parseInt(data.getQueryParameter("pid"));
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m144358b(Intent intent) {
        if ("io.appmetrica.analytics.IAppMetricaService".equals(intent.getAction())) {
            return !(m144357a(intent) == Process.myPid());
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final int m144359a() {
        Collection collection = (Collection) this.f163552a.f165318a.get("io.appmetrica.analytics.IAppMetricaService");
        int i3 = 0;
        if (!AbstractC24168hn.m145266a(collection)) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (((Integer) it.next()).intValue() != Process.myPid()) {
                    i3++;
                }
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m144360a(Intent intent, int i3) {
    }

    /* JADX INFO: renamed from: a */
    public final void m144361a(Intent intent, int i3, int i4) {
    }

    /* JADX INFO: renamed from: a */
    public final void m144362a(Configuration configuration) {
    }

    /* JADX INFO: renamed from: a */
    public final void m144363a(@NonNull InterfaceC23599L1 interfaceC23599L1) {
        this.f163554c.put(interfaceC23599L1, new C23551J1(this));
    }

    /* JADX INFO: renamed from: b */
    public final void m144364b() {
    }

    /* JADX INFO: renamed from: b */
    public final void m144365b(@NonNull InterfaceC23599L1 interfaceC23599L1) {
        this.f163553b.put(interfaceC23599L1, new C23503H1(this));
    }

    /* JADX INFO: renamed from: c */
    public final void m144366c() {
    }

    /* JADX INFO: renamed from: c */
    public final void m144367c(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                this.f163552a.m145459a(action, Integer.valueOf(m144357a(intent)));
            }
            for (Map.Entry entry : this.f163553b.entrySet()) {
                if (((InterfaceC23575K1) entry.getValue()).mo144205a(intent)) {
                    ((InterfaceC23599L1) entry.getKey()).mo143969a(intent);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m144368c(@NonNull InterfaceC23599L1 interfaceC23599L1) {
        this.f163553b.put(interfaceC23599L1, new C23527I1(this));
    }

    /* JADX INFO: renamed from: d */
    public final void m144369d(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                this.f163552a.m145459a(action, Integer.valueOf(m144357a(intent)));
            }
            for (Map.Entry entry : this.f163553b.entrySet()) {
                if (((InterfaceC23575K1) entry.getValue()).mo144205a(intent)) {
                    ((InterfaceC23599L1) entry.getKey()).mo143969a(intent);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m144370e(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                C24287ma c24287ma = this.f163552a;
                Integer numValueOf = Integer.valueOf(m144357a(intent));
                Collection collection = (Collection) c24287ma.f165318a.get(action);
                if (collection != null && collection.remove(numValueOf)) {
                    if (collection.isEmpty() && c24287ma.f165319b) {
                        c24287ma.f165318a.remove(action);
                    }
                    new ArrayList(collection);
                }
            }
            for (Map.Entry entry : this.f163554c.entrySet()) {
                if (((InterfaceC23575K1) entry.getValue()).mo144205a(intent)) {
                    ((InterfaceC23599L1) entry.getKey()).mo143969a(intent);
                }
            }
        }
    }
}
