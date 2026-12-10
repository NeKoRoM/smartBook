package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.CodepointTransformation;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.focus.FocusChangedModifierKt;
import androidx.compose.p005ui.focus.FocusState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010 ¨\u0006\""}, m150671d2 = {"Landroidx/compose/foundation/text/SecureTextFieldController;", "", "Landroidx/compose/runtime/State;", "", "obfuscationMaskState", "<init>", "(Landroidx/compose/runtime/State;)V", "", "h", "()V", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/text/PasswordInputTransformation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/text/PasswordInputTransformation;", "f", "()Landroidx/compose/foundation/text/PasswordInputTransformation;", "passwordInputTransformation", "Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", "c", "Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", "codepointTransformation", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier;", "e", "()Landroidx/compose/ui/Modifier;", "focusChangeModifier", "Lkotlinx/coroutines/channels/Channel;", "Lkotlinx/coroutines/channels/Channel;", "resetTimerSignal", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SecureTextFieldController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final State obfuscationMaskState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final PasswordInputTransformation passwordInputTransformation = new PasswordInputTransformation(new SecureTextFieldController$passwordInputTransformation$1(this));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CodepointTransformation codepointTransformation = new CodepointTransformation() { // from class: androidx.compose.foundation.text.b
        @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
        /* JADX INFO: renamed from: a */
        public final int mo7421a(int i3, int i4) {
            return SecureTextFieldController.m7212c(this.f10530a, i3, i4);
        }
    };

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Modifier focusChangeModifier = FocusChangedModifierKt.m17188a(Modifier.INSTANCE, new Function1<FocusState, Unit>() { // from class: androidx.compose.foundation.text.SecureTextFieldController$focusChangeModifier$1
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m7218b(FocusState focusState) {
            if (focusState.mo17333a()) {
                return;
            }
            this.f10331g.getPasswordInputTransformation().m7207b();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m7218b((FocusState) obj);
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Channel resetTimerSignal = ChannelKt.m158891b(Integer.MAX_VALUE, null, null, 6, null);

    public SecureTextFieldController(State state) {
        this.obfuscationMaskState = state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final int m7212c(SecureTextFieldController secureTextFieldController, int i3, int i4) {
        return i3 == secureTextFieldController.passwordInputTransformation.m7206a() ? i4 : ((Character) secureTextFieldController.obfuscationMaskState.getValue()).charValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m7213h() {
        if (ChannelResult.m158901j(this.resetTimerSignal.mo147629A(Unit.f175455a))) {
            this.passwordInputTransformation.m7207b();
        }
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final CodepointTransformation getCodepointTransformation() {
        return this.codepointTransformation;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Modifier getFocusChangeModifier() {
        return this.focusChangeModifier;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final PasswordInputTransformation getPasswordInputTransformation() {
        return this.passwordInputTransformation;
    }

    /* JADX INFO: renamed from: g */
    public final Object m7217g(Continuation continuation) {
        Object objM159110k = FlowKt.m159110k(FlowKt.m159114o(this.resetTimerSignal), new SecureTextFieldController$observeHideEvents$2(this, null), continuation);
        return objM159110k == IntrinsicsKt.m151432f() ? objM159110k : Unit.f175455a;
    }
}
