package com.google.android.play.core.ktx;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.google.android.play.core.ktx.ReviewManagerKtxKt", m151441f = "ReviewManagerKtx.kt", m151442l = {23}, m151443m = "requestReview")
final class ReviewManagerKtxKt$requestReview$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f85667l;

    /* JADX INFO: renamed from: m */
    int f85668m;

    ReviewManagerKtxKt$requestReview$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f85667l = obj;
        this.f85668m |= Integer.MIN_VALUE;
        return ReviewManagerKtxKt.m79018a(null, this);
    }
}
