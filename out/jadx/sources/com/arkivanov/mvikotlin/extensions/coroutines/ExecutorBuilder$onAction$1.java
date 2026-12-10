package com.arkivanov.mvikotlin.extensions.coroutines;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\n\u001a\u00020\t\"\n\b\u0000\u0010\u0000\u0018\u0001*\u00028\u0002\"\b\b\u0001\u0010\u0002*\u00020\u0001\"\b\b\u0002\u0010\u0003*\u00020\u0001\"\b\b\u0003\u0010\u0004*\u00020\u0001\"\b\b\u0004\u0010\u0005*\u00020\u0001\"\b\b\u0005\u0010\u0006*\u00020\u0001*\u001a\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00050\u00072\u0006\u0010\b\u001a\u00028\u0002H\n¢\u0006\u0004\b\n\u0010\u000b"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Intent", "Action", "State", "Message", "Label", "Lcom/arkivanov/mvikotlin/extensions/coroutines/CoroutineExecutorScope;", "action", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/mvikotlin/extensions/coroutines/CoroutineExecutorScope;Ljava/lang/Object;)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 9, 0})
@SourceDebugExtension
public final class ExecutorBuilder$onAction$1 extends Lambda implements Function2<CoroutineExecutorScope<Object, Object, Object, Object>, Object, Boolean> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function2 f61925g;

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(CoroutineExecutorScope coroutineExecutorScope, Object action) {
        boolean z2;
        Intrinsics.m151744j(coroutineExecutorScope, "$this$null");
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151750p(3, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        if (action instanceof Object) {
            this.f61925g.invoke(coroutineExecutorScope, action);
            z2 = true;
        } else {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }
}
