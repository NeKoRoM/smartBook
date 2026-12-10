package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.tn */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0015"}, m150671d2 = {"Lcom/ironsource/tn;", "", "", "a", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "enabled", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "numOfSeconds", "Lcom/ironsource/g8;", "c", "Lcom/ironsource/g8;", "()Lcom/ironsource/g8;", "unit", "Lorg/json/JSONObject;", "features", "<init>", "(Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C14111tn {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final Boolean enabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final Integer numOfSeconds;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final EnumC13507g8 unit;

    public C14111tn(@NotNull JSONObject features) {
        Intrinsics.m151744j(features, "features");
        this.enabled = features.has("enabled") ? Boolean.valueOf(features.getBoolean("enabled")) : null;
        this.numOfSeconds = features.has("numOfSeconds") ? Integer.valueOf(features.getInt("numOfSeconds")) : null;
        this.unit = EnumC13507g8.Second;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getNumOfSeconds() {
        return this.numOfSeconds;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final EnumC13507g8 getUnit() {
        return this.unit;
    }
}
