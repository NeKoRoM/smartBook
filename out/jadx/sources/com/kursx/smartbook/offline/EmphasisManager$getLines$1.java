package com.kursx.smartbook.offline;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.EmphasisManager", m151441f = "EmphasisManager.kt", m151442l = {210, 214, 238, 243, 245}, m151443m = "getLines")
final class EmphasisManager$getLines$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f111553l;

    /* JADX INFO: renamed from: m */
    Object f111554m;

    /* JADX INFO: renamed from: n */
    Object f111555n;

    /* JADX INFO: renamed from: o */
    Object f111556o;

    /* JADX INFO: renamed from: p */
    Object f111557p;

    /* JADX INFO: renamed from: q */
    Object f111558q;

    /* JADX INFO: renamed from: r */
    Object f111559r;

    /* JADX INFO: renamed from: s */
    Object f111560s;

    /* JADX INFO: renamed from: t */
    int f111561t;

    /* JADX INFO: renamed from: u */
    int f111562u;

    /* JADX INFO: renamed from: v */
    /* synthetic */ Object f111563v;

    /* JADX INFO: renamed from: w */
    final /* synthetic */ EmphasisManager f111564w;

    /* JADX INFO: renamed from: x */
    int f111565x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EmphasisManager$getLines$1(EmphasisManager emphasisManager, Continuation continuation) {
        super(continuation);
        this.f111564w = emphasisManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f111563v = obj;
        this.f111565x |= Integer.MIN_VALUE;
        return this.f111564w.m104209y(null, null, this);
    }
}
