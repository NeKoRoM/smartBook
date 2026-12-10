package androidx.compose.foundation.text.input.internal;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt", m151441f = "AndroidTextInputSession.android.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT}, m151443m = "platformSpecificTextInputSession")
final class C0847x52e2384f extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f10641l;

    /* JADX INFO: renamed from: m */
    int f10642m;

    C0847x52e2384f(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10641l = obj;
        this.f10642m |= Integer.MIN_VALUE;
        return AndroidTextInputSession_androidKt.m7574d(null, null, null, null, null, null, null, null, null, this);
    }
}
