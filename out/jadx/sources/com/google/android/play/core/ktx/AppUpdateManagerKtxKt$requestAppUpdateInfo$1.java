package com.google.android.play.core.ktx;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.google.android.play.core.ktx.AppUpdateManagerKtxKt", m151441f = "AppUpdateManagerKtx.kt", m151442l = {226}, m151443m = "requestAppUpdateInfo")
final class AppUpdateManagerKtxKt$requestAppUpdateInfo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f85641l;

    /* JADX INFO: renamed from: m */
    int f85642m;

    AppUpdateManagerKtxKt$requestAppUpdateInfo$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f85641l = obj;
        this.f85642m |= Integer.MIN_VALUE;
        return AppUpdateManagerKtxKt.m79010a(null, this);
    }
}
