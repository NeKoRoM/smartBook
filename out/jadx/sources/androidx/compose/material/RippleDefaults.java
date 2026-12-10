package androidx.compose.material;

import androidx.compose.material.ripple.RippleAlpha;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, m150671d2 = {"Landroidx/compose/material/RippleDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "contentColor", "", "lightTheme", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JZ)J", "Landroidx/compose/material/ripple/RippleAlpha;", "a", "(JZ)Landroidx/compose/material/ripple/RippleAlpha;", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class RippleDefaults {

    /* JADX INFO: renamed from: a */
    public static final RippleDefaults f13915a = new RippleDefaults();

    private RippleDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final RippleAlpha m9980a(long contentColor, boolean lightTheme) {
        if (lightTheme) {
            return ((double) ColorKt.m17855i(contentColor)) > 0.5d ? RippleKt.f13920e : RippleKt.f13921f;
        }
        return RippleKt.f13922g;
    }

    /* JADX INFO: renamed from: b */
    public final long m9981b(long contentColor, boolean lightTheme) {
        return (lightTheme || ((double) ColorKt.m17855i(contentColor)) >= 0.5d) ? contentColor : Color.INSTANCE.m17843g();
    }
}
