package ru.yoomoney.sdk.gui.widget.headline;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0001'J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R.\u0010 \u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006("}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryIconView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/view/View;", "child", "Landroid/view/ViewGroup$LayoutParams;", "params", "", "addView", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryIconView$OnIconClickListener;", "actionClickListener", "setIconListener", "(Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryIconView$OnIconClickListener;)V", "Landroidx/appcompat/widget/AppCompatTextView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/appcompat/widget/AppCompatTextView;", "titleView", "Landroidx/appcompat/widget/AppCompatImageView;", "c", "Landroidx/appcompat/widget/AppCompatImageView;", "iconView", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryIconView$OnIconClickListener;", "iconViewListener", "Landroid/graphics/drawable/Drawable;", "value", "f", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "icon", "", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", "OnIconClickListener", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class HeadlinePrimaryIconView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AppCompatTextView titleView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AppCompatImageView iconView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private OnIconClickListener iconViewListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Drawable icon;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryIconView$OnIconClickListener;", "", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface OnIconClickListener {
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View child, ViewGroup.LayoutParams params) {
        super.addView(child, params);
    }

    @Nullable
    public final Drawable getIcon() {
        return this.icon;
    }

    @NotNull
    public final CharSequence getTitle() {
        CharSequence text = this.titleView.getText();
        Intrinsics.m151743i(text, "titleView.text");
        return text;
    }

    public final void setIcon(@Nullable Drawable drawable) {
        Unit unit;
        this.icon = drawable;
        AppCompatImageView appCompatImageView = this.iconView;
        if (drawable != null) {
            ViewExtensions.m166279i(appCompatImageView);
            appCompatImageView.setImageDrawable(drawable);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            ViewExtensions.m166275e(appCompatImageView);
        }
    }

    public final void setIconListener(@NotNull OnIconClickListener actionClickListener) {
        Intrinsics.m151744j(actionClickListener, "actionClickListener");
        this.iconViewListener = actionClickListener;
    }

    public final void setTitle(@NotNull CharSequence value) {
        Intrinsics.m151744j(value, "value");
        this.titleView.setText(value);
    }
}
