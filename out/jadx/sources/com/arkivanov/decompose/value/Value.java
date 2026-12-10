package com.arkivanov.decompose.value;

import com.arkivanov.decompose.Cancellation;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lcom/arkivanov/decompose/value/Value;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "<init>", "()V", "Lkotlin/Function1;", "", "observer", "Lcom/arkivanov/decompose/Cancellation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function1;)Lcom/arkivanov/decompose/Cancellation;", "a", "()Ljava/lang/Object;", "value", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public abstract class Value<T> {
    /* JADX INFO: renamed from: a */
    public abstract Object mo55076a();

    /* JADX INFO: renamed from: b */
    public abstract Cancellation mo55077b(Function1 observer);
}
