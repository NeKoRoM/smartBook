package ru.yoomoney.sdk.gui.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.widget.button.FlatAlertButtonView;
import ru.yoomoney.sdk.gui.widget.button.FlatButtonView;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0018\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u001d\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010)\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010,\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\"R\u0017\u0010/\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b.\u0010(R\u0016\u00102\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/YmAlertDialogView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "a", "(Landroid/content/Context;)I", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Landroidx/appcompat/widget/AppCompatTextView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/appcompat/widget/AppCompatTextView;", "getTitleView", "()Landroidx/appcompat/widget/AppCompatTextView;", "titleView", "c", "getMessageView", "messageView", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/widget/FrameLayout;", "getAdditionalContentView", "()Landroid/widget/FrameLayout;", "additionalContentView", "Lru/yoomoney/sdk/gui/widget/button/FlatButtonView;", "f", "Lru/yoomoney/sdk/gui/widget/button/FlatButtonView;", "getButtonPositive", "()Lru/yoomoney/sdk/gui/widget/button/FlatButtonView;", "buttonPositive", "Lru/yoomoney/sdk/gui/widget/button/FlatAlertButtonView;", "g", "Lru/yoomoney/sdk/gui/widget/button/FlatAlertButtonView;", "getButtonPositiveAlert", "()Lru/yoomoney/sdk/gui/widget/button/FlatAlertButtonView;", "buttonPositiveAlert", "h", "getButtonNegative", "buttonNegative", "i", "getButtonNegativeAlert", "buttonNegativeAlert", "j", "I", "adjustedWidth", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class YmAlertDialogView extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AppCompatTextView titleView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AppCompatTextView messageView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FrameLayout additionalContentView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final FlatButtonView buttonPositive;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final FlatAlertButtonView buttonPositiveAlert;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final FlatButtonView buttonNegative;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final FlatAlertButtonView buttonNegativeAlert;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int adjustedWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YmAlertDialogView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m151744j(context, "context");
        View.inflate(context, R.layout.f189933f, this);
        View viewFindViewById = findViewById(R.id.f189904j0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.title)");
        this.titleView = (AppCompatTextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f189921t);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(R.id.content)");
        this.messageView = (AppCompatTextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f189887b);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(R.id.additional_content)");
        this.additionalContentView = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f189917q);
        Intrinsics.m151743i(viewFindViewById4, "findViewById(R.id.button_positive)");
        this.buttonPositive = (FlatButtonView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.f189919r);
        Intrinsics.m151743i(viewFindViewById5, "findViewById(R.id.button_positive_alert)");
        this.buttonPositiveAlert = (FlatAlertButtonView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.f189913o);
        Intrinsics.m151743i(viewFindViewById6, "findViewById(R.id.button_negative)");
        this.buttonNegative = (FlatButtonView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.f189915p);
        Intrinsics.m151743i(viewFindViewById7, "findViewById(R.id.button_negative_alert)");
        this.buttonNegativeAlert = (FlatAlertButtonView) viewFindViewById7;
        setBackground(AppCompatResources.m875b(context, R.drawable.f189842a));
        this.adjustedWidth = m166176a(context);
    }

    public /* synthetic */ YmAlertDialogView(Context context, AttributeSet attributeSet, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: renamed from: a */
    private final int m166176a(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        int i3 = displayMetrics.widthPixels;
        float f3 = i3 / displayMetrics.density;
        TypedValue typedValue = new TypedValue();
        if (360.0f <= f3 && f3 <= 600.0f) {
            return resources.getDimensionPixelSize(R.dimen.f189824c);
        }
        resources.getValue(R.dimen.f189825d, typedValue, true);
        return (int) (i3 * typedValue.getFloat());
    }

    @NotNull
    public final FrameLayout getAdditionalContentView() {
        return this.additionalContentView;
    }

    @NotNull
    public final FlatButtonView getButtonNegative() {
        return this.buttonNegative;
    }

    @NotNull
    public final FlatAlertButtonView getButtonNegativeAlert() {
        return this.buttonNegativeAlert;
    }

    @NotNull
    public final FlatButtonView getButtonPositive() {
        return this.buttonPositive;
    }

    @NotNull
    public final FlatAlertButtonView getButtonPositiveAlert() {
        return this.buttonPositiveAlert;
    }

    @NotNull
    public final AppCompatTextView getMessageView() {
        return this.messageView;
    }

    @NotNull
    public final AppCompatTextView getTitleView() {
        return this.titleView;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.adjustedWidth, 1073741824), heightMeasureSpec);
    }
}
