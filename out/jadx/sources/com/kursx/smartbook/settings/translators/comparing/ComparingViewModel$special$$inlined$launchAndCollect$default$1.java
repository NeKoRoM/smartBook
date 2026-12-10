package com.kursx.smartbook.settings.translators.comparing;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.kursx.smartbook.prefs.SBKey;
import java.util.HashMap;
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
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$1"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.translators.comparing.ComparingViewModel$special$$inlined$launchAndCollect$default$1", m151441f = "ComparingViewModel.kt", m151442l = {45}, m151443m = "invokeSuspend")
public final class ComparingViewModel$special$$inlined$launchAndCollect$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f116749l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f116750m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f116751n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ComparingViewModel f116752o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComparingViewModel$special$$inlined$launchAndCollect$default$1(Flow flow, Continuation continuation, ComparingViewModel comparingViewModel) {
        super(2, continuation);
        this.f116751n = flow;
        this.f116752o = comparingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ComparingViewModel$special$$inlined$launchAndCollect$default$1 comparingViewModel$special$$inlined$launchAndCollect$default$1 = new ComparingViewModel$special$$inlined$launchAndCollect$default$1(this.f116751n, continuation, this.f116752o);
        comparingViewModel$special$$inlined$launchAndCollect$default$1.f116750m = obj;
        return comparingViewModel$special$$inlined$launchAndCollect$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ComparingViewModel$special$$inlined$launchAndCollect$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f116749l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f116750m;
            Flow flow = this.f116751n;
            final ComparingViewModel comparingViewModel = this.f116752o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.settings.translators.comparing.ComparingViewModel$special$$inlined$launchAndCollect$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    comparingViewModel.answers = (HashMap) new Gson().m87083n(comparingViewModel.prefs.m104947h(SBKey.TRANSLATORS_TEST.f112733c.m104992b((String) comparingViewModel.getLanguage().getValue()), HttpUrl.PATH_SEGMENT_ENCODE_SET_URI), new TypeToken<HashMap<String, Integer>>() { // from class: com.kursx.smartbook.settings.translators.comparing.ComparingViewModel$1$1
                    }.m87432d());
                    Object objM107838D = comparingViewModel.m107838D(continuation);
                    return objM107838D == IntrinsicsKt.m151432f() ? objM107838D : Unit.f175455a;
                }
            };
            this.f116749l = 1;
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
