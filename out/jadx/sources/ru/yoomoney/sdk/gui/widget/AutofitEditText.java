package ru.yoomoney.sdk.gui.widget;

import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.json.C13832nb;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002*+J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J/\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\b*\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010)\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u001a\"\u0004\b'\u0010(¨\u0006,"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/AutofitEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "", "o", "()V", C13832nb.f102296q, "", "text", "", "targetWidth", "low", "high", TtmlNode.TAG_P, "(Ljava/lang/CharSequence;FFF)F", "width", "Landroid/text/StaticLayout;", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/CharSequence;F)Landroid/text/StaticLayout;", "m", "(F)F", "", "unit", "size", "setTextSize", "(IF)V", "i", "F", "maxTextSize", "Landroid/text/TextPaint;", "j", "Landroid/text/TextPaint;", "currentPaint", CampaignEx.JSON_KEY_AD_K, ImpressionData.IMPRESSION_DATA_KEY_PRECISION, "", "l", "Z", "autofitting", "value", "setMinTextSize", "(F)V", "minTextSize", "AutofitOnLayoutChangeListener", "AutofitTextWatcher", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AutofitEditText extends AppCompatEditText {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final float maxTextSize;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final TextPaint currentPaint;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final float precision;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private boolean autofitting;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private float minTextSize;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/AutofitEditText$AutofitOnLayoutChangeListener;", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    private final class AutofitOnLayoutChangeListener implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AutofitEditText f190323b;

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            Intrinsics.m151744j(view, "view");
            this.f190323b.m166303o();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/AutofitEditText$AutofitTextWatcher;", "Landroid/text/TextWatcher;", "", "charSequence", "", "start", "count", "after", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "editable", "afterTextChanged", "(Landroid/text/Editable;)V", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    private final class AutofitTextWatcher implements TextWatcher {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AutofitEditText f190324b;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Intrinsics.m151744j(editable, "editable");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int start, int count, int after) {
            Intrinsics.m151744j(charSequence, "charSequence");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int start, int before, int count) {
            Intrinsics.m151744j(charSequence, "charSequence");
            this.f190324b.m166303o();
        }
    }

    /* JADX INFO: renamed from: m */
    private final float m166301m(float f3) {
        return TypedValue.applyDimension(0, f3, getContext().getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: n */
    private final void m166302n() {
        int width;
        CharSequence text;
        if (getMaxLines() <= 0 || getMaxLines() == Integer.MAX_VALUE || (width = (getWidth() - getPaddingLeft()) - getPaddingRight()) <= 0) {
            return;
        }
        TransformationMethod transformationMethod = getTransformationMethod();
        if (transformationMethod == null || (text = transformationMethod.getTransformation(getText(), this)) == null) {
            text = getText();
        }
        float fM166304p = this.maxTextSize;
        this.currentPaint.set(getPaint());
        this.currentPaint.setTextSize(this.maxTextSize);
        if (text != null && ((getMaxLines() == 1 && this.currentPaint.measureText(text, 0, text.length()) > width) || m166305q(text, width).getLineCount() > getMaxLines())) {
            fM166304p = m166304p(text, width, 0.0f, fM166304p);
        }
        float f3 = this.minTextSize;
        if (fM166304p < f3) {
            fM166304p = f3;
        }
        setTextSize(0, fM166304p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final void m166303o() {
        this.autofitting = true;
        m166302n();
        this.autofitting = false;
    }

    /* JADX INFO: renamed from: p */
    private final float m166304p(CharSequence text, float targetWidth, float low, float high) {
        float f3 = (low + high) / 2.0f;
        this.currentPaint.setTextSize(m166301m(f3));
        StaticLayout staticLayoutM166305q = m166305q(text, targetWidth);
        IntRange intRangeU = RangesKt.m151920u(0, staticLayoutM166305q.getLineCount());
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(intRangeU, 10));
        Iterator<Integer> it = intRangeU.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(staticLayoutM166305q.getLineWidth(((IntIterator) it).mo2657a())));
        }
        Float fL0 = CollectionsKt.m151098L0(arrayList);
        float fFloatValue = fL0 != null ? fL0.floatValue() : 0.0f;
        if (staticLayoutM166305q.getLineCount() > getMaxLines()) {
            return high - low < this.precision ? low : m166304p(text, targetWidth, low, f3);
        }
        if (staticLayoutM166305q.getLineCount() < getMaxLines()) {
            return m166304p(text, targetWidth, f3, high);
        }
        if (high - low < this.precision) {
            return low;
        }
        if (fFloatValue > targetWidth) {
            return m166304p(text, targetWidth, low, f3);
        }
        return fFloatValue < targetWidth ? m166304p(text, targetWidth, f3, high) : f3;
    }

    /* JADX INFO: renamed from: q */
    private final StaticLayout m166305q(CharSequence text, float width) {
        return new StaticLayout(text, this.currentPaint, (int) width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private final void setMinTextSize(float f3) {
        this.minTextSize = m166301m(f3);
    }

    @Override // android.widget.TextView
    public void setTextSize(int unit, float size) {
        super.setTextSize(unit, size);
        if (this.autofitting) {
            return;
        }
        setTextSize(m166301m(size));
    }
}
