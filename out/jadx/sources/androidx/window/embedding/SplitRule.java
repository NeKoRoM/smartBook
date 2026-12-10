package androidx.window.embedding;

import android.graphics.Rect;
import android.view.WindowMetrics;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.window.core.ExperimentalWindowApi;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@ExperimentalWindowApi
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001:\u0002\u001a\u001bJ\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\tR\u0017\u0010\u0010\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\tR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0018\u0010\t¨\u0006\u001c"}, m150671d2 = {"Landroidx/window/embedding/SplitRule;", "Landroidx/window/embedding/EmbeddingRule;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "I", "getMinWidth", "minWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getMinSmallestWidth", "minSmallestWidth", "", "c", "F", "getSplitRatio", "()F", "splitRatio", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getLayoutDirection", "layoutDirection", "Api30Impl", "LayoutDir", "window_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public class SplitRule extends EmbeddingRule {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int minWidth;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int minSmallestWidth;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float splitRatio;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int layoutDirection;

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/window/embedding/SplitRule$Api30Impl;", "", "<init>", "()V", "Landroid/view/WindowMetrics;", "windowMetrics", "Landroid/graphics/Rect;", "a", "(Landroid/view/WindowMetrics;)Landroid/graphics/Rect;", "window_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
    public static final class Api30Impl {

        /* JADX INFO: renamed from: a */
        public static final Api30Impl f48529a = new Api30Impl();

        private Api30Impl() {
        }

        @DoNotInline
        @NotNull
        /* JADX INFO: renamed from: a */
        public final Rect m41685a(@NotNull WindowMetrics windowMetrics) {
            Intrinsics.m151744j(windowMetrics, "windowMetrics");
            Rect bounds = windowMetrics.getBounds();
            Intrinsics.m151743i(bounds, "windowMetrics.bounds");
            return bounds;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m150671d2 = {"Landroidx/window/embedding/SplitRule$LayoutDir;", "", "window_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface LayoutDir {
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SplitRule)) {
            return false;
        }
        SplitRule splitRule = (SplitRule) other;
        return this.minWidth == splitRule.minWidth && this.minSmallestWidth == splitRule.minSmallestWidth && this.splitRatio == splitRule.splitRatio && this.layoutDirection == splitRule.layoutDirection;
    }

    public int hashCode() {
        return (((((this.minWidth * 31) + this.minSmallestWidth) * 31) + Float.floatToIntBits(this.splitRatio)) * 31) + this.layoutDirection;
    }
}
