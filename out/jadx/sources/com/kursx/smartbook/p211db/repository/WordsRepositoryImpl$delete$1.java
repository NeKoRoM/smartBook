package com.kursx.smartbook.p211db.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.WordsRepositoryImpl", m151441f = "WordsRepository.kt", m151442l = {98, 99}, m151443m = "delete")
final class WordsRepositoryImpl$delete$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f108158l;

    /* JADX INFO: renamed from: m */
    Object f108159m;

    /* JADX INFO: renamed from: n */
    Object f108160n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f108161o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ WordsRepositoryImpl f108162p;

    /* JADX INFO: renamed from: q */
    int f108163q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsRepositoryImpl$delete$1(WordsRepositoryImpl wordsRepositoryImpl, Continuation continuation) {
        super(continuation);
        this.f108162p = wordsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108161o = obj;
        this.f108163q |= Integer.MIN_VALUE;
        return this.f108162p.mo101656e(null, this);
    }
}
