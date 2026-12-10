package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Zm */
/* JADX INFO: loaded from: classes6.dex */
public final class C23955Zm {

    /* JADX INFO: renamed from: c */
    public static final int[] f164326c = {0, 1, 2, 3};

    /* JADX INFO: renamed from: a */
    public final SparseArray f164327a = new SparseArray();

    /* JADX INFO: renamed from: b */
    public int f164328b = 0;

    public C23955Zm(int[] iArr) {
        for (int i3 : iArr) {
            this.f164327a.put(i3, new HashMap());
        }
    }
}
