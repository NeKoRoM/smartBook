package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.TimePickerKt", m151441f = "TimePicker.kt", m151442l = {894, 897}, m151443m = "onTap-rOwcSBo")
final class TimePickerKt$onTap$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f21713l;

    /* JADX INFO: renamed from: m */
    boolean f21714m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f21715n;

    /* JADX INFO: renamed from: o */
    int f21716o;

    TimePickerKt$onTap$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f21715n = obj;
        this.f21716o |= Integer.MIN_VALUE;
        return TimePickerKt.m13271o0(null, 0.0f, 0.0f, 0.0f, false, 0L, this);
    }
}
