package ru.yoomoney.sdk.gui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ViewFlipper;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\nJ\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\nJ\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\nJ\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\nR\u0016\u0010\u0019\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0018¨\u0006\u001d"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/StateFlipViewGroup;", "Landroid/widget/ViewFlipper;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "a", "()V", "", "index", "f", "(I)V", "Landroid/view/View;", "child", "onViewAdded", "(Landroid/view/View;)V", "onViewRemoved", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "content", NotificationCompat.CATEGORY_PROGRESS, "empty", "error", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class StateFlipViewGroup extends ViewFlipper {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int content;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int progress;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int empty;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StateFlipViewGroup(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m151744j(context, "context");
        this.content = -1;
        this.progress = -1;
        this.empty = -1;
        this.error = -1;
    }

    /* JADX INFO: renamed from: a */
    private final void m166348a() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            int id = getChildAt(i3).getId();
            if (id == R.id.f189922u) {
                this.content = i3;
            } else if (id == R.id.f189880V) {
                this.progress = i3;
            } else if (id == R.id.f189927z) {
                this.empty = i3;
            } else if (id == R.id.f189859A) {
                this.error = i3;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m166349f(int index) {
        if (index < 0 || getDisplayedChild() == index) {
            return;
        }
        setDisplayedChild(index);
    }

    /* JADX INFO: renamed from: b */
    public final void m166350b() {
        m166349f(this.content);
    }

    /* JADX INFO: renamed from: c */
    public final void m166351c() {
        m166349f(this.empty);
    }

    /* JADX INFO: renamed from: d */
    public final void m166352d() {
        m166349f(this.error);
    }

    /* JADX INFO: renamed from: e */
    public final void m166353e() {
        m166349f(this.progress);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View child) {
        Intrinsics.m151744j(child, "child");
        super.onViewAdded(child);
        if (child.getId() > 0) {
            m166348a();
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View child) {
        Intrinsics.m151744j(child, "child");
        super.onViewRemoved(child);
        if (child.getId() > 0) {
            m166348a();
        }
    }
}
