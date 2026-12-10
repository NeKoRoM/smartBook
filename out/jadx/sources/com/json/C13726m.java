package com.json;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.ironsource.m */
/* JADX INFO: loaded from: classes5.dex */
public class C13726m implements InterfaceC13566hu {

    /* JADX INFO: renamed from: a */
    private WeakReference<Activity> f101190a;

    public C13726m(Activity activity) {
        this.f101190a = new WeakReference<>(activity);
    }

    @Override // com.json.InterfaceC13566hu
    /* JADX INFO: renamed from: a */
    public void mo95272a() {
        Activity activity = this.f101190a.get();
        if (activity != null) {
            activity.requestWindowFeature(1);
        }
    }
}
