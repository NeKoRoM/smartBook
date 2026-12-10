package com.kursx.smartbook;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.DeepLinkHandler", m151441f = "DeepLinkHandler.kt", m151442l = {50, 66}, m151443m = "processDeepLink")
final class DeepLinkHandler$processDeepLink$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f105394l;

    /* JADX INFO: renamed from: m */
    Object f105395m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f105396n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ DeepLinkHandler f105397o;

    /* JADX INFO: renamed from: p */
    int f105398p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeepLinkHandler$processDeepLink$1(DeepLinkHandler deepLinkHandler, Continuation continuation) {
        super(continuation);
        this.f105397o = deepLinkHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f105396n = obj;
        this.f105398p |= Integer.MIN_VALUE;
        return this.f105397o.m99915c(null, null, this);
    }
}
