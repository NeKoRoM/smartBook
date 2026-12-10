package com.bytedance.adsdk.ugeno.YFl;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes4.dex */
public enum AlY {
    TRANSLATE("translate", "translation", "point"),
    TRANSLATE_X("translateX", "translationX", "float"),
    TRANSLATE_Y("translateY", "translationY", "float"),
    ROTATE_X("rotateX", "rotationX", "float"),
    ROTATE_Y("rotateY", "rotationY", "float"),
    ROTATE_Z("rotateZ", "rotation", "float"),
    SCALE("scale", "scale", "point"),
    SCALE_X("scaleX", "scaleX", "float"),
    SCALE_Y("scaleY", "scaleY", "float"),
    ALPHA("opacity", "alpha", "float"),
    BACKGROUND_COLOR(TtmlNode.ATTR_TTS_BACKGROUND_COLOR, TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "int"),
    BORDER_RADIUS("borderRadius", "borderRadius", "float"),
    RIPPLE("ripple", "ripple", "float"),
    SHINE("shine", "shine", "float");


    /* JADX INFO: renamed from: EH */
    private final String f63588EH;

    /* JADX INFO: renamed from: lG */
    private final String f63589lG;
    private final String rkt;

    AlY(String str, String str2, String str3) {
        this.f63588EH = str;
        this.rkt = str2;
        this.f63589lG = str3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static AlY YFl(String str) {
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case -1721943862:
                if (str.equals("translateX")) {
                    b3 = 0;
                }
                break;
            case -1721943861:
                if (str.equals("translateY")) {
                    b3 = 1;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b3 = 2;
                }
                break;
            case -930826704:
                if (str.equals("ripple")) {
                    b3 = 3;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b3 = 4;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b3 = 5;
                }
                break;
            case 109250890:
                if (str.equals("scale")) {
                    b3 = 6;
                }
                break;
            case 1052832078:
                if (str.equals("translate")) {
                    b3 = 7;
                }
                break;
            case 1287124693:
                if (str.equals(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                    b3 = 8;
                }
                break;
            case 1349188574:
                if (str.equals("borderRadius")) {
                    b3 = 9;
                }
                break;
            case 1384173149:
                if (str.equals("rotateX")) {
                    b3 = 10;
                }
                break;
            case 1384173150:
                if (str.equals("rotateY")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1384173151:
                if (str.equals("rotateZ")) {
                    b3 = Ascii.f52482FF;
                }
                break;
        }
        switch (b3) {
            case 0:
                return TRANSLATE_X;
            case 1:
                return TRANSLATE_Y;
            case 2:
                return ALPHA;
            case 3:
                return RIPPLE;
            case 4:
                return SCALE_X;
            case 5:
                return SCALE_Y;
            case 6:
                return SCALE;
            case 7:
                return TRANSLATE;
            case 8:
                return BACKGROUND_COLOR;
            case 9:
                return BORDER_RADIUS;
            case 10:
                return ROTATE_X;
            case 11:
                return ROTATE_Y;
            case 12:
                return ROTATE_Z;
            default:
                return TRANSLATE_X;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public String m56548Sg() {
        return this.rkt;
    }

    public String YFl() {
        return this.f63588EH;
    }

    /* JADX INFO: renamed from: tN */
    public String m56549tN() {
        return this.f63589lG;
    }
}
