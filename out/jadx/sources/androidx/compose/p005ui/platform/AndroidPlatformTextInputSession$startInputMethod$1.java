package androidx.compose.p005ui.platform;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession", m151441f = "AndroidPlatformTextInputSession.android.kt", m151442l = {IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY}, m151443m = "startInputMethod")
final class AndroidPlatformTextInputSession$startInputMethod$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f28940l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AndroidPlatformTextInputSession f28941m;

    /* JADX INFO: renamed from: n */
    int f28942n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidPlatformTextInputSession$startInputMethod$1(AndroidPlatformTextInputSession androidPlatformTextInputSession, Continuation continuation) {
        super(continuation);
        this.f28941m = androidPlatformTextInputSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f28940l = obj;
        this.f28942n |= Integer.MIN_VALUE;
        return this.f28941m.mo21100a(null, this);
    }
}
