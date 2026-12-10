package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;

/* JADX INFO: loaded from: classes13.dex */
class ContentModelParser {

    /* JADX INFO: renamed from: a */
    private static final JsonReader.Options f51676a = JsonReader.Options.m44259a("ty", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX INFO: renamed from: a */
    static ContentModel m44178a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ContentModel contentModelM44175a;
        String strMo44252l;
        byte b3 = 1;
        jsonReader.mo44244c();
        int iMo44250j = 2;
        while (true) {
            contentModelM44175a = null;
            if (!jsonReader.mo44247g()) {
                strMo44252l = null;
                break;
            }
            int iMo44255q = jsonReader.mo44255q(f51676a);
            if (iMo44255q == 0) {
                strMo44252l = jsonReader.mo44252l();
                break;
            }
            if (iMo44255q != 1) {
                jsonReader.mo44256r();
                jsonReader.mo44257s();
            } else {
                iMo44250j = jsonReader.mo44250j();
            }
        }
        if (strMo44252l == null) {
            return null;
        }
        switch (strMo44252l.hashCode()) {
            case 3239:
                if (!strMo44252l.equals("el")) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case 3270:
                if (!strMo44252l.equals("fl")) {
                    b3 = -1;
                }
                break;
            case 3295:
                if (!strMo44252l.equals("gf")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case IronSourceConstants.BN_INSTANCE_RELOAD_NO_FILL /* 3307 */:
                if (!strMo44252l.equals("gr")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case IronSourceConstants.BN_INSTANCE_BOUND /* 3308 */:
                if (!strMo44252l.equals("gs")) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case 3488:
                if (!strMo44252l.equals("mm")) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 3633:
                if (!strMo44252l.equals(DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT)) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case 3634:
                if (!strMo44252l.equals("rd")) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 3646:
                if (!strMo44252l.equals("rp")) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 3669:
                if (!strMo44252l.equals(AbstractC16378b.JSON_KEY_SH)) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 3679:
                if (!strMo44252l.equals("sr")) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case 3681:
                if (!strMo44252l.equals("st")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 3705:
                if (!strMo44252l.equals("tm")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 3710:
                if (!strMo44252l.equals("tr")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                contentModelM44175a = CircleShapeParser.m44175a(jsonReader, lottieComposition, iMo44250j);
                break;
            case 1:
                contentModelM44175a = ShapeFillParser.m44234a(jsonReader, lottieComposition);
                break;
            case 2:
                contentModelM44175a = GradientFillParser.m44195a(jsonReader, lottieComposition);
                break;
            case 3:
                contentModelM44175a = ShapeGroupParser.m44235a(jsonReader, lottieComposition);
                break;
            case 4:
                contentModelM44175a = GradientStrokeParser.m44196a(jsonReader, lottieComposition);
                break;
            case 5:
                contentModelM44175a = MergePathsParser.m44224a(jsonReader);
                lottieComposition.m43601a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                contentModelM44175a = RectangleShapeParser.m44229a(jsonReader, lottieComposition);
                break;
            case 7:
                contentModelM44175a = RoundedCornersParser.m44231a(jsonReader, lottieComposition);
                break;
            case 8:
                contentModelM44175a = RepeaterParser.m44230a(jsonReader, lottieComposition);
                break;
            case 9:
                contentModelM44175a = ShapePathParser.m44236a(jsonReader, lottieComposition);
                break;
            case 10:
                contentModelM44175a = PolystarShapeParser.m44228a(jsonReader, lottieComposition, iMo44250j);
                break;
            case 11:
                contentModelM44175a = ShapeStrokeParser.m44237a(jsonReader, lottieComposition);
                break;
            case 12:
                contentModelM44175a = ShapeTrimPathParser.m44238a(jsonReader, lottieComposition);
                break;
            case 13:
                contentModelM44175a = AnimatableTransformParser.m44161g(jsonReader, lottieComposition);
                break;
            default:
                Logger.m44309c("Unknown shape type " + strMo44252l);
                break;
        }
        while (jsonReader.mo44247g()) {
            jsonReader.mo44257s();
        }
        jsonReader.mo44246e();
        return contentModelM44175a;
    }
}
