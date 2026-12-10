package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r14v3 com.yandex.mobile.ads.impl.rx0[], still in use, count: 1, list:
  (r14v3 com.yandex.mobile.ads.impl.rx0[]) from 0x006a: INVOKE (r14v3 com.yandex.mobile.ads.impl.rx0[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes4.dex */
public final class rx0 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("advideocomplete"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("impressionTrackingStart"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("impressionTrackingSuccess"),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(CampaignEx.JSON_NATIVE_VIDEO_CLOSE),
    /* JADX INFO: Fake field, exist only in values array */
    EF6("open"),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("rewardedAdComplete"),
    /* JADX INFO: Fake field, exist only in values array */
    EF10("usecustomclose"),
    f158109d("");


    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C22412a f158108c;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f158111b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rx0$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C22412a {
        private C22412a() {
        }

        public /* synthetic */ C22412a(int i3) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public static rx0 m140575a(@Nullable String str) {
            for (rx0 rx0Var : rx0.values()) {
                if (Intrinsics.m151739e(rx0Var.m140574a(), str)) {
                    return rx0Var;
                }
            }
            return rx0.f158109d;
        }
    }

    static {
        EnumEntriesKt.m151454a(rx0VarArr);
        f158108c = new C22412a(0);
    }

    private rx0(String str) {
        super(str, i);
        this.f158111b = str;
    }

    public static rx0 valueOf(String str) {
        return (rx0) Enum.valueOf(rx0.class, str);
    }

    public static rx0[] values() {
        return (rx0[]) f158110e.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m140574a() {
        return this.f158111b;
    }
}
