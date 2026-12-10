package com.google.android.exoplayer2.p198ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
final class WebViewSubtitleOutput extends FrameLayout implements SubtitleView.Output {

    /* JADX INFO: renamed from: b */
    private final CanvasSubtitleOutput f79933b;

    /* JADX INFO: renamed from: c */
    private final WebView f79934c;

    /* JADX INFO: renamed from: d */
    private List f79935d;

    /* JADX INFO: renamed from: f */
    private CaptionStyleCompat f79936f;

    /* JADX INFO: renamed from: g */
    private float f79937g;

    /* JADX INFO: renamed from: h */
    private int f79938h;

    /* JADX INFO: renamed from: i */
    private float f79939i;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.WebViewSubtitleOutput$2 */
    /* JADX INFO: loaded from: classes7.dex */
    static /* synthetic */ class C101792 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f79941a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f79941a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f79941a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f79941a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public WebViewSubtitleOutput(Context context) {
        this(context, null);
    }

    public WebViewSubtitleOutput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f79935d = Collections.emptyList();
        this.f79936f = CaptionStyleCompat.f79506g;
        this.f79937g = 0.0533f;
        this.f79938h = 0;
        this.f79939i = 0.08f;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context, attributeSet);
        this.f79933b = canvasSubtitleOutput;
        WebView webView = new WebView(context, attributeSet) { // from class: com.google.android.exoplayer2.ui.WebViewSubtitleOutput.1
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
        };
        this.f79934c = webView;
        webView.setBackgroundColor(0);
        addView(canvasSubtitleOutput);
        addView(webView);
    }

    /* JADX INFO: renamed from: b */
    private static int m73196b(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? 0 : -100;
        }
        return -50;
    }

    /* JADX INFO: renamed from: c */
    private static String m73197c(Layout.Alignment alignment) {
        if (alignment == null) {
            return TtmlNode.CENTER;
        }
        int i3 = C101792.f79941a[alignment.ordinal()];
        if (i3 != 1) {
            return i3 != 2 ? TtmlNode.CENTER : TtmlNode.END;
        }
        return "start";
    }

    /* JADX INFO: renamed from: d */
    private static String m73198d(CaptionStyleCompat captionStyleCompat) {
        int i3 = captionStyleCompat.f79510d;
        if (i3 == 1) {
            return Util.m73963D("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", HtmlUtils.m72895b(captionStyleCompat.f79511e));
        }
        if (i3 == 2) {
            return Util.m73963D("0.1em 0.12em 0.15em %s", HtmlUtils.m72895b(captionStyleCompat.f79511e));
        }
        if (i3 != 3) {
            return i3 != 4 ? "unset" : Util.m73963D("-0.05em -0.05em 0.15em %s", HtmlUtils.m72895b(captionStyleCompat.f79511e));
        }
        return Util.m73963D("0.06em 0.08em 0.15em %s", HtmlUtils.m72895b(captionStyleCompat.f79511e));
    }

    /* JADX INFO: renamed from: e */
    private String m73199e(int i3, float f3) {
        float fM73183h = SubtitleViewUtils.m73183h(i3, f3, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return fM73183h == -3.4028235E38f ? "unset" : Util.m73963D("%.2fpx", Float.valueOf(fM73183h / getContext().getResources().getDisplayMetrics().density));
    }

    /* JADX INFO: renamed from: f */
    private static String m73200f(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? "horizontal-tb" : "vertical-lr";
        }
        return "vertical-rl";
    }

    /* JADX INFO: renamed from: h */
    private static String m73201h(Cue cue) {
        float f3 = cue.f78783s;
        if (f3 == 0.0f) {
            return "";
        }
        int i3 = cue.f78782r;
        return Util.m73963D("%s(%.2fdeg)", (i3 == 2 || i3 == 1) ? "skewY" : "skewX", Float.valueOf(f3));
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
    /* JADX INFO: renamed from: i */
    private void m73202i() {
        String strM73963D;
        int iM73196b;
        boolean z2;
        float f3;
        String strM73963D2;
        int i3;
        int i4;
        int i5;
        String str;
        String str2;
        int i6;
        String str3;
        String str4;
        int i7;
        SpannedToHtmlConverter.HtmlAndCss htmlAndCssM72984a;
        Iterator it;
        SpannedToHtmlConverter.HtmlAndCss htmlAndCss;
        Layout.Alignment alignment;
        String str5;
        boolean z3;
        WebViewSubtitleOutput webViewSubtitleOutput = this;
        StringBuilder sb = new StringBuilder();
        float f4 = 1.2f;
        char c3 = 0;
        int i8 = 1;
        sb.append(Util.m73963D("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", HtmlUtils.m72895b(webViewSubtitleOutput.f79936f.f79507a), webViewSubtitleOutput.m73199e(webViewSubtitleOutput.f79938h, webViewSubtitleOutput.f79937g), Float.valueOf(1.2f), m73198d(webViewSubtitleOutput.f79936f)));
        HashMap map = new HashMap();
        map.put(HtmlUtils.m72894a("default_bg"), Util.m73963D("background-color:%s;", HtmlUtils.m72895b(webViewSubtitleOutput.f79936f.f79508b)));
        int i9 = 0;
        while (i9 < webViewSubtitleOutput.f79935d.size()) {
            Cue cue = (Cue) webViewSubtitleOutput.f79935d.get(i9);
            float f5 = cue.f78774j;
            float f6 = f5 != -3.4028235E38f ? f5 * 100.0f : 50.0f;
            int iM73196b2 = m73196b(cue.f78775k);
            float f7 = cue.f78771g;
            if (f7 == -3.4028235E38f) {
                Object[] objArr = new Object[i8];
                objArr[c3] = Float.valueOf((1.0f - webViewSubtitleOutput.f79939i) * 100.0f);
                strM73963D = Util.m73963D("%.2f%%", objArr);
                iM73196b = -100;
            } else if (cue.f78772h != i8) {
                Float fValueOf = Float.valueOf(f7 * 100.0f);
                Object[] objArr2 = new Object[i8];
                objArr2[c3] = fValueOf;
                strM73963D = Util.m73963D("%.2f%%", objArr2);
                iM73196b = cue.f78782r == i8 ? -m73196b(cue.f78773i) : m73196b(cue.f78773i);
            } else {
                if (f7 >= 0.0f) {
                    Float fValueOf2 = Float.valueOf(f7 * f4);
                    Object[] objArr3 = new Object[i8];
                    objArr3[c3] = fValueOf2;
                    strM73963D = Util.m73963D("%.2fem", objArr3);
                    iM73196b = 0;
                } else {
                    Float fValueOf3 = Float.valueOf(((-f7) - 1.0f) * f4);
                    Object[] objArr4 = new Object[i8];
                    objArr4[c3] = fValueOf3;
                    strM73963D = Util.m73963D("%.2fem", objArr4);
                    iM73196b = 0;
                    z2 = true;
                }
                f3 = cue.f78776l;
                if (f3 != -3.4028235E38f) {
                    Object[] objArr5 = new Object[i8];
                    objArr5[c3] = Float.valueOf(f3 * 100.0f);
                    strM73963D2 = Util.m73963D("%.2f%%", objArr5);
                } else {
                    strM73963D2 = "fit-content";
                }
                String strM73197c = m73197c(cue.f78768c);
                String strM73200f = m73200f(cue.f78782r);
                String strM73199e = webViewSubtitleOutput.m73199e(cue.f78780p, cue.f78781q);
                if (cue.f78778n) {
                    i3 = cue.f78779o;
                } else {
                    i3 = webViewSubtitleOutput.f79936f.f79509c;
                }
                String strM72895b = HtmlUtils.m72895b(i3);
                i4 = iM73196b;
                i5 = cue.f78782r;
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
                    i4 = iM73196b2;
                } else {
                    str4 = "width";
                    i7 = iM73196b2;
                }
                htmlAndCssM72984a = SpannedToHtmlConverter.m72984a(cue.f78767b, getContext().getResources().getDisplayMetrics().density);
                it = map.keySet().iterator();
                while (it.hasNext()) {
                    Iterator it2 = it;
                    String str6 = (String) it.next();
                    SpannedToHtmlConverter.HtmlAndCss htmlAndCss2 = htmlAndCssM72984a;
                    str5 = (String) map.put(str6, (String) map.get(str6));
                    if (str5 != null || str5.equals(map.get(str6))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    Assertions.m73588g(z3);
                    it = it2;
                    htmlAndCssM72984a = htmlAndCss2;
                }
                htmlAndCss = htmlAndCssM72984a;
                HashMap map2 = map;
                sb.append(Util.m73963D("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i9), str2, Float.valueOf(f6), str3, strM73963D, str4, strM73963D2, strM73197c, strM73200f, strM73199e, strM72895b, Integer.valueOf(i7), Integer.valueOf(i4), m73201h(cue)));
                sb.append(Util.m73963D("<span class='%s'>", "default_bg"));
                alignment = cue.f78769d;
                if (alignment != null) {
                    sb.append(Util.m73963D("<span style='display:inline-block; text-align:%s;'>", m73197c(alignment)));
                    sb.append(htmlAndCss.f79704a);
                    sb.append("</span>");
                } else {
                    sb.append(htmlAndCss.f79704a);
                }
                sb.append("</span>");
                sb.append("</div>");
                i8 = 1;
                i9++;
                f4 = 1.2f;
                c3 = 0;
                webViewSubtitleOutput = this;
                map = map2;
            }
            z2 = false;
            f3 = cue.f78776l;
            if (f3 != -3.4028235E38f) {
                Object[] objArr6 = new Object[i8];
                objArr6[c3] = Float.valueOf(f3 * 100.0f);
                strM73963D2 = Util.m73963D("%.2f%%", objArr6);
            } else {
                strM73963D2 = "fit-content";
            }
            String strM73197c2 = m73197c(cue.f78768c);
            String strM73200f2 = m73200f(cue.f78782r);
            String strM73199e2 = webViewSubtitleOutput.m73199e(cue.f78780p, cue.f78781q);
            if (cue.f78778n) {
                i3 = cue.f78779o;
            } else {
                i3 = webViewSubtitleOutput.f79936f.f79509c;
            }
            String strM72895b2 = HtmlUtils.m72895b(i3);
            i4 = iM73196b;
            i5 = cue.f78782r;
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
                i4 = iM73196b2;
            } else {
                str4 = "height";
                i7 = i4;
                i4 = iM73196b2;
            }
            htmlAndCssM72984a = SpannedToHtmlConverter.m72984a(cue.f78767b, getContext().getResources().getDisplayMetrics().density);
            it = map.keySet().iterator();
            while (it.hasNext()) {
                Iterator it3 = it;
                String str7 = (String) it.next();
                SpannedToHtmlConverter.HtmlAndCss htmlAndCss3 = htmlAndCssM72984a;
                str5 = (String) map.put(str7, (String) map.get(str7));
                if (str5 != null) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                Assertions.m73588g(z3);
                it = it3;
                htmlAndCssM72984a = htmlAndCss3;
            }
            htmlAndCss = htmlAndCssM72984a;
            HashMap map3 = map;
            sb.append(Util.m73963D("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i9), str2, Float.valueOf(f6), str3, strM73963D, str4, strM73963D2, strM73197c2, strM73200f2, strM73199e2, strM72895b2, Integer.valueOf(i7), Integer.valueOf(i4), m73201h(cue)));
            sb.append(Util.m73963D("<span class='%s'>", "default_bg"));
            alignment = cue.f78769d;
            if (alignment != null) {
                sb.append(Util.m73963D("<span style='display:inline-block; text-align:%s;'>", m73197c(alignment)));
                sb.append(htmlAndCss.f79704a);
                sb.append("</span>");
            } else {
                sb.append(htmlAndCss.f79704a);
            }
            sb.append("</span>");
            sb.append("</div>");
            i8 = 1;
            i9++;
            f4 = 1.2f;
            c3 = 0;
            webViewSubtitleOutput = this;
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
        this.f79934c.loadData(Base64.encodeToString(sb.toString().getBytes(Charsets.f85968c), 1), "text/html", "base64");
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.Output
    /* JADX INFO: renamed from: a */
    public void mo72862a(List list, CaptionStyleCompat captionStyleCompat, float f3, int i3, float f4) {
        this.f79936f = captionStyleCompat;
        this.f79937g = f3;
        this.f79938h = i3;
        this.f79939i = f4;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            Cue cue = (Cue) list.get(i4);
            if (cue.f78770f != null) {
                arrayList.add(cue);
            } else {
                arrayList2.add(cue);
            }
        }
        if (!this.f79935d.isEmpty() || !arrayList2.isEmpty()) {
            this.f79935d = arrayList2;
            m73202i();
        }
        this.f79933b.mo72862a(arrayList, captionStyleCompat, f3, i3, f4);
        invalidate();
    }

    /* JADX INFO: renamed from: g */
    public void m73203g() {
        this.f79934c.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        if (!z2 || this.f79935d.isEmpty()) {
            return;
        }
        m73202i();
    }
}
