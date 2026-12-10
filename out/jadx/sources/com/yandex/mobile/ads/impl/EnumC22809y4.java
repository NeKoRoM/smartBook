package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v13 com.yandex.mobile.ads.impl.y4[], still in use, count: 1, list:
  (r7v13 com.yandex.mobile.ads.impl.y4[]) from 0x0169: INVOKE (r7v13 com.yandex.mobile.ads.impl.y4[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y4 */
/* JADX INFO: loaded from: classes14.dex */
public final class EnumC22809y4 {
    f161256c("adapter_loading_duration"),
    f161257d("advertising_info_loading_duration"),
    f161258e("ad_loading_duration"),
    f161259f("ad_rendering_duration"),
    f161260g("autograb_loading_duration"),
    f161261h("bidding_data_loading_duration"),
    f161262i("identifiers_loading_duration"),
    f161263j("sdk_initialization_duration"),
    f161264k("ad_blocker_detecting_duration"),
    f161265l("sdk_configuration_loading_duration"),
    f161266m("resources_loading_duration"),
    f161267n("image_loading_duration"),
    f161268o("video_caching_duration"),
    f161269p("web_view_caching_duration"),
    f161270q("network_request_durations"),
    f161271r("vast_loading_durations"),
    f161272s("video_ad_rendering_duration"),
    f161273t("video_ad_prepare_duration"),
    f161274u("vmap_loading_duration"),
    f161275v("bidder_token_loading_duration"),
    f161276w("bidder_token_generation_duration");


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f161278b;

    static {
        EnumEntriesKt.m151454a(enumC22809y4Arr);
    }

    private EnumC22809y4(String str) {
        super(str, i);
        this.f161278b = str;
    }

    public static EnumC22809y4 valueOf(String str) {
        return (EnumC22809y4) Enum.valueOf(EnumC22809y4.class, str);
    }

    public static EnumC22809y4[] values() {
        return (EnumC22809y4[]) f161277x.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m143076a() {
        return this.f161278b;
    }
}
