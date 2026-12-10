package androidx.view;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "androidx.activity.FullyDrawnReporterKt", m151441f = "FullyDrawnReporter.kt", m151442l = {185}, m151443m = "reportWhenComplete")
@SourceDebugExtension
final class FullyDrawnReporterKt$reportWhenComplete$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f1424l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f1425m;

    /* JADX INFO: renamed from: n */
    int f1426n;

    FullyDrawnReporterKt$reportWhenComplete$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f1425m = obj;
        this.f1426n |= Integer.MIN_VALUE;
        return FullyDrawnReporterKt.m287a(null, null, this);
    }
}
