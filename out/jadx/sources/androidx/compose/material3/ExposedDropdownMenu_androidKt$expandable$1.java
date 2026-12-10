package androidx.compose.material3;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerEventPass;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.ExposedDropdownMenu_androidKt$expandable$1", m151441f = "ExposedDropdownMenu.android.kt", m151442l = {1426}, m151443m = "invokeSuspend")
final class ExposedDropdownMenu_androidKt$expandable$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f17977l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f17978m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f17979n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function0 f17980o;

    /* JADX INFO: renamed from: androidx.compose.material3.ExposedDropdownMenu_androidKt$expandable$1$1 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material3.ExposedDropdownMenu_androidKt$expandable$1$1", m151441f = "ExposedDropdownMenu.android.kt", m151442l = {1430, 1434}, m151443m = "invokeSuspend")
    static final class C12021 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f17981l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f17982m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f17983n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Function0 f17984o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12021(String str, Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.f17983n = str;
            this.f17984o = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C12021 c12021 = new C12021(this.f17983n, this.f17984o, continuation);
            c12021.f17982m = obj;
            return c12021;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
            return ((C12021) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0061  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AwaitPointerEventScope awaitPointerEventScope;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f17981l;
            if (i3 != 0) {
                if (i3 == 1) {
                    awaitPointerEventScope = (AwaitPointerEventScope) this.f17982m;
                    ResultKt.m150695b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                if (((PointerInputChange) obj) != null) {
                    this.f17984o.invoke();
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            awaitPointerEventScope = (AwaitPointerEventScope) this.f17982m;
            PointerEventPass pointerEventPass = PointerEventPass.Initial;
            this.f17982m = awaitPointerEventScope;
            this.f17981l = 1;
            obj = TapGestureDetectorKt.m4801e(awaitPointerEventScope, false, pointerEventPass, this, 1, null);
            if (obj == objF) {
                return objF;
            }
            PointerInputChange pointerInputChange = (PointerInputChange) obj;
            if (MenuAnchorType.m12023g(this.f17983n, MenuAnchorType.INSTANCE.m12029c())) {
                pointerInputChange.m19396a();
            }
            PointerEventPass pointerEventPass2 = PointerEventPass.Initial;
            this.f17982m = null;
            this.f17981l = 2;
            obj = TapGestureDetectorKt.m4807k(awaitPointerEventScope, pointerEventPass2, this);
            if (obj == objF) {
                return objF;
            }
            if (((PointerInputChange) obj) != null) {
                this.f17984o.invoke();
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ExposedDropdownMenu_androidKt$expandable$1(String str, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f17979n = str;
        this.f17980o = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ExposedDropdownMenu_androidKt$expandable$1 exposedDropdownMenu_androidKt$expandable$1 = new ExposedDropdownMenu_androidKt$expandable$1(this.f17979n, this.f17980o, continuation);
        exposedDropdownMenu_androidKt$expandable$1.f17978m = obj;
        return exposedDropdownMenu_androidKt$expandable$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((ExposedDropdownMenu_androidKt$expandable$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f17977l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.f17978m;
            C12021 c12021 = new C12021(this.f17979n, this.f17980o, null);
            this.f17977l = 1;
            if (ForEachGestureKt.m4700d(pointerInputScope, c12021, this) == objF) {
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
