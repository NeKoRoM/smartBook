package kotlinx.coroutines.flow;

import com.google.android.gms.drive.MetadataChangeSet;
import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, m150671d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 implements Flow<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Flow f181457b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function3 f181458c;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", m151441f = "Emitters.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, 117, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES}, m151443m = "collect")
    public static final class C251581 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f181459l;

        /* JADX INFO: renamed from: m */
        int f181460m;

        /* JADX INFO: renamed from: o */
        Object f181462o;

        /* JADX INFO: renamed from: p */
        Object f181463p;

        public C251581(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181459l = obj;
            this.f181460m |= Integer.MIN_VALUE;
            return FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1(Flow flow, Function3 function3) {
        this.f181457b = flow;
        this.f181458c = function3;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0087  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        C251581 c251581;
        FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
        ThrowingCollector throwingCollector;
        Function3 function3;
        SafeCollector safeCollector;
        Throwable th;
        SafeCollector safeCollector2;
        Object objInvoke;
        if (continuation instanceof C251581) {
            c251581 = (C251581) continuation;
            int i3 = c251581.f181460m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c251581.f181460m = i3 - Integer.MIN_VALUE;
            } else {
                c251581 = new C251581(continuation);
            }
        } else {
            c251581 = new C251581(continuation);
        }
        Object obj = c251581.f181459l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c251581.f181460m;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            try {
                Flow flow = this.f181457b;
                c251581.f181462o = this;
                c251581.f181463p = flowCollector;
                c251581.f181460m = 1;
                if (flow.collect(flowCollector, c251581) == objF) {
                    return objF;
                }
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = this;
                safeCollector = new SafeCollector(flowCollector, c251581.getContext());
                Function3 function4 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.f181458c;
                c251581.f181462o = safeCollector;
                c251581.f181463p = null;
                c251581.f181460m = 3;
                InlineMarker.m151732c(6);
                objInvoke = function4.invoke(safeCollector, null, c251581);
                InlineMarker.m151732c(7);
                if (objInvoke == objF) {
                    return objF;
                }
                safeCollector2 = safeCollector;
                safeCollector2.releaseIntercepted();
                return Unit.f175455a;
            } catch (Throwable th2) {
                th = th2;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = this;
                throwingCollector = new ThrowingCollector(th);
                function3 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.f181458c;
                c251581.f181462o = th;
                c251581.f181463p = null;
                c251581.f181460m = 2;
                if (FlowKt__EmittersKt.m159166c(throwingCollector, function3, th, c251581) == objF) {
                    return objF;
                }
                throw th;
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                Throwable th3 = (Throwable) c251581.f181462o;
                ResultKt.m150695b(obj);
                throw th3;
            }
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            safeCollector2 = (SafeCollector) c251581.f181462o;
            try {
                ResultKt.m150695b(obj);
                safeCollector2.releaseIntercepted();
                return Unit.f175455a;
            } catch (Throwable th4) {
                th = th4;
                safeCollector2.releaseIntercepted();
                throw th;
            }
        }
        flowCollector = (FlowCollector) c251581.f181463p;
        flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = (FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1) c251581.f181462o;
        try {
            ResultKt.m150695b(obj);
            safeCollector = new SafeCollector(flowCollector, c251581.getContext());
            try {
                Function3 function5 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.f181458c;
                c251581.f181462o = safeCollector;
                c251581.f181463p = null;
                c251581.f181460m = 3;
                InlineMarker.m151732c(6);
                objInvoke = function5.invoke(safeCollector, null, c251581);
                InlineMarker.m151732c(7);
                if (objInvoke == objF) {
                    return objF;
                }
                safeCollector2 = safeCollector;
                safeCollector2.releaseIntercepted();
                return Unit.f175455a;
            } catch (Throwable th5) {
                th = th5;
                safeCollector2 = safeCollector;
                safeCollector2.releaseIntercepted();
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            throwingCollector = new ThrowingCollector(th);
            function3 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.f181458c;
            c251581.f181462o = th;
            c251581.f181463p = null;
            c251581.f181460m = 2;
            if (FlowKt__EmittersKt.m159166c(throwingCollector, function3, th, c251581) == objF) {
                return objF;
            }
            throw th;
        }
    }
}
