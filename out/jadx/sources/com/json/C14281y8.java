package com.json;

import android.app.Activity;
import android.content.MutableContextWrapper;

/* JADX INFO: renamed from: com.ironsource.y8 */
/* JADX INFO: loaded from: classes2.dex */
public class C14281y8 {

    /* JADX INFO: renamed from: a */
    MutableContextWrapper f104676a;

    /* JADX INFO: renamed from: a */
    public Activity m99034a() {
        return (Activity) this.f104676a.getBaseContext();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m99035a(Activity activity) {
        try {
            if (this.f104676a == null) {
                this.f104676a = new MutableContextWrapper(activity);
            }
            this.f104676a.setBaseContext(activity);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m99036b() {
        this.f104676a = null;
    }
}
