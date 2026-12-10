package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.PreloadInfo;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Le */
/* JADX INFO: loaded from: classes7.dex */
public final class C23612Le {

    /* JADX INFO: renamed from: a */
    public final C23516He f163545a;

    public C23612Le(PreloadInfo preloadInfo, PublicLogger publicLogger, boolean z2) {
        if (preloadInfo != null) {
            if (TextUtils.isEmpty(preloadInfo.getTrackingId())) {
                publicLogger.error("Required field \"PreloadInfo.trackingId\" is empty!\nThis preload info will be skipped.", new Object[0]);
            } else {
                this.f163545a = new C23516He(preloadInfo.getTrackingId(), new JSONObject(preloadInfo.getAdditionalParams()), true, z2, EnumC23701P7.f163702c);
            }
        }
    }
}
