package com.caverock.androidsvg;

import android.graphics.Matrix;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import android.util.Xml;
import com.bykv.p040vk.openvk.preload.falconx.statistic.StatisticData;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13832nb;
import com.json.C13864o6;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
class SVGParser {

    /* JADX INFO: renamed from: d */
    private int f68033d;

    /* JADX INFO: renamed from: a */
    private SVG f68030a = null;

    /* JADX INFO: renamed from: b */
    private SVG.SvgContainer f68031b = null;

    /* JADX INFO: renamed from: c */
    private boolean f68032c = false;

    /* JADX INFO: renamed from: e */
    private boolean f68034e = false;

    /* JADX INFO: renamed from: f */
    private SVGElem f68035f = null;

    /* JADX INFO: renamed from: g */
    private StringBuilder f68036g = null;

    /* JADX INFO: renamed from: h */
    private boolean f68037h = false;

    /* JADX INFO: renamed from: i */
    private StringBuilder f68038i = null;

    /* JADX INFO: renamed from: com.caverock.androidsvg.SVGParser$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C70021 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f68039a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f68040b;

        static {
            int[] iArr = new int[SVGAttr.values().length];
            f68040b = iArr;
            try {
                iArr[SVGAttr.x.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68040b[SVGAttr.y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f68040b[SVGAttr.width.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f68040b[SVGAttr.height.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f68040b[SVGAttr.version.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f68040b[SVGAttr.href.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f68040b[SVGAttr.preserveAspectRatio.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f68040b[SVGAttr.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f68040b[SVGAttr.pathLength.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f68040b[SVGAttr.rx.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f68040b[SVGAttr.ry.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f68040b[SVGAttr.cx.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f68040b[SVGAttr.cy.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f68040b[SVGAttr.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f68040b[SVGAttr.x1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f68040b[SVGAttr.y1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f68040b[SVGAttr.x2.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f68040b[SVGAttr.y2.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f68040b[SVGAttr.dx.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f68040b[SVGAttr.dy.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f68040b[SVGAttr.requiredFeatures.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f68040b[SVGAttr.requiredExtensions.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f68040b[SVGAttr.systemLanguage.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f68040b[SVGAttr.requiredFormats.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f68040b[SVGAttr.requiredFonts.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f68040b[SVGAttr.refX.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f68040b[SVGAttr.refY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f68040b[SVGAttr.markerWidth.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f68040b[SVGAttr.markerHeight.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f68040b[SVGAttr.markerUnits.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f68040b[SVGAttr.orient.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f68040b[SVGAttr.gradientUnits.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f68040b[SVGAttr.gradientTransform.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f68040b[SVGAttr.spreadMethod.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f68040b[SVGAttr.fx.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f68040b[SVGAttr.fy.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f68040b[SVGAttr.offset.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f68040b[SVGAttr.clipPathUnits.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f68040b[SVGAttr.startOffset.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f68040b[SVGAttr.patternUnits.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f68040b[SVGAttr.patternContentUnits.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f68040b[SVGAttr.patternTransform.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f68040b[SVGAttr.maskUnits.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f68040b[SVGAttr.maskContentUnits.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f68040b[SVGAttr.style.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f68040b[SVGAttr.CLASS.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f68040b[SVGAttr.fill.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f68040b[SVGAttr.fill_rule.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f68040b[SVGAttr.fill_opacity.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f68040b[SVGAttr.stroke.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f68040b[SVGAttr.stroke_opacity.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f68040b[SVGAttr.stroke_width.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f68040b[SVGAttr.stroke_linecap.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f68040b[SVGAttr.stroke_linejoin.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f68040b[SVGAttr.stroke_miterlimit.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f68040b[SVGAttr.stroke_dasharray.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f68040b[SVGAttr.stroke_dashoffset.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f68040b[SVGAttr.opacity.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f68040b[SVGAttr.color.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f68040b[SVGAttr.font.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f68040b[SVGAttr.font_family.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f68040b[SVGAttr.font_size.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f68040b[SVGAttr.font_weight.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f68040b[SVGAttr.font_style.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f68040b[SVGAttr.text_decoration.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f68040b[SVGAttr.direction.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f68040b[SVGAttr.text_anchor.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f68040b[SVGAttr.overflow.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f68040b[SVGAttr.marker.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f68040b[SVGAttr.marker_start.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f68040b[SVGAttr.marker_mid.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                f68040b[SVGAttr.marker_end.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                f68040b[SVGAttr.display.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                f68040b[SVGAttr.visibility.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                f68040b[SVGAttr.stop_color.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                f68040b[SVGAttr.stop_opacity.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                f68040b[SVGAttr.clip.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                f68040b[SVGAttr.clip_path.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                f68040b[SVGAttr.clip_rule.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                f68040b[SVGAttr.mask.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                f68040b[SVGAttr.solid_color.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                f68040b[SVGAttr.solid_opacity.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                f68040b[SVGAttr.viewport_fill.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                f68040b[SVGAttr.viewport_fill_opacity.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                f68040b[SVGAttr.vector_effect.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                f68040b[SVGAttr.image_rendering.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                f68040b[SVGAttr.viewBox.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                f68040b[SVGAttr.type.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                f68040b[SVGAttr.media.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            int[] iArr2 = new int[SVGElem.values().length];
            f68039a = iArr2;
            try {
                iArr2[SVGElem.svg.ordinal()] = 1;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                f68039a[SVGElem.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                f68039a[SVGElem.a.ordinal()] = 3;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                f68039a[SVGElem.defs.ordinal()] = 4;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                f68039a[SVGElem.use.ordinal()] = 5;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                f68039a[SVGElem.path.ordinal()] = 6;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                f68039a[SVGElem.rect.ordinal()] = 7;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                f68039a[SVGElem.circle.ordinal()] = 8;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                f68039a[SVGElem.ellipse.ordinal()] = 9;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                f68039a[SVGElem.line.ordinal()] = 10;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                f68039a[SVGElem.polyline.ordinal()] = 11;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                f68039a[SVGElem.polygon.ordinal()] = 12;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                f68039a[SVGElem.text.ordinal()] = 13;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                f68039a[SVGElem.tspan.ordinal()] = 14;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                f68039a[SVGElem.tref.ordinal()] = 15;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                f68039a[SVGElem.SWITCH.ordinal()] = 16;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                f68039a[SVGElem.symbol.ordinal()] = 17;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                f68039a[SVGElem.marker.ordinal()] = 18;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                f68039a[SVGElem.linearGradient.ordinal()] = 19;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                f68039a[SVGElem.radialGradient.ordinal()] = 20;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                f68039a[SVGElem.stop.ordinal()] = 21;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                f68039a[SVGElem.title.ordinal()] = 22;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                f68039a[SVGElem.desc.ordinal()] = 23;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                f68039a[SVGElem.clipPath.ordinal()] = 24;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                f68039a[SVGElem.textPath.ordinal()] = 25;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                f68039a[SVGElem.pattern.ordinal()] = 26;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                f68039a[SVGElem.image.ordinal()] = 27;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                f68039a[SVGElem.view.ordinal()] = 28;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                f68039a[SVGElem.mask.ordinal()] = 29;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                f68039a[SVGElem.style.ordinal()] = 30;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                f68039a[SVGElem.solidColor.ordinal()] = 31;
            } catch (NoSuchFieldError unused120) {
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class AspectRatioKeywords {

        /* JADX INFO: renamed from: a */
        private static final Map f68041a;

        static {
            HashMap map = new HashMap(10);
            f68041a = map;
            map.put("none", PreserveAspectRatio.Alignment.none);
            map.put("xMinYMin", PreserveAspectRatio.Alignment.xMinYMin);
            map.put("xMidYMin", PreserveAspectRatio.Alignment.xMidYMin);
            map.put("xMaxYMin", PreserveAspectRatio.Alignment.xMaxYMin);
            map.put("xMinYMid", PreserveAspectRatio.Alignment.xMinYMid);
            map.put("xMidYMid", PreserveAspectRatio.Alignment.xMidYMid);
            map.put("xMaxYMid", PreserveAspectRatio.Alignment.xMaxYMid);
            map.put("xMinYMax", PreserveAspectRatio.Alignment.xMinYMax);
            map.put("xMidYMax", PreserveAspectRatio.Alignment.xMidYMax);
            map.put("xMaxYMax", PreserveAspectRatio.Alignment.xMaxYMax);
        }

