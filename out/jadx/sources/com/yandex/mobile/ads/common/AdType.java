package com.yandex.mobile.ads.common;

import com.json.mediationsdk.C13775l;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v2 com.yandex.mobile.ads.common.AdType[], still in use, count: 1, list:
  (r12v2 com.yandex.mobile.ads.common.AdType[]) from 0x004d: INVOKE (r12v2 com.yandex.mobile.ads.common.AdType[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED]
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
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m150671d2 = {"Lcom/yandex/mobile/ads/common/AdType;", "", "UNKNOWN", C13775l.f101742a, "INTERSTITIAL", "REWARDED", "NATIVE", "APP_OPEN_AD", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class AdType {
    UNKNOWN,
    BANNER,
    INTERSTITIAL,
    REWARDED,
    NATIVE,
    APP_OPEN_AD;


    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ EnumEntries f149603c;

    static {
        f149603c = EnumEntriesKt.m151454a(adTypeArr);
    }

    private AdType() {
        super(str, i);
    }

    @NotNull
    public static EnumEntries<AdType> getEntries() {
        return f149603c;
    }

    public static AdType valueOf(String str) {
        return (AdType) Enum.valueOf(AdType.class, str);
    }

    public static AdType[] values() {
        return (AdType[]) f149602b.clone();
    }
}
