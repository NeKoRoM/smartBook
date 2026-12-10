package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.p005ui.geometry.Rect;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1", m151441f = "TextFieldCoreModifier.kt", m151442l = {448, 451}, m151443m = "invokeSuspend")
final class TextFieldCoreModifierNode$updateScrollState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f10879l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TextFieldCoreModifierNode f10880m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ float f10881n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Rect f10882o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldCoreModifierNode$updateScrollState$1(TextFieldCoreModifierNode textFieldCoreModifierNode, float f3, Rect rect, Continuation continuation) {
        super(2, continuation);
        this.f10880m = textFieldCoreModifierNode;
        this.f10881n = f3;
        this.f10882o = rect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TextFieldCoreModifierNode$updateScrollState$1(this.f10880m, this.f10881n, this.f10882o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TextFieldCoreModifierNode$updateScrollState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f10879l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        ScrollState scrollState = this.f10880m.scrollState;
        float fM7881f = TextFieldCoreModifierKt.m7881f(this.f10881n);
        this.f10879l = 1;
        if (ScrollExtensionsKt.m4713b(scrollState, fM7881f, this) == objF) {
            return objF;
        }
        BringIntoViewRequester bringIntoViewRequester = this.f10880m.textLayoutState.getBringIntoViewRequester();
        Rect rect = this.f10882o;
        this.f10879l = 2;
        if (bringIntoViewRequester.mo6801a(rect, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