        /* JADX INFO: renamed from: a */
        static PreserveAspectRatio.Alignment m60606a(String str) {
            return (PreserveAspectRatio.Alignment) f68041a.get(str);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class ColourKeywords {

        /* JADX INFO: renamed from: a */
        private static final Map f68042a;

        static {
            HashMap map = new HashMap(47);
            f68042a = map;
            map.put("aliceblue", -984833);
            map.put("antiquewhite", -332841);
            map.put("aqua", -16711681);
            map.put("aquamarine", -8388652);
            map.put("azure", -983041);
            map.put("beige", -657956);
            map.put("bisque", -6972);
            map.put("black", -16777216);
            map.put("blanchedalmond", -5171);
            map.put("blue", -16776961);
            map.put("blueviolet", -7722014);
            map.put("brown", -5952982);
            map.put("burlywood", -2180985);
            map.put("cadetblue", -10510688);
            map.put("chartreuse", -8388864);
            map.put("chocolate", -2987746);
            map.put("coral", -32944);
            map.put("cornflowerblue", -10185235);
            map.put("cornsilk", -1828);
            map.put("crimson", -2354116);
            map.put("cyan", -16711681);
            map.put("darkblue", -16777077);
            map.put("darkcyan", -16741493);
            map.put("darkgoldenrod", -4684277);
            map.put("darkgray", -5658199);
            map.put("darkgreen", -16751616);
            map.put("darkgrey", -5658199);
            map.put("darkkhaki", -4343957);
            map.put("darkmagenta", -7667573);
            map.put("darkolivegreen", -11179217);
            map.put("darkorange", -29696);
            map.put("darkorchid", -6737204);
            map.put("darkred", -7667712);
            map.put("darksalmon", -1468806);
            map.put("darkseagreen", -7357297);
            map.put("darkslateblue", -12042869);
            map.put("darkslategray", -13676721);
            map.put("darkslategrey", -13676721);
            map.put("darkturquoise", -16724271);
            map.put("darkviolet", -7077677);
            map.put("deeppink", -60269);
            map.put("deepskyblue", -16728065);
            map.put("dimgray", -9868951);
            map.put("dimgrey", -9868951);
            map.put("dodgerblue", -14774017);
            map.put("firebrick", -5103070);
            map.put("floralwhite", -1296);
            map.put("forestgreen", -14513374);
            map.put("fuchsia", -65281);
            map.put("gainsboro", -2302756);
            map.put("ghostwhite", -460545);
            map.put("gold", -10496);
            map.put("goldenrod", -2448096);
            map.put("gray", -8355712);
            map.put("green", -16744448);
            map.put("greenyellow", -5374161);
            map.put("grey", -8355712);
            map.put("honeydew", -983056);
            map.put("hotpink", -38476);
            map.put("indianred", -3318692);
            map.put("indigo", -11861886);
            map.put("ivory", -16);
            map.put("khaki", -989556);
            map.put("lavender", -1644806);
            map.put("lavenderblush", -3851);
            map.put("lawngreen", -8586240);
            map.put("lemonchiffon", -1331);
            map.put("lightblue", -5383962);
            map.put("lightcoral", -1015680);
            map.put("lightcyan", -2031617);
            map.put("lightgoldenrodyellow", -329006);
            map.put("lightgray", -2894893);
            map.put("lightgreen", -7278960);
            map.put("lightgrey", -2894893);
            map.put("lightpink", -18751);
            map.put("lightsalmon", -24454);
            map.put("lightseagreen", -14634326);
            map.put("lightskyblue", -7876870);
            map.put("lightslategray", -8943463);
            map.put("lightslategrey", -8943463);
            map.put("lightsteelblue", -5192482);
            map.put("lightyellow", -32);
            map.put("lime", -16711936);
            map.put("limegreen", -13447886);
            map.put("linen", -331546);
            map.put("magenta", -65281);
            map.put("maroon", -8388608);
            map.put("mediumaquamarine", -10039894);
            map.put("mediumblue", -16777011);
            map.put("mediumorchid", -4565549);
            map.put("mediumpurple", -7114533);
            map.put("mediumseagreen", -12799119);
            map.put("mediumslateblue", -8689426);
            map.put("mediumspringgreen", -16713062);
            map.put("mediumturquoise", -12004916);
            map.put("mediumvioletred", -3730043);
            map.put("midnightblue", -15132304);
            map.put("mintcream", -655366);
            map.put("mistyrose", -6943);
            map.put("moccasin", -6987);
            map.put("navajowhite", -8531);
            map.put("navy", -16777088);
            map.put("oldlace", -133658);
            map.put("olive", -8355840);
            map.put("olivedrab", -9728477);
            map.put("orange", -23296);
            map.put("orangered", -47872);
            map.put("orchid", -2461482);
            map.put("palegoldenrod", -1120086);
            map.put("palegreen", -6751336);
            map.put("paleturquoise", -5247250);
            map.put("palevioletred", -2396013);
            map.put("papayawhip", -4139);
            map.put("peachpuff", -9543);
            map.put("peru", -3308225);
            map.put("pink", -16181);
            map.put("plum", -2252579);
            map.put("powderblue", -5185306);
            map.put("purple", -8388480);
            map.put("rebeccapurple", -10079335);
            map.put("red", -65536);
            map.put("rosybrown", -4419697);
            map.put("royalblue", -12490271);
            map.put("saddlebrown", -7650029);
            map.put("salmon", -360334);
            map.put("sandybrown", -744352);
            map.put("seagreen", -13726889);
            map.put("seashell", -2578);
            map.put("sienna", -6270419);
            map.put("silver", -4144960);
            map.put("skyblue", -7876885);
            map.put("slateblue", -9807155);
            map.put("slategray", -9404272);
            map.put("slategrey", -9404272);
            map.put("snow", -1286);
            map.put("springgreen", -16711809);
            map.put("steelblue", -12156236);
            map.put("tan", -2968436);
            map.put("teal", -16744320);
            map.put("thistle", -2572328);
            map.put("tomato", -40121);
            map.put("turquoise", -12525360);
            map.put("violet", -1146130);
            map.put("wheat", -663885);
            map.put("white", -1);
            map.put("whitesmoke", -657931);
            map.put("yellow", -256);
            map.put("yellowgreen", -6632142);
            map.put(C14170v8.h.f104156T, 0);
        }

        /* JADX INFO: renamed from: a */
        static Integer m60607a(String str) {
            return (Integer) f68042a.get(str);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class FontSizeKeywords {

        /* JADX INFO: renamed from: a */
        private static final Map f68043a;

        static {
            HashMap map = new HashMap(9);
            f68043a = map;
            SVG.Unit unit = SVG.Unit.pt;
            map.put("xx-small", new SVG.Length(0.694f, unit));
            map.put("x-small", new SVG.Length(0.833f, unit));
            map.put("small", new SVG.Length(10.0f, unit));
            map.put("medium", new SVG.Length(12.0f, unit));
            map.put("large", new SVG.Length(14.4f, unit));
            map.put("x-large", new SVG.Length(17.3f, unit));
            map.put("xx-large", new SVG.Length(20.7f, unit));
            SVG.Unit unit2 = SVG.Unit.percent;
            map.put("smaller", new SVG.Length(83.33f, unit2));
            map.put("larger", new SVG.Length(120.0f, unit2));
        }

        /* JADX INFO: renamed from: a */
        static SVG.Length m60608a(String str) {
            return (SVG.Length) f68043a.get(str);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class FontWeightKeywords {

        /* JADX INFO: renamed from: a */
        private static final Map f68044a;

        static {
            HashMap map = new HashMap(13);
            f68044a = map;
            Integer numValueOf = Integer.valueOf(CommonGatewayClient.CODE_400);
            map.put("normal", numValueOf);
            Integer numValueOf2 = Integer.valueOf(IronSourceError.ERROR_NT_LOAD_AFTER_INIT_FAILED);
            map.put(TtmlNode.BOLD, numValueOf2);
            map.put("bolder", 1);
            map.put("lighter", -1);
            map.put(StatisticData.ERROR_CODE_NOT_FOUND, 100);
            map.put("200", 200);
            map.put("300", 300);
            map.put("400", numValueOf);
            map.put("500", Integer.valueOf(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE));
            map.put("600", 600);
            map.put("700", numValueOf2);
            map.put("800", 800);
            map.put("900", 900);
        }

        /* JADX INFO: renamed from: a */
        static Integer m60609a(String str) {
            return (Integer) f68044a.get(str);
        }
    }

    private class SAXHandler extends DefaultHandler2 {
        private SAXHandler() {
        }

        /* synthetic */ SAXHandler(SVGParser sVGParser, C70021 c70021) {
            this();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i3, int i4) {
            SVGParser.this.m60551c1(new String(cArr, i3, i4));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endDocument() {
            SVGParser.this.m60582o();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) {
            SVGParser.this.m60584p(str, str2, str3);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void processingInstruction(String str, String str2) {
            SVGParser.this.m60588r(str, SVGParser.this.m60601x0(new TextScanner(str2)));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startDocument() {
            SVGParser.this.m60536W0();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws SVGParseException {
            SVGParser.this.m60538X0(str, str2, str3, attributes);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private enum SVGAttr {
        CLASS,
        clip,
        clip_path,
        clipPathUnits,
        clip_rule,
        color,
        cx,
        cy,
        direction,
        dx,
        dy,
        fx,
        fy,
        d,
        display,
        fill,
        fill_rule,
        fill_opacity,
        font,
        font_family,
        font_size,
        font_weight,
        font_style,
        gradientTransform,
        gradientUnits,
        height,
        href,
        image_rendering,
        marker,
        marker_start,
        marker_mid,
        marker_end,
        markerHeight,
        markerUnits,
        markerWidth,
        mask,
        maskContentUnits,
        maskUnits,
        media,
        offset,
        opacity,
        orient,
        overflow,
        pathLength,
        patternContentUnits,
        patternTransform,
        patternUnits,
        points,
        preserveAspectRatio,
        r,
        refX,
        refY,
        requiredFeatures,
        requiredExtensions,
        requiredFormats,
        requiredFonts,
        rx,
        ry,
        solid_color,
        solid_opacity,
        spreadMethod,
        startOffset,
        stop_color,
        stop_opacity,
        stroke,
        stroke_dasharray,
        stroke_dashoffset,
        stroke_linecap,
        stroke_linejoin,
        stroke_miterlimit,
        stroke_opacity,
        stroke_width,
        style,
        systemLanguage,
        text_anchor,
        text_decoration,
        transform,
        type,
        vector_effect,
        version,
        viewBox,
        width,
        x,
        y,
        x1,
        y1,
        x2,
        y2,
        viewport_fill,
        viewport_fill_opacity,
        visibility,
        UNSUPPORTED;


        /* JADX INFO: renamed from: Q0 */
        private static final Map f68079Q0 = new HashMap();

        static {
            int i3;
            SVGAttr[] sVGAttrArrValues = values();
            int length = sVGAttrArrValues.length;
            int i4 = 0;
            while (i4 < length) {
                SVGAttr sVGAttr = sVGAttrArrValues[i4];
                if (sVGAttr == CLASS) {
                    f68079Q0.put("class", sVGAttr);
                    i3 = 1;
                } else {
                    if (sVGAttr != UNSUPPORTED) {
                        f68079Q0.put(sVGAttr.name().replace('_', '-'), sVGAttr);
                    }
                    i3 = 1;
                }
                i4 += i3;
            }
        }

        /* JADX INFO: renamed from: a */
        public static SVGAttr m60610a(String str) {
            SVGAttr sVGAttr = (SVGAttr) f68079Q0.get(str);
            return sVGAttr != null ? sVGAttr : UNSUPPORTED;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private enum SVGElem {
        svg,
        a,
        circle,
        clipPath,
        defs,
        desc,
        ellipse,
        g,
        image,
        line,
        linearGradient,
        marker,
        mask,
        path,
        pattern,
        polygon,
        polyline,
        radialGradient,
        rect,
        solidColor,
        stop,
        style,
        SWITCH,
        symbol,
        text,
        textPath,
        title,
        tref,
        tspan,
        use,
        view,
        UNSUPPORTED;


        /* JADX INFO: renamed from: I */
        private static final Map f68148I = new HashMap();

        static {
            for (SVGElem sVGElem : values()) {
                if (sVGElem == SWITCH) {
                    f68148I.put("switch", sVGElem);
                } else if (sVGElem != UNSUPPORTED) {
                    f68148I.put(sVGElem.name(), sVGElem);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static SVGElem m60611a(String str) {
            SVGElem sVGElem = (SVGElem) f68148I.get(str);
            return sVGElem != null ? sVGElem : UNSUPPORTED;
        }
    }

    static class TextScanner {

        /* JADX INFO: renamed from: a */
        String f68174a;

        /* JADX INFO: renamed from: c */
        int f68176c;

        /* JADX INFO: renamed from: b */
        int f68175b = 0;

        /* JADX INFO: renamed from: d */
        private NumberParser f68177d = new NumberParser();

        TextScanner(String str) {
            this.f68176c = 0;
            String strTrim = str.trim();
            this.f68174a = strTrim;
            this.f68176c = strTrim.length();
        }

        /* JADX INFO: renamed from: A */
        void m60612A() {
            while (true) {
                int i3 = this.f68175b;
                if (i3 >= this.f68176c || !m60623k(this.f68174a.charAt(i3))) {
                    return;
                } else {
                    this.f68175b++;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        int m60613a() {
            int i3 = this.f68175b;
            int i4 = this.f68176c;
            if (i3 == i4) {
                return -1;
            }
            int i5 = i3 + 1;
            this.f68175b = i5;
            if (i5 < i4) {
                return this.f68174a.charAt(i5);
            }
            return -1;
        }

        /* JADX INFO: renamed from: b */
        String m60614b() {
            int i3 = this.f68175b;
            while (!m60620h() && !m60623k(this.f68174a.charAt(this.f68175b))) {
                this.f68175b++;
            }
            String strSubstring = this.f68174a.substring(i3, this.f68175b);
            this.f68175b = i3;
            return strSubstring;
        }

        /* JADX INFO: renamed from: c */
        Boolean m60615c(Object obj) {
            if (obj == null) {
                return null;
            }
            m60638z();
            return m60625m();
        }

        /* JADX INFO: renamed from: d */
        float m60616d(float f3) {
            if (Float.isNaN(f3)) {
                return Float.NaN;
            }
            m60638z();
            return m60626n();
        }

        /* JADX INFO: renamed from: e */
        float m60617e(Boolean bool) {
            if (bool == null) {
                return Float.NaN;
            }
            m60638z();
            return m60626n();
        }

        /* JADX INFO: renamed from: f */
        boolean m60618f(char c3) {
            int i3 = this.f68175b;
            boolean z2 = i3 < this.f68176c && this.f68174a.charAt(i3) == c3;
            if (z2) {
                this.f68175b++;
            }
            return z2;
        }

        /* JADX INFO: renamed from: g */
        boolean m60619g(String str) {
            int length = str.length();
            int i3 = this.f68175b;
            boolean z2 = i3 <= this.f68176c - length && this.f68174a.substring(i3, i3 + length).equals(str);
            if (z2) {
                this.f68175b += length;
            }
            return z2;
        }

        /* JADX INFO: renamed from: h */
        boolean m60620h() {
            return this.f68175b == this.f68176c;
        }

        /* JADX INFO: renamed from: i */
        boolean m60621i() {
            int i3 = this.f68175b;
            if (i3 == this.f68176c) {
                return false;
            }
            char cCharAt = this.f68174a.charAt(i3);
            return (cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z');
        }

        /* JADX INFO: renamed from: j */
        boolean m60622j(int i3) {
            return i3 == 10 || i3 == 13;
        }

        /* JADX INFO: renamed from: k */
        boolean m60623k(int i3) {
            return i3 == 32 || i3 == 10 || i3 == 13 || i3 == 9;
        }

        /* JADX INFO: renamed from: l */
        Integer m60624l() {
            int i3 = this.f68175b;
            if (i3 == this.f68176c) {
                return null;
            }
            String str = this.f68174a;
            this.f68175b = i3 + 1;
            return Integer.valueOf(str.charAt(i3));
        }

        /* JADX INFO: renamed from: m */
        Boolean m60625m() {
            int i3 = this.f68175b;
            if (i3 == this.f68176c) {
                return null;
            }
            char cCharAt = this.f68174a.charAt(i3);
            if (cCharAt != '0' && cCharAt != '1') {
                return null;
            }
            this.f68175b++;
            return Boolean.valueOf(cCharAt == '1');
        }

        /* JADX INFO: renamed from: n */
        float m60626n() {
            float fM60286b = this.f68177d.m60286b(this.f68174a, this.f68175b, this.f68176c);
            if (!Float.isNaN(fM60286b)) {
                this.f68175b = this.f68177d.m60285a();
            }
            return fM60286b;
        }

        /* JADX INFO: renamed from: o */
        String m60627o() {
            if (m60620h()) {
                return null;
            }
            int i3 = this.f68175b;
            int iCharAt = this.f68174a.charAt(i3);
            while (true) {
                if ((iCharAt < 97 || iCharAt > 122) && (iCharAt < 65 || iCharAt > 90)) {
                    break;
                }
                iCharAt = m60613a();
            }
            int i4 = this.f68175b;
            while (m60623k(iCharAt)) {
                iCharAt = m60613a();
            }
            if (iCharAt == 40) {
                this.f68175b++;
                return this.f68174a.substring(i3, i4);
            }
            this.f68175b = i3;
            return null;
        }

        /* JADX INFO: renamed from: p */
        SVG.Length m60628p() {
            float fM60626n = m60626n();
            if (Float.isNaN(fM60626n)) {
                return null;
            }
            SVG.Unit unitM60634v = m60634v();
            return unitM60634v == null ? new SVG.Length(fM60626n, SVG.Unit.px) : new SVG.Length(fM60626n, unitM60634v);
        }

        /* JADX INFO: renamed from: q */
        String m60629q() {
            if (m60620h()) {
                return null;
            }
            int i3 = this.f68175b;
            char cCharAt = this.f68174a.charAt(i3);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            int iM60613a = m60613a();
            while (iM60613a != -1 && iM60613a != cCharAt) {
                iM60613a = m60613a();
            }
            if (iM60613a == -1) {
                this.f68175b = i3;
                return null;
            }
            int i4 = this.f68175b;
            this.f68175b = i4 + 1;
            return this.f68174a.substring(i3 + 1, i4);
        }

        /* JADX INFO: renamed from: r */
        String m60630r() {
            return m60632t(' ', false);
        }

        /* JADX INFO: renamed from: s */
        String m60631s(char c3) {
            return m60632t(c3, false);
        }

        /* JADX INFO: renamed from: t */
        String m60632t(char c3, boolean z2) {
            if (m60620h()) {
                return null;
            }
            char cCharAt = this.f68174a.charAt(this.f68175b);
            if ((!z2 && m60623k(cCharAt)) || cCharAt == c3) {
                return null;
            }
            int i3 = this.f68175b;
            int iM60613a = m60613a();
            while (iM60613a != -1 && iM60613a != c3 && (z2 || !m60623k(iM60613a))) {
                iM60613a = m60613a();
            }
            return this.f68174a.substring(i3, this.f68175b);
        }

        /* JADX INFO: renamed from: u */
        String m60633u(char c3) {
            return m60632t(c3, true);
        }

        /* JADX INFO: renamed from: v */
        SVG.Unit m60634v() {
            if (m60620h()) {
                return null;
            }
            if (this.f68174a.charAt(this.f68175b) == '%') {
                this.f68175b++;
                return SVG.Unit.percent;
            }
            int i3 = this.f68175b;
            if (i3 > this.f68176c - 2) {
                return null;
            }
            try {
                SVG.Unit unitValueOf = SVG.Unit.valueOf(this.f68174a.substring(i3, i3 + 2).toLowerCase(Locale.US));
                this.f68175b += 2;
                return unitValueOf;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: w */
        String m60635w() {
            if (m60620h()) {
                return null;
            }
            int i3 = this.f68175b;
            char cCharAt = this.f68174a.charAt(i3);
            if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                this.f68175b = i3;
                return null;
            }
            int iM60613a = m60613a();
            while (true) {
                if ((iM60613a < 65 || iM60613a > 90) && (iM60613a < 97 || iM60613a > 122)) {
                    break;
                }
                iM60613a = m60613a();
            }
            return this.f68174a.substring(i3, this.f68175b);
        }

        /* JADX INFO: renamed from: x */
        float m60636x() {
            m60638z();
            float fM60286b = this.f68177d.m60286b(this.f68174a, this.f68175b, this.f68176c);
            if (!Float.isNaN(fM60286b)) {
                this.f68175b = this.f68177d.m60285a();
            }
            return fM60286b;
        }

        /* JADX INFO: renamed from: y */
        String m60637y() {
            if (m60620h()) {
                return null;
            }
            int i3 = this.f68175b;
            this.f68175b = this.f68176c;
            return this.f68174a.substring(i3);
        }

        /* JADX INFO: renamed from: z */
        boolean m60638z() {
            m60612A();
            int i3 = this.f68175b;
            if (i3 == this.f68176c || this.f68174a.charAt(i3) != ',') {
                return false;
            }
            this.f68175b++;
            m60612A();
            return true;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private class XPPAttributesWrapper implements Attributes {

        /* JADX INFO: renamed from: a */
        private XmlPullParser f68178a;

        public XPPAttributesWrapper(XmlPullParser xmlPullParser) {
            this.f68178a = xmlPullParser;
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str, String str2) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public int getLength() {
            return this.f68178a.getAttributeCount();
        }

        @Override // org.xml.sax.Attributes
        public String getLocalName(int i3) {
            return this.f68178a.getAttributeName(i3);
        }

        @Override // org.xml.sax.Attributes
        public String getQName(int i3) {
            String attributeName = this.f68178a.getAttributeName(i3);
            if (this.f68178a.getAttributePrefix(i3) == null) {
                return attributeName;
            }
            return this.f68178a.getAttributePrefix(i3) + ':' + attributeName;
        }

        @Override // org.xml.sax.Attributes
        public String getType(int i3) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getURI(int i3) {
            return this.f68178a.getAttributeNamespace(i3);
        }

        @Override // org.xml.sax.Attributes
        public String getValue(int i3) {
            return this.f68178a.getAttributeValue(i3);
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str, String str2) {
            return null;
        }
    }

    SVGParser() {
    }

    /* JADX INFO: renamed from: A */
    private void m60491A(SVG.Circle circle, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            switch (C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()]) {
                case 12:
                    circle.f67759o = m60583o0(strTrim);
                    break;
                case 13:
                    circle.f67760p = m60583o0(strTrim);
                    break;
                case 14:
                    SVG.Length lengthM60583o0 = m60583o0(strTrim);
                    circle.f67761q = lengthM60583o0;
                    if (lengthM60583o0.m60341h()) {
                        throw new SVGParseException("Invalid <circle> element. r cannot be negative");
                    }
                    break;
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: A0 */
    private static Set m60492A0(String str) {
        TextScanner textScanner = new TextScanner(str);
        HashSet hashSet = new HashSet();
        while (!textScanner.m60620h()) {
            hashSet.add(textScanner.m60630r());
            textScanner.m60612A();
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: B */
    private void m60493B(SVG.ClipPath clipPath, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            if (C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()] == 38) {
                if ("objectBoundingBox".equals(strTrim)) {
                    clipPath.f67762p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new SVGParseException("Invalid value for attribute clipPathUnits");
                    }
                    clipPath.f67762p = Boolean.TRUE;
                }
            }
        }
    }

    /* JADX INFO: renamed from: B0 */
    private static SVG.Length[] m60494B0(String str) {
        SVG.Length lengthM60628p;
        TextScanner textScanner = new TextScanner(str);
        textScanner.m60612A();
        if (textScanner.m60620h() || (lengthM60628p = textScanner.m60628p()) == null || lengthM60628p.m60341h()) {
            return null;
        }
        float fM60335a = lengthM60628p.m60335a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(lengthM60628p);
        while (!textScanner.m60620h()) {
            textScanner.m60638z();
            SVG.Length lengthM60628p2 = textScanner.m60628p();
            if (lengthM60628p2 == null || lengthM60628p2.m60341h()) {
                return null;
            }
            arrayList.add(lengthM60628p2);
            fM60335a += lengthM60628p2.m60335a();
        }
        if (fM60335a == 0.0f) {
            return null;
        }
        return (SVG.Length[]) arrayList.toArray(new SVG.Length[arrayList.size()]);
    }

    /* JADX INFO: renamed from: C */
    private void m60495C(SVG.SvgConditional svgConditional, Attributes attributes) {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            switch (C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()]) {
                case 21:
                    svgConditional.mo60359h(m60604z0(strTrim));
                    break;
                case 22:
                    svgConditional.mo60361k(strTrim);
                    break;
                case 23:
                    svgConditional.mo60356e(m60502F0(strTrim));
                    break;
                case 24:
                    svgConditional.mo60360j(m60492A0(strTrim));
                    break;
                case 25:
                    List listM60568i0 = m60568i0(strTrim);
                    svgConditional.mo60355c(listM60568i0 != null ? new HashSet(listM60568i0) : new HashSet(0));
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: C0 */
    private static SVG.Style.LineCap m60496C0(String str) {
        if ("butt".equals(str)) {
            return SVG.Style.LineCap.Butt;
        }
        if ("round".equals(str)) {
            return SVG.Style.LineCap.Round;
        }
        if ("square".equals(str)) {
            return SVG.Style.LineCap.Square;
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    private void m60497D(SVG.SvgElementBase svgElementBase, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String qName = attributes.getQName(i3);
            if (qName.equals("id") || qName.equals("xml:id")) {
                svgElementBase.f67921c = attributes.getValue(i3).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i3).trim();
                if ("default".equals(strTrim)) {
                    svgElementBase.f67922d = Boolean.FALSE;
                    return;
                } else {
                    if ("preserve".equals(strTrim)) {
                        svgElementBase.f67922d = Boolean.TRUE;
                        return;
                    }
                    throw new SVGParseException("Invalid value for \"xml:space\" attribute: " + strTrim);
                }
            }
        }
    }

    /* JADX INFO: renamed from: D0 */
    private static SVG.Style.LineJoin m60498D0(String str) {
        if ("miter".equals(str)) {
            return SVG.Style.LineJoin.Miter;
        }
        if ("round".equals(str)) {
            return SVG.Style.LineJoin.Round;
        }
        if ("bevel".equals(str)) {
            return SVG.Style.LineJoin.Bevel;
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    private void m60499E(SVG.Ellipse ellipse, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            switch (C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()]) {
                case 10:
                    SVG.Length lengthM60583o0 = m60583o0(strTrim);
                    ellipse.f67769q = lengthM60583o0;
                    if (lengthM60583o0.m60341h()) {
                        throw new SVGParseException("Invalid <ellipse> element. rx cannot be negative");
                    }
                    break;
                    break;
                case 11:
                    SVG.Length lengthM60583o1 = m60583o0(strTrim);
                    ellipse.f67770r = lengthM60583o1;
                    if (lengthM60583o1.m60341h()) {
                        throw new SVGParseException("Invalid <ellipse> element. ry cannot be negative");
                    }
                    break;
                    break;
                case 12:
                    ellipse.f67767o = m60583o0(strTrim);
                    break;
                case 13:
                    ellipse.f67768p = m60583o0(strTrim);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: E0 */
    private static void m60500E0(SVG.SvgElementBase svgElementBase, String str) {
        TextScanner textScanner = new TextScanner(str.replaceAll("/\\*.*?\\*/", ""));
        while (true) {
            String strM60631s = textScanner.m60631s(':');
            textScanner.m60612A();
            if (!textScanner.m60618f(':')) {
                return;
            }
            textScanner.m60612A();
            String strM60633u = textScanner.m60633u(';');
            if (strM60633u == null) {
                return;
            }
            textScanner.m60612A();
            if (textScanner.m60620h() || textScanner.m60618f(';')) {
                if (svgElementBase.f67924f == null) {
                    svgElementBase.f67924f = new SVG.Style();
                }
                m60528S0(svgElementBase.f67924f, strM60631s, strM60633u);
                textScanner.m60612A();
            }
        }
    }

    /* JADX INFO: renamed from: F */
    private void m60501F(SVG.GradientElement gradientElement, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i4 = C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()];
            if (i4 != 6) {
                switch (i4) {
                    case 32:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new SVGParseException("Invalid value for attribute gradientUnits");
                            }
                            gradientElement.f67772i = Boolean.TRUE;
                        } else {
                            gradientElement.f67772i = Boolean.FALSE;
                        }
                        break;
                    case 33:
                        gradientElement.f67773j = m60510J0(strTrim);
                        break;
                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        try {
                            gradientElement.f67774k = SVG.GradientSpread.valueOf(strTrim);
                        } catch (IllegalArgumentException unused) {
                            throw new SVGParseException("Invalid spreadMethod attribute. \"" + strTrim + "\" is not a valid value.");
                        }
                        break;
                }
            } else if ("".equals(attributes.getURI(i3)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i3))) {
                gradientElement.f67775l = strTrim;
            }
        }
    }

    /* JADX INFO: renamed from: F0 */
    private static Set m60502F0(String str) {
        TextScanner textScanner = new TextScanner(str);
        HashSet hashSet = new HashSet();
        while (!textScanner.m60620h()) {
            String strM60630r = textScanner.m60630r();
            int iIndexOf = strM60630r.indexOf(45);
            if (iIndexOf != -1) {
                strM60630r = strM60630r.substring(0, iIndexOf);
            }
            hashSet.add(new Locale(strM60630r, "", "").getLanguage());
            textScanner.m60612A();
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: G */
    private void m60503G(SVG.Image image, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i4 = C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()];
            if (i4 == 1) {
                image.f67783q = m60583o0(strTrim);
            } else if (i4 == 2) {
                image.f67784r = m60583o0(strTrim);
            } else if (i4 == 3) {
                SVG.Length lengthM60583o0 = m60583o0(strTrim);
                image.f67785s = lengthM60583o0;
                if (lengthM60583o0.m60341h()) {
                    throw new SVGParseException("Invalid <use> element. width cannot be negative");
                }
            } else if (i4 == 4) {
                SVG.Length lengthM60583o1 = m60583o0(strTrim);
                image.f67786t = lengthM60583o1;
                if (lengthM60583o1.m60341h()) {
                    throw new SVGParseException("Invalid <use> element. height cannot be negative");
                }
            } else if (i4 != 6) {
                if (i4 == 7) {
                    m60599w0(image, strTrim);
                }
            } else if ("".equals(attributes.getURI(i3)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i3))) {
                image.f67782p = strTrim;
            }
        }
    }

    /* JADX INFO: renamed from: G0 */
    private static SVG.Style.TextAnchor m60504G0(String str) {
        str.hashCode();
        switch (str) {
            case "middle":
                return SVG.Style.TextAnchor.Middle;
            case "end":
                return SVG.Style.TextAnchor.End;
            case "start":
                return SVG.Style.TextAnchor.Start;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: H */
    private void m60505H(SVG.Line line, Attributes attributes) {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            switch (C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()]) {
                case 15:
                    line.f67790o = m60583o0(strTrim);
                    break;
                case 16:
                    line.f67791p = m60583o0(strTrim);
                    break;
                case 17:
                    line.f67792q = m60583o0(strTrim);
                    break;
                case 18:
                    line.f67793r = m60583o0(strTrim);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: H0 */
    private static SVG.Style.TextDecoration m60506H0(String str) {
        str.hashCode();
        switch (str) {
            case "line-through":
                return SVG.Style.TextDecoration.LineThrough;
            case "underline":
                return SVG.Style.TextDecoration.Underline;
            case "none":
                return SVG.Style.TextDecoration.None;
            case "blink":
                return SVG.Style.TextDecoration.Blink;
            case "overline":
                return SVG.Style.TextDecoration.Overline;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: I */
    private void m60507I(SVG.SvgLinearGradient svgLinearGradient, Attributes attributes) {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            switch (C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()]) {
                case 15:
                    svgLinearGradient.f67926m = m60583o0(strTrim);
                    break;
                case 16:
                    svgLinearGradient.f67927n = m60583o0(strTrim);
                    break;
                case 17:
                    svgLinearGradient.f67928o = m60583o0(strTrim);
                    break;
                case 18:
                    svgLinearGradient.f67929p = m60583o0(strTrim);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: I0 */
    private static SVG.Style.TextDirection m60508I0(String str) {
        str.hashCode();
        if (str.equals("ltr")) {
            return SVG.Style.TextDirection.LTR;
        }
        if (str.equals("rtl")) {
            return SVG.Style.TextDirection.RTL;
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    private void m60509J(SVG.Marker marker, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            switch (C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()]) {
                case 26:
                    marker.f67795r = m60583o0(strTrim);
                    break;
                case 27:
                    marker.f67796s = m60583o0(strTrim);
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    SVG.Length lengthM60583o0 = m60583o0(strTrim);
                    marker.f67797t = lengthM60583o0;
                    if (lengthM60583o0.m60341h()) {
                        throw new SVGParseException("Invalid <marker> element. markerWidth cannot be negative");
                    }
                    break;
                    break;
                case 29:
                    SVG.Length lengthM60583o1 = m60583o0(strTrim);
                    marker.f67798u = lengthM60583o1;
                    if (lengthM60583o1.m60341h()) {
                        throw new SVGParseException("Invalid <marker> element. markerHeight cannot be negative");
                    }
                    break;
                    break;
                case 30:
                    if (!"strokeWidth".equals(strTrim)) {
                        if (!"userSpaceOnUse".equals(strTrim)) {
                            throw new SVGParseException("Invalid value for attribute markerUnits");
                        }
                        marker.f67794q = true;
                    } else {
                        marker.f67794q = false;
                    }
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    if ("auto".equals(strTrim)) {
                        marker.f67799v = Float.valueOf(Float.NaN);
                    } else {
                        marker.f67799v = Float.valueOf(m60559f0(strTrim));
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: J0 */
    private Matrix m60510J0(String str) throws SVGParseException {
        Matrix matrix = new Matrix();
        TextScanner textScanner = new TextScanner(str);
        textScanner.m60612A();
        while (!textScanner.m60620h()) {
            String strM60627o = textScanner.m60627o();
            if (strM60627o == null) {
                throw new SVGParseException("Bad transform function encountered in transform list: " + str);
            }
            switch (strM60627o) {
                case "matrix":
                    textScanner.m60612A();
                    float fM60626n = textScanner.m60626n();
                    textScanner.m60638z();
                    float fM60626n2 = textScanner.m60626n();
                    textScanner.m60638z();
                    float fM60626n3 = textScanner.m60626n();
                    textScanner.m60638z();
                    float fM60626n4 = textScanner.m60626n();
                    textScanner.m60638z();
                    float fM60626n5 = textScanner.m60626n();
                    textScanner.m60638z();
                    float fM60626n6 = textScanner.m60626n();
                    textScanner.m60612A();
                    if (Float.isNaN(fM60626n6) || !textScanner.m60618f(')')) {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    Matrix matrix2 = new Matrix();
                    matrix2.setValues(new float[]{fM60626n, fM60626n3, fM60626n5, fM60626n2, fM60626n4, fM60626n6, 0.0f, 0.0f, 1.0f});
                    matrix.preConcat(matrix2);
                    break;
                    break;
                case "rotate":
                    textScanner.m60612A();
                    float fM60626n7 = textScanner.m60626n();
                    float fM60636x = textScanner.m60636x();
                    float fM60636x2 = textScanner.m60636x();
                    textScanner.m60612A();
                    if (Float.isNaN(fM60626n7) || !textScanner.m60618f(')')) {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    if (Float.isNaN(fM60636x)) {
                        matrix.preRotate(fM60626n7);
                    } else {
                        if (Float.isNaN(fM60636x2)) {
                            throw new SVGParseException("Invalid transform list: " + str);
                        }
                        matrix.preRotate(fM60626n7, fM60636x, fM60636x2);
                    }
                    break;
                    break;
                case "scale":
                    textScanner.m60612A();
                    float fM60626n8 = textScanner.m60626n();
                    float fM60636x3 = textScanner.m60636x();
                    textScanner.m60612A();
                    if (Float.isNaN(fM60626n8) || !textScanner.m60618f(')')) {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    if (!Float.isNaN(fM60636x3)) {
                        matrix.preScale(fM60626n8, fM60636x3);
                    } else {
                        matrix.preScale(fM60626n8, fM60626n8);
                    }
                    break;
                    break;
                case "skewX":
                    textScanner.m60612A();
                    float fM60626n9 = textScanner.m60626n();
                    textScanner.m60612A();
                    if (Float.isNaN(fM60626n9) || !textScanner.m60618f(')')) {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    matrix.preSkew((float) Math.tan(Math.toRadians(fM60626n9)), 0.0f);
                    break;
                    break;
                case "skewY":
                    textScanner.m60612A();
                    float fM60626n10 = textScanner.m60626n();
                    textScanner.m60612A();
                    if (Float.isNaN(fM60626n10) || !textScanner.m60618f(')')) {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fM60626n10)));
                    break;
                    break;
                case "translate":
                    textScanner.m60612A();
                    float fM60626n11 = textScanner.m60626n();
                    float fM60636x4 = textScanner.m60636x();
                    textScanner.m60612A();
                    if (Float.isNaN(fM60626n11) || !textScanner.m60618f(')')) {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    if (!Float.isNaN(fM60636x4)) {
                        matrix.preTranslate(fM60626n11, fM60636x4);
                    } else {
                        matrix.preTranslate(fM60626n11, 0.0f);
                    }
                    break;
                    break;
                default:
                    throw new SVGParseException("Invalid transform list fn: " + strM60627o + ")");
            }
            if (textScanner.m60620h()) {
                return matrix;
            }
            textScanner.m60638z();
        }
        return matrix;
    }

    /* JADX INFO: renamed from: K */
    private void m60511K(SVG.Mask mask, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i4 = C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()];
            if (i4 == 1) {
                mask.f67802q = m60583o0(strTrim);
            } else if (i4 == 2) {
                mask.f67803r = m60583o0(strTrim);
            } else if (i4 == 3) {
                SVG.Length lengthM60583o0 = m60583o0(strTrim);
                mask.f67804s = lengthM60583o0;
                if (lengthM60583o0.m60341h()) {
                    throw new SVGParseException("Invalid <mask> element. width cannot be negative");
                }
            } else if (i4 == 4) {
                SVG.Length lengthM60583o1 = m60583o0(strTrim);
                mask.f67805t = lengthM60583o1;
                if (lengthM60583o1.m60341h()) {
                    throw new SVGParseException("Invalid <mask> element. height cannot be negative");
                }
            } else if (i4 != 43) {
                if (i4 != 44) {
                    continue;
                } else if ("objectBoundingBox".equals(strTrim)) {
                    mask.f67801p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new SVGParseException("Invalid value for attribute maskContentUnits");
                    }
                    mask.f67801p = Boolean.TRUE;
                }
            } else if ("objectBoundingBox".equals(strTrim)) {
                mask.f67800o = Boolean.FALSE;
            } else {
                if (!"userSpaceOnUse".equals(strTrim)) {
                    throw new SVGParseException("Invalid value for attribute maskUnits");
                }
                mask.f67800o = Boolean.TRUE;
            }
        }
    }

    /* JADX INFO: renamed from: K0 */
    private void m60512K0(InputStream inputStream) throws SVGParseException {
        Log.d("SVGParser", "Falling back to SAX parser");
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            SAXHandler sAXHandler = new SAXHandler(this, null);
            xMLReader.setContentHandler(sAXHandler);
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", sAXHandler);
            xMLReader.parse(new InputSource(inputStream));
        } catch (IOException e3) {
            throw new SVGParseException("Stream error", e3);
        } catch (ParserConfigurationException e4) {
            throw new SVGParseException("XML parser problem", e4);
        } catch (SAXException e5) {
            throw new SVGParseException("SVG parse error", e5);
        }
    }

    /* JADX INFO: renamed from: L */
    private void m60513L(SVG.Path path, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i4 = C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()];
            if (i4 == 8) {
                path.f67808o = m60595u0(strTrim);
            } else if (i4 != 9) {
                continue;
            } else {
                Float fValueOf = Float.valueOf(m60559f0(strTrim));
                path.f67809p = fValueOf;
                if (fValueOf.floatValue() < 0.0f) {
                    throw new SVGParseException("Invalid <path> element. pathLength cannot be negative");
                }
            }
        }
    }

    /* JADX INFO: renamed from: L0 */
    private void m60514L0(InputStream inputStream, boolean z2) throws SVGParseException {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                XPPAttributesWrapper xPPAttributesWrapper = new XPPAttributesWrapper(xmlPullParserNewPullParser);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                xmlPullParserNewPullParser.setInput(inputStream, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                    if (eventType == 0) {
                        m60536W0();
                    } else if (eventType == 8) {
                        Log.d("SVGParser", "PROC INSTR: " + xmlPullParserNewPullParser.getText());
                        TextScanner textScanner = new TextScanner(xmlPullParserNewPullParser.getText());
                        m60588r(textScanner.m60630r(), m60601x0(textScanner));
                    } else if (eventType == 10) {
                        if (z2 && this.f68030a.m60314p() == null && xmlPullParserNewPullParser.getText().contains("<!ENTITY ")) {
                            try {
                                Log.d("SVGParser", "Switching to SAX parser to process entities");
                                inputStream.reset();
                                m60512K0(inputStream);
                                return;
                            } catch (IOException unused) {
                                Log.w("SVGParser", "Detected internal entity definitions, but could not parse them.");
                                return;
                            }
                        }
                    } else if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name = xmlPullParserNewPullParser.getPrefix() + ':' + name;
                        }
                        m60538X0(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name, xPPAttributesWrapper);
                    } else if (eventType == 3) {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name2 = xmlPullParserNewPullParser.getPrefix() + ':' + name2;
                        }
                        m60584p(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2);
                    } else if (eventType == 4) {
                        int[] iArr = new int[2];
                        m60557e1(xmlPullParserNewPullParser.getTextCharacters(iArr), iArr[0], iArr[1]);
                    } else if (eventType == 5) {
                        m60551c1(xmlPullParserNewPullParser.getText());
                    }
                }
                m60582o();
            } catch (IOException e3) {
                throw new SVGParseException("Stream error", e3);
            }
        } catch (XmlPullParserException e4) {
            throw new SVGParseException("XML parser problem", e4);
        }
    }

    /* JADX INFO: renamed from: M */
    private void m60515M(SVG.Pattern pattern, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i4 = C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()];
            if (i4 == 1) {
                pattern.f67817t = m60583o0(strTrim);
            } else if (i4 == 2) {
                pattern.f67818u = m60583o0(strTrim);
            } else if (i4 == 3) {
                SVG.Length lengthM60583o0 = m60583o0(strTrim);
                pattern.f67819v = lengthM60583o0;
                if (lengthM60583o0.m60341h()) {
                    throw new SVGParseException("Invalid <pattern> element. width cannot be negative");
                }
            } else if (i4 == 4) {
                SVG.Length lengthM60583o1 = m60583o0(strTrim);
                pattern.f67820w = lengthM60583o1;
                if (lengthM60583o1.m60341h()) {
                    throw new SVGParseException("Invalid <pattern> element. height cannot be negative");
                }
            } else if (i4 != 6) {
                switch (i4) {
                    case 40:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new SVGParseException("Invalid value for attribute patternUnits");
                            }
                            pattern.f67814q = Boolean.TRUE;
                        } else {
                            pattern.f67814q = Boolean.FALSE;
                        }
                        break;
                    case 41:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new SVGParseException("Invalid value for attribute patternContentUnits");
                            }
                            pattern.f67815r = Boolean.TRUE;
                        } else {
                            pattern.f67815r = Boolean.FALSE;
                        }
                        break;
                    case 42:
                        pattern.f67816s = m60510J0(strTrim);
                        break;
                }
            } else if ("".equals(attributes.getURI(i3)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i3))) {
                pattern.f67821x = strTrim;
            }
        }
    }

    /* JADX INFO: renamed from: M0 */
    private static SVG.Style.VectorEffect m60516M0(String str) {
        str.hashCode();
        if (str.equals("none")) {
            return SVG.Style.VectorEffect.None;
        }
        if (str.equals("non-scaling-stroke")) {
            return SVG.Style.VectorEffect.NonScalingStroke;
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    private void m60517N(SVG.PolyLine polyLine, Attributes attributes, String str) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            if (SVGAttr.m60610a(attributes.getLocalName(i3)) == SVGAttr.points) {
                TextScanner textScanner = new TextScanner(attributes.getValue(i3));
                ArrayList arrayList = new ArrayList();
                textScanner.m60612A();
                while (!textScanner.m60620h()) {
                    float fM60626n = textScanner.m60626n();
                    if (Float.isNaN(fM60626n)) {
                        throw new SVGParseException("Invalid <" + str + "> points attribute. Non-coordinate content found in list.");
                    }
                    textScanner.m60638z();
                    float fM60626n2 = textScanner.m60626n();
                    if (Float.isNaN(fM60626n2)) {
                        throw new SVGParseException("Invalid <" + str + "> points attribute. There should be an even number of coordinates.");
                    }
                    textScanner.m60638z();
                    arrayList.add(Float.valueOf(fM60626n));
                    arrayList.add(Float.valueOf(fM60626n2));
                }
                polyLine.f67822o = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i4 = 0;
                while (it.hasNext()) {
                    polyLine.f67822o[i4] = ((Float) it.next()).floatValue();
                    i4++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: N0 */
    private static SVG.Box m60518N0(String str) throws SVGParseException {
        TextScanner textScanner = new TextScanner(str);
        textScanner.m60612A();
        float fM60626n = textScanner.m60626n();
        textScanner.m60638z();
        float fM60626n2 = textScanner.m60626n();
        textScanner.m60638z();
        float fM60626n3 = textScanner.m60626n();
        textScanner.m60638z();
        float fM60626n4 = textScanner.m60626n();
        if (Float.isNaN(fM60626n) || Float.isNaN(fM60626n2) || Float.isNaN(fM60626n3) || Float.isNaN(fM60626n4)) {
            throw new SVGParseException("Invalid viewBox definition - should have four numbers");
        }
        if (fM60626n3 < 0.0f) {
            throw new SVGParseException("Invalid viewBox. width cannot be negative");
        }
        if (fM60626n4 >= 0.0f) {
            return new SVG.Box(fM60626n, fM60626n2, fM60626n3, fM60626n4);
        }
        throw new SVGParseException("Invalid viewBox. height cannot be negative");
    }

    /* JADX INFO: renamed from: O */
    private void m60519O(SVG.SvgRadialGradient svgRadialGradient, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i4 = C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()];
            if (i4 == 35) {
                svgRadialGradient.f67936p = m60583o0(strTrim);
            } else if (i4 != 36) {
                switch (i4) {
                    case 12:
                        svgRadialGradient.f67933m = m60583o0(strTrim);
                        break;
                    case 13:
                        svgRadialGradient.f67934n = m60583o0(strTrim);
                        break;
                    case 14:
                        SVG.Length lengthM60583o0 = m60583o0(strTrim);
                        svgRadialGradient.f67935o = lengthM60583o0;
                        if (lengthM60583o0.m60341h()) {
                            throw new SVGParseException("Invalid <radialGradient> element. r cannot be negative");
                        }
                        break;
                        break;
                }
            } else {
                svgRadialGradient.f67937q = m60583o0(strTrim);
            }
        }
    }

    /* JADX INFO: renamed from: O0 */
    private void m60520O0(Attributes attributes) throws SVGParseException {
        m60576l("<path>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.Path path = new SVG.Path();
        path.f67930a = this.f68030a;
        path.f67931b = this.f68031b;
        m60497D(path, attributes);
        m60527S(path, attributes);
        m60535W(path, attributes);
        m60495C(path, attributes);
        m60513L(path, attributes);
        this.f68031b.mo60333i(path);
    }

    /* JADX INFO: renamed from: P */
    private void m60521P(SVG.Rect rect, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i4 = C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()];
            if (i4 == 1) {
                rect.f67823o = m60583o0(strTrim);
            } else if (i4 == 2) {
                rect.f67824p = m60583o0(strTrim);
            } else if (i4 == 3) {
                SVG.Length lengthM60583o0 = m60583o0(strTrim);
                rect.f67825q = lengthM60583o0;
                if (lengthM60583o0.m60341h()) {
                    throw new SVGParseException("Invalid <rect> element. width cannot be negative");
                }
            } else if (i4 == 4) {
                SVG.Length lengthM60583o1 = m60583o0(strTrim);
                rect.f67826r = lengthM60583o1;
                if (lengthM60583o1.m60341h()) {
                    throw new SVGParseException("Invalid <rect> element. height cannot be negative");
                }
            } else if (i4 == 10) {
                SVG.Length lengthM60583o2 = m60583o0(strTrim);
                rect.f67827s = lengthM60583o2;
                if (lengthM60583o2.m60341h()) {
                    throw new SVGParseException("Invalid <rect> element. rx cannot be negative");
                }
            } else if (i4 != 11) {
                continue;
            } else {
                SVG.Length lengthM60583o3 = m60583o0(strTrim);
                rect.f67828t = lengthM60583o3;
                if (lengthM60583o3.m60341h()) {
                    throw new SVGParseException("Invalid <rect> element. ry cannot be negative");
                }
            }
        }
    }

    /* JADX INFO: renamed from: P0 */
    private void m60522P0(Attributes attributes) throws SVGParseException {
        m60576l("<pattern>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.Pattern pattern = new SVG.Pattern();
        pattern.f67930a = this.f68030a;
        pattern.f67931b = this.f68031b;
        m60497D(pattern, attributes);
        m60527S(pattern, attributes);
        m60495C(pattern, attributes);
        m60539Y(pattern, attributes);
        m60515M(pattern, attributes);
        this.f68031b.mo60333i(pattern);
        this.f68031b = pattern;
    }

    /* JADX INFO: renamed from: Q */
    private void m60523Q(SVG.Svg svg, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i4 = C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()];
            if (i4 == 1) {
                svg.f67904q = m60583o0(strTrim);
            } else if (i4 == 2) {
                svg.f67905r = m60583o0(strTrim);
            } else if (i4 == 3) {
                SVG.Length lengthM60583o0 = m60583o0(strTrim);
                svg.f67906s = lengthM60583o0;
                if (lengthM60583o0.m60341h()) {
                    throw new SVGParseException("Invalid <svg> element. width cannot be negative");
                }
            } else if (i4 == 4) {
                SVG.Length lengthM60583o1 = m60583o0(strTrim);
                svg.f67907t = lengthM60583o1;
                if (lengthM60583o1.m60341h()) {
                    throw new SVGParseException("Invalid <svg> element. height cannot be negative");
                }
            } else if (i4 == 5) {
                svg.f67908u = strTrim;
            }
        }
    }

    /* JADX INFO: renamed from: Q0 */
    private void m60524Q0(Attributes attributes) throws SVGParseException {
        m60576l("<polygon>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.PolyLine polygon = new SVG.Polygon();
        polygon.f67930a = this.f68030a;
        polygon.f67931b = this.f68031b;
        m60497D(polygon, attributes);
        m60527S(polygon, attributes);
        m60535W(polygon, attributes);
        m60495C(polygon, attributes);
        m60517N(polygon, attributes, "polygon");
        this.f68031b.mo60333i(polygon);
    }

    /* JADX INFO: renamed from: R */
    private void m60525R(SVG.Stop stop, Attributes attributes) {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            if (C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()] == 37) {
                stop.f67829h = m60581n0(strTrim);
            }
        }
    }

    /* JADX INFO: renamed from: R0 */
    private void m60526R0(Attributes attributes) throws SVGParseException {
        m60576l("<polyline>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.PolyLine polyLine = new SVG.PolyLine();
        polyLine.f67930a = this.f68030a;
        polyLine.f67931b = this.f68031b;
        m60497D(polyLine, attributes);
        m60527S(polyLine, attributes);
        m60535W(polyLine, attributes);
        m60495C(polyLine, attributes);
        m60517N(polyLine, attributes, "polyline");
        this.f68031b.mo60333i(polyLine);
    }

    /* JADX INFO: renamed from: S */
    private void m60527S(SVG.SvgElementBase svgElementBase, Attributes attributes) {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            if (strTrim.length() != 0) {
                int i4 = C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()];
                if (i4 == 45) {
                    m60500E0(svgElementBase, strTrim);
                } else if (i4 != 46) {
                    if (svgElementBase.f67923e == null) {
                        svgElementBase.f67923e = new SVG.Style();
                    }
                    m60528S0(svgElementBase.f67923e, attributes.getLocalName(i3), attributes.getValue(i3).trim());
                } else {
                    svgElementBase.f67925g = CSSParser.m60234f(strTrim);
                }
            }
        }
    }

    /* JADX INFO: renamed from: S0 */
    static void m60528S0(SVG.Style style, String str, String str2) {
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        try {
            switch (C70021.f68040b[SVGAttr.m60610a(str).ordinal()]) {
                case 47:
                    SVG.SvgPaint svgPaintM60593t0 = m60593t0(str2);
                    style.f67846c = svgPaintM60593t0;
                    if (svgPaintM60593t0 != null) {
                        style.f67845b |= 1;
                        return;
                    }
                    return;
                case 48:
                    SVG.Style.FillRule fillRuleM60556e0 = m60556e0(str2);
                    style.f67847d = fillRuleM60556e0;
                    if (fillRuleM60556e0 != null) {
                        style.f67845b |= 2;
                        return;
                    }
                    return;
                case 49:
                    Float fM60589r0 = m60589r0(str2);
                    style.f67848f = fM60589r0;
                    if (fM60589r0 != null) {
                        style.f67845b |= 4;
                        return;
                    }
                    return;
                case 50:
                    SVG.SvgPaint svgPaintM60593t1 = m60593t0(str2);
                    style.f67849g = svgPaintM60593t1;
                    if (svgPaintM60593t1 != null) {
                        style.f67845b |= 8;
                        return;
                    }
                    return;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    Float fM60589r1 = m60589r0(str2);
                    style.f67850h = fM60589r1;
                    if (fM60589r1 != null) {
                        style.f67845b |= 16;
                        return;
                    }
                    return;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    style.f67851i = m60583o0(str2);
                    style.f67845b |= 32;
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    SVG.Style.LineCap lineCapM60496C0 = m60496C0(str2);
                    style.f67852j = lineCapM60496C0;
                    if (lineCapM60496C0 != null) {
                        style.f67845b |= 64;
                        return;
                    }
                    return;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    SVG.Style.LineJoin lineJoinM60498D0 = m60498D0(str2);
                    style.f67853k = lineJoinM60498D0;
                    if (lineJoinM60498D0 != null) {
                        style.f67845b |= 128;
                        return;
                    }
                    return;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    style.f67854l = Float.valueOf(m60559f0(str2));
                    style.f67845b |= 256;
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if ("none".equals(str2)) {
                        style.f67855m = null;
                        style.f67845b |= 512;
                        return;
                    }
                    SVG.Length[] lengthArrM60494B0 = m60494B0(str2);
                    style.f67855m = lengthArrM60494B0;
                    if (lengthArrM60494B0 != null) {
                        style.f67845b |= 512;
                        return;
                    }
                    return;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    style.f67856n = m60583o0(str2);
                    style.f67845b |= 1024;
                    break;
                case 58:
                    style.f67857o = m60589r0(str2);
                    style.f67845b |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
                    return;
                case 59:
                    style.f67858p = m60547b0(str2);
                    style.f67845b |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
                    break;
                case C13864o6.f102389f /* 60 */:
                    m60565h0(style, str2);
                    return;
                case 61:
                    List listM60568i0 = m60568i0(str2);
                    style.f67859q = listM60568i0;
                    if (listM60568i0 != null) {
                        style.f67845b |= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                        return;
                    }
                    return;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    SVG.Length lengthM60571j0 = m60571j0(str2);
                    style.f67860r = lengthM60571j0;
                    if (lengthM60571j0 != null) {
                        style.f67845b |= 16384;
                        return;
                    }
                    return;
                case 63:
                    Integer numM60577l0 = m60577l0(str2);
                    style.f67861s = numM60577l0;
                    if (numM60577l0 != null) {
                        style.f67845b |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
                        return;
                    }
                    return;
                case 64:
                    SVG.Style.FontStyle fontStyleM60574k0 = m60574k0(str2);
                    style.f67862t = fontStyleM60574k0;
                    if (fontStyleM60574k0 != null) {
                        style.f67845b |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
                        return;
                    }
                    return;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    SVG.Style.TextDecoration textDecorationM60506H0 = m60506H0(str2);
                    style.f67863u = textDecorationM60506H0;
                    if (textDecorationM60506H0 != null) {
                        style.f67845b |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
                        return;
                    }
                    return;
                case 66:
                    SVG.Style.TextDirection textDirectionM60508I0 = m60508I0(str2);
                    style.f67864v = textDirectionM60508I0;
                    if (textDirectionM60508I0 != null) {
                        style.f67845b |= 68719476736L;
                        return;
                    }
                    return;
                case 67:
                    SVG.Style.TextAnchor textAnchorM60504G0 = m60504G0(str2);
                    style.f67865w = textAnchorM60504G0;
                    if (textAnchorM60504G0 != null) {
                        style.f67845b |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                        return;
                    }
                    return;
                case 68:
                    Boolean boolM60591s0 = m60591s0(str2);
                    style.f67866x = boolM60591s0;
                    if (boolM60591s0 != null) {
                        style.f67845b |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
                        return;
                    }
                    return;
                case 69:
                    String strM60579m0 = m60579m0(str2, str);
                    style.f67868z = strM60579m0;
                    style.f67830A = strM60579m0;
                    style.f67831B = strM60579m0;
                    style.f67845b |= 14680064;
                    return;
                case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                    style.f67868z = m60579m0(str2, str);
                    style.f67845b |= 2097152;
                    return;
                case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                    style.f67830A = m60579m0(str2, str);
                    style.f67845b |= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
                    return;
                case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                    style.f67831B = m60579m0(str2, str);
                    style.f67845b |= 8388608;
                    return;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                    if (str2.indexOf(MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES) < 0) {
                        if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".contains('|' + str2 + '|')) {
                            style.f67832C = Boolean.valueOf(!str2.equals("none"));
                            style.f67845b |= 16777216;
                            return;
                        }
                        return;
                    }
                    return;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                    if (str2.indexOf(MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES) < 0) {
                        if ("|visible|hidden|collapse|".contains('|' + str2 + '|')) {
                            style.f67833D = Boolean.valueOf(str2.equals("visible"));
                            style.f67845b |= 33554432;
                            return;
                        }
                        return;
                    }
                    return;
                case 75:
                    if (!str2.equals("currentColor")) {
                        try {
                            style.f67834E = m60547b0(str2);
                        } catch (SVGParseException e3) {
                            Log.w("SVGParser", e3.getMessage());
                            return;
                        }
                        break;
                    } else {
                        style.f67834E = SVG.CurrentColor.m60331a();
                    }
                    style.f67845b |= 67108864;
                    return;
                case 76:
                    style.f67835F = m60589r0(str2);
                    style.f67845b |= 134217728;
                    return;
                case 77:
                    SVG.CSSClipRect cSSClipRectM60544a0 = m60544a0(str2);
                    style.f67867y = cSSClipRectM60544a0;
                    if (cSSClipRectM60544a0 != null) {
                        style.f67845b |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                        return;
                    }
                    return;
                case 78:
                    style.f67836G = m60579m0(str2, str);
                    style.f67845b |= 268435456;
                    return;
                case 79:
                    style.f67837H = m60556e0(str2);
                    style.f67845b |= 536870912;
                    return;
                case 80:
                    style.f67838I = m60579m0(str2, str);
                    style.f67845b |= 1073741824;
                    return;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                    if (!str2.equals("currentColor")) {
                        try {
                            style.f67839J = m60547b0(str2);
                        } catch (SVGParseException e4) {
                            Log.w("SVGParser", e4.getMessage());
                            return;
                        }
                        break;
                    } else {
                        style.f67839J = SVG.CurrentColor.m60331a();
                    }
                    style.f67845b |= 2147483648L;
                    return;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                    style.f67840K = m60589r0(str2);
                    style.f67845b |= 4294967296L;
                    return;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                    if (!str2.equals("currentColor")) {
                        try {
                            style.f67841L = m60547b0(str2);
                        } catch (SVGParseException e5) {
                            Log.w("SVGParser", e5.getMessage());
                            return;
                        }
                        break;
                    } else {
                        style.f67841L = SVG.CurrentColor.m60331a();
                    }
                    style.f67845b |= 8589934592L;
                    return;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                    style.f67842M = m60589r0(str2);
                    style.f67845b |= 17179869184L;
                    return;
                case 85:
                    SVG.Style.VectorEffect vectorEffectM60516M0 = m60516M0(str2);
                    style.f67843N = vectorEffectM60516M0;
                    if (vectorEffectM60516M0 != null) {
                        style.f67845b |= 34359738368L;
                        return;
                    }
                    return;
                case 86:
                    SVG.Style.RenderQuality renderQualityM60603y0 = m60603y0(str2);
                    style.f67844O = renderQualityM60603y0;
                    if (renderQualityM60603y0 != null) {
                        style.f67845b |= 137438953472L;
                        return;
                    }
                    return;
                default:
                    return;
            }
        } catch (SVGParseException unused) {
        }
    }

    /* JADX INFO: renamed from: T */
    private void m60529T(SVG.TRef tRef, Attributes attributes) {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            if (C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()] == 6 && ("".equals(attributes.getURI(i3)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i3)))) {
                tRef.f67939o = strTrim;
            }
        }
    }

    /* JADX INFO: renamed from: T0 */
    private void m60530T0(Attributes attributes) throws SVGParseException {
        m60576l("<radialGradient>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.SvgRadialGradient svgRadialGradient = new SVG.SvgRadialGradient();
        svgRadialGradient.f67930a = this.f68030a;
        svgRadialGradient.f67931b = this.f68031b;
        m60497D(svgRadialGradient, attributes);
        m60527S(svgRadialGradient, attributes);
        m60501F(svgRadialGradient, attributes);
        m60519O(svgRadialGradient, attributes);
        this.f68031b.mo60333i(svgRadialGradient);
        this.f68031b = svgRadialGradient;
    }

    /* JADX INFO: renamed from: U */
    private void m60531U(SVG.TextPath textPath, Attributes attributes) {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i4 = C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()];
            if (i4 != 6) {
                if (i4 == 39) {
                    textPath.f67944p = m60583o0(strTrim);
                }
            } else if ("".equals(attributes.getURI(i3)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i3))) {
                textPath.f67943o = strTrim;
            }
        }
    }

    /* JADX INFO: renamed from: U0 */
    private void m60532U0(Attributes attributes) throws SVGParseException {
        m60576l("<rect>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.Rect rect = new SVG.Rect();
        rect.f67930a = this.f68030a;
        rect.f67931b = this.f68031b;
        m60497D(rect, attributes);
        m60527S(rect, attributes);
        m60535W(rect, attributes);
        m60495C(rect, attributes);
        m60521P(rect, attributes);
        this.f68031b.mo60333i(rect);
    }

    /* JADX INFO: renamed from: V */
    private void m60533V(SVG.TextPositionedContainer textPositionedContainer, Attributes attributes) {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i4 = C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()];
            if (i4 == 1) {
                textPositionedContainer.f67946o = m60585p0(strTrim);
            } else if (i4 == 2) {
                textPositionedContainer.f67947p = m60585p0(strTrim);
            } else if (i4 == 19) {
                textPositionedContainer.f67948q = m60585p0(strTrim);
            } else if (i4 == 20) {
                textPositionedContainer.f67949r = m60585p0(strTrim);
            }
        }
    }

    /* JADX INFO: renamed from: V0 */
    private void m60534V0(Attributes attributes) throws SVGParseException {
        m60576l("<solidColor>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.SolidColor solidColor = new SVG.SolidColor();
        solidColor.f67930a = this.f68030a;
        solidColor.f67931b = this.f68031b;
        m60497D(solidColor, attributes);
        m60527S(solidColor, attributes);
        this.f68031b.mo60333i(solidColor);
        this.f68031b = solidColor;
    }

    /* JADX INFO: renamed from: W */
    private void m60535W(SVG.HasTransform hasTransform, Attributes attributes) {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            if (SVGAttr.m60610a(attributes.getLocalName(i3)) == SVGAttr.transform) {
                hasTransform.mo60334l(m60510J0(attributes.getValue(i3)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0 */
    public void m60536W0() {
        this.f68030a = new SVG();
    }

    /* JADX INFO: renamed from: X */
    private void m60537X(SVG.Use use, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i4 = C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()];
            if (i4 == 1) {
                use.f67963q = m60583o0(strTrim);
            } else if (i4 == 2) {
                use.f67964r = m60583o0(strTrim);
            } else if (i4 == 3) {
                SVG.Length lengthM60583o0 = m60583o0(strTrim);
                use.f67965s = lengthM60583o0;
                if (lengthM60583o0.m60341h()) {
                    throw new SVGParseException("Invalid <use> element. width cannot be negative");
                }
            } else if (i4 == 4) {
                SVG.Length lengthM60583o1 = m60583o0(strTrim);
                use.f67966t = lengthM60583o1;
                if (lengthM60583o1.m60341h()) {
                    throw new SVGParseException("Invalid <use> element. height cannot be negative");
                }
            } else if (i4 == 6 && ("".equals(attributes.getURI(i3)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i3)))) {
                use.f67962p = strTrim;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public void m60538X0(String str, String str2, String str3, Attributes attributes) throws SVGParseException {
        if (this.f68032c) {
            this.f68033d++;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            SVGElem sVGElemM60611a = SVGElem.m60611a(str2);
            switch (C70021.f68039a[sVGElemM60611a.ordinal()]) {
                case 1:
                    m60545a1(attributes);
                    break;
                case 2:
                case 3:
                    m60586q(attributes);
                    break;
                case 4:
                    m60578m(attributes);
                    break;
                case 5:
                    m60569i1(attributes);
                    break;
                case 6:
                    m60520O0(attributes);
                    break;
                case 7:
                    m60532U0(attributes);
                    break;
                case 8:
                    m60567i(attributes);
                    break;
                case 9:
                    m60580n(attributes);
                    break;
                case 10:
                    m60596v(attributes);
                    break;
                case 11:
                    m60526R0(attributes);
                    break;
                case 12:
                    m60524Q0(attributes);
                    break;
                case 13:
                    m60554d1(attributes);
                    break;
                case 14:
                    m60566h1(attributes);
                    break;
                case 15:
                    m60563g1(attributes);
                    break;
                case 16:
                    m60575k1(attributes);
                    break;
                case 17:
                    m60548b1(attributes);
                    break;
                case 18:
                    m60600x(attributes);
                    break;
                case 19:
                    m60598w(attributes);
                    break;
                case 20:
                    m60530T0(attributes);
                    break;
                case 21:
                    m60540Y0(attributes);
                    break;
                case 22:
                case 23:
                    this.f68034e = true;
                    this.f68035f = sVGElemM60611a;
                    break;
                case 24:
                    m60573k(attributes);
                    break;
                case 25:
                    m60560f1(attributes);
                    break;
                case 26:
                    m60522P0(attributes);
                    break;
                case 27:
                    m60594u(attributes);
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    m60572j1(attributes);
                    break;
                case 29:
                    m60602y(attributes);
                    break;
                case 30:
                    m60542Z0(attributes);
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    m60534V0(attributes);
                    break;
                default:
                    this.f68032c = true;
                    this.f68033d = 1;
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m60539Y(SVG.SvgViewBoxContainer svgViewBoxContainer, Attributes attributes) {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i4 = C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()];
            if (i4 == 7) {
                m60599w0(svgViewBoxContainer, strTrim);
            } else if (i4 == 87) {
                svgViewBoxContainer.f67938p = m60518N0(strTrim);
            }
        }
    }

    /* JADX INFO: renamed from: Y0 */
    private void m60540Y0(Attributes attributes) throws SVGParseException {
        m60576l("<stop>", new Object[0]);
        SVG.SvgContainer svgContainer = this.f68031b;
        if (svgContainer == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        if (!(svgContainer instanceof SVG.GradientElement)) {
            throw new SVGParseException("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
        }
        SVG.Stop stop = new SVG.Stop();
        stop.f67930a = this.f68030a;
        stop.f67931b = this.f68031b;
        m60497D(stop, attributes);
        m60527S(stop, attributes);
        m60525R(stop, attributes);
        this.f68031b.mo60333i(stop);
        this.f68031b = stop;
    }

    /* JADX INFO: renamed from: Z */
    private void m60541Z(String str) {
        this.f68030a.m60307a(new CSSParser(CSSParser.MediaType.screen, CSSParser.Source.Document).m60245d(str));
    }

    /* JADX INFO: renamed from: Z0 */
    private void m60542Z0(Attributes attributes) throws SVGParseException {
        m60576l("<style>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        String str = "all";
        boolean zEquals = true;
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i4 = C70021.f68040b[SVGAttr.m60610a(attributes.getLocalName(i3)).ordinal()];
            if (i4 == 88) {
                zEquals = strTrim.equals("text/css");
            } else if (i4 == 89) {
                str = strTrim;
            }
        }
        if (zEquals && CSSParser.m60231b(str, CSSParser.MediaType.screen)) {
            this.f68037h = true;
        } else {
            this.f68032c = true;
            this.f68033d = 1;
        }
    }

    /* JADX INFO: renamed from: a0 */
    private static SVG.CSSClipRect m60544a0(String str) {
        if ("auto".equals(str) || !str.startsWith("rect(")) {
            return null;
        }
        TextScanner textScanner = new TextScanner(str.substring(5));
        textScanner.m60612A();
        SVG.Length lengthM60587q0 = m60587q0(textScanner);
        textScanner.m60638z();
        SVG.Length lengthM60587q1 = m60587q0(textScanner);
        textScanner.m60638z();
        SVG.Length lengthM60587q2 = m60587q0(textScanner);
        textScanner.m60638z();
        SVG.Length lengthM60587q3 = m60587q0(textScanner);
        textScanner.m60612A();
        if (textScanner.m60618f(')') || textScanner.m60620h()) {
            return new SVG.CSSClipRect(lengthM60587q0, lengthM60587q1, lengthM60587q2, lengthM60587q3);
        }
        return null;
    }

    /* JADX INFO: renamed from: a1 */
    private void m60545a1(Attributes attributes) throws SVGParseException {
        m60576l("<svg>", new Object[0]);
        SVG.Svg svg = new SVG.Svg();
        svg.f67930a = this.f68030a;
        svg.f67931b = this.f68031b;
        m60497D(svg, attributes);
        m60527S(svg, attributes);
        m60495C(svg, attributes);
        m60539Y(svg, attributes);
        m60523Q(svg, attributes);
        SVG.SvgContainer svgContainer = this.f68031b;
        if (svgContainer == null) {
            this.f68030a.m60305A(svg);
        } else {
            svgContainer.mo60333i(svg);
        }
        this.f68031b = svg;
    }

    /* JADX INFO: renamed from: b0 */
    private static SVG.Colour m60547b0(String str) throws SVGParseException {
        if (str.charAt(0) == '#') {
            IntegerParser integerParserM60281b = IntegerParser.m60281b(str, 1, str.length());
            if (integerParserM60281b == null) {
                throw new SVGParseException("Bad hex colour value: " + str);
            }
            int iM60283a = integerParserM60281b.m60283a();
            if (iM60283a == 4) {
                int iM60284d = integerParserM60281b.m60284d();
                int i3 = iM60284d & 3840;
                int i4 = iM60284d & PsExtractor.VIDEO_STREAM_MASK;
                int i5 = iM60284d & 15;
                return new SVG.Colour(i5 | (i3 << 8) | (-16777216) | (i3 << 12) | (i4 << 8) | (i4 << 4) | (i5 << 4));
            }
            if (iM60283a == 5) {
                int iM60284d2 = integerParserM60281b.m60284d();
                int i6 = 61440 & iM60284d2;
                int i7 = iM60284d2 & 3840;
                int i8 = iM60284d2 & PsExtractor.VIDEO_STREAM_MASK;
                int i9 = iM60284d2 & 15;
                return new SVG.Colour((i9 << 24) | (i9 << 28) | (i6 << 8) | (i6 << 4) | (i7 << 4) | i7 | i8 | (i8 >> 4));
            }
            if (iM60283a == 7) {
                return new SVG.Colour(integerParserM60281b.m60284d() | (-16777216));
            }
            if (iM60283a == 9) {
                return new SVG.Colour((integerParserM60281b.m60284d() >>> 8) | (integerParserM60281b.m60284d() << 24));
            }
            throw new SVGParseException("Bad hex colour value: " + str);
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("rgba(");
        if (!zStartsWith && !lowerCase.startsWith("rgb(")) {
            boolean zStartsWith2 = lowerCase.startsWith("hsla(");
            if (!zStartsWith2 && !lowerCase.startsWith("hsl(")) {
                return m60550c0(lowerCase);
            }
            TextScanner textScanner = new TextScanner(str.substring(zStartsWith2 ? 5 : 4));
            textScanner.m60612A();
            float fM60626n = textScanner.m60626n();
            float fM60616d = textScanner.m60616d(fM60626n);
            if (!Float.isNaN(fM60616d)) {
                textScanner.m60618f('%');
            }
            float fM60616d2 = textScanner.m60616d(fM60616d);
            if (!Float.isNaN(fM60616d2)) {
                textScanner.m60618f('%');
            }
            if (!zStartsWith2) {
                textScanner.m60612A();
                if (!Float.isNaN(fM60616d2) && textScanner.m60618f(')')) {
                    return new SVG.Colour(m60590s(fM60626n, fM60616d, fM60616d2) | (-16777216));
                }
                throw new SVGParseException("Bad hsl() colour value: " + str);
            }
            float fM60616d3 = textScanner.m60616d(fM60616d2);
            textScanner.m60612A();
            if (!Float.isNaN(fM60616d3) && textScanner.m60618f(')')) {
                return new SVG.Colour((m60570j(fM60616d3 * 256.0f) << 24) | m60590s(fM60626n, fM60616d, fM60616d2));
            }
            throw new SVGParseException("Bad hsla() colour value: " + str);
        }
        TextScanner textScanner2 = new TextScanner(str.substring(zStartsWith ? 5 : 4));
        textScanner2.m60612A();
        float fM60626n2 = textScanner2.m60626n();
        if (!Float.isNaN(fM60626n2) && textScanner2.m60618f('%')) {
            fM60626n2 = (fM60626n2 * 256.0f) / 100.0f;
        }
        float fM60616d4 = textScanner2.m60616d(fM60626n2);
        if (!Float.isNaN(fM60616d4) && textScanner2.m60618f('%')) {
            fM60616d4 = (fM60616d4 * 256.0f) / 100.0f;
        }
        float fM60616d5 = textScanner2.m60616d(fM60616d4);
        if (!Float.isNaN(fM60616d5) && textScanner2.m60618f('%')) {
            fM60616d5 = (fM60616d5 * 256.0f) / 100.0f;
        }
        if (!zStartsWith) {
            textScanner2.m60612A();
            if (!Float.isNaN(fM60616d5) && textScanner2.m60618f(')')) {
                return new SVG.Colour((m60570j(fM60626n2) << 16) | (-16777216) | (m60570j(fM60616d4) << 8) | m60570j(fM60616d5));
            }
            throw new SVGParseException("Bad rgb() colour value: " + str);
        }
        float fM60616d6 = textScanner2.m60616d(fM60616d5);
        textScanner2.m60612A();
        if (!Float.isNaN(fM60616d6) && textScanner2.m60618f(')')) {
            return new SVG.Colour((m60570j(fM60616d6 * 256.0f) << 24) | (m60570j(fM60626n2) << 16) | (m60570j(fM60616d4) << 8) | m60570j(fM60616d5));
        }
        throw new SVGParseException("Bad rgba() colour value: " + str);
    }

    /* JADX INFO: renamed from: b1 */
    private void m60548b1(Attributes attributes) throws SVGParseException {
        m60576l("<symbol>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.SvgViewBoxContainer symbol = new SVG.Symbol();
        symbol.f67930a = this.f68030a;
        symbol.f67931b = this.f68031b;
        m60497D(symbol, attributes);
        m60527S(symbol, attributes);
        m60495C(symbol, attributes);
        m60539Y(symbol, attributes);
        this.f68031b.mo60333i(symbol);
        this.f68031b = symbol;
    }

    /* JADX INFO: renamed from: c0 */
    private static SVG.Colour m60550c0(String str) throws SVGParseException {
        Integer numM60607a = ColourKeywords.m60607a(str);
        if (numM60607a != null) {
            return new SVG.Colour(numM60607a.intValue());
        }
        throw new SVGParseException("Invalid colour keyword: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public void m60551c1(String str) {
        if (this.f68032c) {
            return;
        }
        if (this.f68034e) {
            if (this.f68036g == null) {
                this.f68036g = new StringBuilder(str.length());
            }
            this.f68036g.append(str);
        } else if (this.f68037h) {
            if (this.f68038i == null) {
                this.f68038i = new StringBuilder(str.length());
            }
            this.f68038i.append(str);
        } else if (this.f68031b instanceof SVG.TextContainer) {
            m60564h(str);
        }
    }

    /* JADX INFO: renamed from: d0 */
    private static SVG.SvgPaint m60553d0(String str) {
        str.hashCode();
        if (str.equals("none")) {
            return SVG.Colour.f67764d;
        }
        if (str.equals("currentColor")) {
            return SVG.CurrentColor.m60331a();
        }
        try {
            return m60547b0(str);
        } catch (SVGParseException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d1 */
    private void m60554d1(Attributes attributes) throws SVGParseException {
        m60576l("<text>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.Text text = new SVG.Text();
        text.f67930a = this.f68030a;
        text.f67931b = this.f68031b;
        m60497D(text, attributes);
        m60527S(text, attributes);
        m60535W(text, attributes);
        m60495C(text, attributes);
        m60533V(text, attributes);
        this.f68031b.mo60333i(text);
        this.f68031b = text;
    }

    /* JADX INFO: renamed from: e0 */
    private static SVG.Style.FillRule m60556e0(String str) {
        if ("nonzero".equals(str)) {
            return SVG.Style.FillRule.NonZero;
        }
        if ("evenodd".equals(str)) {
            return SVG.Style.FillRule.EvenOdd;
        }
        return null;
    }

    /* JADX INFO: renamed from: e1 */
    private void m60557e1(char[] cArr, int i3, int i4) {
        if (this.f68032c) {
            return;
        }
        if (this.f68034e) {
            if (this.f68036g == null) {
                this.f68036g = new StringBuilder(i4);
            }
            this.f68036g.append(cArr, i3, i4);
        } else if (this.f68037h) {
            if (this.f68038i == null) {
                this.f68038i = new StringBuilder(i4);
            }
            this.f68038i.append(cArr, i3, i4);
        } else if (this.f68031b instanceof SVG.TextContainer) {
            m60564h(new String(cArr, i3, i4));
        }
    }

    /* JADX INFO: renamed from: f0 */
    private static float m60559f0(String str) throws SVGParseException {
        int length = str.length();
        if (length != 0) {
            return m60562g0(str, 0, length);
        }
        throw new SVGParseException("Invalid float value (empty string)");
    }

    /* JADX INFO: renamed from: f1 */
    private void m60560f1(Attributes attributes) throws SVGParseException {
        m60576l("<textPath>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.TextPath textPath = new SVG.TextPath();
        textPath.f67930a = this.f68030a;
        textPath.f67931b = this.f68031b;
        m60497D(textPath, attributes);
        m60527S(textPath, attributes);
        m60495C(textPath, attributes);
        m60531U(textPath, attributes);
        this.f68031b.mo60333i(textPath);
        this.f68031b = textPath;
        SVG.SvgContainer svgContainer = textPath.f67931b;
        if (svgContainer instanceof SVG.TextRoot) {
            textPath.m60366o((SVG.TextRoot) svgContainer);
        } else {
            textPath.m60366o(((SVG.TextChild) svgContainer).mo60363d());
        }
    }

    /* JADX INFO: renamed from: g0 */
    private static float m60562g0(String str, int i3, int i4) throws SVGParseException {
        float fM60286b = new NumberParser().m60286b(str, i3, i4);
        if (!Float.isNaN(fM60286b)) {
            return fM60286b;
        }
        throw new SVGParseException("Invalid float value: " + str);
    }

    /* JADX INFO: renamed from: g1 */
    private void m60563g1(Attributes attributes) throws SVGParseException {
        m60576l("<tref>", new Object[0]);
        SVG.SvgContainer svgContainer = this.f68031b;
        if (svgContainer == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        if (!(svgContainer instanceof SVG.TextContainer)) {
            throw new SVGParseException("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
        }
        SVG.TRef tRef = new SVG.TRef();
        tRef.f67930a = this.f68030a;
        tRef.f67931b = this.f68031b;
        m60497D(tRef, attributes);
        m60527S(tRef, attributes);
        m60495C(tRef, attributes);
        m60529T(tRef, attributes);
        this.f68031b.mo60333i(tRef);
        SVG.SvgContainer svgContainer2 = tRef.f67931b;
        if (svgContainer2 instanceof SVG.TextRoot) {
            tRef.m60364o((SVG.TextRoot) svgContainer2);
        } else {
            tRef.m60364o(((SVG.TextChild) svgContainer2).mo60363d());
        }
    }

    /* JADX INFO: renamed from: h */
    private void m60564h(String str) {
        SVG.SvgConditionalContainer svgConditionalContainer = (SVG.SvgConditionalContainer) this.f68031b;
        int size = svgConditionalContainer.f67909i.size();
        SVG.SvgObject svgObject = size == 0 ? null : (SVG.SvgObject) svgConditionalContainer.f67909i.get(size - 1);
        if (!(svgObject instanceof SVG.TextSequence)) {
            this.f68031b.mo60333i(new SVG.TextSequence(str));
            return;
        }
        StringBuilder sb = new StringBuilder();
        SVG.TextSequence textSequence = (SVG.TextSequence) svgObject;
        sb.append(textSequence.f67950c);
        sb.append(str);
        textSequence.f67950c = sb.toString();
    }

    /* JADX INFO: renamed from: h0 */
    private static void m60565h0(SVG.Style style, String str) {
        String strM60631s;
        if ("|caption|icon|menu|message-box|small-caption|status-bar|".contains('|' + str + '|')) {
            TextScanner textScanner = new TextScanner(str);
            Integer numM60609a = null;
            SVG.Style.FontStyle fontStyleM60574k0 = null;
            String str2 = null;
            while (true) {
                strM60631s = textScanner.m60631s('/');
                textScanner.m60612A();
                if (strM60631s != null) {
                    if (numM60609a != null && fontStyleM60574k0 != null) {
                        break;
                    }
                    if (!strM60631s.equals("normal") && (numM60609a != null || (numM60609a = FontWeightKeywords.m60609a(strM60631s)) == null)) {
                        if (fontStyleM60574k0 != null || (fontStyleM60574k0 = m60574k0(strM60631s)) == null) {
                            if (str2 != null || !strM60631s.equals("small-caps")) {
                                break;
                            } else {
                                str2 = strM60631s;
                            }
                        }
                    }
                } else {
                    return;
                }
            }
            SVG.Length lengthM60571j0 = m60571j0(strM60631s);
            if (textScanner.m60618f('/')) {
                textScanner.m60612A();
                String strM60630r = textScanner.m60630r();
                if (strM60630r != null) {
                    try {
                        m60583o0(strM60630r);
                    } catch (SVGParseException unused) {
                        return;
                    }
                }
                textScanner.m60612A();
            }
            style.f67859q = m60568i0(textScanner.m60637y());
            style.f67860r = lengthM60571j0;
            style.f67861s = Integer.valueOf(numM60609a == null ? CommonGatewayClient.CODE_400 : numM60609a.intValue());
            if (fontStyleM60574k0 == null) {
                fontStyleM60574k0 = SVG.Style.FontStyle.Normal;
            }
            style.f67862t = fontStyleM60574k0;
            style.f67845b |= 122880;
        }
    }

    /* JADX INFO: renamed from: h1 */
    private void m60566h1(Attributes attributes) throws SVGParseException {
        m60576l("<tspan>", new Object[0]);
        SVG.SvgContainer svgContainer = this.f68031b;
        if (svgContainer == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        if (!(svgContainer instanceof SVG.TextContainer)) {
            throw new SVGParseException("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
        }
        SVG.TSpan tSpan = new SVG.TSpan();
        tSpan.f67930a = this.f68030a;
        tSpan.f67931b = this.f68031b;
        m60497D(tSpan, attributes);
        m60527S(tSpan, attributes);
        m60495C(tSpan, attributes);
        m60533V(tSpan, attributes);
        this.f68031b.mo60333i(tSpan);
        this.f68031b = tSpan;
        SVG.SvgContainer svgContainer2 = tSpan.f67931b;
        if (svgContainer2 instanceof SVG.TextRoot) {
            tSpan.m60365o((SVG.TextRoot) svgContainer2);
        } else {
            tSpan.m60365o(((SVG.TextChild) svgContainer2).mo60363d());
        }
    }

    /* JADX INFO: renamed from: i */
    private void m60567i(Attributes attributes) throws SVGParseException {
        m60576l("<circle>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.Circle circle = new SVG.Circle();
        circle.f67930a = this.f68030a;
        circle.f67931b = this.f68031b;
        m60497D(circle, attributes);
        m60527S(circle, attributes);
        m60535W(circle, attributes);
        m60495C(circle, attributes);
        m60491A(circle, attributes);
        this.f68031b.mo60333i(circle);
    }

    /* JADX INFO: renamed from: i0 */
    private static List m60568i0(String str) {
        TextScanner textScanner = new TextScanner(str);
        ArrayList arrayList = null;
        do {
            String strM60629q = textScanner.m60629q();
            if (strM60629q == null) {
                strM60629q = textScanner.m60633u(',');
            }
            if (strM60629q == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strM60629q);
            textScanner.m60638z();
        } while (!textScanner.m60620h());
        return arrayList;
    }

    /* JADX INFO: renamed from: i1 */
    private void m60569i1(Attributes attributes) throws SVGParseException {
        m60576l("<use>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.Use use = new SVG.Use();
        use.f67930a = this.f68030a;
        use.f67931b = this.f68031b;
        m60497D(use, attributes);
        m60527S(use, attributes);
        m60535W(use, attributes);
        m60495C(use, attributes);
        m60537X(use, attributes);
        this.f68031b.mo60333i(use);
        this.f68031b = use;
    }

    /* JADX INFO: renamed from: j */
    private static int m60570j(float f3) {
        if (f3 < 0.0f) {
            return 0;
        }
        if (f3 > 255.0f) {
            return 255;
        }
        return Math.round(f3);
    }

    /* JADX INFO: renamed from: j0 */
    private static SVG.Length m60571j0(String str) {
        try {
            SVG.Length lengthM60608a = FontSizeKeywords.m60608a(str);
            return lengthM60608a == null ? m60583o0(str) : lengthM60608a;
        } catch (SVGParseException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j1 */
    private void m60572j1(Attributes attributes) throws SVGParseException {
        m60576l("<view>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.SvgViewBoxContainer view = new SVG.View();
        view.f67930a = this.f68030a;
        view.f67931b = this.f68031b;
        m60497D(view, attributes);
        m60495C(view, attributes);
        m60539Y(view, attributes);
        this.f68031b.mo60333i(view);
        this.f68031b = view;
    }

    /* JADX INFO: renamed from: k */
    private void m60573k(Attributes attributes) throws SVGParseException {
        m60576l("<clipPath>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.ClipPath clipPath = new SVG.ClipPath();
        clipPath.f67930a = this.f68030a;
        clipPath.f67931b = this.f68031b;
        m60497D(clipPath, attributes);
        m60527S(clipPath, attributes);
        m60535W(clipPath, attributes);
        m60495C(clipPath, attributes);
        m60493B(clipPath, attributes);
        this.f68031b.mo60333i(clipPath);
        this.f68031b = clipPath;
    }

    /* JADX INFO: renamed from: k0 */
    private static SVG.Style.FontStyle m60574k0(String str) {
        str.hashCode();
        switch (str) {
            case "oblique":
                return SVG.Style.FontStyle.Oblique;
            case "italic":
                return SVG.Style.FontStyle.Italic;
            case "normal":
                return SVG.Style.FontStyle.Normal;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: k1 */
    private void m60575k1(Attributes attributes) throws SVGParseException {
        m60576l("<switch>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.Switch r2 = new SVG.Switch();
        r2.f67930a = this.f68030a;
        r2.f67931b = this.f68031b;
        m60497D(r2, attributes);
        m60527S(r2, attributes);
        m60535W(r2, attributes);
        m60495C(r2, attributes);
        this.f68031b.mo60333i(r2);
        this.f68031b = r2;
    }

    /* JADX INFO: renamed from: l */
    private void m60576l(String str, Object... objArr) {
    }

    /* JADX INFO: renamed from: l0 */
    private static Integer m60577l0(String str) {
        return FontWeightKeywords.m60609a(str);
    }

    /* JADX INFO: renamed from: m */
    private void m60578m(Attributes attributes) throws SVGParseException {
        m60576l("<defs>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.Defs defs = new SVG.Defs();
        defs.f67930a = this.f68030a;
        defs.f67931b = this.f68031b;
        m60497D(defs, attributes);
        m60527S(defs, attributes);
        m60535W(defs, attributes);
        this.f68031b.mo60333i(defs);
        this.f68031b = defs;
    }

    /* JADX INFO: renamed from: m0 */
    private static String m60579m0(String str, String str2) {
        if (!str.equals("none") && str.startsWith("url(")) {
            return str.endsWith(")") ? str.substring(4, str.length() - 1).trim() : str.substring(4).trim();
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private void m60580n(Attributes attributes) throws SVGParseException {
        m60576l("<ellipse>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.Ellipse ellipse = new SVG.Ellipse();
        ellipse.f67930a = this.f68030a;
        ellipse.f67931b = this.f68031b;
        m60497D(ellipse, attributes);
        m60527S(ellipse, attributes);
        m60535W(ellipse, attributes);
        m60495C(ellipse, attributes);
        m60499E(ellipse, attributes);
        this.f68031b.mo60333i(ellipse);
    }

    /* JADX INFO: renamed from: n0 */
    private Float m60581n0(String str) throws SVGParseException {
        if (str.length() == 0) {
            throw new SVGParseException("Invalid offset value in <stop> (empty string)");
        }
        int length = str.length();
        boolean z2 = true;
        if (str.charAt(str.length() - 1) == '%') {
            length--;
        } else {
            z2 = false;
        }
        try {
            float fM60562g0 = m60562g0(str, 0, length);
            float f3 = 100.0f;
            if (z2) {
                fM60562g0 /= 100.0f;
            }
            if (fM60562g0 < 0.0f) {
                f3 = 0.0f;
            } else if (fM60562g0 <= 100.0f) {
                f3 = fM60562g0;
            }
            return Float.valueOf(f3);
        } catch (NumberFormatException e3) {
            throw new SVGParseException("Invalid offset value in <stop>: " + str, e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m60582o() {
    }

    /* JADX INFO: renamed from: o0 */
    static SVG.Length m60583o0(String str) throws SVGParseException {
        if (str.length() == 0) {
            throw new SVGParseException("Invalid length value (empty string)");
        }
        int length = str.length();
        SVG.Unit unitValueOf = SVG.Unit.px;
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            unitValueOf = SVG.Unit.percent;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                unitValueOf = SVG.Unit.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new SVGParseException("Invalid length unit specifier: " + str);
            }
        }
        try {
            return new SVG.Length(m60562g0(str, 0, length), unitValueOf);
        } catch (NumberFormatException e3) {
            throw new SVGParseException("Invalid length value: " + str, e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m60584p(String str, String str2, String str3) {
        if (this.f68032c) {
            int i3 = this.f68033d - 1;
            this.f68033d = i3;
            if (i3 == 0) {
                this.f68032c = false;
                return;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            int i4 = C70021.f68039a[SVGElem.m60611a(str2).ordinal()];
            if (i4 != 1 && i4 != 2 && i4 != 4 && i4 != 5 && i4 != 13 && i4 != 14) {
                switch (i4) {
                    case 22:
                    case 23:
                        this.f68034e = false;
                        StringBuilder sb = this.f68036g;
                        if (sb != null) {
                            SVGElem sVGElem = this.f68035f;
                            if (sVGElem == SVGElem.title) {
                                this.f68030a.m60306B(sb.toString());
                            } else if (sVGElem == SVGElem.desc) {
                                this.f68030a.m60321w(sb.toString());
                            }
                            this.f68036g.setLength(0);
                        }
                        break;
                    case 30:
                        StringBuilder sb2 = this.f68038i;
                        if (sb2 != null) {
                            this.f68037h = false;
                            m60541Z(sb2.toString());
                            this.f68038i.setLength(0);
                        }
                        break;
                }
                return;
            }
            this.f68031b = ((SVG.SvgObject) this.f68031b).f67931b;
        }
    }

    /* JADX INFO: renamed from: p0 */
    private static List m60585p0(String str) throws SVGParseException {
        if (str.length() == 0) {
            throw new SVGParseException("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        TextScanner textScanner = new TextScanner(str);
        textScanner.m60612A();
        while (!textScanner.m60620h()) {
            float fM60626n = textScanner.m60626n();
            if (Float.isNaN(fM60626n)) {
                throw new SVGParseException("Invalid length list value: " + textScanner.m60614b());
            }
            SVG.Unit unitM60634v = textScanner.m60634v();
            if (unitM60634v == null) {
                unitM60634v = SVG.Unit.px;
            }
            arrayList.add(new SVG.Length(fM60626n, unitM60634v));
            textScanner.m60638z();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    private void m60586q(Attributes attributes) throws SVGParseException {
        m60576l("<g>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.Group group = new SVG.Group();
        group.f67930a = this.f68030a;
        group.f67931b = this.f68031b;
        m60497D(group, attributes);
        m60527S(group, attributes);
        m60535W(group, attributes);
        m60495C(group, attributes);
        this.f68031b.mo60333i(group);
        this.f68031b = group;
    }

    /* JADX INFO: renamed from: q0 */
    private static SVG.Length m60587q0(TextScanner textScanner) {
        return textScanner.m60619g("auto") ? new SVG.Length(0.0f) : textScanner.m60628p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public void m60588r(String str, Map map) {
        String str2;
        String strMo60478b;
        if (!str.equals("xml-stylesheet") || SVG.m60300k() == null) {
            return;
        }
        if (((String) map.get("type")) == null || "text/css".equals(map.get("type"))) {
            if ((((String) map.get("alternate")) != null && !"no".equals(map.get("alternate"))) || (str2 = (String) map.get("href")) == null || (strMo60478b = SVG.m60300k().mo60478b(str2)) == null) {
                return;
            }
            String str3 = (String) map.get(C14170v8.h.f104142I0);
            if (str3 != null && !"all".equals(str3.trim())) {
                strMo60478b = "@media " + str3 + " { " + strMo60478b + "}";
            }
            m60541Z(strMo60478b);
        }
    }

    /* JADX INFO: renamed from: r0 */
    private static Float m60589r0(String str) {
        try {
            float fM60559f0 = m60559f0(str);
            if (fM60559f0 < 0.0f) {
                fM60559f0 = 0.0f;
            } else if (fM60559f0 > 1.0f) {
                fM60559f0 = 1.0f;
            }
            return Float.valueOf(fM60559f0);
        } catch (SVGParseException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    private static int m60590s(float f3, float f4, float f5) {
        float f6 = 0.0f;
        float f7 = f3 % 360.0f;
        if (f3 < 0.0f) {
            f7 += 360.0f;
        }
        float f8 = f7 / 60.0f;
        float f9 = f4 / 100.0f;
        float f10 = f5 / 100.0f;
        if (f9 < 0.0f) {
            f9 = 0.0f;
        } else if (f9 > 1.0f) {
            f9 = 1.0f;
        }
        if (f10 >= 0.0f) {
            f6 = f10 > 1.0f ? 1.0f : f10;
        }
        float f11 = f6 <= 0.5f ? (f9 + 1.0f) * f6 : (f6 + f9) - (f9 * f6);
        float f12 = (f6 * 2.0f) - f11;
        float fM60592t = m60592t(f12, f11, f8 + 2.0f);
        float fM60592t2 = m60592t(f12, f11, f8);
        return m60570j(m60592t(f12, f11, f8 - 2.0f) * 256.0f) | (m60570j(fM60592t * 256.0f) << 16) | (m60570j(fM60592t2 * 256.0f) << 8);
    }

    /* JADX INFO: renamed from: s0 */
    private static Boolean m60591s0(String str) {
        str.hashCode();
        switch (str) {
            case "hidden":
            case "scroll":
                return Boolean.FALSE;
            case "auto":
            case "visible":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: t */
    private static float m60592t(float f3, float f4, float f5) {
        float f6;
        if (f5 < 0.0f) {
            f5 += 6.0f;
        }
        if (f5 >= 6.0f) {
            f5 -= 6.0f;
        }
        if (f5 < 1.0f) {
            f6 = (f4 - f3) * f5;
        } else {
            if (f5 < 3.0f) {
                return f4;
            }
            if (f5 >= 4.0f) {
                return f3;
            }
            f6 = (f4 - f3) * (4.0f - f5);
        }
        return f6 + f3;
    }

    /* JADX INFO: renamed from: t0 */
    private static SVG.SvgPaint m60593t0(String str) {
        if (!str.startsWith("url(")) {
            return m60553d0(str);
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            return new SVG.PaintReference(str.substring(4).trim(), null);
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        return new SVG.PaintReference(strTrim, strTrim2.length() > 0 ? m60553d0(strTrim2) : null);
    }

    /* JADX INFO: renamed from: u */
    private void m60594u(Attributes attributes) throws SVGParseException {
        m60576l("<image>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.Image image = new SVG.Image();
        image.f67930a = this.f68030a;
        image.f67931b = this.f68031b;
        m60497D(image, attributes);
        m60527S(image, attributes);
        m60535W(image, attributes);
        m60495C(image, attributes);
        m60503G(image, attributes);
        this.f68031b.mo60333i(image);
        this.f68031b = image;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0284  */
    /* JADX WARN: Code duplicated, block: B:117:0x027d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x028c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x027e  */
    /* JADX INFO: renamed from: u0 */
    private static SVG.PathDefinition m60595u0(String str) {
        float fM60616d;
        float fM60616d2;
        float f3;
        float f4;
        TextScanner textScanner = new TextScanner(str);
        SVG.PathDefinition pathDefinition = new SVG.PathDefinition();
        if (textScanner.m60620h()) {
            return pathDefinition;
        }
        int iIntValue = textScanner.m60624l().intValue();
        int i3 = InterfaceC13347c3.d.b.f99516g;
        if (iIntValue != 77 && iIntValue != 109) {
            return pathDefinition;
        }
        int iIntValue2 = iIntValue;
        float f5 = 0.0f;
        float fM60626n = 0.0f;
        float f6 = 0.0f;
        float fM60616d3 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        while (true) {
            textScanner.m60612A();
            switch (iIntValue2) {
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 97:
                    float fM60626n2 = textScanner.m60626n();
                    float fM60616d4 = textScanner.m60616d(fM60626n2);
                    float fM60616d5 = textScanner.m60616d(fM60616d4);
                    Boolean boolM60615c = textScanner.m60615c(Float.valueOf(fM60616d5));
                    Boolean boolM60615c2 = textScanner.m60615c(boolM60615c);
                    float fM60617e = textScanner.m60617e(boolM60615c2);
                    float fM60616d6 = textScanner.m60616d(fM60617e);
                    if (!Float.isNaN(fM60616d6) && fM60626n2 >= 0.0f && fM60616d4 >= 0.0f) {
                        if (iIntValue2 == 97) {
                            fM60617e += f5;
                            fM60616d6 += f6;
                        }
                        pathDefinition.mo60349e(fM60626n2, fM60616d4, fM60616d5, boolM60615c.booleanValue(), boolM60615c2.booleanValue(), fM60617e, fM60616d6);
                        f5 = fM60617e;
                        fM60626n = f5;
                        f6 = fM60616d6;
                        fM60616d3 = f6;
                        textScanner.m60638z();
                        if (textScanner.m60620h()) {
                            if (textScanner.m60621i()) {
                                iIntValue2 = textScanner.m60624l().intValue();
                            }
                            i3 = InterfaceC13347c3.d.b.f99516g;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case 67:
                case 99:
                    float fM60626n3 = textScanner.m60626n();
                    float fM60616d7 = textScanner.m60616d(fM60626n3);
                    float fM60616d8 = textScanner.m60616d(fM60616d7);
                    float fM60616d9 = textScanner.m60616d(fM60616d8);
                    fM60616d = textScanner.m60616d(fM60616d9);
                    fM60616d2 = textScanner.m60616d(fM60616d);
                    if (!Float.isNaN(fM60616d2)) {
                        if (iIntValue2 == 99) {
                            fM60616d += f5;
                            fM60616d2 += f6;
                            fM60626n3 += f5;
                            fM60616d7 += f6;
                            fM60616d8 += f5;
                            fM60616d9 += f6;
                        }
                        f3 = fM60616d8;
                        f4 = fM60616d9;
                        pathDefinition.mo60347c(fM60626n3, fM60616d7, f3, f4, fM60616d, fM60616d2);
                        fM60626n = f3;
                        f5 = fM60616d;
                        fM60616d3 = f4;
                        f6 = fM60616d2;
                        textScanner.m60638z();
                        if (textScanner.m60620h()) {
                            if (textScanner.m60621i()) {
                                iIntValue2 = textScanner.m60624l().intValue();
                            }
                            i3 = InterfaceC13347c3.d.b.f99516g;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                case 104:
                    float fM60626n4 = textScanner.m60626n();
                    if (!Float.isNaN(fM60626n4)) {
                        if (iIntValue2 == 104) {
                            fM60626n4 += f5;
                        }
                        f5 = fM60626n4;
                        pathDefinition.mo60346b(f5, f6);
                        fM60626n = f5;
                        textScanner.m60638z();
                        if (textScanner.m60620h()) {
                            if (textScanner.m60621i()) {
                                iIntValue2 = textScanner.m60624l().intValue();
                            }
                            i3 = InterfaceC13347c3.d.b.f99516g;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case 76:
                case 108:
                    float fM60626n5 = textScanner.m60626n();
                    float fM60616d10 = textScanner.m60616d(fM60626n5);
                    if (!Float.isNaN(fM60616d10)) {
                        if (iIntValue2 == 108) {
                            fM60626n5 += f5;
                            fM60616d10 += f6;
                        }
                        f5 = fM60626n5;
                        f6 = fM60616d10;
                        pathDefinition.mo60346b(f5, f6);
                        fM60626n = f5;
                        fM60616d3 = f6;
                        textScanner.m60638z();
                        if (textScanner.m60620h()) {
                            if (textScanner.m60621i()) {
                                iIntValue2 = textScanner.m60624l().intValue();
                            }
                            i3 = InterfaceC13347c3.d.b.f99516g;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case 77:
                case InterfaceC13347c3.d.b.f99516g /* 109 */:
                    float fM60626n6 = textScanner.m60626n();
                    float fM60616d11 = textScanner.m60616d(fM60626n6);
                    if (!Float.isNaN(fM60616d11)) {
                        if (iIntValue2 == i3 && !pathDefinition.m60351i()) {
                            fM60626n6 += f5;
                            fM60616d11 += f6;
                        }
                        f5 = fM60626n6;
                        f6 = fM60616d11;
                        pathDefinition.mo60345a(f5, f6);
                        fM60626n = f5;
                        f7 = fM60626n;
                        fM60616d3 = f6;
                        f8 = fM60616d3;
                        iIntValue2 = iIntValue2 != i3 ? 76 : 108;
                        textScanner.m60638z();
                        if (textScanner.m60620h()) {
                            if (textScanner.m60621i()) {
                                iIntValue2 = textScanner.m60624l().intValue();
                            }
                            i3 = InterfaceC13347c3.d.b.f99516g;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                case 113:
                    fM60626n = textScanner.m60626n();
                    fM60616d3 = textScanner.m60616d(fM60626n);
                    float fM60616d12 = textScanner.m60616d(fM60616d3);
                    float fM60616d13 = textScanner.m60616d(fM60616d12);
                    if (!Float.isNaN(fM60616d13)) {
                        if (iIntValue2 == 113) {
                            fM60616d12 += f5;
                            fM60616d13 += f6;
                            fM60626n += f5;
                            fM60616d3 += f6;
                        }
                        f5 = fM60616d12;
                        f6 = fM60616d13;
                        pathDefinition.mo60348d(fM60626n, fM60616d3, f5, f6);
                        textScanner.m60638z();
                        if (textScanner.m60620h()) {
                            if (textScanner.m60621i()) {
                                iIntValue2 = textScanner.m60624l().intValue();
                            }
                            i3 = InterfaceC13347c3.d.b.f99516g;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                case io.appmetrica.analytics.BuildConfig.API_LEVEL /* 115 */:
                    float f9 = (f5 * 2.0f) - fM60626n;
                    float f10 = (2.0f * f6) - fM60616d3;
                    float fM60626n7 = textScanner.m60626n();
                    float fM60616d14 = textScanner.m60616d(fM60626n7);
                    fM60616d = textScanner.m60616d(fM60616d14);
                    fM60616d2 = textScanner.m60616d(fM60616d);
                    if (!Float.isNaN(fM60616d2)) {
                        if (iIntValue2 == 115) {
                            fM60616d += f5;
                            fM60616d2 += f6;
                            fM60626n7 += f5;
                            fM60616d14 += f6;
                        }
                        f3 = fM60626n7;
                        f4 = fM60616d14;
                        pathDefinition.mo60347c(f9, f10, f3, f4, fM60616d, fM60616d2);
                        fM60626n = f3;
                        f5 = fM60616d;
                        fM60616d3 = f4;
                        f6 = fM60616d2;
                        textScanner.m60638z();
                        if (textScanner.m60620h()) {
                            if (textScanner.m60621i()) {
                                iIntValue2 = textScanner.m60624l().intValue();
                            }
                            i3 = InterfaceC13347c3.d.b.f99516g;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                case 116:
                    fM60626n = (f5 * 2.0f) - fM60626n;
                    fM60616d3 = (2.0f * f6) - fM60616d3;
                    float fM60626n8 = textScanner.m60626n();
                    float fM60616d15 = textScanner.m60616d(fM60626n8);
                    if (!Float.isNaN(fM60616d15)) {
                        if (iIntValue2 == 116) {
                            fM60626n8 += f5;
                            fM60616d15 += f6;
                        }
                        f5 = fM60626n8;
                        f6 = fM60616d15;
                        pathDefinition.mo60348d(fM60626n, fM60616d3, f5, f6);
                        textScanner.m60638z();
                        if (textScanner.m60620h()) {
                            if (textScanner.m60621i()) {
                                iIntValue2 = textScanner.m60624l().intValue();
                            }
                            i3 = InterfaceC13347c3.d.b.f99516g;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case 86:
                case 118:
                    float fM60626n9 = textScanner.m60626n();
                    if (!Float.isNaN(fM60626n9)) {
                        if (iIntValue2 == 118) {
                            fM60626n9 += f6;
                        }
                        f6 = fM60626n9;
                        pathDefinition.mo60346b(f5, f6);
                        fM60616d3 = f6;
                        textScanner.m60638z();
                        if (textScanner.m60620h()) {
                            if (textScanner.m60621i()) {
                                iIntValue2 = textScanner.m60624l().intValue();
                            }
                            i3 = InterfaceC13347c3.d.b.f99516g;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case 90:
                case 122:
                    pathDefinition.close();
                    f5 = f7;
                    fM60626n = f5;
                    f6 = f8;
                    fM60616d3 = f6;
                    textScanner.m60638z();
                    if (textScanner.m60620h()) {
                        if (textScanner.m60621i()) {
                            iIntValue2 = textScanner.m60624l().intValue();
                        }
                        i3 = InterfaceC13347c3.d.b.f99516g;
                    }
                    break;
                default:
                    break;
            }
            return pathDefinition;
        }
    }

    /* JADX INFO: renamed from: v */
    private void m60596v(Attributes attributes) throws SVGParseException {
        m60576l("<line>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.Line line = new SVG.Line();
        line.f67930a = this.f68030a;
        line.f67931b = this.f68031b;
        m60497D(line, attributes);
        m60527S(line, attributes);
        m60535W(line, attributes);
        m60495C(line, attributes);
        m60505H(line, attributes);
        this.f68031b.mo60333i(line);
    }

    /* JADX INFO: renamed from: v0 */
    static PreserveAspectRatio m60597v0(String str) throws SVGParseException {
        PreserveAspectRatio.Scale scale;
        TextScanner textScanner = new TextScanner(str);
        textScanner.m60612A();
        String strM60630r = textScanner.m60630r();
        if ("defer".equals(strM60630r)) {
            textScanner.m60612A();
            strM60630r = textScanner.m60630r();
        }
        PreserveAspectRatio.Alignment alignmentM60606a = AspectRatioKeywords.m60606a(strM60630r);
        textScanner.m60612A();
        if (textScanner.m60620h()) {
            scale = null;
        } else {
            String strM60630r2 = textScanner.m60630r();
            strM60630r2.hashCode();
            if (strM60630r2.equals("meet")) {
                scale = PreserveAspectRatio.Scale.meet;
            } else {
                if (!strM60630r2.equals("slice")) {
                    throw new SVGParseException("Invalid preserveAspectRatio definition: " + str);
                }
                scale = PreserveAspectRatio.Scale.slice;
            }
        }
        return new PreserveAspectRatio(alignmentM60606a, scale);
    }

    /* JADX INFO: renamed from: w */
    private void m60598w(Attributes attributes) throws SVGParseException {
        m60576l("<linearGradient>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.SvgLinearGradient svgLinearGradient = new SVG.SvgLinearGradient();
        svgLinearGradient.f67930a = this.f68030a;
        svgLinearGradient.f67931b = this.f68031b;
        m60497D(svgLinearGradient, attributes);
        m60527S(svgLinearGradient, attributes);
        m60501F(svgLinearGradient, attributes);
        m60507I(svgLinearGradient, attributes);
        this.f68031b.mo60333i(svgLinearGradient);
        this.f68031b = svgLinearGradient;
    }

    /* JADX INFO: renamed from: w0 */
    private static void m60599w0(SVG.SvgPreserveAspectRatioContainer svgPreserveAspectRatioContainer, String str) {
        svgPreserveAspectRatioContainer.f67932o = m60597v0(str);
    }

    /* JADX INFO: renamed from: x */
    private void m60600x(Attributes attributes) throws SVGParseException {
        m60576l("<marker>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.Marker marker = new SVG.Marker();
        marker.f67930a = this.f68030a;
        marker.f67931b = this.f68031b;
        m60497D(marker, attributes);
        m60527S(marker, attributes);
        m60495C(marker, attributes);
        m60539Y(marker, attributes);
        m60509J(marker, attributes);
        this.f68031b.mo60333i(marker);
        this.f68031b = marker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public Map m60601x0(TextScanner textScanner) {
        HashMap map = new HashMap();
        textScanner.m60612A();
        String strM60631s = textScanner.m60631s(C13832nb.f102278T);
        while (strM60631s != null) {
            textScanner.m60618f(C13832nb.f102278T);
            map.put(strM60631s, textScanner.m60629q());
            textScanner.m60612A();
            strM60631s = textScanner.m60631s(C13832nb.f102278T);
        }
        return map;
    }

    /* JADX INFO: renamed from: y */
    private void m60602y(Attributes attributes) throws SVGParseException {
        m60576l("<mask>", new Object[0]);
        if (this.f68031b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.Mask mask = new SVG.Mask();
        mask.f67930a = this.f68030a;
        mask.f67931b = this.f68031b;
        m60497D(mask, attributes);
        m60527S(mask, attributes);
        m60495C(mask, attributes);
        m60511K(mask, attributes);
        this.f68031b.mo60333i(mask);
        this.f68031b = mask;
    }

    /* JADX INFO: renamed from: y0 */
    private static SVG.Style.RenderQuality m60603y0(String str) {
        str.hashCode();
        switch (str) {
            case "optimizeQuality":
                return SVG.Style.RenderQuality.optimizeQuality;
            case "auto":
                return SVG.Style.RenderQuality.auto;
            case "optimizeSpeed":
                return SVG.Style.RenderQuality.optimizeSpeed;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: z0 */
    private static Set m60604z0(String str) {
        TextScanner textScanner = new TextScanner(str);
        HashSet hashSet = new HashSet();
        while (!textScanner.m60620h()) {
            String strM60630r = textScanner.m60630r();
            if (strM60630r.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                hashSet.add(strM60630r.substring(35));
            } else {
                hashSet.add("UNSUPPORTED");
            }
            textScanner.m60612A();
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: z */
    SVG m60605z(InputStream inputStream, boolean z2) {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i3 = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i3 == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            inputStream.mark(4096);
            m60514L0(inputStream, z2);
            return this.f68030a;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Log.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }
}
