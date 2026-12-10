package com.yandex.mobile.ads.impl;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y7 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC22817y7 {
    /* JADX INFO: renamed from: a */
    public static qf2 m143099a(C22877z7 c22877z7, C21252a8 c21252a8) {
        if (d91.m135293a()) {
            return new qf2(c22877z7, c21252a8);
        }
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo140047a();

    /* JADX INFO: renamed from: a */
    public abstract void mo140048a(View view);

    /* JADX INFO: renamed from: a */
    public abstract void mo140049a(View view, u80 u80Var, @Nullable String str);

    /* JADX INFO: renamed from: b */
    public abstract void mo140051b();
}
