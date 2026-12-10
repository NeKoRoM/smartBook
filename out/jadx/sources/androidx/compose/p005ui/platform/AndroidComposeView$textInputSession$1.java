package androidx.compose.p005ui.platform;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.platform.AndroidComposeView", m151441f = "AndroidComposeView.android.kt", m151442l = {592}, m151443m = "textInputSession")
final class AndroidComposeView$textInputSession$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f28814l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AndroidComposeView f28815m;

    /* JADX INFO: renamed from: n */
    int f28816n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidComposeView$textInputSession$1(AndroidComposeView androidComposeView, Continuation continuation) {
        super(continuation);
        this.f28815m = androidComposeView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f28814l = obj;
        this.f28816n |= Integer.MIN_VALUE;
        return this.f28815m.mo20695w(null, this);
    }
}
