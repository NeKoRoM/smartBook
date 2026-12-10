package com.yandex.mobile.ads.impl;

import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ng */
/* JADX INFO: loaded from: classes2.dex */
public final class C22129ng {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ff1 f155900a = new ff1();

    /* JADX INFO: renamed from: a */
    public final boolean m139123a() {
        String strM136169a = this.f155900a.m136169a();
        if (strM136169a == null || !(StringsKt.m157980z(strM136169a, ":Metrica", false, 2, null) || StringsKt.m157980z(strM136169a, ":AppMetrica", false, 2, null))) {
            return false;
        }
        dl0.m135499d(new Object[0]);
        return true;
    }
}
