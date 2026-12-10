package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v3 com.yandex.mobile.ads.impl.qc[], still in use, count: 1, list:
  (r10v3 com.yandex.mobile.ads.impl.qc[]) from 0x0059: INVOKE (r10v3 com.yandex.mobile.ads.impl.qc[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qc */
/* JADX INFO: loaded from: classes11.dex */
public final class EnumC22309qc {
    f157240c("ad_request"),
    f157241d("ad_attempt"),
    f157242e("ad_filled_request"),
    f157243f("ad_impression"),
    f157244g("ad_click"),
    f157245h("ad_reward");


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f157247b;

    static {
        EnumEntriesKt.m151454a(enumC22309qcArr);
    }

    private EnumC22309qc(String str) {
        super(str, i);
        this.f157247b = str;
    }

    public static EnumC22309qc valueOf(String str) {
        return (EnumC22309qc) Enum.valueOf(EnumC22309qc.class, str);
    }

    public static EnumC22309qc[] values() {
        return (EnumC22309qc[]) f157246i.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m140029a() {
        return this.f157247b;
    }
}
