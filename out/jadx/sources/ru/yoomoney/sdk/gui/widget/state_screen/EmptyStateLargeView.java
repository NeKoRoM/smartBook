package ru.yoomoney.sdk.gui.widget.state_screen;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorInt;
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
import ru.yoomoney.sdk.gui.utils.extensions.TypedArrayExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.utils.properties.TextAppearanceProperty;
import ru.yoomoney.sdk.gui.utils.properties.TextValueProperty;
import ru.yoomoney.sdk.gui.widget.button.FlatButtonView;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextTitle3View;
import ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\r\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0014\u0010\u0013R+\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0011R/\u0010#\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R+\u0010'\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u0017\u001a\u0004\b%\u0010\u0019\"\u0004\b&\u0010\u0011R/\u0010+\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R.\u0010-\u001a\u0004\u0018\u00010\u001c2\b\u0010,\u001a\u0004\u0018\u00010\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010 \"\u0004\b0\u0010\"R*\u00102\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0014\u0010;\u001a\u0002088BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006H"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/state_screen/EmptyStateLargeView;", "Lru/yoomoney/sdk/gui/widget/state_screen/AbstractStateView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/content/res/TypedArray;", "a", "", "m", "(Landroid/content/res/TypedArray;)V", "color", "setActionTextColor", "(I)V", "inflate", "()V", "onViewInflated", "<set-?>", "titleAppearance$delegate", "Lru/yoomoney/sdk/gui/utils/properties/TextAppearanceProperty;", "getTitleAppearance", "()I", "setTitleAppearance", "titleAppearance", "", "title$delegate", "Lru/yoomoney/sdk/gui/utils/properties/TextValueProperty;", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", "subtitleAppearance$delegate", "getSubtitleAppearance", "setSubtitleAppearance", "subtitleAppearance", "subtitle$delegate", "getSubtitle", "setSubtitle", "subtitle", "value", "action", "Ljava/lang/CharSequence;", "getAction", "setAction", "Lkotlin/Function0;", "actionListener", "Lkotlin/jvm/functions/Function0;", "getActionListener", "()Lkotlin/jvm/functions/Function0;", "setActionListener", "(Lkotlin/jvm/functions/Function0;)V", "Lru/yoomoney/sdk/gui/widget/text/TextTitle3View;", "getTitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextTitle3View;", "titleView", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "getSubtitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "subtitleView", "Lru/yoomoney/sdk/gui/widget/button/FlatButtonView;", "getActionView", "()Lru/yoomoney/sdk/gui/widget/button/FlatButtonView;", "actionView", "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "getIconView", "()Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "iconView", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class EmptyStateLargeView extends AbstractStateView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m151771f(new MutablePropertyReference1Impl(EmptyStateLargeView.class, "titleAppearance", "getTitleAppearance()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(EmptyStateLargeView.class, "title", "getTitle()Ljava/lang/CharSequence;", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(EmptyStateLargeView.class, "subtitleAppearance", "getSubtitleAppearance()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(EmptyStateLargeView.class, "subtitle", "getSubtitle()Ljava/lang/CharSequence;", 0))};

    @Nullable
    private CharSequence action;

    @Nullable
    private Function0<Unit> actionListener;

    /* JADX INFO: renamed from: subtitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final TextValueProperty subtitle;

    /* JADX INFO: renamed from: subtitleAppearance$delegate, reason: from kotlin metadata */
    @NotNull
    private final TextAppearanceProperty subtitleAppearance;

    /* JADX INFO: renamed from: title$delegate, reason: from kotlin metadata */
    @NotNull
    private final TextValueProperty title;

    /* JADX INFO: renamed from: titleAppearance$delegate, reason: from kotlin metadata */
    @NotNull
    private final TextAppearanceProperty titleAppearance;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EmptyStateLargeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyStateLargeView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.titleAppearance = new TextAppearanceProperty(new Function0<TextView>() { // from class: ru.yoomoney.sdk.gui.widget.state_screen.EmptyStateLargeView$titleAppearance$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextView invoke() {
                return this.f190576g.getTitleView();
            }
        });
        this.title = new TextValueProperty(new Function0<TextView>() { // from class: ru.yoomoney.sdk.gui.widget.state_screen.EmptyStateLargeView$title$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextView invoke() {
                return this.f190575g.getTitleView();
            }
        });
        this.subtitleAppearance = new TextAppearanceProperty(new Function0<TextView>() { // from class: ru.yoomoney.sdk.gui.widget.state_screen.EmptyStateLargeView$subtitleAppearance$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextView invoke() {
                return this.f190574g.getSubtitleView();
            }
        });
        this.subtitle = new TextValueProperty(new Function0<TextView>() { // from class: ru.yoomoney.sdk.gui.widget.state_screen.EmptyStateLargeView$subtitle$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextView invoke() {
                return this.f190573g.getSubtitleView();
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.f189998G3, i3, 0);
        Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…m_State, defStyleAttr, 0)");
        m166513m(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ EmptyStateLargeView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? R.attr.f189773E : i3);
    }

    private final FlatButtonView getActionView() {
        View viewFindViewById = findViewById(R.id.f189885a);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.action)");
        return (FlatButtonView) viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextBodyView getSubtitleView() {
        View viewFindViewById = findViewById(R.id.f189898g0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.subtitle)");
        return (TextBodyView) viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextTitle3View getTitleView() {
        View viewFindViewById = findViewById(R.id.f189904j0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.title)");
        return (TextTitle3View) viewFindViewById;
    }

    /* JADX INFO: renamed from: m */
    private final void m166513m(TypedArray a3) {
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        setIcon(TypedArrayExtensions.m166270a(a3, context, R.styleable.f190018K3));
        setTitleAppearance(a3.getResourceId(R.styleable.f190008I3, -1));
        setTitle(a3.getString(R.styleable.f190028M3));
        setSubtitleAppearance(a3.getResourceId(R.styleable.f190003H3, -1));
        setSubtitle(a3.getString(R.styleable.f190023L3));
        setAction(a3.getString(R.styleable.f190013J3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m166514p(EmptyStateLargeView this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Function0<Unit> function0 = this$0.actionListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Nullable
    public final CharSequence getAction() {
        return this.action;
    }

    @Nullable
    public final Function0<Unit> getActionListener() {
        return this.actionListener;
    }

    @Override // ru.yoomoney.sdk.gui.widget.state_screen.AbstractStateView
    @NotNull
    protected AbstractIconImageView getIconView() {
        View viewFindViewById = findViewById(R.id.f189861C);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.icon)");
        return (AbstractIconImageView) viewFindViewById;
    }

    @Nullable
    public final CharSequence getSubtitle() {
        return this.subtitle.getValue(this, $$delegatedProperties[3]);
    }

    public final int getSubtitleAppearance() {
        return this.subtitleAppearance.getValue(this, $$delegatedProperties[2]).intValue();
    }

    @Nullable
    public final CharSequence getTitle() {
        return this.title.getValue(this, $$delegatedProperties[1]);
    }

    public final int getTitleAppearance() {
        return this.titleAppearance.getValue(this, $$delegatedProperties[0]).intValue();
    }

    @Override // ru.yoomoney.sdk.gui.widget.state_screen.AbstractStateView
    protected void inflate() {
        View.inflate(getContext(), R.layout.f189940m, this);
    }

    @Override // ru.yoomoney.sdk.gui.widget.state_screen.AbstractStateView
    protected void onViewInflated() {
        getActionView().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widget.state_screen.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmptyStateLargeView.m166514p(this.f190593b, view);
            }
        });
    }

    public final void setAction(@Nullable CharSequence charSequence) {
        Unit unit;
        this.action = charSequence;
        FlatButtonView actionView = getActionView();
        if (charSequence != null) {
            ViewExtensions.m166279i(actionView);
            actionView.setText(charSequence);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            ViewExtensions.m166275e(actionView);
        }
    }

    public final void setActionListener(@Nullable Function0<Unit> function0) {
        this.actionListener = function0;
    }

    public final void setActionTextColor(@ColorInt int color) {
        FlatButtonView actionView = getActionView();
        actionView.setIconStateColor(ColorStateList.valueOf(color));
        actionView.setTextColor(color);
    }

    public final void setSubtitle(@Nullable CharSequence charSequence) {
        this.subtitle.setValue(this, $$delegatedProperties[3], charSequence);
    }

    public final void setSubtitleAppearance(int i3) {
        this.subtitleAppearance.m166283b(this, $$delegatedProperties[2], i3);
    }

    public final void setTitle(@Nullable CharSequence charSequence) {
        this.title.setValue(this, $$delegatedProperties[1], charSequence);
    }

    public final void setTitleAppearance(int i3) {
        this.titleAppearance.m166283b(this, $$delegatedProperties[0], i3);
    }
}
