package com.kursx.smartbook.parallator;

import android.net.Uri;
import android.widget.ImageView;
import coil.Coil;
import coil.request.ImageRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$1"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.parallator.ParallatorActivity$onCreate$$inlined$launchAndCollect$default$1", m151441f = "ParallatorActivity.kt", m151442l = {45}, m151443m = "invokeSuspend")
public final class ParallatorActivity$onCreate$$inlined$launchAndCollect$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f112327l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f112328m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f112329n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ParallatorActivity f112330o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParallatorActivity$onCreate$$inlined$launchAndCollect$default$1(Flow flow, Continuation continuation, ParallatorActivity parallatorActivity) {
        super(2, continuation);
        this.f112329n = flow;
        this.f112330o = parallatorActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ParallatorActivity$onCreate$$inlined$launchAndCollect$default$1 parallatorActivity$onCreate$$inlined$launchAndCollect$default$1 = new ParallatorActivity$onCreate$$inlined$launchAndCollect$default$1(this.f112329n, continuation, this.f112330o);
        parallatorActivity$onCreate$$inlined$launchAndCollect$default$1.f112328m = obj;
        return parallatorActivity$onCreate$$inlined$launchAndCollect$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ParallatorActivity$onCreate$$inlined$launchAndCollect$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112327l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f112328m;
            Flow flow = this.f112329n;
            final ParallatorActivity parallatorActivity = this.f112330o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$onCreate$$inlined$launchAndCollect$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Uri uri = (Uri) obj2;
                    if (uri == null) {
                        ImageView thumbnail = parallatorActivity.m104791L0().f112446s;
                        Intrinsics.m151743i(thumbnail, "thumbnail");
                        Coil.m42789a(thumbnail.getContext()).mo42823a(new ImageRequest.Builder(thumbnail.getContext()).m43215b(Boxing.m151437e(com.kursx.smartbook.res.R.drawable.f114258r)).m43219k(thumbnail).m43214a());
                    } else {
                        ImageView thumbnail2 = parallatorActivity.m104791L0().f112446s;
                        Intrinsics.m151743i(thumbnail2, "thumbnail");
                        Coil.m42789a(thumbnail2.getContext()).mo42823a(new ImageRequest.Builder(thumbnail2.getContext()).m43215b(uri).m43219k(thumbnail2).m43214a());
                    }
                    return Unit.f175455a;
                }
            };
            this.f112327l = 1;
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
