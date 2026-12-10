package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m151441f = "DragGestureDetector.kt", m151442l = {967}, m151443m = "drag-VnAYq1g")
@SourceDebugExtension
final class DragGestureDetectorKt$drag$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6562l;

    /* JADX INFO: renamed from: m */
    Object f6563m;

    /* JADX INFO: renamed from: n */
    Object f6564n;

    /* JADX INFO: renamed from: o */
    Object f6565o;

    /* JADX INFO: renamed from: p */
    Object f6566p;

    /* JADX INFO: renamed from: q */
    Object f6567q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f6568r;

    /* JADX INFO: renamed from: s */
    int f6569s;

    DragGestureDetectorKt$drag$2(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6568r = obj;
        this.f6569s |= Integer.MIN_VALUE;
        return DragGestureDetectorKt.m4592n(null, 0L, null, null, null, this);
    }
}
