package com.bytedance.sdk.openadsdk.component.reward.top;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.utils.C6956GA;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.top.tN */
/* JADX INFO: loaded from: classes5.dex */
public class C6564tN extends View implements YFl<C6564tN> {
    private YFl<C6564tN> YFl;

    public C6564tN(Context context) {
        this(context, null);
    }

    public C6564tN(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C6564tN(Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        setVisibility(8);
        setWillNotDraw(true);
    }

    private void YFl(View view, ViewGroup viewGroup) {
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
        if (view != null) {
            view.setId(C6956GA.VRF);
        }
    }

    public C6564tN YFl(@NonNull Wwa wwa) {
        if (this.YFl != null) {
            return this;
        }
        TopLayoutDislike2 topLayoutDislike2M168350load = new TopLayoutDislike2(getContext()).load(wwa);
        this.YFl = topLayoutDislike2M168350load;
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            YFl(topLayoutDislike2M168350load, (ViewGroup) parent);
        }
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void clickSkip() {
        YFl<C6564tN> yFl = this.YFl;
        if (yFl != null) {
            yFl.clickSkip();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void clickSound() {
        YFl<C6564tN> yFl = this.YFl;
        if (yFl != null) {
            yFl.clickSound();
        }
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public View getCloseButton() {
        YFl<C6564tN> yFl = this.YFl;
        if (yFl != null) {
            return yFl.getCloseButton();
        }
        return null;
    }

    public View getITopLayout() {
        Object obj = this.YFl;
        if (obj instanceof View) {
            return (View) obj;
        }
        return null;
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        setMeasuredDimension(0, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setListener(InterfaceC6558Sg interfaceC6558Sg) {
        YFl<C6564tN> yFl = this.YFl;
        if (yFl != null) {
            yFl.setListener(interfaceC6558Sg);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setShowDislike(boolean z2) {
        YFl<C6564tN> yFl = this.YFl;
        if (yFl != null) {
            yFl.setShowDislike(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setShowSkip(boolean z2) {
        YFl<C6564tN> yFl = this.YFl;
        if (yFl != null) {
            yFl.setShowSkip(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setShowSound(boolean z2) {
        YFl<C6564tN> yFl = this.YFl;
        if (yFl != null) {
            yFl.setShowSound(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setSkipEnable(boolean z2) {
        YFl<C6564tN> yFl = this.YFl;
        if (yFl != null) {
            yFl.setSkipEnable(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setSkipInvisiable() {
        YFl<C6564tN> yFl = this.YFl;
        if (yFl != null) {
            yFl.setSkipInvisiable();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setSkipText(CharSequence charSequence) {
        YFl<C6564tN> yFl = this.YFl;
        if (yFl != null) {
            yFl.setSkipText(charSequence);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setSoundMute(boolean z2) {
        YFl<C6564tN> yFl = this.YFl;
        if (yFl != null) {
            yFl.setSoundMute(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        YFl<C6564tN> yFl = this.YFl;
        if (yFl != null) {
            yFl.setTime(charSequence, charSequence2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void showCloseButton() {
        YFl<C6564tN> yFl = this.YFl;
        if (yFl != null) {
            yFl.showCloseButton();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void showCountDownText() {
        YFl<C6564tN> yFl = this.YFl;
        if (yFl != null) {
            yFl.showCountDownText();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.YFl
    public void showSkipButton() {
        YFl<C6564tN> yFl = this.YFl;
        if (yFl != null) {
            yFl.showSkipButton();
        }
    }
}
