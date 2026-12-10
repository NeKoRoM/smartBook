package com.kursx.smartbook.translation;

import com.mbridge.msdk.newreward.player.view.floatview.FloatWebTemplateView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.TranslationManager", m151441f = "TranslationManager.kt", m151442l = {219, FloatWebTemplateView.FLOAT_MINI_CARD}, m151443m = "translateWord")
final class TranslationManager$translateWord$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f120051l;

    /* JADX INFO: renamed from: m */
    Object f120052m;

    /* JADX INFO: renamed from: n */
    Object f120053n;

    /* JADX INFO: renamed from: o */
    Object f120054o;

    /* JADX INFO: renamed from: p */
    Object f120055p;

    /* JADX INFO: renamed from: q */
    Object f120056q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f120057r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ TranslationManager f120058s;

    /* JADX INFO: renamed from: t */
    int f120059t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslationManager$translateWord$1(TranslationManager translationManager, Continuation continuation) {
        super(continuation);
        this.f120058s = translationManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f120057r = obj;
        this.f120059t |= Integer.MIN_VALUE;
        return this.f120058s.m110117O(null, null, null, null, null, this);
    }
}
