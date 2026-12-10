package androidx.constraintlayout.compose;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", "invoke"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
public final class ConstraintLayoutKt$ConstraintLayout$onHelpersChanged$1$1 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MutableState f31133g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ ConstraintSetForInlineDsl f31134h;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168290invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168290invoke() {
        MutableState mutableState = this.f31133g;
        mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
        this.f31134h.m24042l(true);
    }
}
