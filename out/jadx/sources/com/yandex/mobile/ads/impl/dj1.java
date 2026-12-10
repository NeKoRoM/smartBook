package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class dj1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f151523a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Map<String, Object> f151524b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final C21576f f151525c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dj1$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C21482a {

        /* JADX INFO: renamed from: a */
        @JvmField
        @NotNull
        public static final String f151526a = StringsKt.m157972r("yandex");
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v39 com.yandex.mobile.ads.impl.dj1$b[], still in use, count: 1, list:
      (r3v39 com.yandex.mobile.ads.impl.dj1$b[]) from 0x037f: INVOKE (r3v39 com.yandex.mobile.ads.impl.dj1$b[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dj1$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class EnumC21483b {
        f151553c("ad_loading_result"),
        f151554d("ad_rendering_result"),
        f151555e("adapter_auto_refresh"),
        f151556f("adapter_invalid"),
        f151557g("adapter_request"),
        f151558h("adapter_response"),
        f151559i("adapter_bidder_token_request"),
        f151560j("adtune"),
        f151561k("ad_request"),
        f151562l("ad_response"),
        f151563m("vast_request"),
        f151564n("vast_response"),
        f151565o("vast_wrapper_request"),
        f151566p("vast_wrapper_response"),
        f151567q("video_ad_start"),
        f151568r("video_ad_complete"),
        f151569s("video_ad_player_error"),
        f151570t("vmap_request"),
        f151571u("vmap_response"),
        f151572v("rendering_start"),
        f151573w("dsp_rendering_start"),
        f151574x("impression_tracking_start"),
        f151575y("impression_tracking_success"),
        f151576z("impression_tracking_failure"),
        f151527A("forced_impression_tracking_failure"),
        f151528B("adapter_action"),
        f151529C("click"),
        f151530D(CampaignEx.JSON_NATIVE_VIDEO_CLOSE),
        f151531E("feedback"),
        f151532F("deeplink"),
        f151533G("show_social_actions"),
        f151534H("bound_assets"),
        f151535I("rendered_assets"),
        f151536J("rebind"),
        f151537K("binding_failure"),
        f151538L("expected_view_missing"),
        f151539M("returned_to_app"),
        f151540N("reward"),
        f151541O("video_ad_rendering_result"),
        f151542P("multibanner_event"),
        f151543Q("ad_view_size_info"),
        f151544R("dsp_impression_tracking_start"),
        f151545S("dsp_impression_tracking_success"),
        f151546T("dsp_impression_tracking_failure"),
        f151547U("dsp_forced_impression_tracking_failure"),
        f151548V("log"),
        f151549W("open_bidding_token_generation_result"),
        f151550X("sdk_configuration_success"),
        f151551Y("sdk_configuration_failure");


        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f151577b;

        static {
            EnumEntriesKt.m151454a(enumC21483bArr);
        }

        private EnumC21483b(String str) {
            super(str, i);
            this.f151577b = str;
        }

        public static EnumC21483b valueOf(String str) {
            return (EnumC21483b) Enum.valueOf(EnumC21483b.class, str);
        }

        public static EnumC21483b[] values() {
            return (EnumC21483b[]) f151552Z.clone();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m135479a() {
            return this.f151577b;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v3 com.yandex.mobile.ads.impl.dj1$c[], still in use, count: 1, list:
      (r6v3 com.yandex.mobile.ads.impl.dj1$c[]) from 0x003b: INVOKE (r6v3 com.yandex.mobile.ads.impl.dj1$c[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dj1$c */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class EnumC21484c {
        f151578c("success"),
        f151579d("error"),
        f151580e("no_ads"),
        /* JADX INFO: Fake field, exist only in values array */
        EF43("filtered");


        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f151582b;

        static {
            EnumEntriesKt.m151454a(enumC21484cArr);
        }

        private EnumC21484c(String str) {
            super(str, i);
            this.f151582b = str;
        }

        public static EnumC21484c valueOf(String str) {
            return (EnumC21484c) Enum.valueOf(EnumC21484c.class, str);
        }

        public static EnumC21484c[] values() {
            return (EnumC21484c[]) f151581f.clone();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m135480a() {
            return this.f151582b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dj1(@NotNull EnumC21483b reportType, @NotNull Map<String, ? extends Object> reportData, @Nullable C21576f c21576f) {
        this(reportType.m135479a(), (Map<String, Object>) MapsKt.m151205F(reportData), c21576f);
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(reportData, "reportData");
    }

    public dj1(@NotNull String eventName, @NotNull Map<String, Object> data, @Nullable C21576f c21576f) {
        Intrinsics.m151744j(eventName, "eventName");
        Intrinsics.m151744j(data, "data");
        this.f151523a = eventName;
        this.f151524b = data;
        this.f151525c = c21576f;
        data.put("sdk_version", "7.6.0");
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C21576f m135476a() {
        return this.f151525c;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Map<String, Object> m135477b() {
        return this.f151524b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m135478c() {
        return this.f151523a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dj1)) {
            return false;
        }
        dj1 dj1Var = (dj1) obj;
        return Intrinsics.m151739e(this.f151523a, dj1Var.f151523a) && Intrinsics.m151739e(this.f151524b, dj1Var.f151524b) && Intrinsics.m151739e(this.f151525c, dj1Var.f151525c);
    }

    public final int hashCode() {
        int iHashCode = (this.f151524b.hashCode() + (this.f151523a.hashCode() * 31)) * 31;
        C21576f c21576f = this.f151525c;
        return iHashCode + (c21576f == null ? 0 : c21576f.hashCode());
    }

    @NotNull
    public final String toString() {
        return "Report(eventName=" + this.f151523a + ", data=" + this.f151524b + ", abExperiments=" + this.f151525c + ")";
    }
}
