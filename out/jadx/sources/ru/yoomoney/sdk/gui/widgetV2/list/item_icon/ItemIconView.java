package ru.yoomoney.sdk.gui.widgetV2.list.item_icon;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.utils.properties.TextAppearanceProperty;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasRightIcon;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0013\u0010\u0012J!\u0010\u0014\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010,R+\u00105\u001a\u00020\b2\u0006\u0010.\u001a\u00020\b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R.\u0010>\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001068\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R*\u0010C\u001a\u00020\b2\u0006\u00107\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u00102\"\u0004\bB\u00104R(\u0010I\u001a\u0004\u0018\u00010D2\b\u00107\u001a\u0004\u0018\u00010D8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010O\u001a\u0004\u0018\u00010J2\b\u00107\u001a\u0004\u0018\u00010J8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bK\u0010L\"\u0004\bM\u0010N¨\u0006P"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/list/item_icon/ItemIconView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasTitle;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasRightIcon;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function0;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setRightIconClickListener", "(Lkotlin/jvm/functions/Function0;)V", "inflate", "()V", "onViewInflated", TtmlNode.TAG_P, "(Landroid/util/AttributeSet;I)V", "Landroid/content/res/TypedArray;", "a", CampaignEx.JSON_KEY_AD_Q, "(Landroid/content/res/TypedArray;)V", "", "enabled", "setEnabled", "(Z)V", "Landroidx/appcompat/widget/AppCompatImageView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "getIconView", "()Landroidx/appcompat/widget/AppCompatImageView;", "iconView", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "c", "getTitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "titleView", "Landroid/widget/FrameLayout;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getIconContainer", "()Landroid/widget/FrameLayout;", "iconContainer", "<set-?>", "f", "Lru/yoomoney/sdk/gui/utils/properties/TextAppearanceProperty;", "getTitleAppearance", "()I", "setTitleAppearance", "(I)V", "titleAppearance", "Landroid/content/res/ColorStateList;", "value", "g", "Landroid/content/res/ColorStateList;", "getRightIconTint", "()Landroid/content/res/ColorStateList;", "setRightIconTint", "(Landroid/content/res/ColorStateList;)V", "rightIconTint", "h", "I", "getTitleMaxLines", "setTitleMaxLines", "titleMaxLines", "", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "icon", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class ItemIconView extends ConstraintLayout implements HasTitle, HasRightIcon {

    /* JADX INFO: renamed from: i */
    static final /* synthetic */ KProperty[] f190951i = {Reflection.m151771f(new MutablePropertyReference1Impl(ItemIconView.class, "titleAppearance", "getTitleAppearance()I", 0))};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy iconView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy titleView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy iconContainer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final TextAppearanceProperty titleAppearance;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private ColorStateList rightIconTint;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int titleMaxLines;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ItemIconView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemIconView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.iconView = LazyKt.m150666b(new Function0<AppCompatImageView>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemIconView$iconView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AppCompatImageView invoke() {
                return (AppCompatImageView) this.f190959g.findViewById(R.id.f189861C);
            }
        });
        this.titleView = LazyKt.m150666b(new Function0<TextBodyView>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemIconView$titleView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextBodyView invoke() {
                return (TextBodyView) this.f190961g.findViewById(R.id.f189904j0);
            }
        });
        this.iconContainer = LazyKt.m150666b(new Function0<FrameLayout>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemIconView$iconContainer$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FrameLayout invoke() {
                return (FrameLayout) this.f190958g.findViewById(R.id.f189869K);
            }
        });
        this.titleAppearance = new TextAppearanceProperty(new Function0<TextView>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemIconView$titleAppearance$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextView invoke() {
                return this.f190960g.getTitleView();
            }
        });
        this.titleMaxLines = 1;
        inflate();
        onViewInflated();
        m166802p(attributeSet, i3);
    }

    public /* synthetic */ ItemIconView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? R.attr.f189801s : i3);
    }

    private final AppCompatImageView getIconView() {
        Object value = this.iconView.getValue();
        Intrinsics.m151743i(value, "<get-iconView>(...)");
        return (AppCompatImageView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextBodyView getTitleView() {
        Object value = this.titleView.getValue();
        Intrinsics.m151743i(value, "<get-titleView>(...)");
        return (TextBodyView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m166801r(Function0 listener, View view) {
        Intrinsics.m151744j(listener, "$listener");
        listener.invoke();
    }

    @Nullable
    public Drawable getIcon() {
        return getIconView().getDrawable();
    }

    @NotNull
    protected final FrameLayout getIconContainer() {
        Object value = this.iconContainer.getValue();
        Intrinsics.m151743i(value, "<get-iconContainer>(...)");
        return (FrameLayout) value;
    }

    @Nullable
    public ColorStateList getRightIconTint() {
        return this.rightIconTint;
    }

    @Nullable
    public CharSequence getTitle() {
        return getTitleView().getText();
    }

    public int getTitleAppearance() {
        return this.titleAppearance.getValue(this, f190951i[0]).intValue();
    }

    public final int getTitleMaxLines() {
        return this.titleMaxLines;
    }

    protected void inflate() {
        View.inflate(getContext(), R.layout.f189946s, this);
    }

    protected void onViewInflated() {
    }

    /* JADX INFO: renamed from: p */
    protected void m166802p(AttributeSet attrs, int defStyleAttr) {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setMinHeight(getResources().getDimensionPixelSize(R.dimen.f189826e));
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attrs, R.styleable.f189982D2, defStyleAttr, 0);
        Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…,\n            0\n        )");
        mo166803q(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: q */
    protected void mo166803q(TypedArray a3) {
        Intrinsics.m151744j(a3, "a");
        setTitleAppearance(a3.getResourceId(R.styleable.f189997G2, -1));
        setTitle(a3.getText(R.styleable.f190110e3));
        setIcon(a3.getDrawable(R.styleable.f190077X2));
        setRightIconTint(a3.getColorStateList(R.styleable.f190085Z2));
        setTitleMaxLines(a3.getInt(R.styleable.f190115f3, 1));
        setEnabled(a3.getBoolean(R.styleable.f190047Q2, true));
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        getIconView().setEnabled(enabled);
        getTitleView().setAlpha(enabled ? 1.0f : 0.3f);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasRightIcon
    public void setIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            DrawableExtensions.m166260b(drawable, getRightIconTint());
        }
        ViewExtensions.m166278h(getIconView(), drawable != null);
        getIconView().setImageDrawable(drawable);
    }

    public final void setRightIconClickListener(@NotNull final Function0<Unit> listener) {
        Intrinsics.m151744j(listener, "listener");
        getIconView().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_icon.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItemIconView.m166801r(listener, view);
            }
        });
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasRightIcon
    public void setRightIconTint(@Nullable ColorStateList colorStateList) {
        this.rightIconTint = colorStateList;
        Drawable icon = getIcon();
        if (icon != null) {
            DrawableExtensions.m166260b(icon, colorStateList);
        }
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle
    public void setTitle(@Nullable CharSequence charSequence) {
        getTitleView().setText(charSequence);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle
    public void setTitleAppearance(int i3) {
        this.titleAppearance.m166283b(this, f190951i[0], i3);
    }

    public final void setTitleMaxLines(int i3) {
        getTitleView().setMaxLines(i3 > 0 ? i3 : Integer.MAX_VALUE);
        this.titleMaxLines = i3;
    }
}
