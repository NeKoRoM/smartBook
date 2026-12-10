package com.bytedance.adsdk.ugeno.YFl.p104Sg;

import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.YFl.AlY;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes8.dex */
public abstract class YFl {
    protected AlY AlY;
    protected AbstractViewOnTouchListenerC5858Sg DSW;

    /* JADX INFO: renamed from: Sg */
    protected String f63594Sg;
    protected Context YFl;

    /* JADX INFO: renamed from: tN */
    protected Map<Float, String> f63595tN;

    /* JADX INFO: renamed from: vc */
    protected List<PropertyValuesHolder> f63596vc = new ArrayList();

    /* JADX INFO: renamed from: wN */
    protected List<Keyframe> f63597wN = new ArrayList();

    public YFl(Context context, AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, String str, Map<Float, String> map) {
        this.YFl = context;
        this.f63594Sg = str;
        this.f63595tN = map;
        this.AlY = AlY.YFl(this.f63594Sg);
        this.DSW = abstractViewOnTouchListenerC5858Sg;
    }

    public void AlY() {
        Map<Float, String> map = this.f63595tN;
        if (map == null || map.size() <= 0) {
            return;
        }
        if (!YFl()) {
            mo56557Sg();
        }
        for (Map.Entry<Float, String> entry : this.f63595tN.entrySet()) {
            if (entry != null) {
                YFl(entry.getKey().floatValue() / 100.0f, entry.getValue());
            }
        }
        m56560tN();
    }

    /* JADX INFO: renamed from: Sg */
    public abstract void mo56557Sg();

    public abstract void YFl(float f3, String str);

    public boolean YFl() {
        Map<Float, String> map = this.f63595tN;
        if (map == null || map.size() <= 0) {
            return false;
        }
        return this.f63595tN.containsKey(Float.valueOf(0.0f));
    }

    /* JADX INFO: renamed from: tN */
    public void m56560tN() {
        Map<Float, String> map = this.f63595tN;
        if (map == null || map.size() <= 0) {
            return;
        }
        Map<Float, String> map2 = this.f63595tN;
        if (map2 instanceof TreeMap) {
            Float f3 = (Float) ((TreeMap) map2).lastKey();
            if (f3.floatValue() != 100.0f) {
                YFl(100.0f, this.f63595tN.get(f3));
            }
        }
    }

    /* JADX INFO: renamed from: vc */
    public abstract TypeEvaluator mo56558vc();

    /* JADX INFO: renamed from: wN */
    public List<PropertyValuesHolder> mo56559wN() {
        String strM56548Sg = this.AlY.m56548Sg();
        AlY();
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(strM56548Sg, (Keyframe[]) this.f63597wN.toArray(new Keyframe[0]));
        TypeEvaluator typeEvaluatorMo56558vc = mo56558vc();
        if (typeEvaluatorMo56558vc != null) {
            propertyValuesHolderOfKeyframe.setEvaluator(typeEvaluatorMo56558vc);
        }
        this.f63596vc.add(propertyValuesHolderOfKeyframe);
        return this.f63596vc;
    }
}
