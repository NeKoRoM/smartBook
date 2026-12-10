package com.yandex.div.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div2.DivData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0007\u001a\u00020\u0001*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Lcom/yandex/div2/DivData;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivData;)J", "Lcom/yandex/div2/DivData$Companion;", "a", "(Lcom/yandex/div2/DivData$Companion;)J", "INVALID_STATE_ID", "div-data_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DivDataUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final long m124463a(DivData.Companion companion) {
        Intrinsics.m151744j(companion, "<this>");
        return -1L;
    }

    /* JADX INFO: renamed from: b */
    public static final long m124464b(DivData divData) {
        Intrinsics.m151744j(divData, "<this>");
        return divData.states.isEmpty() ? m124463a(DivData.INSTANCE) : ((DivData.State) divData.states.get(0)).stateId;
    }
}
