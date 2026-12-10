package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection", m151441f = "WindowInsetsConnection.android.kt", m151442l = {320, 346, 371}, m151443m = "fling-huYlsQE")
final class WindowInsetsNestedScrollConnection$fling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f7843l;

    /* JADX INFO: renamed from: m */
    Object f7844m;

    /* JADX INFO: renamed from: n */
    long f7845n;

    /* JADX INFO: renamed from: o */
    float f7846o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f7847p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ WindowInsetsNestedScrollConnection f7848q;

    /* JADX INFO: renamed from: r */
    int f7849r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WindowInsetsNestedScrollConnection$fling$1(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection, Continuation continuation) {
        super(continuation);
        this.f7848q = windowInsetsNestedScrollConnection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f7847p = obj;
        this.f7849r |= Integer.MIN_VALUE;
        return this.f7848q.m5569k(0L, 0.0f, false, this);
    }
}
