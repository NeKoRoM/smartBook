package com.arkivanov.decompose.router.stack;

import com.arkivanov.decompose.Cancellation;
import com.arkivanov.decompose.Relay;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0082\u0001\u0010\u0011\u001a\u00020\u000f2-\u0010\u000b\u001a)\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u00062B\u0010\u0010\u001a>\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0016\u001a\u00020\u00152\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0004\u0012\u00020\u000f0\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Lcom/arkivanov/decompose/router/stack/DefaultStackNavigation;", "", "C", "Lcom/arkivanov/decompose/router/stack/StackNavigation;", "<init>", "()V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "stack", "transformer", "Lkotlin/Function2;", "newStack", "oldStack", "", "onComplete", "a", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Lcom/arkivanov/decompose/router/stack/StackNavigation$Event;", "observer", "Lcom/arkivanov/decompose/Cancellation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function1;)Lcom/arkivanov/decompose/Cancellation;", "Lcom/arkivanov/decompose/Relay;", "Lcom/arkivanov/decompose/Relay;", "relay", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class DefaultStackNavigation<C> implements StackNavigation<C> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Relay relay = new Relay();

    @Override // com.arkivanov.decompose.router.stack.StackNavigator
    /* JADX INFO: renamed from: a */
    public void mo55032a(Function1 transformer, Function2 onComplete) {
        Intrinsics.m151744j(transformer, "transformer");
        Intrinsics.m151744j(onComplete, "onComplete");
        this.relay.m54631b(new StackNavigation.Event(transformer, onComplete));
    }

    @Override // com.arkivanov.decompose.router.children.NavigationSource
    /* JADX INFO: renamed from: b */
    public Cancellation mo54938b(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        return this.relay.m54632d(observer);
    }
}
