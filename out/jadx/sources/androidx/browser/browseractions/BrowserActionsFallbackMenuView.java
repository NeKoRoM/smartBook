package androidx.browser.browseractions;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.browser.R;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
@Deprecated
public class BrowserActionsFallbackMenuView extends LinearLayout {

    /* JADX INFO: renamed from: b */
    private final int f3673b;

    /* JADX INFO: renamed from: c */
    private final int f3674c;

    public BrowserActionsFallbackMenuView(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3673b = getResources().getDimensionPixelOffset(R.dimen.f3642b);
        this.f3674c = getResources().getDimensionPixelOffset(R.dimen.f3641a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(getResources().getDisplayMetrics().widthPixels - (this.f3673b * 2), this.f3674c), 1073741824), i4);
    }
}
