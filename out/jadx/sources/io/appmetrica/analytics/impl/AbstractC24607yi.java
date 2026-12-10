package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yi */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC24607yi implements InterfaceC24489u4 {
    @Override // io.appmetrica.analytics.impl.InterfaceC24489u4
    @NonNull
    /* JADX INFO: renamed from: a */
    public abstract /* synthetic */ InterfaceC24463t4 mo144033a(@NonNull Context context, @NonNull C24282m5 c24282m5, @NonNull C24068e4 c24068e4, @NonNull C23409D4 c23409d4);

    @NonNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC24463t4 m145977a(@NonNull C23937Z4 c23937z4, @NonNull C24282m5 c24282m5) {
        C23780Sf c23780Sf;
        synchronized (c24282m5) {
            c23780Sf = (C23780Sf) c24282m5.f165295a.get(c23937z4.toString());
        }
        return new C24581xi(c23780Sf);
    }
}
