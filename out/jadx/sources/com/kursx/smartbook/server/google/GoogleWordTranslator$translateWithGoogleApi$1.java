package com.kursx.smartbook.server.google;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.google.GoogleWordTranslator", m151441f = "GoogleWordTranslator.kt", m151442l = {99}, m151443m = "translateWithGoogleApi")
final class GoogleWordTranslator$translateWithGoogleApi$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f114829l;

    /* JADX INFO: renamed from: m */
    Object f114830m;

    /* JADX INFO: renamed from: n */
    Object f114831n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f114832o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ GoogleWordTranslator f114833p;

    /* JADX INFO: renamed from: q */
    int f114834q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GoogleWordTranslator$translateWithGoogleApi$1(GoogleWordTranslator googleWordTranslator, Continuation continuation) {
        super(continuation);
        this.f114833p = googleWordTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114832o = obj;
        this.f114834q |= Integer.MIN_VALUE;
        return this.f114833p.m106354i(null, null, this);
    }
}
