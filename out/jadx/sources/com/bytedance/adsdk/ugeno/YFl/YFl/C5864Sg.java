package com.bytedance.adsdk.ugeno.YFl.YFl;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.YFl.YFl.Sg */
/* JADX INFO: loaded from: classes13.dex */
public class C5864Sg extends YFl {
    private int AlY;

    /* JADX INFO: renamed from: tN */
    private int f63602tN;

    /* JADX INFO: renamed from: vc */
    private Paint f63603vc;

    /* JADX INFO: renamed from: wN */
    private int f63604wN;

    public C5864Sg(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, JSONObject jSONObject) {
        super(abstractViewOnTouchListenerC5858Sg, jSONObject);
        Paint paint = new Paint();
        this.f63603vc = paint;
        paint.setAntiAlias(true);
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.YFl.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo56563Sg() {
        this.f63602tN = com.bytedance.adsdk.ugeno.DSW.YFl.YFl(this.YFl.optString("bgColor"));
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.YFl.YFl
    public void YFl(int i3, int i4) {
        this.AlY = i3 / 2;
        this.f63604wN = i4 / 2;
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.YFl.YFl
    public void YFl(Canvas canvas) {
        try {
            this.f63603vc.setColor(this.f63602tN);
            this.f63603vc.setAlpha(90);
            int i3 = this.AlY;
            int i4 = this.f63604wN;
            canvas.drawCircle(i3, i4, Math.min(i3, i4) * 2 * this.f63605Sg.m56537mB(), this.f63603vc);
        } catch (Throwable th) {
            Log.d("BaseEffectWrapper", "ripple animation error " + th.getMessage());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.YFl.YFl
    /* JADX INFO: renamed from: tN */
    public List<PropertyValuesHolder> mo56564tN() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(AlY(), 0.0f, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }
}
