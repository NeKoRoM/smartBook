package com.kursx.smartbook.database.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl", m151441f = "KnownWordsRepository.kt", m151442l = {118}, m151443m = "insertOrAbort")
final class KnownWordsRepositoryImpl$insertOrAbort$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f107547l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ KnownWordsRepositoryImpl f107548m;

    /* JADX INFO: renamed from: n */
    int f107549n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsRepositoryImpl$insertOrAbort$1(KnownWordsRepositoryImpl knownWordsRepositoryImpl, Continuation continuation) {
        super(continuation);
        this.f107548m = knownWordsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107547l = obj;
        this.f107549n |= Integer.MIN_VALUE;
        return this.f107548m.mo101301m(null, null, this);
    }
}
