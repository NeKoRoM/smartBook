package ru.yoomoney.sdk.gui.widget.state_screen;

import android.content.res.ColorStateList;
import android.view.View;
import androidx.annotation.ColorInt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.utils.properties.TextAppearanceProperty;
import ru.yoomoney.sdk.gui.utils.properties.TextValueProperty;
import ru.yoomoney.sdk.gui.widget.button.FlatButtonView;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextCaption1View;
import ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\t\u0010\bR+\u0010\u0010\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0006R/\u0010\u0018\u001a\u0004\u0018\u00010\u00112\b\u0010\n\u001a\u0004\u0018\u00010\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R+\u0010\u001c\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0006R/\u0010 \u001a\u0004\u0018\u00010\u00112\b\u0010\n\u001a\u0004\u0018\u00010\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R.\u0010&\u001a\u0004\u0018\u00010\u00112\b\u0010!\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R*\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00106\u001a\u0002038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006?"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/state_screen/EmptyStateView;", "Lru/yoomoney/sdk/gui/widget/state_screen/AbstractStateView;", "", "color", "", "setActionTextColor", "(I)V", "inflate", "()V", "onViewInflated", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lru/yoomoney/sdk/gui/utils/properties/TextAppearanceProperty;", "getTitleAppearance", "()I", "setTitleAppearance", "titleAppearance", "", "c", "Lru/yoomoney/sdk/gui/utils/properties/TextValueProperty;", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getSubtitleAppearance", "setSubtitleAppearance", "subtitleAppearance", "f", "getSubtitle", "setSubtitle", "subtitle", "value", "g", "Ljava/lang/CharSequence;", "getAction", "setAction", "action", "Lkotlin/Function0;", "h", "Lkotlin/jvm/functions/Function0;", "getActionListener", "()Lkotlin/jvm/functions/Function0;", "setActionListener", "(Lkotlin/jvm/functions/Function0;)V", "actionListener", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "getTitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "titleView", "Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "getSubtitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "subtitleView", "Lru/yoomoney/sdk/gui/widget/button/FlatButtonView;", "getActionView", "()Lru/yoomoney/sdk/gui/widget/button/FlatButtonView;", "actionView", "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "getIconView", "()Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "iconView", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class EmptyStateView extends AbstractStateView {

    /* JADX INFO: renamed from: i */
    static final /* synthetic */ KProperty[] f190582i = {Reflection.m151771f(new MutablePropertyReference1Impl(EmptyStateView.class, "titleAppearance", "getTitleAppearance()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(EmptyStateView.class, "title", "getTitle()Ljava/lang/CharSequence;", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(EmptyStateView.class, "subtitleAppearance", "getSubtitleAppearance()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(EmptyStateView.class, "subtitle", "getSubtitle()Ljava/lang/CharSequence;", 0))};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TextAppearanceProperty titleAppearance;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TextValueProperty title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final TextAppearanceProperty subtitleAppearance;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final TextValueProperty subtitle;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private CharSequence action;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Function0 actionListener;

    private final FlatButtonView getActionView() {
        View viewFindViewById = findViewById(R.id.f189885a);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.action)");
        return (FlatButtonView) viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextCaption1View getSubtitleView() {
        View viewFindViewById = findViewById(R.id.f189898g0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.subtitle)");
        return (TextCaption1View) viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextBodyView getTitleView() {
        View viewFindViewById = findViewById(R.id.f189904j0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.title)");
        return (TextBodyView) viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final void m166525q(EmptyStateView this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Function0 function0 = this$0.actionListener;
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
        return this.subtitle.getValue(this, f190582i[3]);
    }

    public final int getSubtitleAppearance() {
        return this.subtitleAppearance.getValue(this, f190582i[2]).intValue();
    }

    @Nullable
    public final CharSequence getTitle() {
        return this.title.getValue(this, f190582i[1]);
    }

    public final int getTitleAppearance() {
        return this.titleAppearance.getValue(this, f190582i[0]).intValue();
    }

    @Override // ru.yoomoney.sdk.gui.widget.state_screen.AbstractStateView
    protected void inflate() {
        View.inflate(getContext(), R.layout.f189942o, this);
    }

    @Override // ru.yoomoney.sdk.gui.widget.state_screen.AbstractStateView
    protected void onViewInflated() {
        super.onViewInflated();
        getActionView().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widget.state_screen.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmptyStateView.m166525q(this.f190594b, view);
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
        this.subtitle.setValue(this, f190582i[3], charSequence);
    }

    public final void setSubtitleAppearance(int i3) {
        this.subtitleAppearance.m166283b(this, f190582i[2], i3);
    }

    public final void setTitle(@Nullable CharSequence charSequence) {
        this.title.setValue(this, f190582i[1], charSequence);
    }

    public final void setTitleAppearance(int i3) {
        this.titleAppearance.m166283b(this, f190582i[0], i3);
    }
}
