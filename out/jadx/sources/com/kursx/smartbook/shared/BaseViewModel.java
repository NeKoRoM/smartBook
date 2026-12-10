package com.kursx.smartbook.shared;

import androidx.core.app.NotificationCompat;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelKt;
import com.kursx.smartbook.shared.UiEffect;
import com.kursx.smartbook.shared.UiEvent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"Lcom/kursx/smartbook/shared/BaseViewModel;", "Lcom/kursx/smartbook/shared/UiEvent;", "Event", "Lcom/kursx/smartbook/shared/UiEffect;", "Effect", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", NotificationCompat.CATEGORY_EVENT, "", "j", "(Lcom/kursx/smartbook/shared/UiEvent;)V", "l", "Lkotlin/Function0;", "builder", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/jvm/functions/Function0;)V", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "c", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "events", "Lkotlinx/coroutines/channels/Channel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/channels/Channel;", "_effects", "Lkotlinx/coroutines/flow/Flow;", "f", "Lkotlinx/coroutines/flow/Flow;", "i", "()Lkotlinx/coroutines/flow/Flow;", "effects", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class BaseViewModel<Event extends UiEvent, Effect extends UiEffect> extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableSharedFlow events = SharedFlowKt.m159283b(0, 0, null, 7, null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Channel _effects;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Flow effects;

    /* JADX INFO: renamed from: com.kursx.smartbook.shared.BaseViewModel$1 */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.shared.BaseViewModel$1", m151441f = "BaseViewModel.kt", m151442l = {25}, m151443m = "invokeSuspend")
    static final class C156021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f117241l;

        C156021(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C156021(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C156021) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f117241l;
            if (i3 == 0) {
                kotlin.ResultKt.m150695b(obj);
                MutableSharedFlow mutableSharedFlow = BaseViewModel.this.events;
                final BaseViewModel baseViewModel = BaseViewModel.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.shared.BaseViewModel.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(UiEvent uiEvent, Continuation continuation) {
                        baseViewModel.mo103456j(uiEvent);
                        return Unit.f175455a;
                    }
                };
                this.f117241l = 1;
                if (mutableSharedFlow.collect(flowCollector, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.m150695b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public BaseViewModel() {
        Channel channelM158891b = ChannelKt.m158891b(0, null, null, 7, null);
        this._effects = channelM158891b;
        this.effects = FlowKt.m159089U(channelM158891b);
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new C156021(null), 3, null);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Flow getEffects() {
        return this.effects;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo103456j(UiEvent event);

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: k */
    public final void m108183k(Function0 builder) {
        Intrinsics.m151744j(builder, "builder");
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new BaseViewModel$sendEffect$1(this, (UiEffect) builder.invoke(), null), 3, null);
    }

    /* JADX INFO: renamed from: l */
    public final void m108184l(UiEvent event) {
        Intrinsics.m151744j(event, "event");
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new BaseViewModel$sendEvent$1(this, event, null), 3, null);
    }
}
