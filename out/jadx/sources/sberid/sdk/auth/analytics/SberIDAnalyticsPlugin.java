package sberid.sdk.auth.analytics;

import android.util.Log;
import com.json.C12918ad;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import ru.sberbank.mobile.clickstream.boundary.ISberbankAnalytics;
import ru.sberbank.mobile.clickstream.models.data.SberbankAnalyticsEvent;
import sberid.sdk.auth.p478di.ComponentHolder;
import sberid.sdk.auth.repo.DataSaver;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \r2\u00020\u0001:\u00012J\u001d\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u001b\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R$\u0010.\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00100¨\u00063"}, m150671d2 = {"Lsberid/sdk/auth/analytics/SberIDAnalyticsPlugin;", "", "Lkotlin/Function0;", "", "action", "i", "(Lkotlin/jvm/functions/Function0;)V", "", "", "kotlin.jvm.PlatformType", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/Map;", "g", "h", TtmlNode.TAG_P, "()V", "typeAuth", "o", "(Ljava/lang/String;)V", "errorMessage", "l", "Lsberid/sdk/auth/analytics/SberIDBlockReason;", "reason", C13832nb.f102296q, "(Lsberid/sdk/auth/analytics/SberIDBlockReason;)V", "Ljava/util/concurrent/Executor;", "a", "Ljava/util/concurrent/Executor;", "singleExecutor", "Lru/sberbank/mobile/clickstream/boundary/ISberbankAnalytics;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lru/sberbank/mobile/clickstream/boundary/ISberbankAnalytics;", "sberbankAnalytics", "Lsberid/sdk/auth/analytics/YandexMetricPlugin;", "c", "Lsberid/sdk/auth/analytics/YandexMetricPlugin;", "yandexMetricPlugin", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", HandleInvocationsFromAdViewer.KEY_OM_PARTNER, "e", "authApp", "<set-?>", "f", "j", "()Ljava/lang/String;", "logUid", "Lokhttp3/OkHttpClient;", "Lokhttp3/OkHttpClient;", "okHttpClient", "Companion", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class SberIDAnalyticsPlugin {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Executor singleExecutor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private ISberbankAnalytics sberbankAnalytics;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private YandexMetricPlugin yandexMetricPlugin;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String partnerName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String authApp;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private String logUid;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final OkHttpClient okHttpClient;

    /* JADX INFO: renamed from: g */
    private final Map m167308g() {
        DataSaver dataSaverM167325e;
        DataSaver dataSaverM167325e2;
        Pair pairM150704a = TuplesKt.m150704a("sdkVersion", "android_2.4.3");
        ComponentHolder.Companion companion = ComponentHolder.INSTANCE;
        ComponentHolder componentHolderM167326a = companion.m167326a();
        String channel = null;
        String clientID = (componentHolderM167326a == null || (dataSaverM167325e2 = componentHolderM167326a.get_dataSaver()) == null) ? null : dataSaverM167325e2.getClientID();
        if (clientID == null) {
            clientID = "";
        }
        Pair pairM150704a2 = TuplesKt.m150704a("clientId", clientID);
        Pair pairM150704a3 = TuplesKt.m150704a(HandleInvocationsFromAdViewer.KEY_OM_PARTNER, this.partnerName);
        Pair pairM150704a4 = TuplesKt.m150704a("logUid", this.logUid);
        Pair pairM150704a5 = TuplesKt.m150704a("authApp", this.authApp);
        ComponentHolder componentHolderM167326a2 = companion.m167326a();
        if (componentHolderM167326a2 != null && (dataSaverM167325e = componentHolderM167326a2.get_dataSaver()) != null) {
            channel = dataSaverM167325e.getChannel();
        }
        return MapsKt.m151210o(pairM150704a, pairM150704a2, pairM150704a3, pairM150704a4, pairM150704a5, TuplesKt.m150704a("channel", channel != null ? channel : ""));
    }

    /* JADX INFO: renamed from: h */
    private final Map m167309h() {
        DataSaver dataSaverM167325e;
        ComponentHolder componentHolderM167326a = ComponentHolder.INSTANCE.m167326a();
        return MapsKt.m151196g(TuplesKt.m150704a("personalView", (componentHolderM167326a == null || (dataSaverM167325e = componentHolderM167326a.get_dataSaver()) == null || !dataSaverM167325e.getIsPersonalization()) ? "0" : "1"));
    }

    /* JADX INFO: renamed from: i */
    private final void m167310i(final Function0 action) {
        this.singleExecutor.execute(new Runnable() { // from class: sberid.sdk.auth.analytics.SberIDAnalyticsPlugin$executeSafely$1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    action.invoke();
                } catch (Throwable th) {
                    Log.e("AnalyticsExecutionError", String.valueOf(th.getMessage()), th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final Map m167311k() {
        DataSaver dataSaverM167325e;
        Pair pairM150704a = TuplesKt.m150704a("apiKey", "da8570065d949a8a3ee551b99f31f7774909575e702289b2743fab0aad0ffe41");
        ComponentHolder componentHolderM167326a = ComponentHolder.INSTANCE.m167326a();
        String clientID = (componentHolderM167326a == null || (dataSaverM167325e = componentHolderM167326a.get_dataSaver()) == null) ? null : dataSaverM167325e.getClientID();
        if (clientID == null) {
            clientID = "";
        }
        Pair pairM150704a2 = TuplesKt.m150704a("sberId", clientID);
        Pair pairM150704a3 = TuplesKt.m150704a(C12918ad.f95385A, "MOBILE");
        Locale locale = Locale.getDefault();
        Intrinsics.m151743i(locale, "Locale.getDefault()");
        return MapsKt.m151210o(pairM150704a, pairM150704a2, pairM150704a3, TuplesKt.m150704a("systemLanguage", locale.getDisplayLanguage()));
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m167312m(SberIDAnalyticsPlugin sberIDAnalyticsPlugin, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        sberIDAnalyticsPlugin.m167314l(str);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getLogUid() {
        return this.logUid;
    }

    /* JADX INFO: renamed from: l */
    public final void m167314l(String errorMessage) {
        HashMap map = new HashMap();
        map.putAll(m167308g());
        map.putAll(m167309h());
        map.put("result", (errorMessage == null || StringsKt.m158041n0(errorMessage)) ? "success" : C14170v8.f.f104067e);
        if (errorMessage != null) {
            map.put("errorDescription", errorMessage);
        }
        final SberbankAnalyticsEvent sberbankAnalyticsEvent = new SberbankAnalyticsEvent("SberID Login Auth Result");
        sberbankAnalyticsEvent.m165836a(map);
        m167310i(new Function0<Unit>() { // from class: sberid.sdk.auth.analytics.SberIDAnalyticsPlugin$sberIDAuthResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168844invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168844invoke() {
                ISberbankAnalytics iSberbankAnalytics = this.f194527g.sberbankAnalytics;
                if (iSberbankAnalytics != null) {
                    iSberbankAnalytics.mo165598a(sberbankAnalyticsEvent);
                }
            }
        });
        YandexMetricPlugin yandexMetricPlugin = this.yandexMetricPlugin;
        if (yandexMetricPlugin != null) {
            yandexMetricPlugin.m167320b("SberID Login Auth Result", map);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m167315n(SberIDBlockReason reason) {
        DataSaver dataSaverM167325e;
        Intrinsics.m151744j(reason, "reason");
        Pair pairM150704a = TuplesKt.m150704a("reason", reason.getType());
        Pair pairM150704a2 = TuplesKt.m150704a("sdkVersion", "android_2.4.3");
        ComponentHolder componentHolderM167326a = ComponentHolder.INSTANCE.m167326a();
        String clientID = (componentHolderM167326a == null || (dataSaverM167325e = componentHolderM167326a.get_dataSaver()) == null) ? null : dataSaverM167325e.getClientID();
        if (clientID == null) {
            clientID = "";
        }
        Map mapO = MapsKt.m151210o(pairM150704a, pairM150704a2, TuplesKt.m150704a("clientId", clientID), TuplesKt.m150704a(HandleInvocationsFromAdViewer.KEY_OM_PARTNER, this.partnerName));
        final SberbankAnalyticsEvent sberbankAnalyticsEvent = new SberbankAnalyticsEvent("SberID Login Blocked");
        sberbankAnalyticsEvent.m165836a(mapO);
        m167310i(new Function0<Unit>() { // from class: sberid.sdk.auth.analytics.SberIDAnalyticsPlugin$sberIDButtonBlock$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168845invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168845invoke() {
                ISberbankAnalytics iSberbankAnalytics = this.f194529g.sberbankAnalytics;
                if (iSberbankAnalytics != null) {
                    iSberbankAnalytics.mo165598a(sberbankAnalyticsEvent);
                }
            }
        });
        YandexMetricPlugin yandexMetricPlugin = this.yandexMetricPlugin;
        if (yandexMetricPlugin != null) {
            yandexMetricPlugin.m167320b("SberID Login Blocked", mapO);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m167316o(String typeAuth) {
        Intrinsics.m151744j(typeAuth, "typeAuth");
        HashMap map = new HashMap();
        map.putAll(m167308g());
        map.putAll(m167309h());
        map.put("authType", typeAuth);
        final SberbankAnalyticsEvent sberbankAnalyticsEvent = new SberbankAnalyticsEvent("SberID Login Button Click");
        sberbankAnalyticsEvent.m165836a(map);
        m167310i(new Function0<Unit>() { // from class: sberid.sdk.auth.analytics.SberIDAnalyticsPlugin$sberIDButtonClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168846invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168846invoke() {
                ISberbankAnalytics iSberbankAnalytics = this.f194531g.sberbankAnalytics;
                if (iSberbankAnalytics != null) {
                    iSberbankAnalytics.mo165598a(sberbankAnalyticsEvent);
                }
            }
        });
        YandexMetricPlugin yandexMetricPlugin = this.yandexMetricPlugin;
        if (yandexMetricPlugin != null) {
            yandexMetricPlugin.m167320b("SberID Login Button Click", map);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m167317p() {
        HashMap map = new HashMap();
        map.putAll(m167308g());
        map.putAll(m167309h());
        final SberbankAnalyticsEvent sberbankAnalyticsEvent = new SberbankAnalyticsEvent("SberID Login Show");
        sberbankAnalyticsEvent.m165836a(map);
        m167310i(new Function0<Unit>() { // from class: sberid.sdk.auth.analytics.SberIDAnalyticsPlugin$sberIDButtonShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168847invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168847invoke() {
                ISberbankAnalytics iSberbankAnalytics = this.f194533g.sberbankAnalytics;
                if (iSberbankAnalytics != null) {
                    iSberbankAnalytics.mo165598a(sberbankAnalyticsEvent);
                }
            }
        });
        YandexMetricPlugin yandexMetricPlugin = this.yandexMetricPlugin;
        if (yandexMetricPlugin != null) {
            yandexMetricPlugin.m167320b("SberID Login Show", map);
        }
    }
}
