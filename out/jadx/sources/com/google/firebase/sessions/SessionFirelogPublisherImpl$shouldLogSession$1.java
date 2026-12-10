package com.google.firebase.sessions;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.google.firebase.sessions.SessionFirelogPublisherImpl", m151441f = "SessionFirelogPublisher.kt", m151442l = {94}, m151443m = "shouldLogSession")
final class SessionFirelogPublisherImpl$shouldLogSession$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f92236l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f92237m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SessionFirelogPublisherImpl f92238n;

    /* JADX INFO: renamed from: o */
    int f92239o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionFirelogPublisherImpl$shouldLogSession$1(SessionFirelogPublisherImpl sessionFirelogPublisherImpl, Continuation continuation) {
        super(continuation);
        this.f92238n = sessionFirelogPublisherImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f92237m = obj;
        this.f92239o |= Integer.MIN_VALUE;
        return this.f92238n.m86747i(this);
    }
}
