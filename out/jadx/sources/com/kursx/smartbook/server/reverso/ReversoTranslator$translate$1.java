package com.kursx.smartbook.server.reverso;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.reverso.ReversoTranslator", m151441f = "ReversoTranslator.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_DVBSUBS, 95}, m151443m = "translate")
final class ReversoTranslator$translate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f114960l;

    /* JADX INFO: renamed from: m */
    Object f114961m;

    /* JADX INFO: renamed from: n */
    Object f114962n;

    /* JADX INFO: renamed from: o */
    Object f114963o;

    /* JADX INFO: renamed from: p */
    Object f114964p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f114965q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ReversoTranslator f114966r;

    /* JADX INFO: renamed from: s */
    int f114967s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReversoTranslator$translate$1(ReversoTranslator reversoTranslator, Continuation continuation) {
        super(continuation);
        this.f114966r = reversoTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114965q = obj;
        this.f114967s |= Integer.MIN_VALUE;
        return this.f114966r.mo106015b(null, null, null, null, this);
    }
}
