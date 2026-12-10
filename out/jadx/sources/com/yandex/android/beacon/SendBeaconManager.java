package com.yandex.android.beacon;

import android.content.Context;
import android.net.Uri;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.annotations.PublicApi;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@PublicApi
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconManager;", "", "Landroid/content/Context;", "context", "Lcom/yandex/android/beacon/SendBeaconConfiguration;", "configuration", "<init>", "(Landroid/content/Context;Lcom/yandex/android/beacon/SendBeaconConfiguration;)V", "Landroid/net/Uri;", "url", "", "", "headers", "Lorg/json/JSONObject;", "payload", "", "a", "(Landroid/net/Uri;Ljava/util/Map;Lorg/json/JSONObject;)V", "Lcom/yandex/android/beacon/SendBeaconWorkerImpl;", "Lcom/yandex/android/beacon/SendBeaconWorkerImpl;", "sendBeaconWorker", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SendBeaconManager {

    /* JADX INFO: renamed from: b */
    private static final Companion f131559b = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SendBeaconWorkerImpl sendBeaconWorker;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconManager$Companion;", "", "()V", "TRY_IMMEDIATELY", "", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public SendBeaconManager(Context context, SendBeaconConfiguration configuration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(configuration, "configuration");
        this.sendBeaconWorker = new SendBeaconWorkerImpl(context, configuration);
    }

    /* JADX INFO: renamed from: a */
    public final void m119894a(Uri url, Map headers, JSONObject payload) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(headers, "headers");
        this.sendBeaconWorker.m119916i(url, headers, payload, true);
    }
}
