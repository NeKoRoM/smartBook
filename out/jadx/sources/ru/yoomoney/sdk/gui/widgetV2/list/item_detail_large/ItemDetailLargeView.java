package ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.TextViewExtensions;
import ru.yoomoney.sdk.gui.utils.properties.TextAppearanceProperty;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextCaption1View;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasSubTitle;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasSubValue;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasValue;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\r\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B'\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0010J!\u0010\u0012\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u0010R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u0010-\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010)R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010'\u001a\u0004\b0\u00101R\u001b\u00105\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010'\u001a\u0004\b4\u00101R\u001b\u0010:\u001a\u0002068DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b7\u0010'\u001a\u0004\b8\u00109R+\u0010B\u001a\u00020\n2\u0006\u0010;\u001a\u00020\n8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR+\u0010F\u001a\u00020\n2\u0006\u0010;\u001a\u00020\n8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?\"\u0004\bE\u0010AR+\u0010J\u001a\u00020\n2\u0006\u0010;\u001a\u00020\n8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bG\u0010=\u001a\u0004\bH\u0010?\"\u0004\bI\u0010AR+\u0010N\u001a\u00020\n2\u0006\u0010;\u001a\u00020\n8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bK\u0010=\u001a\u0004\bL\u0010?\"\u0004\bM\u0010AR*\u0010T\u001a\u00020\n2\u0006\u0010O\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010?\"\u0004\bS\u0010AR(\u0010Z\u001a\u0004\u0018\u00010U2\b\u0010O\u001a\u0004\u0018\u00010U8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR(\u0010]\u001a\u0004\u0018\u00010U2\b\u0010O\u001a\u0004\u0018\u00010U8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b[\u0010W\"\u0004\b\\\u0010YR(\u0010O\u001a\u0004\u0018\u00010U2\b\u0010O\u001a\u0004\u0018\u00010U8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b^\u0010W\"\u0004\b_\u0010YR(\u0010b\u001a\u0004\u0018\u00010U2\b\u0010O\u001a\u0004\u0018\u00010U8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b`\u0010W\"\u0004\ba\u0010Y¨\u0006c"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/list/item_detail_large/ItemDetailLargeView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasTitle;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasSubTitle;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasValue;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasSubValue;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "inflate", "()V", "onViewInflated", "r", "(Landroid/util/AttributeSet;I)V", "", "enabled", "setEnabled", "(Z)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "contentDescription", "setValueContentDescription", "(Ljava/lang/String;)V", "Landroid/content/res/TypedArray;", "a", "s", "(Landroid/content/res/TypedArray;)V", "t", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "getTitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "titleView", "c", "getValueView", "valueView", "Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getSubTitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "subTitleView", "f", "getSubValueView", "subValueView", "Landroid/widget/FrameLayout;", "g", "getIconContainer", "()Landroid/widget/FrameLayout;", "iconContainer", "<set-?>", "h", "Lru/yoomoney/sdk/gui/utils/properties/TextAppearanceProperty;", "getTitleAppearance", "()I", "setTitleAppearance", "(I)V", "titleAppearance", "i", "getSubtitleAppearance", "setSubtitleAppearance", "subtitleAppearance", "j", "getValueAppearance", "setValueAppearance", "valueAppearance", CampaignEx.JSON_KEY_AD_K, "getSubvalueAppearance", "setSubvalueAppearance", "subvalueAppearance", "value", "l", "I", "getSubTitleMaxLines", "setSubTitleMaxLines", "subTitleMaxLines", "", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", "getSubTitle", "setSubTitle", "subTitle", "getValue", "setValue", "getSubValue", "setSubValue", "subValue", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class ItemDetailLargeView extends ConstraintLayout implements HasTitle, HasSubTitle, HasValue, HasSubValue {

    /* JADX INFO: renamed from: m */
    static final /* synthetic */ KProperty[] f190888m = {Reflection.m151771f(new MutablePropertyReference1Impl(ItemDetailLargeView.class, "titleAppearance", "getTitleAppearance()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ItemDetailLargeView.class, "subtitleAppearance", "getSubtitleAppearance()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ItemDetailLargeView.class, "valueAppearance", "getValueAppearance()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ItemDetailLargeView.class, "subvalueAppearance", "getSubvalueAppearance()I", 0))};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy titleView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy valueView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy subTitleView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy subValueView;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy iconContainer;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final TextAppearanceProperty titleAppearance;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final TextAppearanceProperty subtitleAppearance;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final TextAppearanceProperty valueAppearance;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final TextAppearanceProperty subvalueAppearance;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int subTitleMaxLines;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemDetailLargeView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.titleView = LazyKt.m150666b(new Function0<TextBodyView>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemDetailLargeView$titleView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextBodyView invoke() {
                return (TextBodyView) this.f190905g.findViewById(R.id.f189904j0);
            }
        });
        this.valueView = LazyKt.m150666b(new Function0<TextBodyView>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemDetailLargeView$valueView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextBodyView invoke() {
                return (TextBodyView) this.f190907g.findViewById(R.id.f189912n0);
            }
        });
        this.subTitleView = LazyKt.m150666b(new Function0<TextCaption1View>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemDetailLargeView$subTitleView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextCaption1View invoke() {
                return (TextCaption1View) this.f190900g.findViewById(R.id.f189894e0);
            }
        });
        this.subValueView = LazyKt.m150666b(new Function0<TextCaption1View>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemDetailLargeView$subValueView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextCaption1View invoke() {
                return (TextCaption1View) this.f190901g.findViewById(R.id.f189896f0);
            }
        });
        this.iconContainer = LazyKt.m150666b(new Function0<FrameLayout>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemDetailLargeView$iconContainer$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FrameLayout invoke() {
                return (FrameLayout) this.f190899g.findViewById(R.id.f189869K);
            }
        });
        this.titleAppearance = new TextAppearanceProperty(new Function0<TextView>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemDetailLargeView$titleAppearance$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextView invoke() {
                return this.f190904g.getTitleView();
            }
        });
        this.subtitleAppearance = new TextAppearanceProperty(new Function0<TextView>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemDetailLargeView$subtitleAppearance$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextView invoke() {
                return this.f190902g.getSubTitleView();
            }
        });
        this.valueAppearance = new TextAppearanceProperty(new Function0<TextView>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemDetailLargeView$valueAppearance$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextView invoke() {
                return this.f190906g.getValueView();
            }
        });
        this.subvalueAppearance = new TextAppearanceProperty(new Function0<TextView>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemDetailLargeView$subvalueAppearance$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextView invoke() {
                return this.f190903g.getSubValueView();
            }
        });
        this.subTitleMaxLines = 1;
        inflate();
        onViewInflated();
        m166758r(attributeSet, i3);
    }

    public /* synthetic */ ItemDetailLargeView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextCaption1View getSubTitleView() {
        Object value = this.subTitleView.getValue();
        Intrinsics.m151743i(value, "<get-subTitleView>(...)");
        return (TextCaption1View) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextCaption1View getSubValueView() {
        Object value = this.subValueView.getValue();
        Intrinsics.m151743i(value, "<get-subValueView>(...)");
        return (TextCaption1View) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextBodyView getTitleView() {
        Object value = this.titleView.getValue();
        Intrinsics.m151743i(value, "<get-titleView>(...)");
        return (TextBodyView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextBodyView getValueView() {
        Object value = this.valueView.getValue();
        Intrinsics.m151743i(value, "<get-valueView>(...)");
        return (TextBodyView) value;
    }

    /* JADX INFO: renamed from: t */
    private final void m166757t() {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.m26177p(this);
        constraintSet.m26175n(getTitleView().getId(), 3);
        constraintSet.m26175n(getTitleView().getId(), 4);
        if (getSubTitleView().getVisibility() == 8 && getSubValueView().getVisibility() == 8) {
            constraintSet.m26180s(getTitleView().getId(), 3, getId(), 3);
            constraintSet.m26180s(getTitleView().getId(), 4, getId(), 4);
        }
        constraintSet.m26171i(this);
    }

    @NotNull
    protected final FrameLayout getIconContainer() {
        Object value = this.iconContainer.getValue();
        Intrinsics.m151743i(value, "<get-iconContainer>(...)");
        return (FrameLayout) value;
    }

    @Nullable
    public CharSequence getSubTitle() {
        return getSubTitleView().getText();
    }

    public final int getSubTitleMaxLines() {
        return this.subTitleMaxLines;
    }

    @Nullable
    public CharSequence getSubValue() {
        return getSubValueView().getText();
    }

    public int getSubtitleAppearance() {
        return this.subtitleAppearance.getValue(this, f190888m[1]).intValue();
    }

    public int getSubvalueAppearance() {
        return this.subvalueAppearance.getValue(this, f190888m[3]).intValue();
    }

    @Nullable
    public CharSequence getTitle() {
        return getTitleView().getText();
    }

    public int getTitleAppearance() {
        return this.titleAppearance.getValue(this, f190888m[0]).intValue();
    }

    @Nullable
    public CharSequence getValue() {
        return getValueView().getText();
    }

    public int getValueAppearance() {
        return this.valueAppearance.getValue(this, f190888m[2]).intValue();
    }

    protected void inflate() {
        View.inflate(getContext(), R.layout.f189945r, this);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        getValueView().setMaxWidth(View.MeasureSpec.getSize(widthMeasureSpec) / 2);
        getSubValueView().setMaxWidth(View.MeasureSpec.getSize(widthMeasureSpec) / 2);
    }

    protected void onViewInflated() {
        if (getId() == -1) {
            setId(View.generateViewId());
        }
    }

    /* JADX INFO: renamed from: r */
    protected void m166758r(AttributeSet attrs, int defStyleAttr) {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setMinHeight(getResources().getDimensionPixelSize(R.dimen.f189827f));
        setBackground(AppCompatResources.m875b(getContext(), R.drawable.f189845d));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f189836o);
        setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attrs, R.styleable.f189982D2, defStyleAttr, 0);
        Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…,\n            0\n        )");
        mo166759s(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: s */
    protected void mo166759s(TypedArray a3) {
        Intrinsics.m151744j(a3, "a");
        setTitleAppearance(a3.getResourceId(R.styleable.f189997G2, -1));
        setSubtitleAppearance(a3.getResourceId(R.styleable.f189987E2, -1));
        setValueAppearance(a3.getResourceId(R.styleable.f190002H2, -1));
        setSubvalueAppearance(a3.getResourceId(R.styleable.f189992F2, -1));
        setSubTitleMaxLines(a3.getInt(R.styleable.f190095b3, 1));
        setTitle(a3.getText(R.styleable.f190110e3));
        setSubTitle(a3.getText(R.styleable.f190090a3));
        setValue(a3.getText(R.styleable.f190120g3));
        setSubValue(a3.getText(R.styleable.f190100c3));
        setEnabled(a3.getBoolean(R.styleable.f190047Q2, true));
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        float f3 = enabled ? 1.0f : 0.3f;
        getTitleView().setAlpha(f3);
        getSubTitleView().setAlpha(f3);
        getValueView().setAlpha(f3);
        getSubValueView().setAlpha(f3);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasSubTitle
    public void setSubTitle(@Nullable CharSequence charSequence) {
        TextViewExtensions.m166268a(getSubTitleView(), charSequence);
        m166757t();
    }

    public final void setSubTitleMaxLines(int i3) {
        this.subTitleMaxLines = i3;
        TextCaption1View subTitleView = getSubTitleView();
        if (i3 <= 0) {
            i3 = Integer.MAX_VALUE;
        }
        subTitleView.setMaxLines(i3);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasSubValue
    public void setSubValue(@Nullable CharSequence charSequence) {
        TextViewExtensions.m166268a(getSubValueView(), charSequence);
        m166757t();
    }

    public void setSubtitleAppearance(int i3) {
        this.subtitleAppearance.m166283b(this, f190888m[1], i3);
    }

    public void setSubvalueAppearance(int i3) {
        this.subvalueAppearance.m166283b(this, f190888m[3], i3);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle
    public void setTitle(@Nullable CharSequence charSequence) {
        getTitleView().setText(charSequence);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle
    public void setTitleAppearance(int i3) {
        this.titleAppearance.m166283b(this, f190888m[0], i3);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasValue
    public void setValue(@Nullable CharSequence charSequence) {
        getValueView().setText(charSequence);
    }

    public void setValueAppearance(int i3) {
        this.valueAppearance.m166283b(this, f190888m[2], i3);
    }

    public final void setValueContentDescription(@NotNull String contentDescription) {
        Intrinsics.m151744j(contentDescription, "contentDescription");
        getValueView().setContentDescription(contentDescription);
    }
}
