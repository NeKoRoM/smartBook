package com.kursx.smartbook.database.repository;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl", m151441f = "KnownWordsRepository.kt", m151442l = {IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 142, 143}, m151443m = "directions")
final class KnownWordsRepositoryImpl$directions$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107538l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107539m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ KnownWordsRepositoryImpl f107540n;

    /* JADX INFO: renamed from: o */
    int f107541o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsRepositoryImpl$directions$1(KnownWordsRepositoryImpl knownWordsRepositoryImpl, Continuation continuation) {
        super(continuation);
        this.f107540n = knownWordsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107539m = obj;
        this.f107541o |= Integer.MIN_VALUE;
        return this.f107540n.mo101290b(this);
    }
}
