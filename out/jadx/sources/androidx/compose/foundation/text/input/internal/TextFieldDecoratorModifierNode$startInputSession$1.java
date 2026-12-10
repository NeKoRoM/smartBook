package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.content.internal.ReceiveContentConfiguration;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.platform.PlatformTextInputModifierNodeKt;
import androidx.compose.p005ui.platform.PlatformTextInputSessionScope;
import androidx.compose.p005ui.platform.ViewConfiguration;
import androidx.compose.p005ui.text.input.ImeAction;
import androidx.compose.p005ui.text.input.ImeOptions;
import com.json.mediationsdk.logger.IronSourceError;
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
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1", m151441f = "TextFieldDecoratorModifier.kt", m151442l = {IronSourceError.ERROR_NT_INSTANCE_INIT_TIMEOUT}, m151443m = "invokeSuspend")
final class TextFieldDecoratorModifierNode$startInputSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f10965l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TextFieldDecoratorModifierNode f10966m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReceiveContentConfiguration f10967n;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/platform/PlatformTextInputSessionScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1", m151441f = "TextFieldDecoratorModifier.kt", m151442l = {IronSourceError.ERROR_NT_INSTANCE_LOAD_TIMEOUT}, m151443m = "invokeSuspend")
    static final class C08731 extends SuspendLambda implements Function2<PlatformTextInputSessionScope, Continuation<?>, Object> {

        /* JADX INFO: renamed from: l */
        int f10968l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f10969m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ TextFieldDecoratorModifierNode f10970n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ ReceiveContentConfiguration f10971o;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<ImeAction, Unit> {
            AnonymousClass1(Object obj) {
                super(1, obj, TextFieldDecoratorModifierNode.class, "onImeActionPerformed", "onImeActionPerformed-KlQnJC8(I)V", 0);
            }

            /* JADX INFO: renamed from: M */
            public final void m7951M(int i3) {
                ((TextFieldDecoratorModifierNode) this.receiver).m7920X2(i3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m7951M(((ImeAction) obj).getValue());
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08731(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode, ReceiveContentConfiguration receiveContentConfiguration, Continuation continuation) {
            super(2, continuation);
            this.f10970n = textFieldDecoratorModifierNode;
            this.f10971o = receiveContentConfiguration;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C08731 c08731 = new C08731(this.f10970n, this.f10971o, continuation);
            c08731.f10969m = obj;
            return c08731;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(PlatformTextInputSessionScope platformTextInputSessionScope, Continuation continuation) {
            return ((C08731) create(platformTextInputSessionScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f10968l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PlatformTextInputSessionScope platformTextInputSessionScope = (PlatformTextInputSessionScope) this.f10969m;
                TransformedTextFieldState textFieldState = this.f10970n.getTextFieldState();
                TextLayoutState textLayoutState = this.f10970n.getTextLayoutState();
                ImeOptions imeOptionsM7120l = this.f10970n.getKeyboardOptions().m7120l(this.f10970n.getSingleLine());
                ReceiveContentConfiguration receiveContentConfiguration = this.f10971o;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f10970n);
                MutableSharedFlow mutableSharedFlowM7917R2 = this.f10970n.m7917R2();
                ViewConfiguration viewConfiguration = (ViewConfiguration) CompositionLocalConsumerModifierNodeKt.m19983a(this.f10970n, CompositionLocalsKt.m21172r());
                this.f10968l = 1;
                if (AndroidTextInputSession_androidKt.m7575e(platformTextInputSessionScope, textFieldState, textLayoutState, imeOptionsM7120l, receiveContentConfiguration, anonymousClass1, mutableSharedFlowM7917R2, viewConfiguration, this) == objF) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldDecoratorModifierNode$startInputSession$1(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode, ReceiveContentConfiguration receiveContentConfiguration, Continuation continuation) {
        super(2, continuation);
        this.f10966m = textFieldDecoratorModifierNode;
        this.f10967n = receiveContentConfiguration;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TextFieldDecoratorModifierNode$startInputSession$1(this.f10966m, this.f10967n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TextFieldDecoratorModifierNode$startInputSession$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f10965l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.f10966m;
            C08731 c08731 = new C08731(textFieldDecoratorModifierNode, this.f10967n, null);
            this.f10965l = 1;
            if (PlatformTextInputModifierNodeKt.m21354c(textFieldDecoratorModifierNode, c08731, this) == objF) {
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
