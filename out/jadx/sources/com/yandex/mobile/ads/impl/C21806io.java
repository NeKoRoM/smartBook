package com.yandex.mobile.ads.impl;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import com.json.C14170v8;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.io */
/* JADX INFO: loaded from: classes8.dex */
public final class C21806io {

    /* JADX INFO: renamed from: a */
    private static final Pattern f153873a = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* JADX INFO: renamed from: b */
    private static final Pattern f153874b = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* JADX INFO: renamed from: c */
    private static final Pattern f153875c = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    /* JADX INFO: renamed from: d */
    private static final HashMap f153876d;

    static {
        HashMap map = new HashMap();
        f153876d = map;
        up0.m141640a(-984833, map, "aliceblue", -332841, "antiquewhite");
        up0.m141640a(-16711681, map, "aqua", -8388652, "aquamarine");
        up0.m141640a(-983041, map, "azure", -657956, "beige");
        up0.m141640a(-6972, map, "bisque", -16777216, "black");
        up0.m141640a(-5171, map, "blanchedalmond", -16776961, "blue");
        up0.m141640a(-7722014, map, "blueviolet", -5952982, "brown");
        up0.m141640a(-2180985, map, "burlywood", -10510688, "cadetblue");
        up0.m141640a(-8388864, map, "chartreuse", -2987746, "chocolate");
        up0.m141640a(-32944, map, "coral", -10185235, "cornflowerblue");
        up0.m141640a(-1828, map, "cornsilk", -2354116, "crimson");
        up0.m141640a(-16711681, map, "cyan", -16777077, "darkblue");
        up0.m141640a(-16741493, map, "darkcyan", -4684277, "darkgoldenrod");
        up0.m141640a(-5658199, map, "darkgray", -16751616, "darkgreen");
        up0.m141640a(-5658199, map, "darkgrey", -4343957, "darkkhaki");
        up0.m141640a(-7667573, map, "darkmagenta", -11179217, "darkolivegreen");
        up0.m141640a(-29696, map, "darkorange", -6737204, "darkorchid");
        up0.m141640a(-7667712, map, "darkred", -1468806, "darksalmon");
        up0.m141640a(-7357297, map, "darkseagreen", -12042869, "darkslateblue");
        up0.m141640a(-13676721, map, "darkslategray", -13676721, "darkslategrey");
        up0.m141640a(-16724271, map, "darkturquoise", -7077677, "darkviolet");
        up0.m141640a(-60269, map, "deeppink", -16728065, "deepskyblue");
        up0.m141640a(-9868951, map, "dimgray", -9868951, "dimgrey");
        up0.m141640a(-14774017, map, "dodgerblue", -5103070, "firebrick");
        up0.m141640a(-1296, map, "floralwhite", -14513374, "forestgreen");
        up0.m141640a(-65281, map, "fuchsia", -2302756, "gainsboro");
        up0.m141640a(-460545, map, "ghostwhite", -10496, "gold");
        up0.m141640a(-2448096, map, "goldenrod", -8355712, "gray");
        up0.m141640a(-16744448, map, "green", -5374161, "greenyellow");
        up0.m141640a(-8355712, map, "grey", -983056, "honeydew");
        up0.m141640a(-38476, map, "hotpink", -3318692, "indianred");
        up0.m141640a(-11861886, map, "indigo", -16, "ivory");
        up0.m141640a(-989556, map, "khaki", -1644806, "lavender");
        up0.m141640a(-3851, map, "lavenderblush", -8586240, "lawngreen");
        up0.m141640a(-1331, map, "lemonchiffon", -5383962, "lightblue");
        up0.m141640a(-1015680, map, "lightcoral", -2031617, "lightcyan");
        up0.m141640a(-329006, map, "lightgoldenrodyellow", -2894893, "lightgray");
        up0.m141640a(-7278960, map, "lightgreen", -2894893, "lightgrey");
        up0.m141640a(-18751, map, "lightpink", -24454, "lightsalmon");
        up0.m141640a(-14634326, map, "lightseagreen", -7876870, "lightskyblue");
        up0.m141640a(-8943463, map, "lightslategray", -8943463, "lightslategrey");
        up0.m141640a(-5192482, map, "lightsteelblue", -32, "lightyellow");
        up0.m141640a(-16711936, map, "lime", -13447886, "limegreen");
        up0.m141640a(-331546, map, "linen", -65281, "magenta");
        up0.m141640a(-8388608, map, "maroon", -10039894, "mediumaquamarine");
        up0.m141640a(-16777011, map, "mediumblue", -4565549, "mediumorchid");
        up0.m141640a(-7114533, map, "mediumpurple", -12799119, "mediumseagreen");
        up0.m141640a(-8689426, map, "mediumslateblue", -16713062, "mediumspringgreen");
        up0.m141640a(-12004916, map, "mediumturquoise", -3730043, "mediumvioletred");
        up0.m141640a(-15132304, map, "midnightblue", -655366, "mintcream");
        up0.m141640a(-6943, map, "mistyrose", -6987, "moccasin");
        up0.m141640a(-8531, map, "navajowhite", -16777088, "navy");
        up0.m141640a(-133658, map, "oldlace", -8355840, "olive");
        up0.m141640a(-9728477, map, "olivedrab", -23296, "orange");
        up0.m141640a(-47872, map, "orangered", -2461482, "orchid");
        up0.m141640a(-1120086, map, "palegoldenrod", -6751336, "palegreen");
        up0.m141640a(-5247250, map, "paleturquoise", -2396013, "palevioletred");
        up0.m141640a(-4139, map, "papayawhip", -9543, "peachpuff");
        up0.m141640a(-3308225, map, "peru", -16181, "pink");
        up0.m141640a(-2252579, map, "plum", -5185306, "powderblue");
        up0.m141640a(-8388480, map, "purple", -10079335, "rebeccapurple");
        up0.m141640a(-65536, map, "red", -4419697, "rosybrown");
        up0.m141640a(-12490271, map, "royalblue", -7650029, "saddlebrown");
        up0.m141640a(-360334, map, "salmon", -744352, "sandybrown");
        up0.m141640a(-13726889, map, "seagreen", -2578, "seashell");
        up0.m141640a(-6270419, map, "sienna", -4144960, "silver");
        up0.m141640a(-7876885, map, "skyblue", -9807155, "slateblue");
        up0.m141640a(-9404272, map, "slategray", -9404272, "slategrey");
        up0.m141640a(-1286, map, "snow", -16711809, "springgreen");
        up0.m141640a(-12156236, map, "steelblue", -2968436, "tan");
        up0.m141640a(-16744320, map, "teal", -2572328, "thistle");
        up0.m141640a(-40121, map, "tomato", 0, C14170v8.h.f104156T);
        up0.m141640a(-12525360, map, "turquoise", -1146130, "violet");
        up0.m141640a(-663885, map, "wheat", -1, "white");
        up0.m141640a(-657931, map, "whitesmoke", -256, "yellow");
        map.put("yellowgreen", -6632142);
    }

