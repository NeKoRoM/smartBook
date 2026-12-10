package androidx.compose.material;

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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.ExposedDropdownMenu_androidKt$expandable$1", m151441f = "ExposedDropdownMenu.android.kt", m151442l = {519}, m151443m = "invokeSuspend")
final class ExposedDropdownMenu_androidKt$expandable$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f13227l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f13228m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function0 f13229n;

    /* JADX INFO: renamed from: androidx.compose.material.ExposedDropdownMenu_androidKt$expandable$1$1 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material.ExposedDropdownMenu_androidKt$expandable$1$1", m151441f = "ExposedDropdownMenu.android.kt", m151442l = {522, 523}, m151443m = "invokeSuspend")
    static final class C10671 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f13230l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f13231m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Function0 f13232n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10671(Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.f13232n = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C10671 c10671 = new C10671(this.f13232n, continuation);
            c10671.f13231m = obj;
            return c10671;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
            return ((C10671) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x004e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AwaitPointerEventScope awaitPointerEventScope;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f13230l;
            if (i3 != 0) {
                if (i3 == 1) {
                    awaitPointerEventScope = (AwaitPointerEventScope) this.f13231m;
                    ResultKt.m150695b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                if (((PointerInputChange) obj) != null) {
                    this.f13232n.invoke();
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            awaitPointerEventScope = (AwaitPointerEventScope) this.f13231m;
            PointerEventPass pointerEventPass = PointerEventPass.Initial;
            this.f13231m = awaitPointerEventScope;
            this.f13230l = 1;
            if (TapGestureDetectorKt.m4801e(awaitPointerEventScope, false, pointerEventPass, this, 1, null) == objF) {
                return objF;
            }
            PointerEventPass pointerEventPass2 = PointerEventPass.Initial;
            this.f13231m = null;
            this.f13230l = 2;
            obj = TapGestureDetectorKt.m4807k(awaitPointerEventScope, pointerEventPass2, this);
            if (obj == objF) {
                return objF;
            }
            if (((PointerInputChange) obj) != null) {
                this.f13232n.invoke();
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ExposedDropdownMenu_androidKt$expandable$1(Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f13229n = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ExposedDropdownMenu_androidKt$expandable$1 exposedDropdownMenu_androidKt$expandable$1 = new ExposedDropdownMenu_androidKt$expandable$1(this.f13229n, continuation);
        exposedDropdownMenu_androidKt$expandable$1.f13228m = obj;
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
        int i3 = this.f13227l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.f13228m;
            C10671 c10671 = new C10671(this.f13229n, null);
            this.f13227l = 1;
            if (ForEachGestureKt.m4700d(pointerInputScope, c10671, this) == objF) {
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
