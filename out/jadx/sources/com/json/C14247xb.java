package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.xb */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/xb;", "", "", C14170v8.h.f104159W, "c", "", "a", "(Ljava/lang/String;)Ljava/lang/Boolean;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/Integer;", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", "experimentsJson", "<init>", "(Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14247xb {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final JSONObject experimentsJson;

    public C14247xb(@Nullable JSONObject jSONObject) {
        this.experimentsJson = jSONObject;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Boolean m98930a(@NotNull String key) {
        Intrinsics.m151744j(key, "key");
        JSONObject jSONObject = this.experimentsJson;
        Object objOpt = jSONObject != null ? jSONObject.opt(key) : null;
        if (objOpt instanceof Boolean) {
            return (Boolean) objOpt;
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Integer m98931b(@NotNull String key) {
        Intrinsics.m151744j(key, "key");
        JSONObject jSONObject = this.experimentsJson;
        Object objOpt = jSONObject != null ? jSONObject.opt(key) : null;
        if (objOpt instanceof Integer) {
            return (Integer) objOpt;
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m98932c(@NotNull String key) {
        Intrinsics.m151744j(key, "key");
        JSONObject jSONObject = this.experimentsJson;
        Object objOpt = jSONObject != null ? jSONObject.opt(key) : null;
        if (objOpt instanceof String) {
            return (String) objOpt;
        }
        return null;
    }
}
