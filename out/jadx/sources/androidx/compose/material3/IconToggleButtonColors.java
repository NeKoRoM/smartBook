package androidx.compose.material3;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJL\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0013\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001d\u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u001d\u0010\u0006\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001cR\u001d\u0010\u0007\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b!\u0010\u001cR\u001d\u0010\b\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, m150671d2 = {"Landroidx/compose/material3/IconToggleButtonColors;", "", "Landroidx/compose/ui/graphics/Color;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", "checkedContainerColor", "checkedContentColor", "<init>", "(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "(JJJJJJ)Landroidx/compose/material3/IconToggleButtonColors;", "", "enabled", "checked", "Landroidx/compose/runtime/State;", "a", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "getContainerColor-0d7_KjU", "()J", "e", "getDisabledContainerColor-0d7_KjU", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getDisabledContentColor-0d7_KjU", "getCheckedContainerColor-0d7_KjU", "f", "getCheckedContentColor-0d7_KjU", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IconToggleButtonColors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long containerColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long contentColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long disabledContainerColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long disabledContentColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long checkedContainerColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long checkedContentColor;

    private IconToggleButtonColors(long j3, long j4, long j5, long j6, long j7, long j8) {
        this.containerColor = j3;
        this.contentColor = j4;
        this.disabledContainerColor = j5;
        this.disabledContentColor = j6;
        this.checkedContainerColor = j7;
        this.checkedContentColor = j8;
    }

    public /* synthetic */ IconToggleButtonColors(long j3, long j4, long j5, long j6, long j7, long j8, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, j7, j8);
    }

    /* JADX INFO: renamed from: a */
    public final State m11905a(boolean z2, boolean z3, Composer composer, int i3) {
        long j3;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1175394478, i3, -1, "androidx.compose.material3.IconToggleButtonColors.containerColor (IconButton.kt:1239)");
        }
        if (z2) {
            j3 = !z3 ? this.containerColor : this.checkedContainerColor;
        } else {
            j3 = this.disabledContainerColor;
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j3), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM15832o;
    }

    /* JADX INFO: renamed from: b */
    public final State m11906b(boolean z2, boolean z3, Composer composer, int i3) {
        long j3;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1340854054, i3, -1, "androidx.compose.material3.IconToggleButtonColors.contentColor (IconButton.kt:1256)");
        }
        if (z2) {
            j3 = !z3 ? this.contentColor : this.checkedContentColor;
        } else {
            j3 = this.disabledContentColor;
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j3), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM15832o;
    }

    /* JADX INFO: renamed from: c */
    public final IconToggleButtonColors m11907c(long containerColor, long contentColor, long disabledContainerColor, long disabledContentColor, long checkedContainerColor, long checkedContentColor) {
        return new IconToggleButtonColors(containerColor != 16 ? containerColor : this.containerColor, contentColor != 16 ? contentColor : this.contentColor, disabledContainerColor != 16 ? disabledContainerColor : this.disabledContainerColor, disabledContentColor != 16 ? disabledContentColor : this.disabledContentColor, checkedContainerColor != 16 ? checkedContainerColor : this.checkedContainerColor, checkedContentColor != 16 ? checkedContentColor : this.checkedContentColor, null);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getContentColor() {
        return this.contentColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof IconToggleButtonColors)) {
            return false;
        }
        IconToggleButtonColors iconToggleButtonColors = (IconToggleButtonColors) other;
        return Color.m17828n(this.containerColor, iconToggleButtonColors.containerColor) && Color.m17828n(this.contentColor, iconToggleButtonColors.contentColor) && Color.m17828n(this.disabledContainerColor, iconToggleButtonColors.disabledContainerColor) && Color.m17828n(this.disabledContentColor, iconToggleButtonColors.disabledContentColor) && Color.m17828n(this.checkedContainerColor, iconToggleButtonColors.checkedContainerColor) && Color.m17828n(this.checkedContentColor, iconToggleButtonColors.checkedContentColor);
    }

    public int hashCode() {
        return (((((((((Color.m17834t(this.containerColor) * 31) + Color.m17834t(this.contentColor)) * 31) + Color.m17834t(this.disabledContainerColor)) * 31) + Color.m17834t(this.disabledContentColor)) * 31) + Color.m17834t(this.checkedContainerColor)) * 31) + Color.m17834t(this.checkedContentColor);
    }
}
