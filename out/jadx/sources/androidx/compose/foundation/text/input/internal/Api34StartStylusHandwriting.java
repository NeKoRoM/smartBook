package androidx.compose.foundation.text.input.internal;

import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C12918ad;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@RequiresApi
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/Api34StartStylusHandwriting;", "", "<init>", "()V", "Landroid/view/inputmethod/InputMethodManager;", C12918ad.f95473n, "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "a", "(Landroid/view/inputmethod/InputMethodManager;Landroid/view/View;)V", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Api34StartStylusHandwriting {

    /* JADX INFO: renamed from: a */
    public static final Api34StartStylusHandwriting f10673a = new Api34StartStylusHandwriting();

    private Api34StartStylusHandwriting() {
    }

    @DoNotInline
    /* JADX INFO: renamed from: a */
    public final void m7597a(@NotNull android.view.inputmethod.InputMethodManager imm, @NotNull View view) {
        imm.startStylusHandwriting(view);
    }
}
