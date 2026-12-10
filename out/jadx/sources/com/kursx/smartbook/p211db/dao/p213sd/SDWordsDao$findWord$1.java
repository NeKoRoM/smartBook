package com.kursx.smartbook.p211db.dao.p213sd;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.dao.sd.SDWordsDao", m151441f = "SDWordsDao.kt", m151442l = {42}, m151443m = "findWord")
final class SDWordsDao$findWord$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    int f107908l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107909m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SDWordsDao f107910n;

    /* JADX INFO: renamed from: o */
    int f107911o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SDWordsDao$findWord$1(SDWordsDao sDWordsDao, Continuation continuation) {
        super(continuation);
        this.f107910n = sDWordsDao;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107909m = obj;
        this.f107911o |= Integer.MIN_VALUE;
        return this.f107910n.mo101482i(null, 0, null, this);
    }
}
