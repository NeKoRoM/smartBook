package com.kursx.smartbook.p211db.repository;

import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.ReadingTimeRepositoryImpl", m151441f = "ReadingTimeRepositoryImpl.kt", m151442l = {184, PsExtractor.AUDIO_STREAM, InterfaceC13347c3.c.b.INSTANCE_LOAD}, m151443m = "writeTime")
final class ReadingTimeRepositoryImpl$writeTime$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f108072l;

    /* JADX INFO: renamed from: m */
    Object f108073m;

    /* JADX INFO: renamed from: n */
    int f108074n;

    /* JADX INFO: renamed from: o */
    int f108075o;

    /* JADX INFO: renamed from: p */
    int f108076p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f108077q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ReadingTimeRepositoryImpl f108078r;

    /* JADX INFO: renamed from: s */
    int f108079s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeRepositoryImpl$writeTime$1(ReadingTimeRepositoryImpl readingTimeRepositoryImpl, Continuation continuation) {
        super(continuation);
        this.f108078r = readingTimeRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108077q = obj;
        this.f108079s |= Integer.MIN_VALUE;
        return this.f108078r.mo101615u(0, 0, null, this);
    }
}
