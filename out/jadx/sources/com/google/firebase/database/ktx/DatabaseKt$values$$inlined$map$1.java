package com.google.firebase.database.ktx;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.firebase.database.DataSnapshot;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\t"}, m150671d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 176)
@SourceDebugExtension
public final class DatabaseKt$values$$inlined$map$1 implements Flow<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Flow f90771b;

    /* JADX INFO: renamed from: com.google.firebase.database.ktx.DatabaseKt$values$$inlined$map$1$1 */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
    @SourceDebugExtension
    public static final class C120241 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f90772l;

        /* JADX INFO: renamed from: m */
        int f90773m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ DatabaseKt$values$$inlined$map$1 f90774n;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f90772l = obj;
            this.f90773m |= Integer.MIN_VALUE;
            return this.f90774n.collect(null, this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.database.ktx.DatabaseKt$values$$inlined$map$1$2 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
    @SourceDebugExtension
    public static final class C120252<T> implements FlowCollector {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FlowCollector f90775b;

        /* JADX INFO: renamed from: com.google.firebase.database.ktx.DatabaseKt$values$$inlined$map$1$2$1, reason: invalid class name */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
        @DebugMetadata(m151440c = "com.google.firebase.database.ktx.DatabaseKt$values$$inlined$map$1$2", m151441f = "Database.kt", m151442l = {223}, m151443m = "emit")
        @SourceDebugExtension
        public static final class AnonymousClass1 extends ContinuationImpl {

            /* JADX INFO: renamed from: l */
            /* synthetic */ Object f90776l;

            /* JADX INFO: renamed from: m */
            int f90777m;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f90776l = obj;
                this.f90777m |= Integer.MIN_VALUE;
                return C120252.this.emit(null, this);
            }
        }

        public C120252(FlowCollector flowCollector) {
            this.f90775b = flowCollector;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1;
            if (continuation instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) continuation;
                int i3 = anonymousClass1.f90777m;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.f90777m = i3 - Integer.MIN_VALUE;
                } else {
                    anonymousClass1 = new AnonymousClass1(continuation);
                }
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
            Object obj2 = anonymousClass1.f90776l;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = anonymousClass1.f90777m;
            if (i4 == 0) {
                ResultKt.m150695b(obj2);
                FlowCollector flowCollector = this.f90775b;
                Intrinsics.m151750p(4, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
                Object objM83680e = ((DataSnapshot) obj).m83680e(Object.class);
                anonymousClass1.f90777m = 1;
                if (flowCollector.emit(objM83680e, anonymousClass1) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj2);
            }
            return Unit.f175455a;
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.f90771b;
        Intrinsics.m151749o();
        Object objCollect = flow.collect(new C120252(flowCollector), continuation);
        return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
    }
}
