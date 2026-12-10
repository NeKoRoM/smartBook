package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.graphics.Rect;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
public class LayerParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51709a = JsonReader.Options.m44259a("nm", "ind", "refId", "ty", "parent", "sw", AbstractC16378b.JSON_KEY_SH, "sc", "ks", TtmlNode.TAG_TT, "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");

    /* JADX INFO: renamed from: b */
    private static final JsonReader.Options f51710b = JsonReader.Options.m44259a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a");

    /* JADX INFO: renamed from: c */
    private static final JsonReader.Options f51711c = JsonReader.Options.m44259a("ty", "nm");

    /* JADX INFO: renamed from: com.airbnb.lottie.parser.LayerParser$1 */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class C38681 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f51712a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            f51712a = iArr;
            try {
                iArr[Layer.MatteType.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51712a[Layer.MatteType.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Layer m44215a(LottieComposition lottieComposition) {
        Rect rectM43602b = lottieComposition.m43602b();
        return new Layer(Collections.emptyList(), lottieComposition, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, Collections.emptyList(), new AnimatableTransform(), 0, 0, 0, 0.0f, 0.0f, rectM43602b.width(), rectM43602b.height(), null, null, Collections.emptyList(), Layer.MatteType.NONE, null, false, null, null);
    }

    /* JADX INFO: renamed from: b */
    public static Layer m44216b(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList;
        Layer.MatteType matteType = Layer.MatteType.NONE;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        jsonReader.mo44244c();
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        Layer.MatteType matteType2 = matteType;
        String strMo44252l = "UNSET";
        Layer.LayerType layerType = null;
        String strMo44252l2 = null;
        AnimatableTransform animatableTransformM44161g = null;
        AnimatableTextFrame animatableTextFrameM44165d = null;
        AnimatableTextProperties animatableTextPropertiesM44153a = null;
        AnimatableFloatValue animatableFloatValueM44167f = null;
        BlurEffect blurEffectM44174b = null;
        DropShadowEffect dropShadowEffectM44186b = null;
        long jMo44250j = 0;
        long jMo44250j2 = -1;
        float fMo44249i = 0.0f;
        int iMo44250j = 0;
        int iMo44250j2 = 0;
        int color = 0;
        float fMo44249i2 = 1.0f;
        float fMo44249i3 = 0.0f;
        int iMo44250j3 = 0;
        int iMo44250j4 = 0;
        boolean zMo44248h = false;
        float fM43606f = 0.0f;
        String strMo44252l3 = null;
        while (jsonReader.mo44247g()) {
            switch (jsonReader.mo44255q(f51709a)) {
                case 0:
                    strMo44252l = jsonReader.mo44252l();
                    break;
                case 1:
                    jMo44250j = jsonReader.mo44250j();
                    break;
                case 2:
                    strMo44252l2 = jsonReader.mo44252l();
                    break;
                case 3:
                    int iMo44250j5 = jsonReader.mo44250j();
                    layerType = Layer.LayerType.UNKNOWN;
                    if (iMo44250j5 < layerType.ordinal()) {
                        layerType = Layer.LayerType.values()[iMo44250j5];
                    }
                    break;
                case 4:
                    jMo44250j2 = jsonReader.mo44250j();
                    break;
                case 5:
                    iMo44250j = (int) (jsonReader.mo44250j() * Utils.m44350e());
                    break;
                case 6:
                    iMo44250j2 = (int) (jsonReader.mo44250j() * Utils.m44350e());
                    break;
                case 7:
                    color = Color.parseColor(jsonReader.mo44252l());
                    break;
                case 8:
                    animatableTransformM44161g = AnimatableTransformParser.m44161g(jsonReader, lottieComposition);
                    break;
                case 9:
                    int iMo44250j6 = jsonReader.mo44250j();
                    if (iMo44250j6 < Layer.MatteType.values().length) {
                        matteType2 = Layer.MatteType.values()[iMo44250j6];
                        int i3 = C38681.f51712a[matteType2.ordinal()];
                        if (i3 == 1) {
                            lottieComposition.m43601a("Unsupported matte type: Luma");
                        } else if (i3 == 2) {
                            lottieComposition.m43601a("Unsupported matte type: Luma Inverted");
                        }
                        lottieComposition.m43618r(1);
                    } else {
                        lottieComposition.m43601a("Unsupported matte type: " + iMo44250j6);
                    }
                    break;
                case 10:
                    jsonReader.mo44243b();
                    while (jsonReader.mo44247g()) {
                        arrayList2.add(MaskParser.m44223a(jsonReader, lottieComposition));
                    }
                    lottieComposition.m43618r(arrayList2.size());
                    jsonReader.mo44245d();
                    break;
                case 11:
                    jsonReader.mo44243b();
                    while (jsonReader.mo44247g()) {
                        ContentModel contentModelM44178a = ContentModelParser.m44178a(jsonReader, lottieComposition);
                        if (contentModelM44178a != null) {
                            arrayList3.add(contentModelM44178a);
                        }
                    }
                    jsonReader.mo44245d();
                    break;
                case 12:
                    jsonReader.mo44244c();
                    while (jsonReader.mo44247g()) {
                        int iMo44255q = jsonReader.mo44255q(f51710b);
                        if (iMo44255q == 0) {
                            animatableTextFrameM44165d = AnimatableValueParser.m44165d(jsonReader, lottieComposition);
                        } else if (iMo44255q != 1) {
                            jsonReader.mo44256r();
                            jsonReader.mo44257s();
                        } else {
                            jsonReader.mo44243b();
                            if (jsonReader.mo44247g()) {
                                animatableTextPropertiesM44153a = AnimatableTextPropertiesParser.m44153a(jsonReader, lottieComposition);
                            }
                            while (jsonReader.mo44247g()) {
                                jsonReader.mo44257s();
                            }
                            jsonReader.mo44245d();
                        }
                    }
                    jsonReader.mo44246e();
                    break;
                case 13:
                    jsonReader.mo44243b();
                    ArrayList arrayList4 = new ArrayList();
                    while (jsonReader.mo44247g()) {
                        jsonReader.mo44244c();
                        while (jsonReader.mo44247g()) {
                            int iMo44255q2 = jsonReader.mo44255q(f51711c);
                            if (iMo44255q2 == 0) {
                                int iMo44250j7 = jsonReader.mo44250j();
                                if (iMo44250j7 == 29) {
                                    blurEffectM44174b = BlurEffectParser.m44174b(jsonReader, lottieComposition);
                                } else if (iMo44250j7 == 25) {
                                    dropShadowEffectM44186b = new DropShadowEffectParser().m44186b(jsonReader, lottieComposition);
                                }
                            } else if (iMo44255q2 != 1) {
                                jsonReader.mo44256r();
                                jsonReader.mo44257s();
                            } else {
                                arrayList4.add(jsonReader.mo44252l());
                            }
                        }
                        jsonReader.mo44246e();
                    }
                    jsonReader.mo44245d();
                    lottieComposition.m43601a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList4);
                    break;
                case 14:
                    fMo44249i2 = (float) jsonReader.mo44249i();
                    break;
                case 15:
                    fMo44249i3 = (float) jsonReader.mo44249i();
                    break;
                case 16:
                    iMo44250j3 = (int) (jsonReader.mo44250j() * Utils.m44350e());
                    break;
                case 17:
                    iMo44250j4 = (int) (jsonReader.mo44250j() * Utils.m44350e());
                    break;
                case 18:
                    fMo44249i = (float) jsonReader.mo44249i();
                    break;
                case 19:
                    fM43606f = (float) jsonReader.mo44249i();
                    break;
                case 20:
                    animatableFloatValueM44167f = AnimatableValueParser.m44167f(jsonReader, lottieComposition, false);
                    break;
                case 21:
                    strMo44252l3 = jsonReader.mo44252l();
                    break;
                case 22:
                    zMo44248h = jsonReader.mo44248h();
                    break;
                default:
                    jsonReader.mo44256r();
                    jsonReader.mo44257s();
                    break;
            }
        }
        jsonReader.mo44246e();
        ArrayList arrayList5 = new ArrayList();
        if (fMo44249i > 0.0f) {
            arrayList = arrayList5;
            arrayList.add(new Keyframe(lottieComposition, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(fMo44249i)));
        } else {
            arrayList = arrayList5;
        }
        if (fM43606f <= 0.0f) {
            fM43606f = lottieComposition.m43606f();
        }
        arrayList.add(new Keyframe(lottieComposition, fValueOf, fValueOf, null, fMo44249i, Float.valueOf(fM43606f)));
        arrayList.add(new Keyframe(lottieComposition, fValueOf2, fValueOf2, null, fM43606f, Float.valueOf(Float.MAX_VALUE)));
        if (strMo44252l.endsWith(".ai") || "ai".equals(strMo44252l3)) {
            lottieComposition.m43601a("Convert your Illustrator layers to shape layers.");
        }
        return new Layer(arrayList3, lottieComposition, strMo44252l, jMo44250j, layerType, jMo44250j2, strMo44252l2, arrayList2, animatableTransformM44161g, iMo44250j, iMo44250j2, color, fMo44249i2, fMo44249i3, iMo44250j3, iMo44250j4, animatableTextFrameM44165d, animatableTextPropertiesM44153a, arrayList, matteType2, animatableFloatValueM44167f, zMo44248h, blurEffectM44174b, dropShadowEffectM44186b);
    }
}
