package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nn */
/* JADX INFO: loaded from: classes9.dex */
public final class C24326nn implements InterfaceC24352on {
    @Override // io.appmetrica.analytics.impl.InterfaceC24352on
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24300mn mo143960a(@Nullable List<C24300mn> list) {
        LinkedList linkedList = new LinkedList();
        boolean z2 = true;
        for (C24300mn c24300mn : list) {
            if (!c24300mn.f165360a) {
                linkedList.add(c24300mn.f165361b);
                z2 = false;
            }
        }
        return z2 ? new C24300mn(this, true, "") : new C24300mn(this, false, TextUtils.join(", ", linkedList));
    }
}
