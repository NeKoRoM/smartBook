package com.yandex.mobile.ads.impl;

import android.util.LruCache;

/* JADX INFO: loaded from: classes.dex */
public final class l30 extends LruCache<i42<?>, f51> {
    public l30(int i3) {
        super(i3);
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z2, i42<?> i42Var, f51 f51Var, f51 f51Var2) {
        f51 f51Var3 = f51Var;
        if (f51Var3 != null) {
            f51Var3.mo136091a();
        }
    }
}
