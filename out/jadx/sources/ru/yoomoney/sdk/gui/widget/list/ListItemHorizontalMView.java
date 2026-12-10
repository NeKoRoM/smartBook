package ru.yoomoney.sdk.gui.widget.list;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.GuiContextExtensions;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\t\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR.\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0006R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R$\u0010 \u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010#\u001a\u0004\u0018\u00010\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010\u0006¨\u0006$"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/list/ListItemHorizontalMView;", "Landroid/widget/LinearLayout;", "Landroid/graphics/drawable/Drawable;", "badge", "", "a", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/widget/ImageView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/widget/ImageView;", "imageView", "c", "badgeView", "Landroidx/appcompat/widget/AppCompatTextView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/appcompat/widget/AppCompatTextView;", "textView", "value", "f", "Landroid/graphics/drawable/Drawable;", "getBadge", "()Landroid/graphics/drawable/Drawable;", "setBadge", "g", "shape", "h", "shapeWithBadge", "", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", "getIcon", "setIcon", "icon", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ListItemHorizontalMView extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ImageView imageView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ImageView badgeView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AppCompatTextView textView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Drawable badge;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Drawable shape;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Drawable shapeWithBadge;

    /* JADX INFO: renamed from: a */
    private final void m166435a(Drawable badge) {
        Drawable drawable;
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        int iM166265e = GuiContextExtensions.m166265e(context, R.attr.f189787e);
        this.badgeView.setImageDrawable(badge);
        ImageView imageView = this.imageView;
        Drawable drawableM166259a = null;
        if (badge != null ? (drawable = this.shapeWithBadge) != null : (drawable = this.shape) != null) {
            drawableM166259a = DrawableExtensions.m166259a(drawable, iM166265e);
        }
        imageView.setBackground(drawableM166259a);
    }

    @Nullable
    public final Drawable getBadge() {
        return this.badge;
    }

    @Nullable
    public final Drawable getIcon() {
        return this.imageView.getDrawable();
    }

    @NotNull
    public final CharSequence getTitle() {
        CharSequence text = this.textView.getText();
        Intrinsics.m151743i(text, "textView.text");
        return text;
    }

    public final void setBadge(@Nullable Drawable drawable) {
        this.badge = drawable;
        m166435a(drawable);
    }

    public final void setIcon(@Nullable Drawable drawable) {
        Drawable drawableM166259a;
        ImageView imageView = this.imageView;
        if (drawable != null) {
            Context context = getContext();
            Intrinsics.m151743i(context, "context");
            drawableM166259a = DrawableExtensions.m166259a(drawable, GuiContextExtensions.m166265e(context, R.attr.f189786d));
        } else {
            drawableM166259a = null;
        }
        imageView.setImageDrawable(drawableM166259a);
    }

    public final void setTitle(@NotNull CharSequence value) {
        Intrinsics.m151744j(value, "value");
        this.textView.setText(value);
    }
}
