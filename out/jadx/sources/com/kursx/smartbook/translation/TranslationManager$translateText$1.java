package com.kursx.smartbook.translation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.TranslationManager", m151441f = "TranslationManager.kt", m151442l = {151, 197}, m151443m = "translateText")
final class TranslationManager$translateText$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f120001l;

    /* JADX INFO: renamed from: m */
    Object f120002m;

    /* JADX INFO: renamed from: n */
    Object f120003n;

    /* JADX INFO: renamed from: o */
    Object f120004o;

    /* JADX INFO: renamed from: p */
    Object f120005p;

    /* JADX INFO: renamed from: q */
    Object f120006q;

    /* JADX INFO: renamed from: r */
    Object f120007r;

    /* JADX INFO: renamed from: s */
    boolean f120008s;

    /* JADX INFO: renamed from: t */
    /* synthetic */ Object f120009t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ TranslationManager f120010u;

    /* JADX INFO: renamed from: v */
    int f120011v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslationManager$translateText$1(TranslationManager translationManager, Continuation continuation) {
        super(continuation);
        this.f120010u = translationManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f120009t = obj;
        this.f120011v |= Integer.MIN_VALUE;
        return this.f120010u.m110145K(null, null, null, null, false, null, null, this);
    }
}
