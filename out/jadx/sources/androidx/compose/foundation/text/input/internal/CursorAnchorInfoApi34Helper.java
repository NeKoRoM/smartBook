package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.CursorAnchorInfo;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@RequiresApi
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/CursorAnchorInfoApi34Helper;", "", "<init>", "()V", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "Landroidx/compose/ui/text/TextLayoutResult;", "textLayoutResult", "Landroidx/compose/ui/geometry/Rect;", "innerTextFieldBounds", "a", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/geometry/Rect;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CursorAnchorInfoApi34Helper {

    /* JADX INFO: renamed from: a */
    public static final CursorAnchorInfoApi34Helper f10688a = new CursorAnchorInfoApi34Helper();

    private CursorAnchorInfoApi34Helper() {
    }

    @JvmStatic
    @DoNotInline
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final CursorAnchorInfo.Builder m7625a(@NotNull CursorAnchorInfo.Builder builder, @NotNull TextLayoutResult textLayoutResult, @NotNull Rect innerTextFieldBounds) {
        int iM22364r;
        int iM22364r2;
        if (!innerTextFieldBounds.m17506y() && (iM22364r = textLayoutResult.m22364r(innerTextFieldBounds.m17499r())) <= (iM22364r2 = textLayoutResult.m22364r(innerTextFieldBounds.m17490i()))) {
            while (true) {
                builder.addVisibleLineBounds(textLayoutResult.m22365s(iM22364r), textLayoutResult.m22368v(iM22364r), textLayoutResult.m22366t(iM22364r), textLayoutResult.m22360m(iM22364r));
                if (iM22364r == iM22364r2) {
                    break;
                }
                iM22364r++;
            }
        }
        return builder;
    }
}
