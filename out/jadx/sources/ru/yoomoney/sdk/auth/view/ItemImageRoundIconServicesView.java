package ru.yoomoney.sdk.auth.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.api.account.model.Service;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widgetV2.image.IconImageRoundView;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000*\u0001\r\b\u0000\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R0\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u0012\u001a\u0004\u0018\u00010\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, m150671d2 = {"Lru/yoomoney/sdk/auth/view/ItemImageRoundIconServicesView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "holder", "Landroid/graphics/drawable/Drawable;", "holderBackground", "imageLoaderTarget", "ru/yoomoney/sdk/auth/view/ItemImageRoundIconServicesView$imageLoaderTarget$1", "Lru/yoomoney/sdk/auth/view/ItemImageRoundIconServicesView$imageLoaderTarget$1;", "leftIconSize", "leftIconView", "Lru/yoomoney/sdk/gui/widgetV2/image/IconImageRoundView;", "value", "", "leftImageUrl", "getLeftImageUrl", "()Ljava/lang/String;", "setLeftImageUrl", "(Ljava/lang/String;)V", "", "Lru/yoomoney/sdk/auth/api/account/model/Service;", "services", "getServices", "()Ljava/util/List;", "setServices", "(Ljava/util/List;)V", "servicesView", "Lru/yoomoney/sdk/auth/view/ServicesAvatarView;", "", "title", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "titleMargins", "titleView", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ItemImageRoundIconServicesView extends ConstraintLayout {

    @Nullable
    private final Drawable holder;

    @Nullable
    private final Drawable holderBackground;

    @NotNull
    private final ItemImageRoundIconServicesView$imageLoaderTarget$1 imageLoaderTarget;
    private final int leftIconSize;

    @NotNull
    private final IconImageRoundView leftIconView;

    @NotNull
    private String leftImageUrl;

    @NotNull
    private List<Service> services;

    @NotNull
    private final ServicesAvatarView servicesView;
    private final int titleMargins;

    @NotNull
    private final TextBodyView titleView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ItemImageRoundIconServicesView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ItemImageRoundIconServicesView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [ru.yoomoney.sdk.auth.view.ItemImageRoundIconServicesView$imageLoaderTarget$1] */
    @JvmOverloads
    public ItemImageRoundIconServicesView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        int dimensionPixelSize = getResources().getDimensionPixelSize(C26106R.dimen.list_item_icon_size);
        this.leftIconSize = dimensionPixelSize;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(C26106R.dimen.ym_spaceM);
        this.titleMargins = dimensionPixelSize2;
        TextBodyView textBodyView = new TextBodyView(context, null, 0, 6, null);
        textBodyView.setId(ItemImageRoundIconServicesViewKt.ID_TITLE);
        textBodyView.setLayoutParams(new ConstraintLayout.LayoutParams(0, -2));
        textBodyView.setEllipsize(TextUtils.TruncateAt.END);
        textBodyView.setMaxLines(1);
        this.titleView = textBodyView;
        IconImageRoundView iconImageRoundView = new IconImageRoundView(context, null, 0, 6, null);
        iconImageRoundView.setId(ItemImageRoundIconServicesViewKt.ID_LEFT_ICON);
        iconImageRoundView.setLayoutParams(new ConstraintLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize));
        this.leftIconView = iconImageRoundView;
        ServicesAvatarView servicesAvatarView = new ServicesAvatarView(context, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
        servicesAvatarView.setId(ItemImageRoundIconServicesViewKt.ID_SERVICES);
        servicesAvatarView.setLayoutParams(new ConstraintLayout.LayoutParams(-2, -2));
        this.servicesView = servicesAvatarView;
        Drawable drawableM875b = AppCompatResources.m875b(context, C26106R.drawable.ic_round_mask);
        this.holderBackground = drawableM875b != null ? DrawableExtensions.m166259a(drawableM875b, ColorScheme.INSTANCE.getGhostFadeColor(context)) : null;
        Drawable drawableM875b2 = AppCompatResources.m875b(context, C26106R.drawable.auth_ic_contact_l);
        this.holder = drawableM875b2 != null ? DrawableExtensions.m166259a(drawableM875b2, ColorScheme.INSTANCE.getFadeTintColor(context)) : null;
        this.imageLoaderTarget = new Target() { // from class: ru.yoomoney.sdk.auth.view.ItemImageRoundIconServicesView$imageLoaderTarget$1
            @Override // com.squareup.picasso.Target
            public void onBitmapFailed(@NotNull Exception e3, @Nullable Drawable errorDrawable) {
                Intrinsics.m151744j(e3, "e");
            }

            @Override // com.squareup.picasso.Target
            public void onBitmapLoaded(@NotNull Bitmap bitmap, @NotNull Picasso.LoadedFrom from) {
                Intrinsics.m151744j(bitmap, "bitmap");
                Intrinsics.m151744j(from, "from");
                IconImageRoundView iconImageRoundView2 = this.this$0.leftIconView;
                iconImageRoundView2.setBackground(null);
                iconImageRoundView2.setImage(new BitmapDrawable(iconImageRoundView2.getResources(), bitmap));
            }

            @Override // com.squareup.picasso.Target
            public void onPrepareLoad(@Nullable Drawable placeHolderDrawable) {
                IconImageRoundView iconImageRoundView2 = this.this$0.leftIconView;
                ItemImageRoundIconServicesView itemImageRoundIconServicesView = this.this$0;
                iconImageRoundView2.setBackground(itemImageRoundIconServicesView.holderBackground);
                iconImageRoundView2.setImage(itemImageRoundIconServicesView.holder);
            }
        };
        this.leftImageUrl = "";
        this.services = CollectionsKt.m151042n();
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setBackground(AppCompatResources.m875b(context, C26106R.drawable.bg_selectable_item));
        addView(textBodyView);
        addView(iconImageRoundView);
        addView(servicesAvatarView);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.m26177p(this);
        constraintSet.m26180s(ItemImageRoundIconServicesViewKt.ID_LEFT_ICON, 6, 0, 6);
        constraintSet.m26180s(ItemImageRoundIconServicesViewKt.ID_LEFT_ICON, 3, 0, 3);
        constraintSet.m26180s(ItemImageRoundIconServicesViewKt.ID_LEFT_ICON, 4, 0, 4);
        constraintSet.m26180s(ItemImageRoundIconServicesViewKt.ID_TITLE, 3, 0, 3);
        constraintSet.m26180s(ItemImageRoundIconServicesViewKt.ID_TITLE, 4, 0, 4);
        constraintSet.m26181t(ItemImageRoundIconServicesViewKt.ID_TITLE, 6, ItemImageRoundIconServicesViewKt.ID_LEFT_ICON, 7, dimensionPixelSize2);
        constraintSet.m26181t(ItemImageRoundIconServicesViewKt.ID_TITLE, 7, ItemImageRoundIconServicesViewKt.ID_SERVICES, 6, dimensionPixelSize2);
        constraintSet.m26180s(ItemImageRoundIconServicesViewKt.ID_SERVICES, 3, 0, 3);
        constraintSet.m26180s(ItemImageRoundIconServicesViewKt.ID_SERVICES, 4, 0, 4);
        constraintSet.m26180s(ItemImageRoundIconServicesViewKt.ID_SERVICES, 7, 0, 7);
        constraintSet.m26171i(this);
    }

    public /* synthetic */ ItemImageRoundIconServicesView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? R.attr.f189801s : i3);
    }

    @NotNull
    public final String getLeftImageUrl() {
        return this.leftImageUrl;
    }

    @NotNull
    public final List<Service> getServices() {
        return this.services;
    }

    @Nullable
    public final CharSequence getTitle() {
        return this.titleView.getText();
    }

    public final void setLeftImageUrl(@NotNull String value) {
        Intrinsics.m151744j(value, "value");
        Picasso.m119592h().m119600j(Uri.parse(value)).m119635f(this.imageLoaderTarget);
    }

    public final void setServices(@NotNull List<Service> value) {
        Intrinsics.m151744j(value, "value");
        this.servicesView.setVisibility(!value.isEmpty() ? 0 : 8);
        this.servicesView.setServices(value);
    }

    public final void setTitle(@Nullable CharSequence charSequence) {
        this.titleView.setText(charSequence);
    }
}
