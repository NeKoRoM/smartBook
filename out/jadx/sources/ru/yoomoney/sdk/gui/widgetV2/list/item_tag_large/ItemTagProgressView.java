package ru.yoomoney.sdk.gui.widgetV2.list.item_tag_large;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.widget.progress.HorizontalProgressBar;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/list/item_tag_large/ItemTagProgressView;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_tag_large/ItemTagLargeView;", "", "inflate", "()V", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", TtmlNode.TAG_P, "(Landroid/util/AttributeSet;I)V", "", "enabled", "setEnabled", "(Z)V", "Lru/yoomoney/sdk/gui/widget/progress/HorizontalProgressBar;", "l", "Lru/yoomoney/sdk/gui/widget/progress/HorizontalProgressBar;", "progressView", "value", "getProgress", "()I", "setProgress", "(I)V", NotificationCompat.CATEGORY_PROGRESS, "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ItemTagProgressView extends ItemTagLargeView {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private HorizontalProgressBar progressView;

    public final int getProgress() {
        HorizontalProgressBar horizontalProgressBar = this.progressView;
        if (horizontalProgressBar != null) {
            return horizontalProgressBar.getProgress();
        }
        return 0;
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_tag_large.ItemTagLargeView
    protected void inflate() {
        this.progressView = (HorizontalProgressBar) View.inflate(getContext(), R.layout.f189950w, this).findViewById(R.id.f189879U);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_tag_large.ItemTagLargeView
    /* JADX INFO: renamed from: p */
    protected void mo166869p(AttributeSet attrs, int defStyleAttr) {
        super.mo166869p(attrs, defStyleAttr);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, new int[]{android.R.attr.progress});
        Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.obtainStyledAttributes(attrs, attributes)");
        setProgress(typedArrayObtainStyledAttributes.getInt(0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_tag_large.ItemTagLargeView, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        HorizontalProgressBar horizontalProgressBar = this.progressView;
        if (horizontalProgressBar == null) {
            return;
        }
        horizontalProgressBar.setAlpha(enabled ? 1.0f : 0.3f);
    }

    public final void setProgress(int i3) {
        HorizontalProgressBar horizontalProgressBar = this.progressView;
        if (horizontalProgressBar == null) {
            return;
        }
        horizontalProgressBar.setProgress(i3);
    }
}
