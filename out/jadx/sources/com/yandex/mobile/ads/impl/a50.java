package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v3 com.yandex.mobile.ads.impl.a50[], still in use, count: 1, list:
  (r10v3 com.yandex.mobile.ads.impl.a50[]) from 0x0053: INVOKE (r10v3 com.yandex.mobile.ads.impl.a50[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes8.dex */
public final class a50 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("AdPodSkipFeatureToggle"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("InterstitialPreloading"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("RewardedPreloading"),
    f149798c("FirstVideoPreloadingStrategyFeatureToggle"),
    f149799d("TestingNewAdapterFeatureToggle"),
    f149800e("FallbackForVideoFeatureToggle");


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f149802b;

    static {
        EnumEntriesKt.m151454a(a50VarArr);
    }

    private a50(String str) {
        super(str, i);
        this.f149802b = str;
    }

    public static a50 valueOf(String str) {
        return (a50) Enum.valueOf(a50.class, str);
    }

    public static a50[] values() {
        return (a50[]) f149801f.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m133833a() {
        return this.f149802b;
    }
}
