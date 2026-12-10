package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v45 com.yandex.mobile.ads.impl.rd0[], still in use, count: 1, list:
  (r5v45 com.yandex.mobile.ads.impl.rd0[]) from 0x03da: INVOKE (r5v45 com.yandex.mobile.ads.impl.rd0[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
public final class rd0 {
    f157665c("x-aab-fetch-url"),
    f157667d("Ad-Width"),
    f157668e("Ad-Height"),
    f157669f("Ad-Type"),
    f157670g("Ad-Id"),
    f157671h("Ad-Info"),
    f157672i("Ad-ShowNotice"),
    f157673j("Ad-ClickTrackingUrls"),
    f157674k("Ad-CloseButtonDelay"),
    f157675l("Ad-ImpressionData"),
    f157676m("Ad-PreloadNativeVideo"),
    f157677n("Ad-PreloadImages"),
    f157678o("Ad-RenderTrackingUrls"),
    f157679p("Ad-Design"),
    f157680q("Ad-Language"),
    f157681r("Ad-Experiments"),
    f157682s("Ad-AbExperiments"),
    f157683t("Ad-Mediation"),
    f157684u("Ad-NoticeDelay"),
    /* JADX INFO: Fake field, exist only in values array */
    EF5("Ad-ClickThrough"),
    f157685v("Ad-ContentType"),
    f157686w("Ad-FalseClickUrl"),
    f157687x("Ad-FalseClickInterval"),
    f157688y("Ad-ServerLogId"),
    f157689z("Ad-PrefetchCount"),
    f157637A("Ad-RefreshPeriod"),
    f157638B("Ad-ReloadTimeout"),
    f157639C("Ad-RewardAmount"),
    f157640D("Ad-RewardDelay"),
    f157641E("Ad-RewardType"),
    f157642F("Ad-RewardUrl"),
    f157643G("Ad-EmptyInterval"),
    f157644H("Ad-Renderer"),
    f157645I("Ad-RotationEnabled"),
    f157646J("Ad-RawVastEnabled"),
    f157647K("Ad-ServerSideReward"),
    f157648L("Ad-SessionData"),
    f157649M("Ad-FeedSessionData"),
    f157650N("Ad-RenderAdIds"),
    f157651O("Ad-ImpressionAdIds"),
    f157652P("Ad-VisibilityPercent"),
    f157653Q("Ad-NonSkippableAdEnabled"),
    f157654R("Ad-AdTypeFormat"),
    f157655S("Ad-ProductType"),
    f157656T("Ad-Source"),
    /* JADX INFO: Fake field, exist only in values array */
    EF3(HttpHeaders.LOCATION),
    f157657U("User-Agent"),
    f157658V("encrypted-request"),
    f157659W("Ad-AnalyticsParameters"),
    f157660X("Ad-IncreasedAdSize"),
    f157661Y("Ad-ShouldInvalidateStartup"),
    f157662Z("Ad-DesignFormat"),
    f157663a0("Ad-NativeVideoPreloadingStrategy"),
    f157664b0("Ad-ServerSideClientIP");


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f157690b;

    static {
        EnumEntriesKt.m151454a(rd0VarArr);
    }

    private rd0(String str) {
        super(str, i);
        this.f157690b = str;
    }

    public static rd0 valueOf(String str) {
        return (rd0) Enum.valueOf(rd0.class, str);
    }

    public static rd0[] values() {
        return (rd0[]) f157666c0.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m140294a() {
        return this.f157690b;
    }
}
