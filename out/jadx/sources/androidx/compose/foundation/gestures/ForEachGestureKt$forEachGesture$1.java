package androidx.compose.foundation.gestures;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ForEachGestureKt", m151441f = "ForEachGesture.kt", m151442l = {48, IronSourceConstants.SET_META_DATA_AFTER_INIT, IronSourceConstants.REGISTER_TRIGGER_FAIL}, m151443m = "forEachGesture")
final class ForEachGestureKt$forEachGesture$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6734l;

    /* JADX INFO: renamed from: m */
    Object f6735m;

    /* JADX INFO: renamed from: n */
    Object f6736n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f6737o;

    /* JADX INFO: renamed from: p */
    int f6738p;

    ForEachGestureKt$forEachGesture$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6737o = obj;
        this.f6738p |= Integer.MIN_VALUE;
        return ForEachGestureKt.m4701e(null, null, this);
    }
}
