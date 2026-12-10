package com.kursx.smartbook.cards;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.cards.WordSaver", m151441f = "WordSaver.kt", m151442l = {37, 45}, m151443m = "save")
final class WordSaver$save$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f106567l;

    /* JADX INFO: renamed from: m */
    Object f106568m;

    /* JADX INFO: renamed from: n */
    Object f106569n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f106570o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ WordSaver f106571p;

    /* JADX INFO: renamed from: q */
    int f106572q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordSaver$save$1(WordSaver wordSaver, Continuation continuation) {
        super(continuation);
        this.f106571p = wordSaver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f106570o = obj;
        this.f106572q |= Integer.MIN_VALUE;
        return this.f106571p.m100743a(null, null, null, null, null, 0, null, null, null, this);
    }
}
