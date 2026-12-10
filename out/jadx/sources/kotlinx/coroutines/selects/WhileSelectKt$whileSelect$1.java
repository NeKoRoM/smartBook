package kotlinx.coroutines.selects;

import com.google.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "kotlinx.coroutines.selects.WhileSelectKt", m151441f = "WhileSelect.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER}, m151443m = "whileSelect")
final class WhileSelectKt$whileSelect$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f182425l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f182426m;

    /* JADX INFO: renamed from: n */
    int f182427n;

    WhileSelectKt$whileSelect$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f182426m = obj;
        this.f182427n |= Integer.MIN_VALUE;
        return WhileSelectKt.m159697a(null, this);
    }
}
