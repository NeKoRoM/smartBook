package com.kursx.smartbook.shared.extensions;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.extensions.KotlinExtensionsKt$awaitFirst$1", m151441f = "KotlinExtensions.kt", m151442l = {66}, m151443m = "invokeSuspend")
public final class KotlinExtensionsKt$awaitFirst$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f118148l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f118149m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f118150n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function3 f118151o;

    /* JADX INFO: renamed from: com.kursx.smartbook.shared.extensions.KotlinExtensionsKt$awaitFirst$1$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
    public static final class C156321<T> implements FlowCollector {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Function3 f118152b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ CoroutineScope f118153c;

        public C156321(Function3 function3, CoroutineScope coroutineScope) {
            this.f118152b = function3;
            this.f118153c = coroutineScope;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            KotlinExtensionsKt$awaitFirst$1$1$emit$1 kotlinExtensionsKt$awaitFirst$1$1$emit$1;
            C156321<T> c156321;
            if (continuation instanceof KotlinExtensionsKt$awaitFirst$1$1$emit$1) {
                kotlinExtensionsKt$awaitFirst$1$1$emit$1 = (KotlinExtensionsKt$awaitFirst$1$1$emit$1) continuation;
                int i3 = kotlinExtensionsKt$awaitFirst$1$1$emit$1.f118157o;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    kotlinExtensionsKt$awaitFirst$1$1$emit$1.f118157o = i3 - Integer.MIN_VALUE;
                } else {
                    kotlinExtensionsKt$awaitFirst$1$1$emit$1 = new KotlinExtensionsKt$awaitFirst$1$1$emit$1(this, continuation);
                }
            } else {
                kotlinExtensionsKt$awaitFirst$1$1$emit$1 = new KotlinExtensionsKt$awaitFirst$1$1$emit$1(this, continuation);
            }
            Object obj2 = kotlinExtensionsKt$awaitFirst$1$1$emit$1.f118155m;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = kotlinExtensionsKt$awaitFirst$1$1$emit$1.f118157o;
            if (i4 == 0) {
                ResultKt.m150695b(obj2);
                Function3 function3 = this.f118152b;
                CoroutineScope coroutineScope = this.f118153c;
                kotlinExtensionsKt$awaitFirst$1$1$emit$1.f118154l = this;
                kotlinExtensionsKt$awaitFirst$1$1$emit$1.f118157o = 1;
                if (function3.invoke(coroutineScope, obj, kotlinExtensionsKt$awaitFirst$1$1$emit$1) == objF) {
                    return objF;
                }
                c156321 = this;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c156321 = (C156321) kotlinExtensionsKt$awaitFirst$1$1$emit$1.f118154l;
                ResultKt.m150695b(obj2);
            }
            CoroutineScopeKt.m158412f(c156321.f118153c, null, 1, null);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinExtensionsKt$awaitFirst$1(Flow flow, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.f118150n = flow;
        this.f118151o = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KotlinExtensionsKt$awaitFirst$1 kotlinExtensionsKt$awaitFirst$1 = new KotlinExtensionsKt$awaitFirst$1(this.f118150n, this.f118151o, continuation);
        kotlinExtensionsKt$awaitFirst$1.f118149m = obj;
        return kotlinExtensionsKt$awaitFirst$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KotlinExtensionsKt$awaitFirst$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118148l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f118149m;
            Flow flow = this.f118150n;
            C156321 c156321 = new C156321(this.f118151o, coroutineScope);
            this.f118148l = 1;
            if (flow.collect(c156321, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
