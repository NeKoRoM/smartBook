package com.applovin.exoplayer2.p036ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.impl.AbstractC4198b1;
import com.applovin.impl.AbstractC5288xp;
import com.applovin.impl.C4124a5;
import com.applovin.impl.C5265x2;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.exoplayer2.ui.j */
/* JADX INFO: loaded from: classes.dex */
final class C4108j extends FrameLayout implements SubtitleView.InterfaceC4098a {

    /* JADX INFO: renamed from: a */
    private final C4099a f52778a;

    /* JADX INFO: renamed from: b */
    private final WebView f52779b;

    /* JADX INFO: renamed from: c */
    private List f52780c;

    /* JADX INFO: renamed from: d */
    private C5265x2 f52781d;

    /* JADX INFO: renamed from: f */
    private float f52782f;

    /* JADX INFO: renamed from: g */
    private int f52783g;

    /* JADX INFO: renamed from: h */
    private float f52784h;

    /* JADX INFO: renamed from: com.applovin.exoplayer2.ui.j$a */
    /* JADX INFO: loaded from: classes4.dex */
    class a extends WebView {
        a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            super.onTouchEvent(motionEvent);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.ui.j$b */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f52786a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f52786a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f52786a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f52786a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C4108j(Context context) {
        this(context, null);
    }

    public C4108j(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f52780c = Collections.emptyList();
        this.f52781d = C5265x2.f60204g;
        this.f52782f = 0.0533f;
        this.f52783g = 0;
        this.f52784h = 0.08f;
        C4099a c4099a = new C4099a(context, attributeSet);
        this.f52778a = c4099a;
        a aVar = new a(context, attributeSet);
        this.f52779b = aVar;
        aVar.setBackgroundColor(0);
        addView(c4099a);
        addView(aVar);
    }

    /* JADX INFO: renamed from: a */
    private static int m45707a(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? 0 : -100;
        }
        return -50;
    }

