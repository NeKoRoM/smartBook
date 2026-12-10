package androidx.work;

import com.google.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "androidx.work.OperationKt", m151441f = "Operation.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "await")
@SourceDebugExtension
final class OperationKt$await$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f48742l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f48743m;

    /* JADX INFO: renamed from: n */
    int f48744n;

    OperationKt$await$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48743m = obj;
        this.f48744n |= Integer.MIN_VALUE;
        return OperationKt.m41926a(null, this);
    }
}
