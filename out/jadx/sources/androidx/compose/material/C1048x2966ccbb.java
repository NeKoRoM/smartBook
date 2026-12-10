package androidx.compose.material;

import com.google.android.gms.drive.MetadataChangeSet;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.material.DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.DragGestureDetectorCopyKt", m151441f = "DragGestureDetectorCopy.kt", m151442l = {MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, 162}, m151443m = "awaitHorizontalPointerSlopOrCancellation-gDDlDlE")
final class C1048x2966ccbb extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f12991l;

    /* JADX INFO: renamed from: m */
    Object f12992m;

    /* JADX INFO: renamed from: n */
    Object f12993n;

    /* JADX INFO: renamed from: o */
    Object f12994o;

    /* JADX INFO: renamed from: p */
    float f12995p;

    /* JADX INFO: renamed from: q */
    float f12996q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f12997r;

    /* JADX INFO: renamed from: s */
    int f12998s;

    C1048x2966ccbb(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12997r = obj;
        this.f12998s |= Integer.MIN_VALUE;
        return DragGestureDetectorCopyKt.m9536a(null, 0L, 0, null, this);
    }
}
