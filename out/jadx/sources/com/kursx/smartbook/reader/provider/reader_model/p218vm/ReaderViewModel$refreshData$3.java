package com.kursx.smartbook.reader.provider.reader_model.p218vm;

import com.json.mediationsdk.utils.IronSourceConstants;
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
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.provider.reader_model.vm.ReaderViewModel$refreshData$3", m151441f = "ReaderViewModel.kt", m151442l = {IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED}, m151443m = "invokeSuspend")
final class ReaderViewModel$refreshData$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113937l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ReaderViewModel f113938m;

    /* JADX INFO: renamed from: com.kursx.smartbook.reader.provider.reader_model.vm.ReaderViewModel$refreshData$3$1 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "color", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.reader.provider.reader_model.vm.ReaderViewModel$refreshData$3$1", m151441f = "ReaderViewModel.kt", m151442l = {151}, m151443m = "invokeSuspend")
    static final class C152491 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f113939l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ int f113940m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ ReaderViewModel f113941n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C152491(ReaderViewModel readerViewModel, Continuation continuation) {
            super(2, continuation);
            this.f113941n = readerViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static final ReaderViewModel.ReaderVMEffect m105805k(int i3) {
            return new ReaderViewModel.ReaderVMEffect.RefreshKnownColors(i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public static final ReaderViewModel.ReaderVMEffect m105806o() {
            return new ReaderViewModel.ReaderVMEffect.RefreshHoldersWithWord("");
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C152491 c152491 = new C152491(this.f113941n, continuation);
            c152491.f113940m = ((Number) obj).intValue();
            return c152491;
        }

        public final Object invoke(int i3, Continuation continuation) {
            return ((C152491) create(Integer.valueOf(i3), continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), (Continuation) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final int i3;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = this.f113939l;
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                int i5 = this.f113940m;
                this.f113940m = i5;
                this.f113939l = 1;
                if (DelayKt.m158438b(300L, this) == objF) {
                    return objF;
                }
                i3 = i5;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = this.f113940m;
                ResultKt.m150695b(obj);
            }
            this.f113941n.m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.y
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel$refreshData$3.C152491.m105805k(i3);
                }
            });
            this.f113941n.m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.z
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel$refreshData$3.C152491.m105806o();
                }
            });
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReaderViewModel$refreshData$3(ReaderViewModel readerViewModel, Continuation continuation) {
        super(2, continuation);
        this.f113938m = readerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ReaderViewModel$refreshData$3(this.f113938m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReaderViewModel$refreshData$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f113937l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            SharedFlow knownWordsColor = this.f113938m.colorPreferences.getKnownWordsColor();
            C152491 c152491 = new C152491(this.f113938m, null);
            this.f113937l = 1;
            if (FlowKt.m159110k(knownWordsColor, c152491, this) == objF) {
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
