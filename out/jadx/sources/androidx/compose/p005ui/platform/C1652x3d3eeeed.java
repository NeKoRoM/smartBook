package androidx.compose.p005ui.platform;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat", m151441f = "AndroidComposeViewAccessibilityDelegateCompat.android.kt", m151442l = {2244, 2277}, m151443m = "boundsUpdatesEventLoop$ui_release")
final class C1652x3d3eeeed extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f28873l;

    /* JADX INFO: renamed from: m */
    Object f28874m;

    /* JADX INFO: renamed from: n */
    Object f28875n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f28876o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AndroidComposeViewAccessibilityDelegateCompat f28877p;

    /* JADX INFO: renamed from: q */
    int f28878q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1652x3d3eeeed(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, Continuation continuation) {
        super(continuation);
        this.f28877p = androidComposeViewAccessibilityDelegateCompat;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f28876o = obj;
        this.f28878q |= Integer.MIN_VALUE;
        return this.f28877p.m21001M(this);
    }
}
