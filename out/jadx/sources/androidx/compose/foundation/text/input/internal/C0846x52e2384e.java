package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt", m151441f = "AndroidTextInputSession.android.kt", m151442l = {59}, m151443m = "platformSpecificTextInputSession")
final class C0846x52e2384e extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f10639l;

    /* JADX INFO: renamed from: m */
    int f10640m;

    C0846x52e2384e(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10639l = obj;
        this.f10640m |= Integer.MIN_VALUE;
        return AndroidTextInputSession_androidKt.m7575e(null, null, null, null, null, null, null, null, this);
    }
}
