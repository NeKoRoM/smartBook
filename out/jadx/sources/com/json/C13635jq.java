package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.jq */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0003\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\t\u0010\u0019¨\u0006\u001d"}, m150671d2 = {"Lcom/ironsource/jq;", "", "Lcom/ironsource/cr;", "a", "Lcom/ironsource/cr;", "c", "()Lcom/ironsource/cr;", "fullResponse", "Lcom/ironsource/po;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/po;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/ironsource/po;", C13672kq.f100971a, "Lcom/ironsource/ro;", "Lcom/ironsource/ro;", "e", "()Lcom/ironsource/ro;", C13672kq.f100972b, "Lcom/ironsource/n8;", "Lcom/ironsource/n8;", "()Lcom/ironsource/n8;", "configurations", "Lcom/ironsource/xb;", "Lcom/ironsource/xb;", "()Lcom/ironsource/xb;", C13672kq.f100974d, "<init>", "(Lcom/ironsource/cr;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13635jq {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13371cr fullResponse;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13919po providerOrder;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final C13993ro providerSettings;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final C13829n8 configurations;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final C14247xb experiments;

    public C13635jq(@NotNull C13371cr fullResponse) {
        Intrinsics.m151744j(fullResponse, "fullResponse");
        this.fullResponse = fullResponse;
        JSONObject jSONObjectOptJSONObject = fullResponse.m94108i().optJSONObject(C13672kq.f100971a);
        this.providerOrder = new C13919po(jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject);
        JSONObject jSONObjectOptJSONObject2 = fullResponse.m94108i().optJSONObject(C13672kq.f100972b);
        this.providerSettings = new C13993ro(jSONObjectOptJSONObject2 == null ? new JSONObject() : jSONObjectOptJSONObject2);
        JSONObject jSONObjectOptJSONObject3 = fullResponse.m94108i().optJSONObject("configurations");
        this.configurations = new C13829n8(jSONObjectOptJSONObject3 == null ? new JSONObject() : jSONObjectOptJSONObject3);
        JSONObject jSONObjectOptJSONObject4 = fullResponse.m94108i().optJSONObject(C13672kq.f100974d);
        this.experiments = new C14247xb(jSONObjectOptJSONObject4 == null ? new JSONObject() : jSONObjectOptJSONObject4);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C13829n8 getConfigurations() {
        return this.configurations;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C14247xb getExperiments() {
        return this.experiments;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final C13371cr getFullResponse() {
        return this.fullResponse;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final C13919po getProviderOrder() {
        return this.providerOrder;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C13993ro getProviderSettings() {
        return this.providerSettings;
    }
}
