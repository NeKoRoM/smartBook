package androidx.view;

import android.window.BackEvent;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Landroidx/activity/Api34Impl;", "", "<init>", "()V", "", "touchX", "touchY", NotificationCompat.CATEGORY_PROGRESS, "", "swipeEdge", "Landroid/window/BackEvent;", "a", "(FFFI)Landroid/window/BackEvent;", "backEvent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/window/BackEvent;)F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "c", "(Landroid/window/BackEvent;)I", "activity_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Api34Impl {

    /* JADX INFO: renamed from: a */
    public static final Api34Impl f1389a = new Api34Impl();

    private Api34Impl() {
    }

    @DoNotInline
    @NotNull
    /* JADX INFO: renamed from: a */
    public final BackEvent m249a(float touchX, float touchY, float progress, int swipeEdge) {
        return new BackEvent(touchX, touchY, progress, swipeEdge);
    }

    @DoNotInline
    /* JADX INFO: renamed from: b */
    public final float m250b(@NotNull BackEvent backEvent) {
        Intrinsics.m151744j(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    @DoNotInline
    /* JADX INFO: renamed from: c */
    public final int m251c(@NotNull BackEvent backEvent) {
        Intrinsics.m151744j(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    @DoNotInline
    /* JADX INFO: renamed from: d */
    public final float m252d(@NotNull BackEvent backEvent) {
        Intrinsics.m151744j(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    @DoNotInline
    /* JADX INFO: renamed from: e */
    public final float m253e(@NotNull BackEvent backEvent) {
        Intrinsics.m151744j(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
