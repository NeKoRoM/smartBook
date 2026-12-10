package com.kursx.smartbook.reader.provider.reader_model.p218vm;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.provider.reader_model.vm.ReaderViewModel$moveBookmark$2", m151441f = "ReaderViewModel.kt", m151442l = {176}, m151443m = "invokeSuspend")
final class ReaderViewModel$moveBookmark$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113917l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ReaderViewModel f113918m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f113919n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReaderViewModel$moveBookmark$2(ReaderViewModel readerViewModel, int i3, Continuation continuation) {
        super(2, continuation);
        this.f113918m = readerViewModel;
        this.f113919n = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final ReaderViewModel.ReaderVMEffect m105794i(int i3) {
        return new ReaderViewModel.ReaderVMEffect.ShowBookmark(i3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ReaderViewModel$moveBookmark$2(this.f113918m, this.f113919n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReaderViewModel$moveBookmark$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f113917l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            this.f113917l = 1;
            if (DelayKt.m158438b(300L, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        ReaderViewModel readerViewModel = this.f113918m;
        final int i4 = this.f113919n;
        readerViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderViewModel$moveBookmark$2.m105794i(i4);
            }
        });
        return Unit.f175455a;
    }
}