    /* JADX INFO: renamed from: a */
    private String m45708a(int i3, float f3) {
        float fM45699a = AbstractC4106h.m45699a(i3, f3, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return fM45699a == -3.4028235E38f ? "unset" : AbstractC5288xp.m53934a("%.2fpx", Float.valueOf(fM45699a / getContext().getResources().getDisplayMetrics().density));
    }

    /* JADX INFO: renamed from: a */
    private static String m45709a(Layout.Alignment alignment) {
        if (alignment == null) {
            return TtmlNode.CENTER;
        }
        int i3 = b.f52786a[alignment.ordinal()];
        if (i3 != 1) {
            return i3 != 2 ? TtmlNode.CENTER : TtmlNode.END;
        }
        return "start";
    }

    /* JADX INFO: renamed from: a */
    private static String m45710a(C4124a5 c4124a5) {
        float f3 = c4124a5.f52842r;
        if (f3 == 0.0f) {
            return "";
        }
        int i3 = c4124a5.f52841q;
        return AbstractC5288xp.m53934a("%s(%.2fdeg)", (i3 == 2 || i3 == 1) ? "skewY" : "skewX", Float.valueOf(f3));
    }

    /* JADX INFO: renamed from: a */
    private static String m45711a(C5265x2 c5265x2) {
        int i3 = c5265x2.f60208d;
        if (i3 == 1) {
            return AbstractC5288xp.m53934a("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", AbstractC4101c.m45578a(c5265x2.f60209e));
        }
        if (i3 == 2) {
            return AbstractC5288xp.m53934a("0.1em 0.12em 0.15em %s", AbstractC4101c.m45578a(c5265x2.f60209e));
        }
        if (i3 != 3) {
            return i3 != 4 ? "unset" : AbstractC5288xp.m53934a("-0.05em -0.05em 0.15em %s", AbstractC4101c.m45578a(c5265x2.f60209e));
        }
        return AbstractC5288xp.m53934a("0.06em 0.08em 0.15em %s", AbstractC4101c.m45578a(c5265x2.f60209e));
    }

    /* JADX INFO: renamed from: b */
    private static String m45712b(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? "horizontal-tb" : "vertical-lr";
        }
        return "vertical-rl";
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:26:0x010b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0125  */
    /* JADX WARN: Code duplicated, block: B:30:0x0128  */
    /* JADX WARN: Code duplicated, block: B:33:0x013f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0144  */
    /* JADX WARN: Code duplicated, block: B:38:0x0148 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x014b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0161  */
    /* JADX WARN: Code duplicated, block: B:53:0x0189  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x0227  */
    /* JADX WARN: Code duplicated, block: B:64:0x0243  */
    /* JADX INFO: renamed from: b */
    private void m45713b() {
        String strM53934a;
        int iM45707a;
        boolean z2;
        float f3;
        String strM53934a2;
        int i3;
        int i4;
        int i5;
        String str;
        String str2;
        int i6;
        String str3;
        String str4;
        int i7;
        AbstractC4104f.b bVarM45677a;
        Iterator it;
        AbstractC4104f.b bVar;
        Layout.Alignment alignment;
        String str5;
        boolean z3;
        C4108j c4108j = this;
        StringBuilder sb = new StringBuilder();
        float f4 = 1.2f;
        char c3 = 0;
        int i8 = 1;
        sb.append(AbstractC5288xp.m53934a("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", AbstractC4101c.m45578a(c4108j.f52781d.f60205a), c4108j.m45708a(c4108j.f52783g, c4108j.f52782f), Float.valueOf(1.2f), m45711a(c4108j.f52781d)));
        HashMap map = new HashMap();
        map.put(AbstractC4101c.m45579a("default_bg"), AbstractC5288xp.m53934a("background-color:%s;", AbstractC4101c.m45578a(c4108j.f52781d.f60206b)));
        int i9 = 0;
        while (i9 < c4108j.f52780c.size()) {
            C4124a5 c4124a5 = (C4124a5) c4108j.f52780c.get(i9);
            float f5 = c4124a5.f52833i;
            float f6 = f5 != -3.4028235E38f ? f5 * 100.0f : 50.0f;
            int iM45707a2 = m45707a(c4124a5.f52834j);
            float f7 = c4124a5.f52830f;
            if (f7 == -3.4028235E38f) {
                Object[] objArr = new Object[i8];
                objArr[c3] = Float.valueOf((1.0f - c4108j.f52784h) * 100.0f);
                strM53934a = AbstractC5288xp.m53934a("%.2f%%", objArr);
                iM45707a = -100;
            } else if (c4124a5.f52831g != i8) {
                Float fValueOf = Float.valueOf(f7 * 100.0f);
                Object[] objArr2 = new Object[i8];
                objArr2[c3] = fValueOf;
                strM53934a = AbstractC5288xp.m53934a("%.2f%%", objArr2);
                iM45707a = c4124a5.f52841q == i8 ? -m45707a(c4124a5.f52832h) : m45707a(c4124a5.f52832h);
            } else {
                if (f7 >= 0.0f) {
                    Float fValueOf2 = Float.valueOf(f7 * f4);
                    Object[] objArr3 = new Object[i8];
                    objArr3[c3] = fValueOf2;
                    strM53934a = AbstractC5288xp.m53934a("%.2fem", objArr3);
                    iM45707a = 0;
                } else {
                    Float fValueOf3 = Float.valueOf(((-f7) - 1.0f) * f4);
                    Object[] objArr4 = new Object[i8];
                    objArr4[c3] = fValueOf3;
                    strM53934a = AbstractC5288xp.m53934a("%.2fem", objArr4);
                    iM45707a = 0;
                    z2 = true;
                }
                f3 = c4124a5.f52835k;
                if (f3 != -3.4028235E38f) {
                    Object[] objArr5 = new Object[i8];
                    objArr5[c3] = Float.valueOf(f3 * 100.0f);
                    strM53934a2 = AbstractC5288xp.m53934a("%.2f%%", objArr5);
                } else {
                    strM53934a2 = "fit-content";
                }
                String strM45709a = m45709a(c4124a5.f52827b);
                String strM45712b = m45712b(c4124a5.f52841q);
                String strM45708a = c4108j.m45708a(c4124a5.f52839o, c4124a5.f52840p);
                if (c4124a5.f52837m) {
                    i3 = c4124a5.f52838n;
                } else {
                    i3 = c4108j.f52781d.f60207c;
                }
                String strM45578a = AbstractC4101c.m45578a(i3);
                i4 = iM45707a;
                i5 = c4124a5.f52841q;
                str = TtmlNode.RIGHT;
                str2 = TtmlNode.LEFT;
                if (i5 != 1) {
                    if (z2) {
                        str = TtmlNode.LEFT;
                    }
                    str2 = "top";
                    i6 = 2;
                    str3 = str;
                } else if (i5 != 2) {
                    str3 = z2 ? "bottom" : "top";
                    i6 = 2;
                } else {
                    if (!z2) {
                        str = TtmlNode.LEFT;
                    }
                    str2 = "top";
                    i6 = 2;
                    str3 = str;
                }
                if (i5 != i6 || i5 == 1) {
                    str4 = "height";
                    i7 = i4;
                    i4 = iM45707a2;
                } else {
                    str4 = "width";
                    i7 = iM45707a2;
                }
                bVarM45677a = AbstractC4104f.m45677a(c4124a5.f52826a, getContext().getResources().getDisplayMetrics().density);
                it = map.keySet().iterator();
                while (it.hasNext()) {
                    Iterator it2 = it;
                    String str6 = (String) it.next();
                    AbstractC4104f.b bVar2 = bVarM45677a;
                    str5 = (String) map.put(str6, (String) map.get(str6));
                    if (str5 != null || str5.equals(map.get(str6))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    AbstractC4198b1.m46369b(z3);
                    it = it2;
                    bVarM45677a = bVar2;
                }
                bVar = bVarM45677a;
                HashMap map2 = map;
                sb.append(AbstractC5288xp.m53934a("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i9), str2, Float.valueOf(f6), str3, strM53934a, str4, strM53934a2, strM45709a, strM45712b, strM45708a, strM45578a, Integer.valueOf(i7), Integer.valueOf(i4), m45710a(c4124a5)));
                sb.append(AbstractC5288xp.m53934a("<span class='%s'>", "default_bg"));
                alignment = c4124a5.f52828c;
                if (alignment != null) {
                    sb.append(AbstractC5288xp.m53934a("<span style='display:inline-block; text-align:%s;'>", m45709a(alignment)));
                    sb.append(bVar.f52732a);
                    sb.append("</span>");
                } else {
                    sb.append(bVar.f52732a);
                }
                sb.append("</span>");
                sb.append("</div>");
                i8 = 1;
                i9++;
                f4 = 1.2f;
                c3 = 0;
                c4108j = this;
                map = map2;
            }
            z2 = false;
            f3 = c4124a5.f52835k;
            if (f3 != -3.4028235E38f) {
                Object[] objArr6 = new Object[i8];
                objArr6[c3] = Float.valueOf(f3 * 100.0f);
                strM53934a2 = AbstractC5288xp.m53934a("%.2f%%", objArr6);
            } else {
                strM53934a2 = "fit-content";
            }
            String strM45709a2 = m45709a(c4124a5.f52827b);
            String strM45712b2 = m45712b(c4124a5.f52841q);
            String strM45708a2 = c4108j.m45708a(c4124a5.f52839o, c4124a5.f52840p);
            if (c4124a5.f52837m) {
                i3 = c4124a5.f52838n;
            } else {
                i3 = c4108j.f52781d.f60207c;
            }
            String strM45578a2 = AbstractC4101c.m45578a(i3);
            i4 = iM45707a;
            i5 = c4124a5.f52841q;
            str = TtmlNode.RIGHT;
            str2 = TtmlNode.LEFT;
            if (i5 != 1) {
                if (z2) {
                    str = TtmlNode.LEFT;
                }
                str2 = "top";
                i6 = 2;
                str3 = str;
            } else if (i5 != 2) {
                if (z2) {
                }
                i6 = 2;
            } else {
                if (!z2) {
                    str = TtmlNode.LEFT;
                }
                str2 = "top";
                i6 = 2;
                str3 = str;
            }
            if (i5 != i6) {
                str4 = "height";
                i7 = i4;
                i4 = iM45707a2;
            } else {
                str4 = "height";
                i7 = i4;
                i4 = iM45707a2;
            }
            bVarM45677a = AbstractC4104f.m45677a(c4124a5.f52826a, getContext().getResources().getDisplayMetrics().density);
            it = map.keySet().iterator();
            while (it.hasNext()) {
                Iterator it3 = it;
                String str7 = (String) it.next();
                AbstractC4104f.b bVar3 = bVarM45677a;
                str5 = (String) map.put(str7, (String) map.get(str7));
                if (str5 != null) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                AbstractC4198b1.m46369b(z3);
                it = it3;
                bVarM45677a = bVar3;
            }
            bVar = bVarM45677a;
            HashMap map3 = map;
            sb.append(AbstractC5288xp.m53934a("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i9), str2, Float.valueOf(f6), str3, strM53934a, str4, strM53934a2, strM45709a2, strM45712b2, strM45708a2, strM45578a2, Integer.valueOf(i7), Integer.valueOf(i4), m45710a(c4124a5)));
            sb.append(AbstractC5288xp.m53934a("<span class='%s'>", "default_bg"));
            alignment = c4124a5.f52828c;
            if (alignment != null) {
                sb.append(AbstractC5288xp.m53934a("<span style='display:inline-block; text-align:%s;'>", m45709a(alignment)));
                sb.append(bVar.f52732a);
                sb.append("</span>");
            } else {
                sb.append(bVar.f52732a);
            }
            sb.append("</span>");
            sb.append("</div>");
            i8 = 1;
            i9++;
            f4 = 1.2f;
            c3 = 0;
            c4108j = this;
            map = map3;
        }
        Map map4 = map;
        sb.append("</div></body></html>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<html><head><style>");
        for (String str8 : map4.keySet()) {
            sb2.append(str8);
            sb2.append("{");
            sb2.append((String) map4.get(str8));
            sb2.append("}");
        }
        sb2.append("</style></head>");
        sb.insert(0, sb2.toString());
        this.f52779b.loadData(Base64.encodeToString(sb.toString().getBytes(Charsets.UTF_8), 1), "text/html", "base64");
    }

    /* JADX INFO: renamed from: a */
    public void m45714a() {
        this.f52779b.destroy();
    }

    @Override // com.applovin.exoplayer2.p036ui.SubtitleView.InterfaceC4098a
    /* JADX INFO: renamed from: a */
    public void mo45554a(List list, C5265x2 c5265x2, float f3, int i3, float f4) {
        this.f52781d = c5265x2;
        this.f52782f = f3;
        this.f52783g = i3;
        this.f52784h = f4;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            C4124a5 c4124a5 = (C4124a5) list.get(i4);
            if (c4124a5.f52829d != null) {
                arrayList.add(c4124a5);
            } else {
                arrayList2.add(c4124a5);
            }
        }
        if (!this.f52780c.isEmpty() || !arrayList2.isEmpty()) {
            this.f52780c = arrayList2;
            m45713b();
        }
        this.f52778a.mo45554a(arrayList, c5265x2, f3, i3, f4);
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        if (!z2 || this.f52780c.isEmpty()) {
            return;
        }
        m45713b();
    }
}
