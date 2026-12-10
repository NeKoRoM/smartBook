package com.bytedance.sdk.openadsdk.core.p176wN;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.wN.wN */
/* JADX INFO: loaded from: classes13.dex */
public class C6826wN extends LinearLayout {
    public C6826wN(@NonNull Context context) {
        super(context);
        init();
    }

    public C6826wN(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public C6826wN(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        init();
    }

    private void init() {
        setLayoutDirection(3);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
    }

    @Override // android.widget.LinearLayout
    public void setGravity(int i3) {
        super.setGravity(NjR.YFl(i3));
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(NjR.YFl(this, layoutParams));
    }

    @Override // android.view.View
    public void setPadding(int i3, int i4, int i5, int i6) {
        super.setPaddingRelative(i3, i4, i5, i6);
    }
}
