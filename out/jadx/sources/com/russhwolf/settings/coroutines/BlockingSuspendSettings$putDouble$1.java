package com.russhwolf.settings.coroutines;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.BlockingSuspendSettings$putDouble$1", m151441f = "BlockingConverters.kt", m151442l = {IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD}, m151443m = "invokeSuspend")
final class BlockingSuspendSettings$putDouble$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f130695l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BlockingSuspendSettings f130696m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f130697n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ double f130698o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BlockingSuspendSettings$putDouble$1(BlockingSuspendSettings blockingSuspendSettings, String str, double d3, Continuation continuation) {
        super(2, continuation);
        this.f130696m = blockingSuspendSettings;
        this.f130697n = str;
        this.f130698o = d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BlockingSuspendSettings$putDouble$1(this.f130696m, this.f130697n, this.f130698o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BlockingSuspendSettings$putDouble$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f130695l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            SuspendSettings suspendSettings = this.f130696m.delegate;
            String str = this.f130697n;
            double d3 = this.f130698o;
            this.f130695l = 1;
            if (suspendSettings.mo119455C(str, d3, this) == objF) {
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
