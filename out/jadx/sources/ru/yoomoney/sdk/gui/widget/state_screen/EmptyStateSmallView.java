package ru.yoomoney.sdk.gui.widget.state_screen;

import android.view.View;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.properties.TextAppearanceProperty;
import ru.yoomoney.sdk.gui.utils.properties.TextValueProperty;
import ru.yoomoney.sdk.gui.widget.text.TextCaption1View;
import ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0004R+\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR/\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/state_screen/EmptyStateSmallView;", "Lru/yoomoney/sdk/gui/widget/state_screen/AbstractStateView;", "", "inflate", "()V", "onViewInflated", "", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lru/yoomoney/sdk/gui/utils/properties/TextAppearanceProperty;", "getTitleAppearance", "()I", "setTitleAppearance", "(I)V", "titleAppearance", "", "c", "Lru/yoomoney/sdk/gui/utils/properties/TextValueProperty;", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", "Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "getTitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "titleView", "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "getIconView", "()Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "iconView", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class EmptyStateSmallView extends AbstractStateView {

    /* JADX INFO: renamed from: d */
    static final /* synthetic */ KProperty[] f190577d = {Reflection.m151771f(new MutablePropertyReference1Impl(EmptyStateSmallView.class, "titleAppearance", "getTitleAppearance()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(EmptyStateSmallView.class, "title", "getTitle()Ljava/lang/CharSequence;", 0))};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TextAppearanceProperty titleAppearance;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TextValueProperty title;

    /* JADX INFO: Access modifiers changed from: private */
    public final TextCaption1View getTitleView() {
        View viewFindViewById = findViewById(R.id.f189904j0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.title)");
        return (TextCaption1View) viewFindViewById;
    }

    @Override // ru.yoomoney.sdk.gui.widget.state_screen.AbstractStateView
    @NotNull
    protected AbstractIconImageView getIconView() {
        View viewFindViewById = findViewById(R.id.f189861C);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.icon)");
        return (AbstractIconImageView) viewFindViewById;
    }

    @Nullable
    public final CharSequence getTitle() {
        return this.title.getValue(this, f190577d[1]);
    }

    public final int getTitleAppearance() {
        return this.titleAppearance.getValue(this, f190577d[0]).intValue();
    }

    @Override // ru.yoomoney.sdk.gui.widget.state_screen.AbstractStateView
    protected void inflate() {
        View.inflate(getContext(), R.layout.f189941n, this);
    }

    @Override // ru.yoomoney.sdk.gui.widget.state_screen.AbstractStateView
    protected void onViewInflated() {
        super.onViewInflated();
        setMinHeight(getResources().getDimensionPixelOffset(R.dimen.f189826e));
    }

    public final void setTitle(@Nullable CharSequence charSequence) {
        this.title.setValue(this, f190577d[1], charSequence);
    }

    public final void setTitleAppearance(int i3) {
        this.titleAppearance.m166283b(this, f190577d[0], i3);
    }
}
