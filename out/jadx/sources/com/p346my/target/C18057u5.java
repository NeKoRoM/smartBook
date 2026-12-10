package com.p346my.target;

import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.URI;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.u5 */
/* JADX INFO: loaded from: classes8.dex */
public class C18057u5 {

    /* JADX INFO: renamed from: a */
    public final String f129268a;

    /* JADX INFO: renamed from: b */
    public final WebViewClient f129269b = new b();

    /* JADX INFO: renamed from: c */
    public a f129270c;

    /* JADX INFO: renamed from: d */
    public C18137z5 f129271d;

    /* JADX INFO: renamed from: e */
    public boolean f129272e;

    /* JADX INFO: renamed from: f */
    public boolean f129273f;

    /* JADX INFO: renamed from: com.my.target.u5$a */
    /* JADX INFO: loaded from: classes9.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo117376a(Uri uri);

        /* JADX INFO: renamed from: a */
        void mo117377a(C18057u5 c18057u5, WebView webView);

        /* JADX INFO: renamed from: a */
        void mo117378a(boolean z2);

        /* JADX INFO: renamed from: a */
        boolean mo117379a(float f3, float f4);

        /* JADX INFO: renamed from: a */
        boolean mo117381a(int i3, int i4, int i5, int i6, boolean z2, int i7);

        /* JADX INFO: renamed from: a */
        boolean mo117382a(ConsoleMessage consoleMessage, C18057u5 c18057u5);

        /* JADX INFO: renamed from: a */
        boolean mo117384a(String str);

        /* JADX INFO: renamed from: a */
        boolean mo117385a(String str, JsResult jsResult);

        /* JADX INFO: renamed from: a */
        boolean mo117386a(boolean z2, C18089w5 c18089w5);

        /* JADX INFO: renamed from: b */
        void mo117387b();

        /* JADX INFO: renamed from: b */
        boolean mo117390b(Uri uri);

        /* JADX INFO: renamed from: c */
        void mo117391c();

        /* JADX INFO: renamed from: d */
        void mo117392d();

