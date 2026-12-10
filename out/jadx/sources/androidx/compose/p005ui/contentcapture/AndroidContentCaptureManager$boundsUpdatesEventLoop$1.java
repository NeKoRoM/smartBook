package androidx.compose.p005ui.contentcapture;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.contentcapture.AndroidContentCaptureManager", m151441f = "AndroidContentCaptureManager.android.kt", m151442l = {186, 196}, m151443m = "boundsUpdatesEventLoop$ui_release")
final class AndroidContentCaptureManager$boundsUpdatesEventLoop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f26142l;

    /* JADX INFO: renamed from: m */
    Object f26143m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f26144n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ AndroidContentCaptureManager f26145o;

    /* JADX INFO: renamed from: p */
    int f26146p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidContentCaptureManager$boundsUpdatesEventLoop$1(AndroidContentCaptureManager androidContentCaptureManager, Continuation continuation) {
        super(continuation);
        this.f26145o = androidContentCaptureManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f26144n = obj;
        this.f26146p |= Integer.MIN_VALUE;
        return this.f26145o.m17046c(this);
    }
}
