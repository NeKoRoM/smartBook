package io.ktor.utils.p391io;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.utils.io.ConsumeEachKt", m151441f = "ConsumeEach.kt", m151442l = {46, 50, IronSourceConstants.SET_WATERFALL_CONFIGURATION}, m151443m = "consumeEachBufferRange")
final class ConsumeEachKt$consumeEachBufferRange$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170015l;

    /* JADX INFO: renamed from: m */
    Object f170016m;

    /* JADX INFO: renamed from: n */
    Object f170017n;

    /* JADX INFO: renamed from: o */
    Object f170018o;

    /* JADX INFO: renamed from: p */
    Object f170019p;

    /* JADX INFO: renamed from: q */
    Object f170020q;

    /* JADX INFO: renamed from: r */
    int f170021r;

    /* JADX INFO: renamed from: s */
    /* synthetic */ Object f170022s;

    /* JADX INFO: renamed from: t */
    int f170023t;

    ConsumeEachKt$consumeEachBufferRange$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170022s = obj;
        this.f170023t |= Integer.MIN_VALUE;
        return ConsumeEachKt.m148654a(null, null, this);
    }
}