        /* JADX INFO: renamed from: e */
        boolean mo117393e();
    }

    /* JADX INFO: renamed from: com.my.target.u5$b */
    /* JADX INFO: loaded from: classes6.dex */
    public class b extends AbstractC17792f6 {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C18057u5.this.m118020b();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i3, String str, String str2) {
            AbstractC17864ja.m117087a("MraidBridge: Error - " + str);
            super.onReceivedError(webView, i3, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            C18057u5.this.m118010a(webResourceRequest.getUrl());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            C18057u5.this.m118010a(Uri.parse(str));
            return true;
        }
    }

    /* JADX INFO: renamed from: com.my.target.u5$c */
    public static class c {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:29:0x0058  */
        /* JADX INFO: renamed from: a */
        public static int m118027a(String str) {
            byte b3;
            if (str == null) {
                return 53;
            }
            switch (str) {
                case "center":
                    b3 = 1;
                    break;
                case "top-right":
                    b3 = 6;
                    break;
                case "top-left":
                    b3 = 0;
                    break;
                case "bottom-left":
                    b3 = 2;
                    break;
                case "bottom-right":
                    b3 = 3;
                    break;
                case "bottom-center":
                    b3 = 5;
                    break;
                case "top-center":
                    b3 = 4;
                    break;
                default:
                    b3 = -1;
                    break;
            }
            if (b3 == 0) {
                return 51;
            }
            if (b3 == 1) {
                return 17;
            }
            if (b3 == 2) {
                return 83;
            }
            if (b3 == 3) {
                return 85;
            }
            if (b3 != 4) {
                return b3 != 5 ? 53 : 81;
            }
            return 49;
        }
    }

    /* JADX INFO: renamed from: com.my.target.u5$d */
    /* JADX INFO: loaded from: classes11.dex */
    public class d extends WebChromeClient {
        public d() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            AbstractC17864ja.m117087a("MraidBridge: JS console message - " + consoleMessage.message() + " - at line " + consoleMessage.lineNumber());
            C18057u5 c18057u5 = C18057u5.this;
            a aVar = c18057u5.f129270c;
            return aVar != null ? aVar.mo117382a(consoleMessage, c18057u5) : super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            a aVar = C18057u5.this.f129270c;
            return aVar != null ? aVar.mo117385a(str2, jsResult) : super.onJsAlert(webView, str, str2, jsResult);
        }
    }

    /* JADX INFO: renamed from: com.my.target.u5$e */
    public class e implements C18137z5.a {
        public e() {
        }

        @Override // com.p346my.target.C18137z5.a
        /* JADX INFO: renamed from: a */
        public void mo118028a(boolean z2) {
            a aVar = C18057u5.this.f129270c;
            if (aVar != null) {
                aVar.mo117378a(z2);
            }
        }

        @Override // com.p346my.target.C18137z5.a
        /* JADX INFO: renamed from: b */
        public void mo118029b() {
            a aVar = C18057u5.this.f129270c;
            if (aVar != null) {
                aVar.mo117387b();
            }
        }
    }

    public C18057u5(String str) {
        this.f129268a = str;
    }

    /* JADX INFO: renamed from: b */
    public static C18057u5 m118007b(String str) {
        return new C18057u5(str);
    }

    /* JADX INFO: renamed from: a */
    public final String m118008a(Rect rect) {
        return rect.left + StringUtils.COMMA + rect.top + StringUtils.COMMA + rect.width() + StringUtils.COMMA + rect.height();
    }

    /* JADX INFO: renamed from: a */
    public void m118009a() {
        this.f129271d = null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x009b  */
    /* JADX INFO: renamed from: a */
    public void m118010a(Uri uri) {
        a aVar;
        JSONObject jSONObject;
        String scheme = uri.getScheme();
        String host = uri.getHost();
        if ("mytarget".equals(scheme)) {
            if ("onloadmraidjs".equals(host)) {
                AbstractC17864ja.m117087a("MraidBridge: JS call onLoad");
            }
            AbstractC17864ja.m117087a("MraidBridge: Got mytarget scheme - " + uri);
            return;
        }
        if (!CampaignEx.JSON_KEY_MRAID.equals(scheme)) {
            try {
                new URI(uri.toString());
                C18137z5 c18137z5 = this.f129271d;
                if (c18137z5 == null || !c18137z5.m118403g() || (aVar = this.f129270c) == null) {
                    return;
                }
                aVar.mo117376a(uri);
                return;
            } catch (Throwable unused) {
                AbstractC17864ja.m117087a("MraidBridge: Invalid MRAID URL - " + uri);
                m118015a("", "Mraid command sent an invalid URL");
                return;
            }
        }
        if (host.contains(StringUtils.COMMA)) {
            host = host.substring(0, host.indexOf(StringUtils.COMMA)).trim();
        }
        AbstractC17864ja.m117087a("MraidBridge: Got mraid command - " + uri);
        String string = uri.toString();
        C18073v5 c18073v5 = new C18073v5(host, this.f129268a);
        m118021c(c18073v5.toString());
        int iIndexOf = string.indexOf("{");
        int iLastIndexOf = string.lastIndexOf("}") + 1;
        if (iIndexOf < 0 || iLastIndexOf <= 0 || iIndexOf >= iLastIndexOf) {
            jSONObject = null;
        } else {
            try {
                if (iLastIndexOf <= string.length()) {
                    jSONObject = new JSONObject(string.substring(iIndexOf, iLastIndexOf));
                } else {
                    jSONObject = null;
                }
            } catch (Throwable th) {
                m118015a(c18073v5.toString(), th.getMessage());
                return;
            }
        }
        m118018a(c18073v5, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m118011a(a aVar) {
        this.f129270c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m118012a(C18121y5 c18121y5) {
        m118014a("mraidbridge.setScreenSize(" + m118019b(c18121y5.m118330d()) + ");window.mraidbridge.setMaxSize(" + m118019b(c18121y5.m118328c()) + ");window.mraidbridge.setCurrentPosition(" + m118008a(c18121y5.m118323a()) + ");window.mraidbridge.setDefaultPosition(" + m118008a(c18121y5.m118326b()) + ")");
        StringBuilder sb = new StringBuilder();
        sb.append("mraidbridge.fireSizeChangeEvent(");
        sb.append(m118019b(c18121y5.m118323a()));
        sb.append(")");
        m118014a(sb.toString());
    }

    /* JADX INFO: renamed from: a */
    public void m118013a(C18137z5 c18137z5) {
        this.f129271d = c18137z5;
        WebSettings settings = c18137z5.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
            if ("interstitial".equals(this.f129268a)) {
                settings.setMediaPlaybackRequiresUserGesture(false);
            }
        }
        this.f129271d.setScrollContainer(false);
        this.f129271d.setVerticalScrollBarEnabled(false);
        this.f129271d.setHorizontalScrollBarEnabled(false);
        this.f129271d.setWebViewClient(this.f129269b);
        this.f129271d.setWebChromeClient(new d());
        this.f129271d.setVisibilityChangedListener(new e());
    }

    /* JADX INFO: renamed from: a */
    public final void m118014a(String str) {
        if (this.f129271d == null) {
            AbstractC17864ja.m117087a("MraidBridge: Attempted to inject Javascript into MRAID WebView while was not attached - \n\t" + str);
            return;
        }
        String str2 = "javascript:window." + str + Word.TAGS_SPLITTER;
        AbstractC17864ja.m117087a("MraidBridge: Injecting Javascript into MRAID WebView " + hashCode() + " - " + str2);
        this.f129271d.m116897a(str2);
    }

    /* JADX INFO: renamed from: a */
    public void m118015a(String str, String str2) {
        m118014a("mraidbridge.fireErrorEvent(" + JSONObject.quote(str2) + ", " + JSONObject.quote(str) + ")");
    }

    /* JADX INFO: renamed from: a */
    public void m118016a(ArrayList arrayList) {
        m118014a("mraidbridge.setSupports(" + TextUtils.join(StringUtils.COMMA, arrayList) + ")");
    }

    /* JADX INFO: renamed from: a */
    public void m118017a(boolean z2) {
        if (z2 != this.f129273f) {
            m118014a("mraidbridge.setIsViewable(" + z2 + ")");
        }
        this.f129273f = z2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public boolean m118018a(C18073v5 c18073v5, JSONObject jSONObject) throws JSONException {
        C18137z5 c18137z5;
        String string = c18073v5.toString();
        if (c18073v5.f129321a && (c18137z5 = this.f129271d) != null && !c18137z5.m118403g()) {
            m118015a(string, "Cannot execute this command unless the user clicks");
            return false;
        }
        if (this.f129270c == null) {
            m118015a(string, "Invalid state to execute this command");
            return false;
        }
        if (this.f129271d == null) {
            m118015a(string, "The current WebView is being destroyed");
            return false;
        }
        string.hashCode();
        byte b3 = -1;
        switch (string.hashCode()) {
            case -1910759310:
                if (string.equals("vpaidInit")) {
                    b3 = 0;
                }
                break;
            case -1886160473:
                if (string.equals("playVideo")) {
                    b3 = 1;
                }
                break;
            case -1289167206:
                if (string.equals("expand")) {
                    b3 = 2;
                }
                break;
            case -934437708:
                if (string.equals("resize")) {
                    b3 = 3;
                }
                break;
            case -733616544:
                if (string.equals("createCalendarEvent")) {
                    b3 = 4;
                }
                break;
            case 0:
                if (string.equals("")) {
                    b3 = 5;
                }
                break;
            case 3417674:
                if (string.equals("open")) {
                    b3 = 6;
                }
                break;
            case 94756344:
                if (string.equals(CampaignEx.JSON_NATIVE_VIDEO_CLOSE)) {
                    b3 = 7;
                }
                break;
            case 133423073:
                if (string.equals("setOrientationProperties")) {
                    b3 = 8;
                }
                break;
            case 459238621:
                if (string.equals("storePicture")) {
                    b3 = 9;
                }
                break;
            case 624734601:
                if (string.equals("setResizeProperties")) {
                    b3 = 10;
                }
                break;
            case 892543864:
                if (string.equals("vpaidEvent")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1797992422:
                if (string.equals("playheadEvent")) {
                    b3 = Ascii.f52482FF;
                }
                break;
        }
        switch (b3) {
            case 0:
                this.f129270c.mo117392d();
                return true;
            case 1:
                AbstractC17864ja.m117087a("MraidBridge: playVideo is currently unsupported");
                return false;
            case 2:
                return this.f129270c.mo117390b(jSONObject != null ? Uri.parse(jSONObject.getString("url")) : null);
            case 3:
                return this.f129270c.mo117393e();
            case 4:
                AbstractC17864ja.m117087a("MraidBridge: createCalendarEvent is currently unsupported");
                return false;
            case 5:
                m118015a(string, "Unspecified MRAID Javascript command");
                return false;
            case 6:
                if (jSONObject == null) {
                    m118015a(string, "open params cannot be null");
                    return false;
                }
                this.f129270c.mo117376a(Uri.parse(jSONObject.getString("url")));
                return true;
            case 7:
                this.f129270c.mo117391c();
                return true;
            case 8:
                if (jSONObject == null) {
                    m118015a(string, "setOrientationProperties params cannot be null");
                    return false;
                }
                boolean z2 = jSONObject.getBoolean("allowOrientationChange");
                String string2 = jSONObject.getString("forceOrientation");
                C18089w5 c18089w5M118157a = C18089w5.m118157a(string2);
                if (c18089w5M118157a != null) {
                    return this.f129270c.mo117386a(z2, c18089w5M118157a);
                }
                m118015a(string, "wrong orientation " + string2);
                return false;
            case 9:
                AbstractC17864ja.m117087a("MraidBridge: storePicture is currently unsupported");
                return false;
            case 10:
                if (jSONObject != null) {
                    return this.f129270c.mo117381a(jSONObject.getInt("width"), jSONObject.getInt("height"), jSONObject.getInt("offsetX"), jSONObject.getInt("offsetY"), jSONObject.optBoolean("allowOffscreen", false), c.m118027a(jSONObject.optString("customClosePosition")));
                }
                m118015a(string, "setResizeProperties params cannot be null");
                return false;
            case 11:
                if (jSONObject != null) {
                    return this.f129270c.mo117384a(jSONObject.getString(NotificationCompat.CATEGORY_EVENT));
                }
                m118015a(string, "vpaidEvent params cannot be null");
                return false;
            case 12:
                if (jSONObject != null) {
                    return this.f129270c.mo117379a((float) jSONObject.getDouble("remain"), (float) jSONObject.getDouble(IronSourceConstants.EVENTS_DURATION));
                }
                m118015a(string, "playheadEvent params cannot be null");
                return false;
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m118019b(Rect rect) {
        return rect.width() + StringUtils.COMMA + rect.height();
    }

    /* JADX INFO: renamed from: b */
    public final void m118020b() {
        if (this.f129272e) {
            return;
        }
        this.f129272e = true;
        a aVar = this.f129270c;
        if (aVar != null) {
            aVar.mo117377a(this, this.f129271d.getWebView());
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m118021c(String str) {
        m118014a("mraidbridge.nativeComplete(" + JSONObject.quote(str) + ")");
    }

    /* JADX INFO: renamed from: c */
    public boolean m118022c() {
        C18137z5 c18137z5 = this.f129271d;
        return c18137z5 != null && c18137z5.m118404h();
    }

    /* JADX INFO: renamed from: d */
    public void m118023d() {
        m118014a("mraidbridge.fireReadyEvent()");
    }

    /* JADX INFO: renamed from: d */
    public void m118024d(String str) {
        m118014a("mraidbridge.setPlacementType(" + JSONObject.quote(str) + ")");
    }

    /* JADX INFO: renamed from: e */
    public void m118025e(String str) {
        m118014a("mraidbridge.setState(" + JSONObject.quote(str) + ")");
    }

    /* JADX INFO: renamed from: f */
    public void m118026f(String str) {
        C18137z5 c18137z5 = this.f129271d;
        if (c18137z5 == null) {
            AbstractC17864ja.m117087a("MraidBridge: MRAID bridge called setContentHtml before WebView was attached");
        } else {
            this.f129272e = false;
            c18137z5.m116898a("https://ad.mail.ru/", str, "text/html", C16907C.UTF8_NAME, null);
        }
    }
}
