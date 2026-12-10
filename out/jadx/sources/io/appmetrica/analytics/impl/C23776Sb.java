package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Sb */
/* JADX INFO: loaded from: classes2.dex */
public final class C23776Sb implements InterfaceC24489u4 {
    @Override // io.appmetrica.analytics.impl.InterfaceC24489u4
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C23530I4 mo144033a(@NonNull Context context, @NonNull C24282m5 c24282m5, @NonNull C24068e4 c24068e4, @NonNull C23409D4 c23409d4) {
        C23602L4 c23602l4;
        C23554J4 c23554j4 = new C23554J4(c24068e4.f164638b);
        C23626M4 c23626m4 = new C23626M4();
        synchronized (c24282m5) {
            c23602l4 = (C23602L4) c24282m5.m145451a(c23554j4, c23409d4, c23626m4, c24282m5.f165296b);
        }
        return new C23530I4(context, c23602l4, c23409d4);
    }
}
