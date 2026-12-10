package com.bytedance.adsdk.ugeno.YFl;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import com.bytedance.adsdk.ugeno.YFl.p104Sg.C5862Sg;
import com.bytedance.adsdk.ugeno.YFl.p104Sg.C5863tN;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class YFl {
    private Context AlY;

    /* JADX INFO: renamed from: Sg */
    private C5860Sg f63598Sg;
    private AbstractViewOnTouchListenerC5858Sg YFl;

    /* JADX INFO: renamed from: tN */
    private ValueAnimator f63599tN;

    /* JADX INFO: renamed from: vc */
    private com.bytedance.adsdk.ugeno.YFl.YFl.YFl f63600vc;

    /* JADX INFO: renamed from: wN */
    private int f63601wN;

    public YFl(Context context, AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, C5860Sg c5860Sg) {
        this.YFl = abstractViewOnTouchListenerC5858Sg;
        this.f63598Sg = c5860Sg;
        this.AlY = context;
    }

    /* JADX INFO: renamed from: Sg */
    public void m56561Sg() {
        ValueAnimator valueAnimator = this.f63599tN;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void YFl() {
        ValueAnimator valueAnimator = this.f63599tN;
        if (valueAnimator == null || this.f63601wN == -2) {
            return;
        }
        valueAnimator.start();
    }

    public void YFl(int i3, int i4) {
        com.bytedance.adsdk.ugeno.YFl.YFl.YFl yFl = this.f63600vc;
        if (yFl != null) {
            yFl.YFl(i3, i4);
        }
    }

    public void YFl(Canvas canvas) {
        com.bytedance.adsdk.ugeno.YFl.YFl.YFl yFl = this.f63600vc;
        if (yFl != null) {
            yFl.YFl(canvas);
        }
    }

    /* JADX INFO: renamed from: tN */
    public ValueAnimator m56562tN() {
        com.bytedance.adsdk.ugeno.YFl.p104Sg.YFl c5863tN;
        C5860Sg c5860Sg = this.f63598Sg;
        if (c5860Sg == null || this.YFl == null) {
            return null;
        }
        Map<String, TreeMap<Float, String>> mapM56550Sg = c5860Sg.m56550Sg();
        ArrayList arrayList = new ArrayList();
        if (mapM56550Sg != null && !mapM56550Sg.isEmpty()) {
            for (Map.Entry<String, TreeMap<Float, String>> entry : mapM56550Sg.entrySet()) {
                if (entry != null) {
                    String key = entry.getKey();
                    String strM56549tN = AlY.YFl(key).m56549tN();
                    strM56549tN.hashCode();
                    switch (strM56549tN) {
                        case "int":
                            c5863tN = new C5863tN(this.AlY, this.YFl, key, entry.getValue());
                            break;
                        case "float":
                            c5863tN = new C5862Sg(this.AlY, this.YFl, key, entry.getValue());
                            break;
                        case "point":
                            c5863tN = new com.bytedance.adsdk.ugeno.YFl.p104Sg.AlY(this.AlY, this.YFl, key, entry.getValue());
                            break;
                        default:
                            c5863tN = null;
                            break;
                    }
                    if (c5863tN != null) {
                        arrayList.addAll(c5863tN.mo56559wN());
                    }
                }
            }
        }
        JSONObject jSONObjectYFl = this.f63598Sg.YFl();
        if (jSONObjectYFl != null) {
            com.bytedance.adsdk.ugeno.YFl.YFl.YFl YFl = com.bytedance.adsdk.ugeno.YFl.YFl.YFl.C28265YFl.YFl(this.YFl, jSONObjectYFl);
            this.f63600vc = YFl;
            if (YFl != null) {
                arrayList.addAll(YFl.mo56564tN());
            }
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.YFl.NjR(), (PropertyValuesHolder[]) arrayList.toArray(new PropertyValuesHolder[0]));
        this.f63601wN = C5866tN.YFl(this.f63598Sg.AlY());
        objectAnimatorOfPropertyValuesHolder.setDuration(this.f63598Sg.m56553tN());
        int i3 = this.f63601wN;
        if (i3 != -2) {
            objectAnimatorOfPropertyValuesHolder.setRepeatCount(i3);
        }
        objectAnimatorOfPropertyValuesHolder.setStartDelay(this.f63598Sg.m56555vc());
        objectAnimatorOfPropertyValuesHolder.setRepeatMode(C5866tN.YFl(this.f63598Sg.m56556wN()));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(C5866tN.m56565Sg(this.f63598Sg.DSW()));
        this.f63599tN = objectAnimatorOfPropertyValuesHolder;
        return objectAnimatorOfPropertyValuesHolder;
    }
}
