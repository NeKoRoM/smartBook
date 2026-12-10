package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.bq */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fB\u0011\b\u0016\u0012\u0006\u0010 \u001a\u00020\u0000¢\u0006\u0004\b\u001e\u0010!J\b\u0010\u0003\u001a\u00020\u0002H\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\fR\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\""}, m150671d2 = {"Lcom/ironsource/bq;", "", "Lcom/ironsource/jq;", "g", "a", "Lcom/ironsource/jq;", "sdkInitResponse", "Lcom/ironsource/cr;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/ironsource/cr;", "legacyInitResponse", "Lcom/ironsource/d4;", "()Lcom/ironsource/d4;", "applicationGeneralSettings", "Lcom/ironsource/yk;", "e", "()Lcom/ironsource/yk;", "loggerSettings", "Lcom/ironsource/w3;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/ironsource/w3;", "crashReporterSettings", "Lcom/ironsource/xb;", "c", "()Lcom/ironsource/xb;", C13672kq.f100974d, "Lcom/ironsource/cr$a;", "f", "()Lcom/ironsource/cr$a;", "responseOrigin", "<init>", "(Lcom/ironsource/jq;)V", "sdkConfig", "(Lcom/ironsource/bq;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public class C13334bq {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13635jq sdkInitResponse;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C13334bq(@NotNull C13334bq sdkConfig) {
        this(sdkConfig.sdkInitResponse);
        Intrinsics.m151744j(sdkConfig, "sdkConfig");
    }

    public C13334bq(@NotNull C13635jq sdkInitResponse) {
        Intrinsics.m151744j(sdkInitResponse, "sdkInitResponse");
        this.sdkInitResponse = sdkInitResponse;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ApplicationGeneralSettings m93763a() {
        return this.sdkInitResponse.getConfigurations().getApplicationConfigurations().getGeneralSettings();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C14202w3 m93764b() {
        return this.sdkInitResponse.getConfigurations().getApplicationConfigurations().getCrashReporter();
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C14247xb m93765c() {
        return this.sdkInitResponse.getExperiments();
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final C13371cr m93766d() {
        return this.sdkInitResponse.getFullResponse();
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final C14293yk m93767e() {
        return this.sdkInitResponse.getConfigurations().getApplicationConfigurations().getLogger();
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final C13371cr.a m93768f() {
        C13371cr.a aVarM94107h = this.sdkInitResponse.getFullResponse().m94107h();
        Intrinsics.m151743i(aVarM94107h, "sdkInitResponse.fullResponse.origin");
        return aVarM94107h;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    protected final C13635jq getSdkInitResponse() {
        return this.sdkInitResponse;
    }
}
