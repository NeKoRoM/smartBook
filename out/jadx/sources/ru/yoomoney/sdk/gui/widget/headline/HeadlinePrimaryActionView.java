package ru.yoomoney.sdk.gui.widget.headline;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u00010J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u001a\u001a\u00020\u00118\u0006¢\u0006\u0012\n\u0004\b\u0015\u0010\u0013\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR.\u0010&\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010)\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R$\u0010/\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00061"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryActionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/view/View;", "child", "Landroid/view/ViewGroup$LayoutParams;", "params", "", "addView", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryActionView$OnActionClickListener;", "actionClickListener", "setActionListener", "(Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryActionView$OnActionClickListener;)V", "Landroid/view/View$OnClickListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/View$OnClickListener;", "clickListener", "Landroidx/appcompat/widget/AppCompatTextView;", "c", "Landroidx/appcompat/widget/AppCompatTextView;", "titleView", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getActionView", "()Landroidx/appcompat/widget/AppCompatTextView;", "getActionView$annotations", "()V", "actionView", "f", "Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryActionView$OnActionClickListener;", "actionViewListener", "", "value", "g", "Ljava/lang/CharSequence;", "getAction", "()Ljava/lang/CharSequence;", "setAction", "(Ljava/lang/CharSequence;)V", "action", "getTitle", "setTitle", "title", "", "getActionViewId", "()I", "setActionViewId", "(I)V", "actionViewId", "OnActionClickListener", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class HeadlinePrimaryActionView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final View.OnClickListener clickListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AppCompatTextView titleView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AppCompatTextView actionView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private OnActionClickListener actionViewListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private CharSequence action;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.gui.widget.headline.HeadlinePrimaryActionView$2 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Landroid/view/View;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
    final class C269602 extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: g */
        final /* synthetic */ HeadlinePrimaryActionView f190453g;

        /* JADX INFO: renamed from: b */
        public final void m166428b(View it) {
            Intrinsics.m151744j(it, "it");
            this.f190453g.clickListener.onClick(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m166428b((View) obj);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryActionView$OnActionClickListener;", "", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface OnActionClickListener {
    }

    public static /* synthetic */ void getActionView$annotations() {
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View child, ViewGroup.LayoutParams params) {
        super.addView(child, params);
    }

    @Nullable
    public final CharSequence getAction() {
        return this.actionView.getText();
    }

    @NotNull
    public final AppCompatTextView getActionView() {
        return this.actionView;
    }

    public final int getActionViewId() {
        return this.actionView.getId();
    }

    @NotNull
    public final CharSequence getTitle() {
        CharSequence text = this.titleView.getText();
        Intrinsics.m151743i(text, "titleView.text");
        return text;
    }

    public final void setAction(@Nullable CharSequence charSequence) {
        Unit unit;
        this.action = charSequence;
        AppCompatTextView appCompatTextView = this.actionView;
        if (charSequence != null) {
            ViewExtensions.m166279i(appCompatTextView);
            appCompatTextView.setText(charSequence);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            ViewExtensions.m166275e(appCompatTextView);
        }
    }

    public final void setActionListener(@NotNull OnActionClickListener actionClickListener) {
        Intrinsics.m151744j(actionClickListener, "actionClickListener");
        this.actionViewListener = actionClickListener;
    }

    public final void setActionViewId(int i3) {
        this.actionView.setId(i3);
    }

    public final void setTitle(@NotNull CharSequence value) {
        Intrinsics.m151744j(value, "value");
        this.titleView.setText(value);
    }
}
