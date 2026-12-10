package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v4 com.yandex.mobile.ads.impl.xo0[], still in use, count: 1, list:
  (r2v4 com.yandex.mobile.ads.impl.xo0[]) from 0x0098: INVOKE (r2v4 com.yandex.mobile.ads.impl.xo0[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class xo0 {
    f161015c("com.yandex.mobile.ads.AUTOMATIC_SDK_INITIALIZATION"),
    f161016d("com.yandex.mobile.ads.AGE_RESTRICTED_USER"),
    f161017e("com.yandex.mobile.ads.ENABLE_LOGGING"),
    f161018f("com.yandex.mobile.ads.AD_HOST"),
    f161019g("com.yandex.mobile.ads.APPMETRICA_EASY_INTEGRATION_ENABLED");


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f161021b;

    static {
        EnumEntriesKt.m151454a(xo0VarArr);
    }

    private xo0(String str) {
        super(str, i);
        this.f161021b = str;
    }

    public static xo0 valueOf(String str) {
        return (xo0) Enum.valueOf(xo0.class, str);
    }

    public static xo0[] values() {
        return (xo0[]) f161020h.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m142808a() {
        return this.f161021b;
    }
}
