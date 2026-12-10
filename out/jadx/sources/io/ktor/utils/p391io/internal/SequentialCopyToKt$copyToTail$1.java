package io.ktor.utils.p391io.internal;

import com.json.C13864o6;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.internal.SequentialCopyToKt", m151441f = "SequentialCopyTo.kt", m151442l = {C13864o6.f102389f, 66}, m151443m = "copyToTail")
final class SequentialCopyToKt$copyToTail$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170227l;

    /* JADX INFO: renamed from: m */
    Object f170228m;

    /* JADX INFO: renamed from: n */
    int f170229n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f170230o;

    /* JADX INFO: renamed from: p */
    int f170231p;

    SequentialCopyToKt$copyToTail$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170230o = obj;
        this.f170231p |= Integer.MIN_VALUE;
        return SequentialCopyToKt.m149115c(null, null, 0L, this);
    }
}
