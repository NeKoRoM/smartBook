package com.yandex.mobile.ads.impl;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v3 com.yandex.mobile.ads.impl.tk1[], still in use, count: 1, list:
  (r6v3 com.yandex.mobile.ads.impl.tk1[]) from 0x0039: INVOKE (r6v3 com.yandex.mobile.ads.impl.tk1[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes7.dex */
public final class tk1 {
    f158826c("content"),
    f158827d(MBridgeConstans.DYNAMIC_VIEW_WX_APP),
    /* JADX INFO: Fake field, exist only in values array */
    EF31("image"),
    /* JADX INFO: Fake field, exist only in values array */
    EF41(NotificationCompat.CATEGORY_PROMO);


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f158829b;

    static {
        EnumEntriesKt.m151454a(tk1VarArr);
    }

    private tk1(String str) {
        super(str, i);
        this.f158829b = str;
    }

    public static tk1 valueOf(String str) {
        return (tk1) Enum.valueOf(tk1.class, str);
    }

    public static tk1[] values() {
        return (tk1[]) f158828e.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m141125a() {
        return this.f158829b;
    }
}
