package com.arkivanov.decompose.router.children;

import com.arkivanov.decompose.Cancellation;
import com.arkivanov.decompose.Relay;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J#\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/SimpleNavigation;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/router/children/NavigationSource;", "Lkotlin/Function1;", "", "observer", "Lcom/arkivanov/decompose/Cancellation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function1;)Lcom/arkivanov/decompose/Cancellation;", "Lcom/arkivanov/decompose/Relay;", "a", "Lcom/arkivanov/decompose/Relay;", "relay", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class SimpleNavigation<T> implements NavigationSource<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Relay relay;

    @Override // com.arkivanov.decompose.router.children.NavigationSource
    /* JADX INFO: renamed from: b */
    public Cancellation mo54938b(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        return this.relay.m54632d(observer);
    }
}
