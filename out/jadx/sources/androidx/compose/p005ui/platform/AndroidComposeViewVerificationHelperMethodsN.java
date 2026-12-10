package androidx.compose.p005ui.platform;

import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.compose.p005ui.input.pointer.AndroidPointerIcon;
import androidx.compose.p005ui.input.pointer.PointerIcon;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewVerificationHelperMethodsN;", "", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroidx/compose/ui/input/pointer/PointerIcon;", "icon", "", "a", "(Landroid/view/View;Landroidx/compose/ui/input/pointer/PointerIcon;)V", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class AndroidComposeViewVerificationHelperMethodsN {

    /* JADX INFO: renamed from: a */
    public static final AndroidComposeViewVerificationHelperMethodsN f28898a = new AndroidComposeViewVerificationHelperMethodsN();

    private AndroidComposeViewVerificationHelperMethodsN() {
    }

    @DoNotInline
    @RequiresApi
    /* JADX INFO: renamed from: a */
    public final void m21057a(@NotNull View view, @Nullable PointerIcon icon) {
        android.view.PointerIcon systemIcon;
        if (icon instanceof AndroidPointerIcon) {
            systemIcon = ((AndroidPointerIcon) icon).getPointerIcon();
        } else {
            systemIcon = icon instanceof androidx.compose.p005ui.input.pointer.AndroidPointerIcon ? android.view.PointerIcon.getSystemIcon(view.getContext(), ((androidx.compose.p005ui.input.pointer.AndroidPointerIcon) icon).getType()) : android.view.PointerIcon.getSystemIcon(view.getContext(), 1000);
        }
        if (Intrinsics.m151739e(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
