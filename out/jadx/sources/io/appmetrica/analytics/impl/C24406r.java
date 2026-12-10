package io.appmetrica.analytics.impl;

import android.app.Activity;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C24406r {

    /* JADX INFO: renamed from: a */
    public final WeakHashMap f165612a = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public final boolean m145741a(Activity activity, EnumC24380q enumC24380q) {
        if (activity != null && this.f165612a.get(activity) == enumC24380q) {
            return false;
        }
        if (activity == null) {
            return true;
        }
        this.f165612a.put(activity, enumC24380q);
        return true;
    }
}
