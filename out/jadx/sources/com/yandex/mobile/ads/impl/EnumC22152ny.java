package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 com.yandex.mobile.ads.impl.ny[], still in use, count: 1, list:
  (r1v1 com.yandex.mobile.ads.impl.ny[]) from 0x000f: INVOKE (r1v1 com.yandex.mobile.ads.impl.ny[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ny */
/* JADX INFO: loaded from: classes5.dex */
public final class EnumC22152ny {
    DIV_KIT;


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f156056b;

    static {
        EnumEntriesKt.m151454a(enumC22152nyArr);
    }

    private EnumC22152ny() {
        super("DIV_KIT", 0);
        this.f156056b = "divkit";
    }

    public static EnumC22152ny valueOf(String str) {
        return (EnumC22152ny) Enum.valueOf(EnumC22152ny.class, str);
    }

    public static EnumC22152ny[] values() {
        return (EnumC22152ny[]) f156055d.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m139264a() {
        return this.f156056b;
    }
}
