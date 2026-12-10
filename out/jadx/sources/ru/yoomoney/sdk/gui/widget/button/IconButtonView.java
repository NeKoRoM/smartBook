package ru.yoomoney.sdk.gui.widget.button;

import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatImageButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/button/IconButtonView;", "Landroidx/appcompat/widget/AppCompatImageButton;", "Landroid/graphics/drawable/Drawable;", "drawable", "", "setImage", "(Landroid/graphics/drawable/Drawable;)V", "", "f", "I", "color", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class IconButtonView extends AppCompatImageButton {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int color;

    public final void setImage(@NotNull Drawable drawable) {
        Intrinsics.m151744j(drawable, "drawable");
        setImageDrawable(DrawableExtensions.m166259a(drawable, this.color));
    }
}
