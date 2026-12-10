package com.bytedance.adsdk.ugeno.YFl.p104Sg;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.DSW.qsH;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public class AlY extends YFl {
    private List<Keyframe> qsH;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.YFl.Sg.AlY$1 */
    static /* synthetic */ class C58611 {
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[com.bytedance.adsdk.ugeno.YFl.AlY.values().length];
            YFl = iArr;
            try {
                iArr[com.bytedance.adsdk.ugeno.YFl.AlY.TRANSLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                YFl[com.bytedance.adsdk.ugeno.YFl.AlY.SCALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public AlY(Context context, AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, String str, Map<Float, String> map) {
        super(context, abstractViewOnTouchListenerC5858Sg, str, map);
        this.qsH = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.p104Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo56557Sg() {
        Keyframe keyframeOfFloat;
        Keyframe keyframeOfFloat2;
        int i3 = C58611.YFl[this.AlY.ordinal()];
        if (i3 == 1) {
            keyframeOfFloat = Keyframe.ofFloat(0.0f, this.DSW.YoT());
            keyframeOfFloat2 = Keyframe.ofFloat(0.0f, this.DSW.m56522GA());
        } else if (i3 != 2) {
            keyframeOfFloat = null;
            keyframeOfFloat2 = null;
        } else {
            keyframeOfFloat = Keyframe.ofFloat(0.0f, this.DSW.pDU());
            keyframeOfFloat2 = Keyframe.ofFloat(0.0f, this.DSW.m56521EH());
        }
        if (keyframeOfFloat != null) {
            this.f63597wN.add(keyframeOfFloat);
        }
        if (keyframeOfFloat2 != null) {
            this.qsH.add(keyframeOfFloat2);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.p104Sg.YFl
    public void YFl(float f3, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() != 2) {
                return;
            }
            float fOptDouble = (float) jSONArray.optDouble(0);
            float fOptDouble2 = (float) jSONArray.optDouble(1);
            if (this.AlY == com.bytedance.adsdk.ugeno.YFl.AlY.TRANSLATE) {
                fOptDouble = qsH.YFl(this.YFl, fOptDouble);
                fOptDouble2 = qsH.YFl(this.YFl, fOptDouble2);
            }
            this.f63597wN.add(Keyframe.ofFloat(f3, fOptDouble));
            this.qsH.add(Keyframe.ofFloat(f3, fOptDouble2));
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.p104Sg.YFl
    /* JADX INFO: renamed from: vc */
    public TypeEvaluator mo56558vc() {
        return new FloatEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.p104Sg.YFl
    /* JADX INFO: renamed from: wN */
    public List<PropertyValuesHolder> mo56559wN() {
        String strM56548Sg = this.AlY.m56548Sg();
        AlY();
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(strM56548Sg + "X", (Keyframe[]) this.f63597wN.toArray(new Keyframe[0]));
        this.f63596vc.add(propertyValuesHolderOfKeyframe);
        PropertyValuesHolder propertyValuesHolderOfKeyframe2 = PropertyValuesHolder.ofKeyframe(strM56548Sg + "Y", (Keyframe[]) this.qsH.toArray(new Keyframe[0]));
        this.f63596vc.add(propertyValuesHolderOfKeyframe2);
        TypeEvaluator typeEvaluatorMo56558vc = mo56558vc();
        if (typeEvaluatorMo56558vc != null) {
            propertyValuesHolderOfKeyframe.setEvaluator(typeEvaluatorMo56558vc);
            propertyValuesHolderOfKeyframe2.setEvaluator(typeEvaluatorMo56558vc);
        }
        return this.f63596vc;
    }
}
