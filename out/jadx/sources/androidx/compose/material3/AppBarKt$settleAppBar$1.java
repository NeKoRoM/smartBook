package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.AppBarKt", m151441f = "AppBar.kt", m151442l = {2501, 2515}, m151443m = "settleAppBar")
final class AppBarKt$settleAppBar$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f16157l;

    /* JADX INFO: renamed from: m */
    Object f16158m;

    /* JADX INFO: renamed from: n */
    Object f16159n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f16160o;

    /* JADX INFO: renamed from: p */
    int f16161p;

    AppBarKt$settleAppBar$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f16160o = obj;
        this.f16161p |= Integer.MIN_VALUE;
        return AppBarKt.m10774C(null, 0.0f, null, null, this);
    }
}
