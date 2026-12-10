package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.s3 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\t\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0003\u0010\u0019¨\u0006\u001f"}, m150671d2 = {"Lcom/ironsource/s3;", "", "Lcom/ironsource/yk;", "a", "Lcom/ironsource/yk;", "e", "()Lcom/ironsource/yk;", "logger", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", C14128u3.f103864g, "Lcom/ironsource/w3;", "c", "Lcom/ironsource/w3;", "()Lcom/ironsource/w3;", C14128u3.f103865h, "Lcom/ironsource/d4;", "Lcom/ironsource/d4;", "()Lcom/ironsource/d4;", "generalSettings", "Lcom/ironsource/q3;", "Lcom/ironsource/q3;", "()Lcom/ironsource/q3;", "auctionSettings", "Lorg/json/JSONObject;", "applicationConfigurations", "<init>", "(Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14009s3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C14293yk logger;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean integration;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final C14202w3 crashReporter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final ApplicationGeneralSettings generalSettings;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final C13935q3 auctionSettings;

    public C14009s3(@NotNull JSONObject applicationConfigurations) {
        Intrinsics.m151744j(applicationConfigurations, "applicationConfigurations");
        JSONObject jSONObjectOptJSONObject = applicationConfigurations.optJSONObject(C14128u3.f103858a);
        this.logger = new C14293yk(jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject);
        this.integration = applicationConfigurations.optBoolean(C14128u3.f103864g, false);
        JSONObject jSONObjectOptJSONObject2 = applicationConfigurations.optJSONObject(C14128u3.f103865h);
        this.crashReporter = new C14202w3(jSONObjectOptJSONObject2 == null ? new JSONObject() : jSONObjectOptJSONObject2);
        JSONObject jSONObjectOptJSONObject3 = applicationConfigurations.optJSONObject("settings");
        this.generalSettings = new ApplicationGeneralSettings(jSONObjectOptJSONObject3 == null ? new JSONObject() : jSONObjectOptJSONObject3);
        JSONObject jSONObjectOptJSONObject4 = applicationConfigurations.optJSONObject(C14128u3.f103863f);
        this.auctionSettings = new C13935q3(jSONObjectOptJSONObject4 == null ? new JSONObject() : jSONObjectOptJSONObject4);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C13935q3 getAuctionSettings() {
        return this.auctionSettings;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C14202w3 getCrashReporter() {
        return this.crashReporter;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ApplicationGeneralSettings getGeneralSettings() {
        return this.generalSettings;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIntegration() {
        return this.integration;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C14293yk getLogger() {
        return this.logger;
    }
}
