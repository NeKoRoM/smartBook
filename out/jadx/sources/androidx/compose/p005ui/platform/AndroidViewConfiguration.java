package androidx.compose.p005ui.platform;

import android.os.Build;
import android.view.ViewConfiguration;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\nR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/ui/platform/AndroidViewConfiguration;", "Landroidx/compose/ui/platform/ViewConfiguration;", "Landroid/view/ViewConfiguration;", "viewConfiguration", "<init>", "(Landroid/view/ViewConfiguration;)V", "a", "Landroid/view/ViewConfiguration;", "", "f", "()J", "longPressTimeoutMillis", "e", "doubleTapTimeoutMillis", "doubleTapMinTimeMillis", "", "c", "()F", "touchSlop", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "handwritingSlop", "h", "maximumFlingVelocity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "handwritingGestureLineMargin", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidViewConfiguration implements ViewConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ViewConfiguration viewConfiguration;

    public AndroidViewConfiguration(ViewConfiguration viewConfiguration) {
        this.viewConfiguration = viewConfiguration;
    }

    @Override // androidx.compose.p005ui.platform.ViewConfiguration
    /* JADX INFO: renamed from: a */
    public long mo20245a() {
        return 40L;
    }

    @Override // androidx.compose.p005ui.platform.ViewConfiguration
    /* JADX INFO: renamed from: b */
    public float mo20246b() {
        return Build.VERSION.SDK_INT >= 34 ? AndroidViewConfigurationApi34.f28985a.m21131b(this.viewConfiguration) : AbstractC1738t0.m21573b(this);
    }

    @Override // androidx.compose.p005ui.platform.ViewConfiguration
    /* JADX INFO: renamed from: c */
    public float mo20247c() {
        return this.viewConfiguration.getScaledTouchSlop();
    }

    @Override // androidx.compose.p005ui.platform.ViewConfiguration
    /* JADX INFO: renamed from: d */
    public float mo20248d() {
        return Build.VERSION.SDK_INT >= 34 ? AndroidViewConfigurationApi34.f28985a.m21130a(this.viewConfiguration) : AbstractC1738t0.m21572a(this);
    }

    @Override // androidx.compose.p005ui.platform.ViewConfiguration
    /* JADX INFO: renamed from: e */
    public long mo20249e() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // androidx.compose.p005ui.platform.ViewConfiguration
    /* JADX INFO: renamed from: f */
    public long mo20250f() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // androidx.compose.p005ui.platform.ViewConfiguration
    /* JADX INFO: renamed from: g */
    public /* synthetic */ long mo20251g() {
        return AbstractC1738t0.m21575d(this);
    }

    @Override // androidx.compose.p005ui.platform.ViewConfiguration
    /* JADX INFO: renamed from: h */
    public float mo20252h() {
        return this.viewConfiguration.getScaledMaximumFlingVelocity();
    }
}
