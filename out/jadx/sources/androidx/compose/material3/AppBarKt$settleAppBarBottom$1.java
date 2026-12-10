package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.AppBarKt", m151441f = "AppBar.kt", m151442l = {1803, 1817}, m151443m = "settleAppBarBottom")
final class AppBarKt$settleAppBarBottom$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f16166l;

    /* JADX INFO: renamed from: m */
    Object f16167m;

    /* JADX INFO: renamed from: n */
    Object f16168n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f16169o;

    /* JADX INFO: renamed from: p */
    int f16170p;

    AppBarKt$settleAppBarBottom$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f16169o = obj;
        this.f16170p |= Integer.MIN_VALUE;
        return AppBarKt.m10775D(null, 0.0f, null, null, this);
    }
}
