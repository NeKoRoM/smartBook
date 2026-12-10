package com.json;

import android.content.Context;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.C13784p;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.server.HttpFunctions;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.zb */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002J*\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0016\u0010\u0013\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0018"}, m150671d2 = {"Lcom/ironsource/zb;", "Lcom/ironsource/en;", "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "dataSource", "impressionData", "", "a", "", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", C13971r2.f102796c, "", "revived", "Lcom/ironsource/m8;", "configurations", "reason", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "isExternalArmEventsEnabled", "Ljava/lang/String;", "externalArmEventsUrl", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14321zb implements InterfaceC13441en {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean isExternalArmEventsEnabled = true;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private String externalArmEventsUrl = C12917ac.f95384j;

    /* JADX INFO: renamed from: com.ironsource.zb$a */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, m150671d2 = {"com/ironsource/zb$a", "Lcom/ironsource/pd;", "", "requestSucceeded", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13908pd {
        a() {
        }

        @Override // com.json.InterfaceC13908pd
        /* JADX INFO: renamed from: a */
        public void mo97423a(boolean requestSucceeded) {
            if (requestSucceeded) {
                return;
            }
            IronLog.API.error("failed to send impression data");
        }
    }

    /* JADX INFO: renamed from: b */
    private final JSONObject m99138b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("deviceOS", "android");
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        if (applicationContext != null) {
            jSONObject.put("deviceType", IronSourceUtils.getDeviceType(applicationContext));
            IronSourceAdvId ironSourceAdvId = IronSourceUtils.getIronSourceAdvId(applicationContext);
            if (ironSourceAdvId != null) {
                jSONObject.put("advId", ironSourceAdvId.m97749c());
                jSONObject.put("advIdType", ironSourceAdvId.m97750d());
            }
        }
        String strM96656n = C13784p.m96581m().m96656n();
        if (strM96656n != null) {
            jSONObject.put(C14170v8.i.f104252g, strM96656n);
        }
        return jSONObject;
    }

    @Override // com.json.InterfaceC13441en
    /* JADX INFO: renamed from: a */
    public void mo94465a() {
    }

    /* JADX INFO: renamed from: a */
    public final void m99139a(@NotNull String dataSource, @NotNull JSONObject impressionData) {
        Intrinsics.m151744j(dataSource, "dataSource");
        Intrinsics.m151744j(impressionData, "impressionData");
        if (!this.isExternalArmEventsEnabled) {
            IronLog.INTERNAL.verbose("disabled from server");
            return;
        }
        try {
            JSONObject jSONObjectM99138b = m99138b();
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("externalMediationSource", dataSource);
            jSONObject.putOpt("externalMediationData", impressionData);
            jSONObject.putOpt("clientParams", jSONObjectM99138b);
            IronLog.API.info("impressionData: " + jSONObject);
            HttpFunctions.sendPostRequest(this.externalArmEventsUrl, jSONObject.toString(), new a());
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.API.error("exception " + e3.getMessage() + " sending impression data");
        }
    }

    @Override // com.json.InterfaceC13441en
    /* JADX INFO: renamed from: a */
    public void mo94466a(@Nullable List<IronSource.AD_UNIT> adUnits, boolean revived, @Nullable C13735m8 configurations) {
        if (configurations != null) {
            C14091t3 applicationConfigurations = configurations.getApplicationConfigurations();
            ApplicationGeneralSettings applicationGeneralSettingsM98356e = applicationConfigurations != null ? applicationConfigurations.m98356e() : null;
            Intrinsics.m151741g(applicationGeneralSettingsM98356e);
            this.isExternalArmEventsEnabled = applicationGeneralSettingsM98356e.getIsExternalArmEventsEnabled();
            this.externalArmEventsUrl = configurations.getApplicationConfigurations().m98356e().getExternalArmEventsUrl();
        }
    }

    @Override // com.json.InterfaceC13441en
    /* JADX INFO: renamed from: d */
    public void mo94467d(@Nullable String reason) {
    }
}
