package ru.yoomoney.sdk.gui.widgetV2.shopping.card;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010\nR.\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R.\u0010\u001b\u001a\u0004\u0018\u00010\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR.\u0010\u001f\u001a\u0004\u0018\u00010\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\u0014\u0010#\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/shopping/card/ShopCardContent;", "Lru/yoomoney/sdk/gui/widgetV2/shopping/card/ShoppingCardBaseSmall;", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", C13832nb.f102296q, "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "iconImageView", "value", "o", "Ljava/lang/Integer;", "getBackroundColor", "()Ljava/lang/Integer;", "setBackroundColor", "(Ljava/lang/Integer;)V", "backroundColor", "Landroid/graphics/drawable/Drawable;", TtmlNode.TAG_P, "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "icon", CampaignEx.JSON_KEY_AD_Q, "getImage", "setImage", "image", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getRoot", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "root", "Landroid/widget/ImageView;", "getImageImageView", "()Landroid/widget/ImageView;", "imageImageView", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ShopCardContent extends ShoppingCardBaseSmall {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private AbstractIconImageView iconImageView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Integer backroundColor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Drawable icon;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Drawable image;

    private final ImageView getImageImageView() {
        View viewFindViewById = findViewById(R.id.f189890c0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.shopping_card_image)");
        return (ImageView) viewFindViewById;
    }

    private final ConstraintLayout getRoot() {
        View viewFindViewById = findViewById(R.id.f189886a0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.root)");
        return (ConstraintLayout) viewFindViewById;
    }

    @Nullable
    public final Integer getBackroundColor() {
        return this.backroundColor;
    }

    @Nullable
    public final Drawable getIcon() {
        return this.icon;
    }

    @Nullable
    public final Drawable getImage() {
        return this.image;
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, widthMeasureSpec);
    }

    public final void setBackroundColor(@Nullable Integer num) {
        this.backroundColor = num;
        if (num != null) {
            getRoot().setBackgroundColor(num.intValue());
        }
    }

    public final void setIcon(@Nullable Drawable drawable) {
        this.icon = drawable;
        AbstractIconImageView abstractIconImageView = this.iconImageView;
        Unit unit = null;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("iconImageView");
            abstractIconImageView = null;
        }
        if (drawable != null) {
            abstractIconImageView.setImage(drawable);
            ViewExtensions.m166275e(getImageImageView());
            ViewExtensions.m166279i(abstractIconImageView);
            unit = Unit.f175455a;
        }
        if (unit == null) {
            ViewExtensions.m166275e(abstractIconImageView);
        }
    }

    public final void setImage(@Nullable Drawable drawable) {
        this.image = drawable;
        ImageView imageImageView = getImageImageView();
        Unit unit = null;
        AbstractIconImageView abstractIconImageView = null;
        if (drawable != null) {
            imageImageView.setImageDrawable(drawable);
            AbstractIconImageView abstractIconImageView2 = this.iconImageView;
            if (abstractIconImageView2 == null) {
                Intrinsics.m151734B("iconImageView");
            } else {
                abstractIconImageView = abstractIconImageView2;
            }
            ViewExtensions.m166275e(abstractIconImageView);
            ViewExtensions.m166279i(imageImageView);
            unit = Unit.f175455a;
        }
        if (unit == null) {
            ViewExtensions.m166275e(imageImageView);
        }
    }
}
