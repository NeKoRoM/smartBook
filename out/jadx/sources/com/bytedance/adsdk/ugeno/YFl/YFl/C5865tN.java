package com.bytedance.adsdk.ugeno.YFl.YFl;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.YFl.YFl.tN */
/* JADX INFO: loaded from: classes3.dex */
public class C5865tN extends YFl {
    private int AlY;
    private Path DSW;

    /* JADX INFO: renamed from: tN */
    private int f63607tN;

    /* JADX INFO: renamed from: vc */
    private Paint f63608vc;

    /* JADX INFO: renamed from: wN */
    private int f63609wN;

    public C5865tN(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, JSONObject jSONObject) {
        super(abstractViewOnTouchListenerC5858Sg, jSONObject);
        Paint paint = new Paint();
        this.f63608vc = paint;
        paint.setAntiAlias(true);
        this.DSW = new Path();
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.YFl.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo56563Sg() {
        this.f63609wN = this.YFl.optInt("shineWidth", 30);
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.YFl.YFl
    public void YFl(int i3, int i4) {
        this.f63607tN = i3 / 2;
        this.AlY = i4 / 2;
        float f3 = i4;
        RectF rectF = new RectF(0.0f, 0.0f, i3, f3);
        float f4 = f3 / 2.0f;
        this.DSW.addRoundRect(rectF, f4, f4, Path.Direction.CW);
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.YFl.YFl
    public void YFl(Canvas canvas) {
        int iM56531UI = ((int) ((((this.f63607tN * 4) + (this.f63609wN * 2)) + (this.AlY * 2)) * this.f63605Sg.m56531UI())) - (this.f63609wN + (this.AlY * 2));
        float f3 = iM56531UI;
        int i3 = this.f63609wN;
        int i4 = this.AlY;
        this.f63608vc.setShader(new LinearGradient(f3, 0.0f, f3 + ((i3 + i4) / 2.0f), i4 / 2.0f, new int[]{Color.parseColor("#20ffffff"), Color.parseColor("#60ffffff"), Color.parseColor("#65ffffff")}, (float[]) null, Shader.TileMode.MIRROR));
        this.f63608vc.setStrokeWidth(this.f63607tN * 2);
        Path path = this.DSW;
        if (path != null) {
            canvas.clipPath(path, Region.Op.INTERSECT);
        }
        int i5 = iM56531UI + this.f63609wN;
        int i6 = this.AlY;
        canvas.drawLine(f3, 0.0f, i5 + i6, i6, this.f63608vc);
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
