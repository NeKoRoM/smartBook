package com.arkivanov.mvikotlin.core.utils.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a-\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", "value", "", "a", "(Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;Ljava/lang/Object;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;)Ljava/lang/Object;", "mvikotlin_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AtomicExtKt {
    /* JADX INFO: renamed from: a */
    public static final void m55265a(AtomicRef atomicRef, Object value) {
        Intrinsics.m151744j(atomicRef, "<this>");
        Intrinsics.m151744j(value, "value");
        if (atomicRef.compareAndSet(null, value)) {
            return;
        }
        throw new IllegalStateException(("Value is already initialized: " + atomicRef).toString());
    }

    /* JADX INFO: renamed from: b */
    public static final Object m55266b(AtomicRef atomicRef) {
        Intrinsics.m151744j(atomicRef, "<this>");
        Object value = atomicRef.getValue();
        if (value != null) {
            return value;
        }
        throw new IllegalArgumentException("Value was not initialized");
    }
}
