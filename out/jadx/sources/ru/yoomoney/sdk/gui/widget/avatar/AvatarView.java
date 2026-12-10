package ru.yoomoney.sdk.gui.widget.avatar;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.gui.drawable.ShapedDrawable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/avatar/AvatarView;", "Lcom/google/android/material/floatingactionbutton/FloatingActionButton;", "Landroid/graphics/drawable/Drawable;", "icon", "", "setDrawable", "(Landroid/graphics/drawable/Drawable;)V", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "u", "Landroid/graphics/drawable/Drawable;", "iconShape", "v", "I", "iconSize", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class AvatarView extends FloatingActionButton {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private Drawable iconShape;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private int iconSize;

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButton, android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(View.resolveSize(this.iconSize, widthMeasureSpec), View.resolveSize(this.iconSize, heightMeasureSpec));
    }

    public final void setDrawable(@NotNull Drawable icon) {
        Intrinsics.m151744j(icon, "icon");
        setImageDrawable(new ShapedDrawable(icon, new Function1<Canvas, Unit>() { // from class: ru.yoomoney.sdk.gui.widget.avatar.AvatarView$setDrawable$shapedDrawable$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m166386b(Canvas canvas) {
                Intrinsics.m151744j(canvas, "canvas");
                Drawable drawable = this.f190397g.iconShape;
                if (drawable != null) {
                    this.f190397g.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    drawable.draw(canvas);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m166386b((Canvas) obj);
                return Unit.f175455a;
            }
        }));
    }
}
