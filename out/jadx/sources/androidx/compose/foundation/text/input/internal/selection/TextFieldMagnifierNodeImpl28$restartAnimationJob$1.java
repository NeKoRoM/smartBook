package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.runtime.SnapshotStateKt;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1", m151441f = "AndroidTextFieldMagnifier.android.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_SPLICE_INFO}, m151443m = "invokeSuspend")
final class TextFieldMagnifierNodeImpl28$restartAnimationJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f11098l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f11099m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TextFieldMagnifierNodeImpl28 f11100n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldMagnifierNodeImpl28$restartAnimationJob$1(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28, Continuation continuation) {
        super(2, continuation);
        this.f11100n = textFieldMagnifierNodeImpl28;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TextFieldMagnifierNodeImpl28$restartAnimationJob$1 textFieldMagnifierNodeImpl28$restartAnimationJob$1 = new TextFieldMagnifierNodeImpl28$restartAnimationJob$1(this.f11100n, continuation);
        textFieldMagnifierNodeImpl28$restartAnimationJob$1.f11099m = obj;
        return textFieldMagnifierNodeImpl28$restartAnimationJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TextFieldMagnifierNodeImpl28$restartAnimationJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f11098l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f11099m;
            final TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28 = this.f11100n;
            Flow flowM15833p = SnapshotStateKt.m15833p(new Function0<Offset>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1.1
                {
                    super(0);
                }

                /* JADX INFO: renamed from: b */
                public final long m8152b() {
                    return (textFieldMagnifierNodeImpl28.visible || textFieldMagnifierNodeImpl28.textFieldSelectionState.m8278U() == TextFieldSelectionState.InputType.Touch) ? TextFieldMagnifierKt.m8139a(textFieldMagnifierNodeImpl28.textFieldState, textFieldMagnifierNodeImpl28.textFieldSelectionState, textFieldMagnifierNodeImpl28.textLayoutState, textFieldMagnifierNodeImpl28.m8145F2()) : Offset.INSTANCE.m17473b();
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    return Offset.m17453d(m8152b());
                }
            });
            final TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl29 = this.f11100n;
            FlowCollector flowCollector = new FlowCollector() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1.2

                /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes10.dex */
                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1", m151441f = "AndroidTextFieldMagnifier.android.kt", m151442l = {148}, m151443m = "invokeSuspend")
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: l */
                    int f11104l;

                    /* JADX INFO: renamed from: m */
                    final /* synthetic */ TextFieldMagnifierNodeImpl28 f11105m;

                    /* JADX INFO: renamed from: n */
                    final /* synthetic */ long f11106n;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28, long j3, Continuation continuation) {
                        super(2, continuation);
                        this.f11105m = textFieldMagnifierNodeImpl28;
                        this.f11106n = j3;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass1(this.f11105m, this.f11106n, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objF = IntrinsicsKt.m151432f();
                        int i3 = this.f11104l;
                        if (i3 == 0) {
                            ResultKt.m150695b(obj);
                            Animatable animatable = this.f11105m.animatable;
                            Offset offsetM17453d = Offset.m17453d(this.f11106n);
                            SpringSpec springSpecM8772e = SelectionMagnifierKt.m8772e();
                            this.f11104l = 1;
                            if (Animatable.m3181f(animatable, offsetM17453d, springSpecM8772e, null, null, this, 12, null) == objF) {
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

                /* JADX INFO: renamed from: a */
                public final Object m8153a(long j3, Continuation continuation) {
                    if (OffsetKt.m17477c(((Offset) textFieldMagnifierNodeImpl29.animatable.m3192m()).getPackedValue()) && OffsetKt.m17477c(j3) && Offset.m17463n(((Offset) textFieldMagnifierNodeImpl29.animatable.m3192m()).getPackedValue()) != Offset.m17463n(j3)) {
                        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new AnonymousClass1(textFieldMagnifierNodeImpl29, j3, null), 3, null);
                        return Unit.f175455a;
                    }
                    Object objM3196t = textFieldMagnifierNodeImpl29.animatable.m3196t(Offset.m17453d(j3), continuation);
                    return objM3196t == IntrinsicsKt.m151432f() ? objM3196t : Unit.f175455a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return m8153a(((Offset) obj2).getPackedValue(), continuation);
                }
            };
            this.f11098l = 1;
            if (flowM15833p.collect(flowCollector, this) == objF) {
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
