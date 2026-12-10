package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v3 com.yandex.mobile.ads.impl.ot[], still in use, count: 1, list:
  (r8v3 com.yandex.mobile.ads.impl.ot[]) from 0x0049: INVOKE (r8v3 com.yandex.mobile.ads.impl.ot[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ot */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC22209ot {
    f156457c("cross_clicked"),
    f156458d("cross_timer_start"),
    f156459e("cross_timer_end"),
    f156460f("failed_to_create_download_manager"),
    /* JADX INFO: Fake field, exist only in values array */
    EF55("listener_is_null_on_loading_finished");


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f156462b;

    static {
        EnumEntriesKt.m151454a(enumC22209otArr);
    }

    private EnumC22209ot(String str) {
        super(str, i);
        this.f156462b = str;
    }

    public static EnumC22209ot valueOf(String str) {
        return (EnumC22209ot) Enum.valueOf(EnumC22209ot.class, str);
    }

    public static EnumC22209ot[] values() {
        return (EnumC22209ot[]) f156461g.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m139535a() {
        return this.f156462b;
    }
}
