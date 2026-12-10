package com.kursx.smartbook.p211db.dao.p213sd;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.dao.sd.SDWordsDao", m151441f = "SDWordsDao.kt", m151442l = {105}, m151443m = "delete")
final class SDWordsDao$delete$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107904l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107905m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SDWordsDao f107906n;

    /* JADX INFO: renamed from: o */
    int f107907o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SDWordsDao$delete$1(SDWordsDao sDWordsDao, Continuation continuation) {
        super(continuation);
        this.f107906n = sDWordsDao;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107905m = obj;
        this.f107907o |= Integer.MIN_VALUE;
        return this.f107906n.mo101479e(null, this);
    }
}
