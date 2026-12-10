package com.bytedance.adsdk.ugeno.YFl.p104Sg;

import android.animation.ArgbEvaluator;
import android.animation.IntEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.DSW.C5843tN;
import com.bytedance.adsdk.ugeno.DSW.YFl;
import com.bytedance.adsdk.ugeno.YFl.AlY;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.YFl.Sg.tN */
/* JADX INFO: loaded from: classes9.dex */
public class C5863tN extends YFl {
    public C5863tN(Context context, AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, String str, TreeMap<Float, String> treeMap) {
        super(context, abstractViewOnTouchListenerC5858Sg, str, treeMap);
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.p104Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo56557Sg() {
        if (this.AlY == AlY.BACKGROUND_COLOR) {
            this.f63597wN.add(Keyframe.ofInt(0.0f, this.DSW.Sco()));
        }
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.p104Sg.YFl
    public void YFl(float f3, String str) {
        this.f63597wN.add(this.AlY == AlY.BACKGROUND_COLOR ? Keyframe.ofInt(f3, YFl.YFl(str)) : Keyframe.ofInt(f3, C5843tN.YFl(str, 0)));
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.p104Sg.YFl
    /* JADX INFO: renamed from: vc */
    public TypeEvaluator mo56558vc() {
        return this.AlY == AlY.BACKGROUND_COLOR ? new ArgbEvaluator() : new IntEvaluator();
    }
}
