package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v3 com.yandex.mobile.ads.impl.oy[], still in use, count: 1, list:
  (r4v3 com.yandex.mobile.ads.impl.oy[]) from 0x002f: INVOKE (r4v3 com.yandex.mobile.ads.impl.oy[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.oy */
/* JADX INFO: loaded from: classes11.dex */
public final class EnumC22216oy {
    f156524c("ad"),
    f156525d("pack_shot"),
    f156526e("close_dialog");


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f156528b;

    static {
        EnumEntriesKt.m151454a(enumC22216oyArr);
    }

    private EnumC22216oy(String str) {
        super(str, i);
        this.f156528b = str;
    }

    public static EnumC22216oy valueOf(String str) {
        return (EnumC22216oy) Enum.valueOf(EnumC22216oy.class, str);
    }

    public static EnumC22216oy[] values() {
        return (EnumC22216oy[]) f156527f.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m139718a() {
        return this.f156528b;
    }
}
