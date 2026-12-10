package com.bytedance.adsdk.ugeno.YFl.p104Sg;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.DSW.C5843tN;
import com.bytedance.adsdk.ugeno.DSW.qsH;
import com.bytedance.adsdk.ugeno.YFl.AlY;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.YFl.Sg.Sg */
/* JADX INFO: loaded from: classes.dex */
public class C5862Sg extends YFl {

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.YFl.Sg.Sg$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes9.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[AlY.values().length];
            YFl = iArr;
            try {
                iArr[AlY.TRANSLATE_X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                YFl[AlY.TRANSLATE_Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                YFl[AlY.SCALE_X.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                YFl[AlY.SCALE_Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                YFl[AlY.ROTATE_X.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                YFl[AlY.ROTATE_Y.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                YFl[AlY.ROTATE_Z.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                YFl[AlY.ALPHA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                YFl[AlY.BORDER_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C5862Sg(Context context, AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, String str, TreeMap<Float, String> treeMap) {
        super(context, abstractViewOnTouchListenerC5858Sg, str, treeMap);
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.p104Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo56557Sg() {
        float fYoT;
        switch (AnonymousClass1.YFl[this.AlY.ordinal()]) {
            case 1:
                fYoT = this.DSW.YoT();
                break;
            case 2:
                fYoT = this.DSW.m56522GA();
                break;
            case 3:
                fYoT = this.DSW.pDU();
                break;
            case 4:
                fYoT = this.DSW.m56521EH();
                break;
            case 5:
                fYoT = this.DSW.rkt();
                break;
            case 6:
                fYoT = this.DSW.m56536lG();
                break;
            case 7:
                fYoT = this.DSW.Wwa();
                break;
            case 8:
                fYoT = this.DSW.m56541qO();
                break;
            case 9:
                fYoT = this.DSW.aIu();
                break;
            default:
                fYoT = 0.0f;
                break;
        }
        this.f63597wN.add(Keyframe.ofFloat(0.0f, fYoT));
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.p104Sg.YFl
    public void YFl(float f3, String str) {
        this.f63597wN.add(Keyframe.ofFloat(f3, (this.f63594Sg.startsWith(AlY.TRANSLATE.YFl()) || this.AlY == AlY.BORDER_RADIUS) ? qsH.YFl(this.YFl, C5843tN.YFl(str, 0.0f)) : C5843tN.YFl(str, 0.0f)));
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.p104Sg.YFl
    /* JADX INFO: renamed from: vc */
    public TypeEvaluator mo56558vc() {
        return new FloatEvaluator();
    }
}
