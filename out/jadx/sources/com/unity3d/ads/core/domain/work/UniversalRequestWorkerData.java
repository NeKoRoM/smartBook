package com.unity3d.ads.core.domain.work;

import androidx.work.Data;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0006H\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/work/UniversalRequestWorkerData;", "", UniversalRequestWorkerData.KEY_UNIVERSAL_REQUEST_ID, "", "(Ljava/lang/String;)V", "invoke", "Landroidx/work/Data;", "Companion", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class UniversalRequestWorkerData {

    @NotNull
    public static final String KEY_UNIVERSAL_REQUEST_ID = "universalRequestId";

    @NotNull
    private final String universalRequestId;

    public UniversalRequestWorkerData(@NotNull String universalRequestId) {
        Intrinsics.m151744j(universalRequestId, "universalRequestId");
        this.universalRequestId = universalRequestId;
    }

    @NotNull
    public final Data invoke() throws Throwable {
        Data dataM41880a = new Data.Builder().m41884e(KEY_UNIVERSAL_REQUEST_ID, this.universalRequestId).m41880a();
        Intrinsics.m151743i(dataM41880a, "Builder()\n            .p…tId)\n            .build()");
        return dataM41880a;
    }
}
