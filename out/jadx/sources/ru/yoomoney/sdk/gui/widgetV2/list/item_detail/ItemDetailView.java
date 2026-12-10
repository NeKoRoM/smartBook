package ru.yoomoney.sdk.gui.widgetV2.list.item_detail;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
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
import ru.yoomoney.sdk.gui.utils.properties.TextAppearanceProperty;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasValue;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\r\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0010\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010&\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\"R\u001b\u0010+\u001a\u00020'8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b)\u0010*R+\u00103\u001a\u00020\b2\u0006\u0010,\u001a\u00020\b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R+\u00107\u001a\u00020\b2\u0006\u0010,\u001a\u00020\b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010.\u001a\u0004\b5\u00100\"\u0004\b6\u00102R*\u0010=\u001a\u00020\b2\u0006\u00108\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u00100\"\u0004\b<\u00102R(\u0010C\u001a\u0004\u0018\u00010>2\b\u00108\u001a\u0004\u0018\u00010>8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR(\u00108\u001a\u0004\u0018\u00010>2\b\u00108\u001a\u0004\u0018\u00010>8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bD\u0010@\"\u0004\bE\u0010B¨\u0006F"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/list/item_detail/ItemDetailView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasTitle;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasValue;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "inflate", "()V", "onViewInflated", TtmlNode.TAG_P, "(Landroid/util/AttributeSet;I)V", "", "enabled", "setEnabled", "(Z)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/content/res/TypedArray;", "a", CampaignEx.JSON_KEY_AD_Q, "(Landroid/content/res/TypedArray;)V", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "getTitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "titleView", "c", "getValueView", "valueView", "Landroid/widget/FrameLayout;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getIconContainer", "()Landroid/widget/FrameLayout;", "iconContainer", "<set-?>", "f", "Lru/yoomoney/sdk/gui/utils/properties/TextAppearanceProperty;", "getTitleAppearance", "()I", "setTitleAppearance", "(I)V", "titleAppearance", "g", "getValueAppearance", "setValueAppearance", "valueAppearance", "value", "h", "I", "getTitleMaxLines", "setTitleMaxLines", "titleMaxLines", "", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", "getValue", "setValue", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class ItemDetailView extends ConstraintLayout implements HasTitle, HasValue {

    /* JADX INFO: renamed from: i */
    static final /* synthetic */ KProperty[] f190870i = {Reflection.m151771f(new MutablePropertyReference1Impl(ItemDetailView.class, "titleAppearance", "getTitleAppearance()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ItemDetailView.class, "valueAppearance", "getValueAppearance()I", 0))};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy titleView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy valueView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy iconContainer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final TextAppearanceProperty titleAppearance;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final TextAppearanceProperty valueAppearance;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int titleMaxLines;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemDetailView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.titleView = LazyKt.m150666b(new Function0<TextBodyView>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemDetailView$titleView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextBodyView invoke() {
                return (TextBodyView) this.f190879g.findViewById(R.id.f189904j0);
            }
        });
        this.valueView = LazyKt.m150666b(new Function0<TextBodyView>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemDetailView$valueView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextBodyView invoke() {
                return (TextBodyView) this.f190881g.findViewById(R.id.f189912n0);
            }
        });
        this.iconContainer = LazyKt.m150666b(new Function0<FrameLayout>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemDetailView$iconContainer$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FrameLayout invoke() {
                return (FrameLayout) this.f190877g.findViewById(R.id.f189869K);
            }
        });
        this.titleAppearance = new TextAppearanceProperty(new Function0<TextView>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemDetailView$titleAppearance$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextView invoke() {
                return this.f190878g.getTitleView();
            }
        });
        this.valueAppearance = new TextAppearanceProperty(new Function0<TextView>() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemDetailView$valueAppearance$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextView invoke() {
                return this.f190880g.getValueView();
            }
        });
        this.titleMaxLines = 1;
        inflate();
        onViewInflated();
        m166738p(attributeSet, i3);
    }

    public /* synthetic */ ItemDetailView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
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

    @NotNull
    protected final FrameLayout getIconContainer() {
        Object value = this.iconContainer.getValue();
        Intrinsics.m151743i(value, "<get-iconContainer>(...)");
        return (FrameLayout) value;
    }

    @Nullable
    public CharSequence getTitle() {
        return getTitleView().getText();
    }

    public int getTitleAppearance() {
        return this.titleAppearance.getValue(this, f190870i[0]).intValue();
    }

    public final int getTitleMaxLines() {
        return this.titleMaxLines;
    }

    @Nullable
    public CharSequence getValue() {
        return getValueView().getText();
    }

    public int getValueAppearance() {
        return this.valueAppearance.getValue(this, f190870i[1]).intValue();
    }

    protected void inflate() {
        View.inflate(getContext(), R.layout.f189944q, this);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        getValueView().setMaxWidth(View.MeasureSpec.getSize(widthMeasureSpec) / 2);
    }

    protected void onViewInflated() {
        if (getId() == -1) {
            setId(View.generateViewId());
        }
    }

    /* JADX INFO: renamed from: p */
    protected void m166738p(AttributeSet attrs, int defStyleAttr) {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setMinHeight(getResources().getDimensionPixelSize(R.dimen.f189826e));
        setBackground(AppCompatResources.m875b(getContext(), R.drawable.f189845d));
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attrs, R.styleable.f189982D2, defStyleAttr, 0);
        Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…,\n            0\n        )");
        mo166739q(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: q */
    protected void mo166739q(TypedArray a3) {
        Intrinsics.m151744j(a3, "a");
        setTitleAppearance(a3.getResourceId(R.styleable.f189997G2, -1));
        setValueAppearance(a3.getResourceId(R.styleable.f190002H2, -1));
        setTitle(a3.getText(R.styleable.f190110e3));
        setValue(a3.getText(R.styleable.f190120g3));
        setTitleMaxLines(a3.getInt(R.styleable.f190115f3, 1));
        setEnabled(a3.getBoolean(R.styleable.f190047Q2, true));
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        float f3 = enabled ? 1.0f : 0.3f;
        getTitleView().setAlpha(f3);
        getValueView().setAlpha(f3);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle
    public void setTitle(@Nullable CharSequence charSequence) {
        getTitleView().setText(charSequence);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle
    public void setTitleAppearance(int i3) {
        this.titleAppearance.m166283b(this, f190870i[0], i3);
    }

    public final void setTitleMaxLines(int i3) {
        getTitleView().setMaxLines(i3 > 0 ? i3 : Integer.MAX_VALUE);
        this.titleMaxLines = i3;
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasValue
    public void setValue(@Nullable CharSequence charSequence) {
        getValueView().setText(charSequence);
    }

    public void setValueAppearance(int i3) {
        this.valueAppearance.m166283b(this, f190870i[1], i3);
    }
}
