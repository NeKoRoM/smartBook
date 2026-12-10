package com.kursx.smartbook.server.google;

import com.json.C13864o6;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.google.GoogleWordTranslator", m151441f = "GoogleWordTranslator.kt", m151442l = {C13864o6.f102389f, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY, 76}, m151443m = "translate")
final class GoogleWordTranslator$translate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f114817l;

    /* JADX INFO: renamed from: m */
    Object f114818m;

    /* JADX INFO: renamed from: n */
    Object f114819n;

    /* JADX INFO: renamed from: o */
    Object f114820o;

    /* JADX INFO: renamed from: p */
    Object f114821p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f114822q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ GoogleWordTranslator f114823r;

    /* JADX INFO: renamed from: s */
    int f114824s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GoogleWordTranslator$translate$1(GoogleWordTranslator googleWordTranslator, Continuation continuation) {
        super(continuation);
        this.f114823r = googleWordTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114822q = obj;
        this.f114824s |= Integer.MIN_VALUE;
        return this.f114823r.mo106015b(null, null, null, null, this);
    }
}
