package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 com.yandex.mobile.ads.impl.x51[], still in use, count: 1, list:
  (r1v1 com.yandex.mobile.ads.impl.x51[]) from 0x000f: INVOKE (r1v1 com.yandex.mobile.ads.impl.x51[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
public final class x51 {
    FIRST_VIDEO_PRELOADING_STRATEGY;


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f160779b;

    static {
        EnumEntriesKt.m151454a(x51VarArr);
    }

    private x51() {
        super("FIRST_VIDEO_PRELOADING_STRATEGY", 0);
        this.f160779b = "first_video_preloading_strategy";
    }

    public static x51 valueOf(String str) {
        return (x51) Enum.valueOf(x51.class, str);
    }

    public static x51[] values() {
        return (x51[]) f160778d.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m142663a() {
        return this.f160779b;
    }
}
