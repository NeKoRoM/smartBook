package com.bytedance.sdk.openadsdk.p188tN;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes10.dex */
public class YFl extends qsH {
    private int AlY;

    /* JADX INFO: renamed from: Sg */
    private float f67398Sg;
    private Paint YFl;

    /* JADX INFO: renamed from: tN */
    private boolean f67399tN;

    public YFl(Context context) {
        super(context);
        YFl();
    }

    private float YFl(float f3, String str) {
        this.YFl.setTextSize(f3);
        return this.YFl.measureText(str);
    }

    private void YFl() {
        this.f67398Sg = C6957GS.YFl(getContext(), 8.0f);
        this.YFl = new Paint();
    }

    private void YFl(String str, int i3) {
        if (!this.f67399tN && i3 > 0) {
            float textSize = getTextSize();
            this.YFl.set(getPaint());
            int paddingLeft = (i3 - getPaddingLeft()) - getPaddingRight();
            float fYFl = YFl(textSize, str);
            while (fYFl > paddingLeft) {
                textSize -= 1.0f;
                this.YFl.setTextSize(textSize);
                if (textSize <= this.f67398Sg) {
                    break;
                } else {
                    fYFl = YFl(textSize, str);
                }
            }
            setTextSize(0, textSize);
            this.f67399tN = true;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        YFl(getText().toString(), getWidth());
    }

    @Override // com.bytedance.sdk.openadsdk.core.p176wN.qsH, android.widget.TextView, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        this.AlY = getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, this.AlY);
        } else {
            layoutParams.height = this.AlY;
        }
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p176wN.qsH, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        int i3 = this.AlY;
        if (i3 == 0 || layoutParams == null) {
            return;
        }
        layoutParams.height = i3;
    }

    public void setMinTextSize(float f3) {
        if (f3 <= 0.0f) {
            return;
        }
        this.f67398Sg = f3;
    }
}