    @ColorInt
    /* JADX INFO: renamed from: a */
    public static int m137555a(String str) {
        return m137556a(str, true);
    }

    @ColorInt
    /* JADX INFO: renamed from: a */
    private static int m137556a(String str, boolean z2) {
        int i3;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        String strReplace = str.replace(" ", "");
        if (strReplace.charAt(0) == '#') {
            int i4 = (int) Long.parseLong(strReplace.substring(1), 16);
            if (strReplace.length() == 7) {
                return (-16777216) | i4;
            }
            if (strReplace.length() == 9) {
                return ((i4 & 255) << 24) | (i4 >>> 8);
            }
            throw new IllegalArgumentException();
        }
        if (strReplace.startsWith("rgba")) {
            Matcher matcher = (z2 ? f153875c : f153874b).matcher(strReplace);
            if (matcher.matches()) {
                if (z2) {
                    String strGroup = matcher.group(4);
                    strGroup.getClass();
                    i3 = (int) (Float.parseFloat(strGroup) * 255.0f);
                } else {
                    String strGroup2 = matcher.group(4);
                    strGroup2.getClass();
                    i3 = Integer.parseInt(strGroup2, 10);
                }
                String strGroup3 = matcher.group(1);
                strGroup3.getClass();
                int i5 = Integer.parseInt(strGroup3, 10);
                String strGroup4 = matcher.group(2);
                strGroup4.getClass();
                int i6 = Integer.parseInt(strGroup4, 10);
                String strGroup5 = matcher.group(3);
                strGroup5.getClass();
                return Color.argb(i3, i5, i6, Integer.parseInt(strGroup5, 10));
            }
        } else if (strReplace.startsWith("rgb")) {
            Matcher matcher2 = f153873a.matcher(strReplace);
            if (matcher2.matches()) {
                String strGroup6 = matcher2.group(1);
                strGroup6.getClass();
                int i7 = Integer.parseInt(strGroup6, 10);
                String strGroup7 = matcher2.group(2);
                strGroup7.getClass();
                int i8 = Integer.parseInt(strGroup7, 10);
                String strGroup8 = matcher2.group(3);
                strGroup8.getClass();
                return Color.rgb(i7, i8, Integer.parseInt(strGroup8, 10));
            }
        } else {
            Integer num = (Integer) f153876d.get(C21863je.m137755b(strReplace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }

    @ColorInt
    /* JADX INFO: renamed from: b */
    public static int m137557b(String str) {
        return m137556a(str, false);
    }
}
