package ru.yoomoney.sdk.gui.widgetV2.shopping.card;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.utils.properties.TextValueProperty;
import ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010\nR/\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R.\u0010\u001d\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR.\u0010!\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u0014\u0010%\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/shopping/card/ShoppingCardSmall;", "Lru/yoomoney/sdk/gui/widgetV2/shopping/card/ShoppingCardBaseSmall;", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", C13832nb.f102296q, "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "iconImageView", "", "<set-?>", "o", "Lru/yoomoney/sdk/gui/utils/properties/TextValueProperty;", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", "Landroid/graphics/drawable/Drawable;", "value", TtmlNode.TAG_P, "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "icon", CampaignEx.JSON_KEY_AD_Q, "getImage", "setImage", "image", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getRoot", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "root", "Landroid/widget/TextView;", "getTitleTextView", "()Landroid/widget/TextView;", "titleTextView", "Landroid/widget/ImageView;", "getImageImageView", "()Landroid/widget/ImageView;", "imageImageView", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ShoppingCardSmall extends ShoppingCardBaseSmall {

    /* JADX INFO: renamed from: r */
    static final /* synthetic */ KProperty[] f191087r = {Reflection.m151771f(new MutablePropertyReference1Impl(ShoppingCardSmall.class, "title", "getTitle()Ljava/lang/CharSequence;", 0))};

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private AbstractIconImageView iconImageView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final TextValueProperty title;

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

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getTitleTextView() {
        View viewFindViewById = findViewById(R.id.f189892d0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.shopping_card_title)");
        return (TextView) viewFindViewById;
    }

    @Nullable
    public final Drawable getIcon() {
        return this.icon;
    }

    @Nullable
    public final Drawable getImage() {
        return this.image;
    }

    @Nullable
    public final CharSequence getTitle() {
        return this.title.getValue(this, f191087r[0]);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, widthMeasureSpec);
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

    public final void setTitle(@Nullable CharSequence charSequence) {
        this.title.setValue(this, f191087r[0], charSequence);
    }
}
