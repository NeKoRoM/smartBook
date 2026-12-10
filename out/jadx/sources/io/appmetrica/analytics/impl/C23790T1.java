package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.T1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C23790T1 implements InterfaceC24302n {

    /* JADX INFO: renamed from: a */
    public final ArrayList f163855a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public volatile C24622z7 f163856b = null;

    /* JADX INFO: renamed from: a */
    public final synchronized ArrayList m144575a() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.f163855a);
        this.f163855a.clear();
        return arrayList;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24302n
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo144576a(@NonNull Activity activity, @NonNull EnumC24276m enumC24276m) {
        Intent intent = (Intent) SystemServiceUtils.accessSystemServiceSafely(activity, "getting intent", "activity", new C23742R1());
        String dataString = intent == null ? null : intent.getDataString();
        if (TextUtils.isEmpty(dataString)) {
            return;
        }
        C23766S1 c23766s1 = new C23766S1(dataString);
        synchronized (this) {
            try {
                C24622z7 c24622z7 = this.f163856b;
                if (c24622z7 == null) {
                    this.f163855a.add(c23766s1);
                } else {
                    ((C24546w9) C24385q4.m145682i().f165552c.m145160a()).f165900b.post(new RunnableC23719Q1(c23766s1, c24622z7));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m144577a(@NonNull C24622z7 c24622z7) {
        ArrayList arrayListM144575a;
        synchronized (this) {
            this.f163856b = c24622z7;
            arrayListM144575a = m144575a();
        }
        Iterator it = arrayListM144575a.iterator();
        while (it.hasNext()) {
            ((InterfaceC24524vd) it.next()).consume(c24622z7);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m144578b() {
        C24385q4.m145682i().f165554e.m145648a(this, EnumC24276m.CREATED);
    }

    /* JADX INFO: renamed from: c */
    public final void m144579c() {
        C24385q4.m145682i().f165554e.m145650b(this, EnumC24276m.CREATED);
    }
}
