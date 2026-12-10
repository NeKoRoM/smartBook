package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 com.yandex.mobile.ads.impl.ly[], still in use, count: 1, list:
  (r1v1 com.yandex.mobile.ads.impl.ly[]) from 0x000f: INVOKE (r1v1 com.yandex.mobile.ads.impl.ly[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ly */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC22028ly {
    AD_POD;


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f155271b;

    static {
        EnumEntriesKt.m151454a(enumC22028lyArr);
    }

    private EnumC22028ly() {
        super("AD_POD", 0);
        this.f155271b = "ad_pod";
    }

    public static EnumC22028ly valueOf(String str) {
        return (EnumC22028ly) Enum.valueOf(EnumC22028ly.class, str);
    }

    public static EnumC22028ly[] values() {
        return (EnumC22028ly[]) f155270d.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m138680a() {
        return this.f155271b;
    }
}
