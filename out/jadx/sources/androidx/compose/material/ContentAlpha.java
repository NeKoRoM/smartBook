package androidx.compose.material;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0011\u0010\u000f\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/material/ContentAlpha;", "", "<init>", "()V", "", "highContrastAlpha", "lowContrastAlpha", "a", "(FFLandroidx/compose/runtime/Composer;I)F", "c", "(Landroidx/compose/runtime/Composer;I)F", "high", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "medium", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "disabled", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ContentAlpha {

    /* JADX INFO: renamed from: a */
    public static final ContentAlpha f12829a = new ContentAlpha();

    private ContentAlpha() {
    }

    /* JADX INFO: renamed from: a */
    private final float m9477a(float f3, float f4, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1528360391, i3, -1, "androidx.compose.material.ContentAlpha.contentAlpha (ContentAlpha.kt:76)");
        }
        long value = ((Color) composer.mo14900C(ContentColorKt.m9483a())).getValue();
        if (!MaterialTheme.f13391a.m9756a(composer, 6).m9421o() ? ColorKt.m17855i(value) >= 0.5d : ColorKt.m17855i(value) <= 0.5d) {
            f3 = f4;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return f3;
    }

    /* JADX INFO: renamed from: b */
    public final float m9478b(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(621183615, i3, -1, "androidx.compose.material.ContentAlpha.<get-disabled> (ContentAlpha.kt:57)");
        }
        float fM9477a = m9477a(0.38f, 0.38f, composer, ((i3 << 6) & 896) | 54);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return fM9477a;
    }

    /* JADX INFO: renamed from: c */
    public final float m9479c(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(629162431, i3, -1, "androidx.compose.material.ContentAlpha.<get-high> (ContentAlpha.kt:35)");
        }
        float fM9477a = m9477a(1.0f, 0.87f, composer, ((i3 << 6) & 896) | 54);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return fM9477a;
    }

    /* JADX INFO: renamed from: d */
    public final float m9480d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1999054879, i3, -1, "androidx.compose.material.ContentAlpha.<get-medium> (ContentAlpha.kt:46)");
        }
        float fM9477a = m9477a(0.74f, 0.6f, composer, ((i3 << 6) & 896) | 54);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return fM9477a;
    }
}
