package com.kursx.smartbook.server.text;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.text.TranslateTextUseCase", m151441f = "TranslateTextUseCase.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS, 75}, m151443m = "translate")
final class TranslateTextUseCase$translate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f115029l;

    /* JADX INFO: renamed from: m */
    Object f115030m;

    /* JADX INFO: renamed from: n */
    Object f115031n;

    /* JADX INFO: renamed from: o */
    Object f115032o;

    /* JADX INFO: renamed from: p */
    Object f115033p;

    /* JADX INFO: renamed from: q */
    boolean f115034q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f115035r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ TranslateTextUseCase f115036s;

    /* JADX INFO: renamed from: t */
    int f115037t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslateTextUseCase$translate$1(TranslateTextUseCase translateTextUseCase, Continuation continuation) {
        super(continuation);
        this.f115036s = translateTextUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f115035r = obj;
        this.f115037t |= Integer.MIN_VALUE;
        return this.f115036s.mo106015b(null, null, null, null, this);
    }
}
