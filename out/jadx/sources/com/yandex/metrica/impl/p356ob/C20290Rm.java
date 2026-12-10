package com.yandex.metrica.impl.p356ob;

import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rm */
/* JADX INFO: loaded from: classes14.dex */
public final class C20290Rm {
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m131262a() {
        String string = UUID.randomUUID().toString();
        Intrinsics.m151743i(string, "UUID.randomUUID().toString()");
        String strJ = StringsKt.m157963J(string, "-", "", false, 4, null);
        Locale locale = Locale.US;
        Intrinsics.m151743i(locale, "Locale.US");
        if (strJ == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = strJ.toLowerCase(locale);
        Intrinsics.m151743i(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }
}
