package androidx.compose.foundation.text.selection;

import com.google.android.gms.drive.MetadataChangeSet;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", m151441f = "SelectionGestures.kt", m151442l = {MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, 128}, m151443m = "touchSelection")
final class SelectionGesturesKt$touchSelection$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f11668l;

    /* JADX INFO: renamed from: m */
    Object f11669m;

    /* JADX INFO: renamed from: n */
    Object f11670n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f11671o;

    /* JADX INFO: renamed from: p */
    int f11672p;

    SelectionGesturesKt$touchSelection$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11671o = obj;
        this.f11672p |= Integer.MIN_VALUE;
        return SelectionGesturesKt.m8727o(null, null, null, this);
    }
}
