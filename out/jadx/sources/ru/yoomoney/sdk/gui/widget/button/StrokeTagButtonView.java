package ru.yoomoney.sdk.gui.widget.button;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.gui.drawable.StrokeTagDrawable;
import ru.yoomoney.sdk.gui.gui.R;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/button/StrokeTagButtonView;", "Lru/yoomoney/sdk/gui/widget/button/TagButtonView;", "Landroid/graphics/drawable/Drawable;", "getTagButtonBackground", "()Landroid/graphics/drawable/Drawable;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class StrokeTagButtonView extends TagButtonView {
    private final Drawable getTagButtonBackground() {
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        return ButtonUtilsKt.m166401o(context, new Function1<Integer, Drawable>() { // from class: ru.yoomoney.sdk.gui.widget.button.StrokeTagButtonView.getTagButtonBackground.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Drawable m166414b(int i3) {
                return new StrokeTagDrawable(i3, StrokeTagButtonView.this.getResources().getDimensionPixelSize(R.dimen.f189840s), StrokeTagButtonView.this.getResources().getDimensionPixelSize(R.dimen.f189836o));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m166414b(((Number) obj).intValue());
            }
        }, ContextCompat.getColor(getContext(), R.color.f189812d), AppCompatResources.m875b(getContext(), R.drawable.f189858q));
    }
}
