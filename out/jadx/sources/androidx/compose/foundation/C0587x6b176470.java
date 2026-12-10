package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.key.Key;
import androidx.compose.p005ui.input.key.KeyEvent;
import androidx.compose.p005ui.input.key.KeyEvent_androidKt;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: androidx.compose.foundation.ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Landroidx/compose/ui/input/key/KeyEvent;", "keyEvent", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/KeyEvent;)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class C0587x6b176470 extends Lambda implements Function1<KeyEvent, Boolean> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ boolean f5699g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Map f5700h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ State f5701i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ CoroutineScope f5702j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ Function0 f5703k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ MutableInteractionSource f5704l;

    /* JADX INFO: renamed from: androidx.compose.foundation.ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1$1", m151441f = "Clickable.kt", m151442l = {434}, m151443m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f5705l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ MutableInteractionSource f5706m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PressInteraction.Press f5707n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MutableInteractionSource mutableInteractionSource, PressInteraction.Press press, Continuation continuation) {
            super(2, continuation);
            this.f5706m = mutableInteractionSource;
            this.f5707n = press;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.f5706m, this.f5707n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f5705l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                MutableInteractionSource mutableInteractionSource = this.f5706m;
                PressInteraction.Press press = this.f5707n;
                this.f5705l = 1;
                if (mutableInteractionSource.mo4970b(press, this) == objF) {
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

    /* JADX INFO: renamed from: b */
    public final Boolean m3961b(android.view.KeyEvent keyEvent) {
        boolean z2 = false;
        if (this.f5699g && Clickable_androidKt.m3977f(keyEvent)) {
            if (!this.f5700h.containsKey(Key.m19168m(KeyEvent_androidKt.m19205a(keyEvent)))) {
                PressInteraction.Press press = new PressInteraction.Press(((Offset) this.f5701i.getValue()).getPackedValue(), null);
                this.f5700h.put(Key.m19168m(KeyEvent_androidKt.m19205a(keyEvent)), press);
                BuildersKt__Builders_commonKt.m158294d(this.f5702j, null, null, new AnonymousClass1(this.f5704l, press, null), 3, null);
                z2 = true;
            }
        } else if (this.f5699g && Clickable_androidKt.m3973b(keyEvent)) {
            PressInteraction.Press press2 = (PressInteraction.Press) this.f5700h.remove(Key.m19168m(KeyEvent_androidKt.m19205a(keyEvent)));
            if (press2 != null) {
                BuildersKt__Builders_commonKt.m158294d(this.f5702j, null, null, new C0588x8f00ca0b(this.f5704l, press2, null), 3, null);
            }
            this.f5703k.invoke();
            z2 = true;
        }
        return Boolean.valueOf(z2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m3961b(((KeyEvent) obj).getNativeKeyEvent());
    }
}
