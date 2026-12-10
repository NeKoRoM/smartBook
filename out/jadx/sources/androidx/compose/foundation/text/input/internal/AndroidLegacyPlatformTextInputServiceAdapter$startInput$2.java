package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt;
import androidx.compose.p005ui.platform.PlatformTextInputSession;
import androidx.compose.runtime.MonotonicFrameClockKt;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/platform/PlatformTextInputSession;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2", m151441f = "LegacyPlatformTextInputServiceAdapter.android.kt", m151442l = {123}, m151443m = "invokeSuspend")
final class AndroidLegacyPlatformTextInputServiceAdapter$startInput$2 extends SuspendLambda implements Function2<PlatformTextInputSession, Continuation<?>, Object> {

    /* JADX INFO: renamed from: l */
    int f10621l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f10622m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function1 f10623n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ AndroidLegacyPlatformTextInputServiceAdapter f10624o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode f10625p;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1", m151441f = "LegacyPlatformTextInputServiceAdapter.android.kt", m151442l = {146}, m151443m = "invokeSuspend")
    static final class C08441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<?>, Object> {

        /* JADX INFO: renamed from: l */
        int f10626l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f10627m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PlatformTextInputSession f10628n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Function1 f10629o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ AndroidLegacyPlatformTextInputServiceAdapter f10630p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode f10631q;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1", m151441f = "LegacyPlatformTextInputServiceAdapter.android.kt", m151442l = {137, TsExtractor.TS_STREAM_TYPE_DTS}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f10632l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ AndroidLegacyPlatformTextInputServiceAdapter f10633m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ InputMethodManager f10634n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter, InputMethodManager inputMethodManager, Continuation continuation) {
                super(2, continuation);
                this.f10633m = androidLegacyPlatformTextInputServiceAdapter;
                this.f10634n = inputMethodManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.f10633m, this.f10634n, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f10632l;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ResultKt.m150695b(obj);
                    } else {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj);
                    }
                    throw new KotlinNothingValueException();
                }
                ResultKt.m150695b(obj);
                C282251 c282251 = new Function1<Long, Unit>() { // from class: androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.startInput.2.1.1.1
                    /* JADX INFO: renamed from: b */
                    public final void m7566b(long j3) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m7566b(((Number) obj2).longValue());
                        return Unit.f175455a;
                    }
                };
                this.f10632l = 1;
                if (MonotonicFrameClockKt.m15290b(c282251, this) == objF) {
                    return objF;
                }
                MutableSharedFlow mutableSharedFlowM7554p = this.f10633m.m7554p();
                if (mutableSharedFlowM7554p == null) {
                    return Unit.f175455a;
                }
                final InputMethodManager inputMethodManager = this.f10634n;
                FlowCollector flowCollector = new FlowCollector() { // from class: androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.startInput.2.1.1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(Unit unit, Continuation continuation) {
                        inputMethodManager.mo7768d();
                        return Unit.f175455a;
                    }
                };
                this.f10632l = 2;
                if (mutableSharedFlowM7554p.collect(flowCollector, this) == objF) {
                    return objF;
                }
                throw new KotlinNothingValueException();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08441(PlatformTextInputSession platformTextInputSession, Function1 function1, AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter, LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode legacyPlatformTextInputNode, Continuation continuation) {
            super(2, continuation);
            this.f10628n = platformTextInputSession;
            this.f10629o = function1;
            this.f10630p = androidLegacyPlatformTextInputServiceAdapter;
            this.f10631q = legacyPlatformTextInputNode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C08441 c08441 = new C08441(this.f10628n, this.f10629o, this.f10630p, this.f10631q, continuation);
            c08441.f10627m = obj;
            return c08441;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C08441) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f10626l;
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.f10627m;
                    InputMethodManager inputMethodManager = (InputMethodManager) LegacyPlatformTextInputServiceAdapter_androidKt.m7799c().invoke(this.f10628n.getView());
                    LegacyTextInputMethodRequest legacyTextInputMethodRequest = new LegacyTextInputMethodRequest(this.f10628n.getView(), new C0845x8f2ae8f3(this.f10631q), inputMethodManager);
                    if (StylusHandwriting_androidKt.m7446a()) {
                        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new AnonymousClass1(this.f10630p, inputMethodManager, null), 3, null);
                    }
                    Function1 function1 = this.f10629o;
                    if (function1 != null) {
                        function1.invoke(legacyTextInputMethodRequest);
                    }
                    this.f10630p.currentRequest = legacyTextInputMethodRequest;
                    PlatformTextInputSession platformTextInputSession = this.f10628n;
                    this.f10626l = 1;
                    if (platformTextInputSession.mo21100a(legacyTextInputMethodRequest, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                throw new KotlinNothingValueException();
            } catch (Throwable th) {
                this.f10630p.currentRequest = null;
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidLegacyPlatformTextInputServiceAdapter$startInput$2(Function1 function1, AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter, LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode legacyPlatformTextInputNode, Continuation continuation) {
        super(2, continuation);
        this.f10623n = function1;
        this.f10624o = androidLegacyPlatformTextInputServiceAdapter;
        this.f10625p = legacyPlatformTextInputNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AndroidLegacyPlatformTextInputServiceAdapter$startInput$2 androidLegacyPlatformTextInputServiceAdapter$startInput$2 = new AndroidLegacyPlatformTextInputServiceAdapter$startInput$2(this.f10623n, this.f10624o, this.f10625p, continuation);
        androidLegacyPlatformTextInputServiceAdapter$startInput$2.f10622m = obj;
        return androidLegacyPlatformTextInputServiceAdapter$startInput$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PlatformTextInputSession platformTextInputSession, Continuation continuation) {
        return ((AndroidLegacyPlatformTextInputServiceAdapter$startInput$2) create(platformTextInputSession, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f10621l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C08441 c08441 = new C08441((PlatformTextInputSession) this.f10622m, this.f10623n, this.f10624o, this.f10625p, null);
            this.f10621l = 1;
            if (CoroutineScopeKt.m158413g(c08441, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        throw new KotlinNothingValueException();
    }
}
