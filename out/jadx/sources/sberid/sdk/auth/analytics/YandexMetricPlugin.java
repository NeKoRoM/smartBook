package sberid.sdk.auth.analytics;

import android.content.Context;
import android.util.Log;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.metrica.IReporter;
import com.yandex.metrica.ReporterConfig;
import com.yandex.metrica.YandexMetrica;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0013"}, m150671d2 = {"Lsberid/sdk/auth/analytics/YandexMetricPlugin;", "", "<init>", "()V", "Landroid/content/Context;", "appContext", "", "a", "(Landroid/content/Context;)V", "", C14170v8.h.f104181j0, "", "eventParam", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/util/Map;)V", "Lcom/yandex/metrica/IReporter;", "Lcom/yandex/metrica/IReporter;", "reporter", "Companion", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class YandexMetricPlugin {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private IReporter reporter;

    /* JADX INFO: renamed from: a */
    public final void m167319a(Context appContext) {
        Intrinsics.m151744j(appContext, "appContext");
        try {
            YandexMetrica.activateReporter(appContext, ReporterConfig.newConfigBuilder("c82c591c-c5df-46bf-b7ec-da1dfa3ed9f7").build());
        } catch (Exception e3) {
            Log.e("YandexMetricPlugin", "Start Analytics Engine Failed " + String.valueOf(e3.getMessage()), e3);
        }
        IReporter reporter = YandexMetrica.getReporter(appContext, "c82c591c-c5df-46bf-b7ec-da1dfa3ed9f7");
        Intrinsics.m151743i(reporter, "getReporter(appContext, …r.YANDEX_METRICA_API_KEY)");
        this.reporter = reporter;
    }

    /* JADX INFO: renamed from: b */
    public final void m167320b(String eventName, Map eventParam) {
        Intrinsics.m151744j(eventName, "eventName");
        Intrinsics.m151744j(eventParam, "eventParam");
        IReporter iReporter = this.reporter;
        if (iReporter == null) {
            Intrinsics.m151734B("reporter");
        }
        HashMap map = new HashMap();
        map.putAll(eventParam);
        Unit unit = Unit.f175455a;
        iReporter.reportEvent(eventName, map);
    }
}
