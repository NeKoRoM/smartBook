package com.kursx.smartbook.reader.controllers;

import android.widget.ImageView;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.controllers.ReaderViewController$special$$inlined$launchAndCollect$default$1", m151441f = "ReaderViewController.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class ReaderViewController$special$$inlined$launchAndCollect$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113138l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f113139m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f113140n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ReaderViewController f113141o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReaderViewController$special$$inlined$launchAndCollect$default$1(Flow flow, Continuation continuation, ReaderViewController readerViewController) {
        super(2, continuation);
        this.f113140n = flow;
        this.f113141o = readerViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ReaderViewController$special$$inlined$launchAndCollect$default$1 readerViewController$special$$inlined$launchAndCollect$default$1 = new ReaderViewController$special$$inlined$launchAndCollect$default$1(this.f113140n, continuation, this.f113141o);
        readerViewController$special$$inlined$launchAndCollect$default$1.f113139m = obj;
        return readerViewController$special$$inlined$launchAndCollect$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReaderViewController$special$$inlined$launchAndCollect$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f113138l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f113139m;
            Flow flow = this.f113140n;
            final ReaderViewController readerViewController = this.f113141o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.reader.controllers.ReaderViewController$special$$inlined$launchAndCollect$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    if (((Boolean) obj2).booleanValue()) {
                        ImageView imageViewM105278X = readerViewController.m105278X();
                        if (imageViewM105278X != null) {
                            ViewExtensionsKt.m108797r(imageViewM105278X);
                        }
                    } else {
                        ImageView imageViewM105278X2 = readerViewController.m105278X();
                        if (imageViewM105278X2 != null) {
                            ViewExtensionsKt.m108796q(imageViewM105278X2);
                        }
                    }
                    return Unit.f175455a;
                }
            };
            this.f113138l = 1;
            if (flow.collect(flowCollector, this) == objF) {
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
