package com.mbridge.msdk.dycreator.p235a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.json.C13832nb;
import com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils;
import com.mbridge.msdk.dycreator.p240e.C16277b;
import com.mbridge.msdk.dycreator.p240e.C16280e;
import com.mbridge.msdk.dycreator.p240e.C16282g;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.impl.C23480G2;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.a.b */
/* JADX INFO: loaded from: classes4.dex */
public class C16210b {

    /* JADX INFO: renamed from: g */
    private static volatile C16210b f122115g;

    /* JADX INFO: renamed from: a */
    private SoftReference<HashMap<String, EnumC16211c>> f122116a;

    /* JADX INFO: renamed from: b */
    private SoftReference<HashMap<String, String>> f122117b;

    /* JADX INFO: renamed from: c */
    private SoftReference<HashMap<String, EnumC16211c>> f122118c;

    /* JADX INFO: renamed from: d */
    private String f122119d;

    /* JADX INFO: renamed from: e */
    private String f122120e;

    /* JADX INFO: renamed from: f */
    private Context f122121f;

    private C16210b() {
    }

    /* JADX INFO: renamed from: a */
    public static C16210b m111720a() {
        if (f122115g == null) {
            synchronized (C16210b.class) {
                try {
                    if (f122115g == null) {
                        f122115g = new C16210b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122115g;
    }

    /* JADX INFO: renamed from: d */
    private HashMap<String, String> m111721d() {
        InputStream inputStreamOpen;
        try {
            inputStreamOpen = this.f122121f.getAssets().open("rv_binddatas.xml");
        } catch (IOException e3) {
            e3.printStackTrace();
            inputStreamOpen = null;
        }
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        try {
            xmlPullParserNewPullParser.setInput(inputStreamOpen, C13832nb.f102272N);
            HashMap<String, String> map = new HashMap<>();
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType == 2 && "string".equals(xmlPullParserNewPullParser.getName())) {
                    map.put(xmlPullParserNewPullParser.getAttributeValue(0), xmlPullParserNewPullParser.nextText());
                }
            }
            return map;
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m111722a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -16777216;
        }
        if (!str.startsWith("#")) {
            if (!str.startsWith("@color/")) {
                return -16777216;
            }
            String strSubstring = str.substring(7);
            if (Build.VERSION.SDK_INT >= 23) {
                return C16315c.m112030m().m111984c().getColor(C16526x.m113181a(C16315c.m112030m().m111984c(), strSubstring, "color"));
            }
            return -16777216;
        }
        int length = str.length();
        if (length == 7) {
            return (int) Long.decode(str.replace("#", "#FF")).longValue();
        }
        if (length == 9) {
            return (int) Long.decode(str).longValue();
        }
        C16282g.m111841a("返回白色背景");
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public final GradientDrawable m111723a(String[] strArr) {
        try {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientOrientationUtils.getOrientation(strArr[2]), new int[]{Color.parseColor(strArr[0]), Color.parseColor(strArr[1])});
            gradientDrawable.setGradientType(0);
            return gradientDrawable;
        } catch (Exception e3) {
            C16489af.m112967b("MBResource", e3.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111724a(Context context) {
        try {
            if (C16280e.m111837a(context).heightPixels <= 320 || C16282g.f122584a) {
                this.f122120e = "/drawable-mdpi/";
            } else {
                this.f122120e = "/drawable-hdpi/";
            }
            this.f122121f = context;
            C16277b.f122581a = m111720a().m111721d();
        } catch (Exception e3) {
            C16489af.m112967b("MBResource", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111725a(Context context, String str) {
        try {
            if (C16282g.f122584a) {
                this.f122119d = context.getFilesDir().toString();
            } else {
                this.f122119d = str;
            }
            if (C16280e.m111837a(context).heightPixels <= 320 || C16282g.f122584a) {
                this.f122120e = "/drawable-mdpi/";
            } else {
                this.f122120e = "/drawable-hdpi/";
            }
            this.f122121f = context;
            C16277b.f122581a = m111720a().m111721d();
        } catch (Exception e3) {
            C16489af.m112967b("MBResource", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111726a(String str, ImageView imageView) {
        Context context;
        if (str == null || !str.startsWith("@drawable/") || (context = this.f122121f) == null) {
            return;
        }
        try {
            Resources resources = context.getResources();
            String strM111993g = C16315c.m112030m().m111993g();
            if (TextUtils.isEmpty(strM111993g)) {
                strM111993g = this.f122121f.getPackageName();
            }
            imageView.setImageResource(resources.getIdentifier(str, "drawable", strM111993g));
        } catch (Exception e3) {
            C16489af.m112967b("MBResource", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m111727b(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            int iIndexOf = str.indexOf(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
            int iIndexOf2 = str.indexOf("s");
            if (iIndexOf == -1) {
                iIndexOf = iIndexOf2;
            }
            int i3 = Integer.parseInt(str.substring(0, iIndexOf));
            if (str.contains(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D)) {
                return (int) TypedValue.applyDimension(1, i3, this.f122121f.getResources().getDisplayMetrics());
            }
            str.contains("s");
            return i3;
        }
    }

    /* JADX INFO: renamed from: b */
    public final HashMap m111728b() {
        SoftReference<HashMap<String, EnumC16211c>> softReference = this.f122116a;
        if (softReference == null || softReference.get() == null) {
            HashMap map = new HashMap(45);
            map.put("layout_width", EnumC16211c.layout_width);
            map.put("layout_height", EnumC16211c.layout_height);
            map.put("orientation", EnumC16211c.orientation);
            map.put("layout_centerHorizontal", EnumC16211c.layout_centerHorizontal);
            map.put("layout_centerVertical", EnumC16211c.layout_centerVertical);
            EnumC16211c enumC16211c = EnumC16211c.layout_marginLeft;
            map.put("layout_marginLeft", enumC16211c);
            EnumC16211c enumC16211c2 = EnumC16211c.layout_marginRight;
            map.put("layout_marginRight", enumC16211c2);
            map.put("layout_margin", EnumC16211c.layout_margin);
            map.put("layout_gravity", EnumC16211c.layout_gravity);
            map.put("layout_alignParentRight", EnumC16211c.layout_alignParentRight);
            map.put("layout_weight", EnumC16211c.layout_weight);
            map.put("contentDescription", EnumC16211c.contentDescription);
            map.put("gravity", EnumC16211c.gravity);
            map.put("id", EnumC16211c.id);
            map.put("layout_below", EnumC16211c.layout_below);
            map.put("layout_above", EnumC16211c.layout_above);
            map.put("layout_toLeftOf", EnumC16211c.layout_toLeftOf);
            map.put("layout_toRightOf", EnumC16211c.layout_toRightOf);
            map.put("layout_toEndOf", EnumC16211c.layout_toEndOf);
            map.put(C23480G2.f163257g, EnumC16211c.background);
            map.put("layout_marginTop", EnumC16211c.layout_marginTop);
            map.put("layout_marginBottom", EnumC16211c.layout_marginBottom);
            map.put("layout_marginLeft", enumC16211c);
            map.put("layout_marginRight", enumC16211c2);
            map.put("layout_alignParentBottom", EnumC16211c.layout_alignParentBottom);
            map.put("layout_alignParentTop", EnumC16211c.layout_alignParentTop);
            map.put("layout_alignParentLeft", EnumC16211c.layout_alignParentLeft);
            map.put("layout_alignWithParentIfMissing", EnumC16211c.layout_alignWithParentIfMissing);
            map.put("layout_alignTop", EnumC16211c.layout_alignTop);
            map.put("layout_alignBottom", EnumC16211c.layout_alignBottom);
            map.put("layout_alignLeft", EnumC16211c.layout_alignLeft);
            map.put("layout_alignRight", EnumC16211c.layout_alignRight);
            map.put("layout_centerInParent", EnumC16211c.layout_centerInParent);
            map.put("layout_alignParentEnd", EnumC16211c.layout_alignParentEnd);
            this.f122116a = new SoftReference<>(map);
        }
        return this.f122116a.get();
    }

    /* JADX INFO: renamed from: c */
    public final int m111729c(String str) {
        String[] strArrSplit = str.toUpperCase().split("\\|");
        int i3 = 48;
        try {
            Class<?> cls = Class.forName("android.view.Gravity");
            for (String str2 : strArrSplit) {
                i3 = cls.getField(str2).getInt(null);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return i3;
    }

    /* JADX INFO: renamed from: c */
    public final HashMap<String, EnumC16211c> m111730c() {
        SoftReference<HashMap<String, EnumC16211c>> softReference = this.f122118c;
        if (softReference == null || softReference.get() == null) {
            HashMap map = new HashMap(55);
            map.put("id", EnumC16211c.id);
            map.put("text", EnumC16211c.text);
            map.put("ellipsize", EnumC16211c.ellipsize);
            map.put("singleLine", EnumC16211c.singleLine);
            map.put("lines", EnumC16211c.lines);
            map.put("maxLength", EnumC16211c.maxLength);
            map.put("drawableLeft", EnumC16211c.drawableLeft);
            map.put("drawablePadding", EnumC16211c.drawablePadding);
            map.put("fadingEdge", EnumC16211c.fadingEdge);
            map.put("scrollHorizontally", EnumC16211c.scrollHorizontally);
            map.put("textColor", EnumC16211c.textColor);
            map.put("textSize", EnumC16211c.textSize);
            map.put("visibility", EnumC16211c.visibility);
            EnumC16211c enumC16211c = EnumC16211c.background;
            map.put(C23480G2.f163257g, enumC16211c);
            map.put("textStyle", EnumC16211c.textStyle);
            map.put(TtmlNode.TAG_STYLE, EnumC16211c.style);
            map.put("layout_width", EnumC16211c.layout_width);
            map.put("layout_height", EnumC16211c.layout_height);
            map.put("layout_below", EnumC16211c.layout_below);
            map.put("layout_centerInParent", EnumC16211c.layout_centerInParent);
            map.put("contentDescription", EnumC16211c.contentDescription);
            map.put("src", EnumC16211c.src);
            map.put("gravity", EnumC16211c.gravity);
            map.put("orientation", EnumC16211c.orientation);
            map.put("numColumns", EnumC16211c.numColumns);
            map.put("verticalSpacing", EnumC16211c.verticalSpacing);
            map.put("horizontalSpacing", EnumC16211c.horizontalSpacing);
            map.put(C23480G2.f163257g, enumC16211c);
            map.put("layout_marginBottom", EnumC16211c.layout_marginBottom);
            map.put("scaleType", EnumC16211c.scaleType);
            map.put("tag", EnumC16211c.tag);
            map.put("layout_gravity", EnumC16211c.layout_gravity);
            map.put("parent_view", EnumC16211c.parent_view);
            map.put("padding", EnumC16211c.padding);
            map.put("paddingTop", EnumC16211c.paddingTop);
            map.put("paddingBottom", EnumC16211c.paddingBottom);
            map.put("paddingLeft", EnumC16211c.paddingLeft);
            map.put("paddingRight", EnumC16211c.paddingRight);
            map.put("divider", EnumC16211c.divider);
            map.put("scrollbars", EnumC16211c.scrollbars);
            map.put("listSelector", EnumC16211c.listSelector);
            this.f122118c = new SoftReference<>(map);
        }
        return this.f122118c.get();
    }

    /* JADX INFO: renamed from: d */
    public final int m111731d(String str) {
        if (this.f122121f != null) {
            String strM111993g = C16315c.m112030m().m111993g();
            if (TextUtils.isEmpty(strM111993g)) {
                strM111993g = this.f122121f.getPackageName();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(strM111993g);
            sb.append(".R$");
            String[] strArrSplit = str.split("\\.");
            sb.append(strArrSplit[1]);
            try {
                Class<?> cls = Class.forName(sb.toString());
                Object objNewInstance = cls.newInstance();
                Field declaredField = cls.getDeclaredField(strArrSplit[2]);
                declaredField.setAccessible(true);
                return ((Integer) declaredField.get(objNewInstance)).intValue();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final String m111732e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("@")) {
            return str;
        }
        SoftReference<HashMap<String, String>> softReference = this.f122117b;
        if (softReference == null || softReference.get() == null) {
            this.f122117b = new SoftReference<>(m111721d());
        }
        String strSubstring = str.substring(8);
        if (this.f122117b.get() == null || this.f122117b.get().size() <= 0) {
            return null;
        }
        String str2 = this.f122117b.get().get(strSubstring);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        try {
            return C16315c.m112030m().m111984c().getString(C16526x.m113181a(C16315c.m112030m().m111984c(), strSubstring, "string"));
        } catch (Exception e3) {
            C16489af.m112967b("MBResource", e3.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final View m111733f(String str) {
        if (this.f122121f != null) {
            try {
                C16209a c16209a = new C16209a(this.f122121f);
                new String();
                C16282g.m111841a(str.toString());
                return c16209a.m111717a(str.toString(), (ViewGroup) null);
            } catch (Exception e3) {
                C16489af.m112967b("MBResource", e3.getMessage());
            }
        }
        return null;
    }
}
