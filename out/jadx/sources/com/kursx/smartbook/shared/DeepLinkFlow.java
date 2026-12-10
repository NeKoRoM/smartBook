package com.kursx.smartbook.shared;

import android.content.Intent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: loaded from: classes.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00118\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DeepLinkFlow;", "", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "Landroid/content/Intent;", "intent", "", "c", "(Landroid/content/Intent;)V", "a", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_inputIntentChannel", "Lkotlinx/coroutines/flow/SharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "()Lkotlinx/coroutines/flow/SharedFlow;", "inputIntent", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DeepLinkFlow {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableSharedFlow _inputIntentChannel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SharedFlow inputIntent;

    public DeepLinkFlow(CoroutineScope applicationScope) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        this.applicationScope = applicationScope;
        MutableSharedFlow mutableSharedFlowM159283b = SharedFlowKt.m159283b(0, 0, null, 7, null);
        this._inputIntentChannel = mutableSharedFlowM159283b;
        this.inputIntent = FlowKt.m159097b(mutableSharedFlowM159283b);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SharedFlow getInputIntent() {
        return this.inputIntent;
    }

    /* JADX INFO: renamed from: c */
    public final void m108215c(Intent intent) {
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new DeepLinkFlow$processInputIntent$1(this, intent, null), 3, null);
    }
}
