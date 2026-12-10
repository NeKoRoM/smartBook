package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hg */
/* JADX INFO: loaded from: classes9.dex */
public class C13192hg extends WebChromeClient implements C13017au.c, InterfaceC13060cj {

    /* JADX INFO: renamed from: ﮐ */
    private static int f98382 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static int f98383;

    /* JADX INFO: renamed from: ﻛ */
    private static char[] f98384;

    /* JADX INFO: renamed from: ﾇ */
    private static long f98385;

    /* JADX INFO: renamed from: ｋ */
    private WebChromeClient f98386;

    /* JADX INFO: renamed from: ﾒ */
    private WebChromeClient f98387;

    static {
        char[] cArr = new char[IronSourceConstants.RV_API_SHOW_CALLED];
        ByteBuffer.wrap("N7Á\u0087Q\u0006à¥p\u0000\u0083\u0098\u0013\u0003¢\u00832\u0015E±Õ\u0018d\u009fô\u001d\u0007\u0094\u0097\b&º¶%É¡Y+è´x)\u008b¾\u001b#ª¼\u0000E\u008fð\u001fv®é>zÍª]eìà|0\u000bÿ\u009b@*ôºTIóÙohêøE\u0087Ì\u0017A¦Ô6\bÅÅUBäþtB\u0003Ý\u0093S\"Ä²]AÉÑO`ýð(\u007f£\u000f*\u009e¡.-½®\u001f\u0081\u00904\u0000²±-!¾ÒnB¡ó$cô\u0014;\u0084\u008450¥\u0090V7Æ«w.ç\u0081\u0098\b\b\u0085¹\u0010)ÌÚ\u0001J\u0086û8k\u0091\u001c\u0015\u008c\u0095=\u001b\u00ad\u008a^\u001bÎ\u009c\u007f.ïí`r\u0010ì\u0081g²\u0005=°\u00ad6\u001c©\u008c:\u007fêï%^ Îp¹¿)\u0000\u0098´\b\u0014û³k/ÚªJ\u00055\u008c¥\u0001\u0014\u0094\u0084Hw\u0085ç\u0002V¼Æ\u0015±\u0091!\u0011\u0090\u009f\u0000\u000eó\u009fc\u0018Ò·BcÍí½j\u0000E\u008fð\u001fv®é>zÍª]eìà|0\u000bÿ\u009b@*ôºTIóÙohêøE\u0087Ì\u0017A¦Ô6\bÅÅUBäütU\u0003Ñ\u0093Q\"ß²NAßÑX`êð/\u007f·\u000f'\u009e®.\u0001½©M#Ü l\u0005û \u008b8\u0000E\u008fð\u001fv®é>zÍª]eìà|0\u000bÿ\u009b@*ôºTIóÙohêøE\u0087Ì\u0017A¦Ô6\bÅÅUBäýtX\u0003Ý\u0093C\"õ²MAÉÑH`Ñð-\u007f\u0094\u000f-\u009e£.?\u0000E\u008fð\u001fv®é>zÍª]eìà|0\u000bÿ\u009b@*ôºTIóÙohêøE\u0087Ì\u0017A¦Ô6\bÅÅUBäætY\u0003Ö\u0093Q\"õ²MAÉÑH`Ñð-\u007f\u0094\u000f-\u009e£.? ð/E¿Ã\u000e\\\u009eÏm\u001fýÐLUÜ\u0085«J;õ\u008aA\u001aáéFyÚÈ_Xð'y·ô\u0006a\u0096½epõ÷DXÔ÷£b3à\u0082w\u0012èáXqàÀeP\u0091ß\u0018¯\u0086\u0000E\u008fð\u001fv®é>zÍª]eìà|0\u000bÿ\u009b@*ôºTIóÙohêøE\u0087Ì\u0017A¦Ô6\bÅÅUBäütU\u0003Ã\u0093A\"Ó²KAÎÑz`Ñð#\u007f·\u000f7\u0000E\u008fð\u001fv®é>zÍª]eìà|0\u000bÿ\u009b@*ôºTIóÙohêøE\u0087Ì\u0017A¦Ô6\bÅÅUBäít\\\u0003Ý\u0093G\"Ó²oAÓÑR`Úð/\u007fµ!¥®\u0010>\u0096\u008f\t\u001f\u009aìJ|\u0085Í\u0000]Ð*\u001fº \u000b\u0014\u009b´h\u0013ø\u008fI\nÙ¥¦,6¡\u00874\u0017èä%t¢Å\u0004U£\"\u0013²¸\u00033\u0093ª`.\u0000E\u008fð\u001fv®é>zÍª]eìà|0\u000bÿ\u009b@*ôºTIóÙohêøE\u0087Ì\u0017A¦Ô6\bÅÅUBäätC\u0003ñ\u0093[\"Ø²^AÓÑN`Ó\u0000E\u008fð\u001fv®é>zÍª]eìà|0\u000bÿ\u009b@*ôºTIóÙohêøE\u0087Ì\u0017A¦Ô6\bÅÅUBäätC\u0003â\u0093F\"Ù²UAÊÑH\u0000E\u008fð\u001fv®é>zÍª]eìà|0\u000bÿ\u009b@*ôºTIóÙohêøE\u0087Ì\u0017A¦Ô6\bÅÅUBäätC\u0003ð\u0093Q\"Ð²WAÈÑY`ëð.\u007f®\u000f+\u009e§.,|\u0002ó·c1Ò®B=±í!\"\u0090§\u0000ww¸ç\u0007V³Æ\u00135´¥(\u0014\u00ad\u0084\u0002û\u008bk\u0006Ú\u0093JO¹\u0082)\u0005\u0098¬\b\u000f\u007f\u0096ï\u0016^\u0094Î\u001b=\u0098\u00ad\u001f\u001c½\u008cf\u0003ñsbâãRnÁþ1n Ø\u0010b\u0087ú÷gfðFßÉjYìèsxà\u008b0\u001bÿªz:ªMeÝÚlnüÎ\u000fi\u009fõ.p¾ßÁVQÛàNp\u0092\u0083_\u0013Ø¢s2ÏEGÕÂdCôÁ\u0007A\u0097Ò&M¶µ96I\u008eØ9h û=\u000b¿\u009a'*¹½!Í¡\\\"ì±\u007f\u0013\u008f®\u001e+®\u008d1(A\u008cÐ\u0013`\u009fó\u0000\u0003\u0082\u001cd\u0093Ñ\u0003W²È\"[Ñ\u008bADðÁ`\u0011\u0017Þ\u0087a6Õ¦uUÒÅNtËäd\u009bí\u000b`ºõ*)ÙäIcøÈht\u001fü\u008fy>ø®z]úÍi|öì\u000ec\u008d\u00135\u0082\u00822\u001b¡\u0086Q\u0004À\u009cp\u0002ç\u009a\u0097\u001a\u0006\u0099¶\n%³Õ\u0014D\u009bô$k\u0093\u001b7\u008a¨:$©»Y9_³Ð\u0006@\u0080ñ\u001fa\u008c\u0092\\\u0002\u0093³\u0016#ÆT\tÄ¶u\u0002å¢\u0016\u0005\u0086\u00997\u001c§³Ø:H·ù\"iþ\u009a3\n´»\b+£\\6Ì¯})í½\u001e?\u008e£?'¯Ø fP×ÁAqËâY\u0012É\u0083L\u0000E\u008fð\u001fv®é>zÍª]eìà|0\u000bñ\u009bu*úºtIóÙrhùø\u0000\u0087Í\u0017V¦Ï6OÅÃUBä\u008et_\u0003Ü\u0093d\"Ó²JA×ÑU`Íð3\u007f«\u000f+\u009e¨.\u001a½¯M=Ü»l5û¡\u008b \u0000E\u008fð\u001fv®é>zÍª]eìà|0\u000bÿ\u009b@*ôºTIóÙohêøE\u0087Ì\u0017A¦Ô6\bÅÅUBäþtU\u0003À\u0093Y\"ß²KAÉÑU`Ñð.\u007f\u0090\u000f!\u009e·.=½¯M?Üºl\u0013û³\u008b:\u001aµª=9¶É9Xº~*ñ\u009fa\u0019Ð\u0086@\u0015³Å#\n\u0092\u008f\u0002_u\u009eå\u001aT\u0095Ä\u001b7\u009c§\u001d\u0016\u0096\u0086où¢i9Ø H »¬+-\u009aá\n0}³í\u000b\\¼Ì%?¸¯:\u001e¢\u008e\\\u0001ÄqDàÇPuÃÀ3R¢Ô\u0012Z\u0085ÎõOdúÔVGÛ·P&Ô\u0096c\tèyo\u0000E\u008fð\u001fv®é>zÍª]eìà|0\u000bÿ\u009b@*ôºTIóÙohêøE\u0087Ì\u0017A¦Ô6\bÅÅUBäätC\u0003æ\u0093]\"Û²]AÕÑI`ÊX\u0014×¡G'ö¸f+\u0095û\u00054´±$aS®Ã\u0011r¥â\u0005\u0011¢\u0081>0» \u0014ß\u009dO\u0010þ\u0085nY\u009d\u0094\r\u0013¼¼,\u000e[\u008dË\u0016z\u0088ê\u0005\u0019\u008e\u0089 8\u008a¨b'àWtÆðv|wýøHhÎÙQIÂº\u0012*Ý\u009bX\u000b\u0088|Gìø]LÍì>K®×\u001fR\u008fýðt`ùÑlA°²u\"ñ\u0093b\u0003ÌtoäêUoÅõ6n¦ð\u0017P\u0087\u0091\b\u001ex\u0099é\u0011Y Ê\u001d:\u0087«\u0002\u001b\u008d\u008c\u0018T\u001aÛ¯K)ú¶j%\u0099õ\t:¸¿(o_ Ï\u001f~«î\u000b\u001d¬\u008d0<µ¬\u001aÓ\u0093C\u001eò\u008bbW\u0091\u0092\u0001\u0016°\u0085 9W\u0084Ç\u000fv\u008cæ\b\u0015©\u0085\f4\u0080¤{+ô[uÊþzGéç\u0019|\u0088ö8}¯èßxNúþQmì\u009df\fö\u0000E\u008fð\u001fv®é>zÍª]eìà|0\u000bÿ\u009b@*ôºTIóÙohêøE\u0087Ì\u0017A¦Ô6\bÅÍUIäÚtf\u0003Û\u0093G\"ß²LAßÑX`öð)\u007f±\u000f0\u009e©.:½³f\u0081é4y²È-X¾«n;¡\u008a$\u001aôm;ý\u0084L0Ü\u0090/7¿«\u000e.\u009e\u0081á\bq\u0085À\u0010PÌ£\u00013\u0086\u00829\u0012\u009ce\u0019õ\u0087D4Ô\u0095'\u0012·\u009d\u00069\u0096ì\u0019iiïøqHéÛ|¼\u00043\u0084£\u0013\u0012²\u0082\u0019q\u0088á\u001fP\u009dÀ\u0016·\u0095' \u0096\u0090\u0006\u0019õºe\u0017Ô\u008fD,;¬«\"\u001a\u0086\u008a'y é*X£È'\u0000g\u008fç\u001fp®Ò>jÍÝ]iìì|S\u000bú\u009bf*ùºuIÿÙ_hòøI\u0087Ç\u0017J¦Ò".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, IronSourceConstants.RV_API_SHOW_CALLED);
        f98384 = cArr;
        f98385 = -209147140591022206L;
    }

    public C13192hg(WebChromeClient webChromeClient, WebChromeClient webChromeClient2) {
        this.f98386 = webChromeClient;
        this.f98387 = webChromeClient2;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92656(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f98384[i4 + i5]) ^ (((long) i5) * f98385)) ^ ((long) c3));
                        C13077d.f97764 = i5 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻛ */
    private Object m92657() {
        int i3 = f98383 + 121;
        f98382 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f98387;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private WebChromeClient m92658() {
        int i3 = (f98382 + 51) % 128;
        f98383 = i3;
        WebChromeClient webChromeClient = this.f98386;
        f98382 = (i3 + 73) % 128;
        return webChromeClient;
    }

    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        f98383 = (f98382 + 25) % 128;
        try {
            this.f98387.getDefaultVideoPoster();
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) (20064 - View.resolveSizeAndState(0, 0, 0)), 24 - KeyEvent.getDeadChar(0, 0), (-1) - TextUtils.indexOf((CharSequence) "", '0', 0)).intern(), m92656((char) (ExpandableListView.getPackedPositionType(0L) + 30648), TextUtils.getCapsMode("", 0, 0) + 42, KeyEvent.keyCodeFromString("") + 889).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            return super.getDefaultVideoPoster();
        }
        f98383 = (f98382 + 69) % 128;
        return webChromeClient.getDefaultVideoPoster();
    }

    @Override // android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        int i3 = f98383 + InterfaceC13347c3.d.b.f99518i;
        f98382 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                this.f98387.getVideoLoadingProgressView();
                int i4 = 82 / 0;
            } else {
                this.f98387.getVideoLoadingProgressView();
            }
            f98383 = (f98382 + 75) % 128;
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) (Color.blue(0) + 20064), ExpandableListView.getPackedPositionChild(0L) + 25, Color.alpha(0)).intern(), m92656((char) (21598 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 48 - (Process.myPid() >> 22), Color.argb(0, 0, 0, 0) + 931).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            return super.getVideoLoadingProgressView();
        }
        int i5 = f98382 + 33;
        f98383 = i5 % 128;
        if (i5 % 2 == 0) {
            return webChromeClient.getVideoLoadingProgressView();
        }
        webChromeClient.getVideoLoadingProgressView();
        throw null;
    }

    @Override // android.webkit.WebChromeClient
    public void getVisitedHistory(ValueCallback<String[]> valueCallback) {
        try {
            this.f98387.getVisitedHistory(valueCallback);
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) (20065 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 23, TextUtils.indexOf((CharSequence) "", '0') + 1).intern(), m92656((char) ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getJumpTapTimeout() >> 16) + 38, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 978).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            super.getVisitedHistory(valueCallback);
            return;
        }
        f98383 = (f98382 + 77) % 128;
        webChromeClient.getVisitedHistory(valueCallback);
        f98383 = (f98382 + 65) % 128;
    }

    @Override // android.webkit.WebChromeClient
    public void onCloseWindow(WebView webView) {
        int i3 = f98383 + 73;
        f98382 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                this.f98387.onCloseWindow(webView);
                throw null;
            }
            this.f98387.onCloseWindow(webView);
            WebChromeClient webChromeClient = this.f98386;
            if (webChromeClient != null) {
                webChromeClient.onCloseWindow(webView);
            } else {
                super.onCloseWindow(webView);
                f98383 = (f98382 + 19) % 128;
            }
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 20064), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 24, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), m92656((char) KeyEvent.getDeadChar(0, 0), Color.rgb(0, 0, 0) + 16777250, 320 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), th, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public void onConsoleMessage(String str, int i3, String str2) {
        f98383 = (f98382 + 67) % 128;
        try {
            this.f98387.onConsoleMessage(str, i3, str2);
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 20063), 24 - KeyEvent.getDeadChar(0, 0), TextUtils.getTrimmedLength("")).intern(), m92656((char) (22609 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), 37 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 852 - View.resolveSize(0, 0)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient != null) {
            int i4 = f98383 + 97;
            f98382 = i4 % 128;
            if (i4 % 2 != 0) {
                webChromeClient.onConsoleMessage(str, i3, str2);
                return;
            } else {
                webChromeClient.onConsoleMessage(str, i3, str2);
                throw null;
            }
        }
        super.onConsoleMessage(str, i3, str2);
        int i5 = f98383 + 67;
        f98382 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        int i3 = f98383 + 125;
        f98382 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                this.f98387.onConsoleMessage(consoleMessage);
                throw null;
            }
            this.f98387.onConsoleMessage(consoleMessage);
            WebChromeClient webChromeClient = this.f98386;
            if (webChromeClient == null) {
                return super.onConsoleMessage(consoleMessage);
            }
            int i4 = f98383 + 73;
            f98382 = i4 % 128;
            if (i4 % 2 != 0) {
                return webChromeClient.onConsoleMessage(consoleMessage);
            }
            webChromeClient.onConsoleMessage(consoleMessage);
            throw null;
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 20064), 24 - KeyEvent.keyCodeFromString(""), Process.getGidForName("") + 1).intern(), m92656((char) (22609 - ExpandableListView.getPackedPositionGroup(0L)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 37, 851 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), th, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z2, boolean z3, Message message) {
        try {
            this.f98387.onCreateWindow(webView, z2, z3, message);
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) ((ViewConfiguration.getTouchSlop() >> 8) + 20064), 24 - (ViewConfiguration.getDoubleTapTimeout() >> 16), Color.blue(0)).intern(), m92656((char) (41141 - View.resolveSizeAndState(0, 0, 0)), 35 - (ViewConfiguration.getLongPressTimeout() >> 16), ((Process.getThreadPriority(0) + 20) >> 6) + IronSourceConstants.INTERSTITIAL_DAILY_CAPPED).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            boolean zOnCreateWindow = super.onCreateWindow(webView, z2, z3, message);
            f98383 = (f98382 + 49) % 128;
            return zOnCreateWindow;
        }
        boolean zOnCreateWindow2 = webChromeClient.onCreateWindow(webView, z2, z3, message);
        int i3 = f98383 + 99;
        f98382 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 55 / 0;
        }
        return zOnCreateWindow2;
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public void onExceededDatabaseQuota(String str, String str2, long j3, long j4, long j5, WebStorage.QuotaUpdater quotaUpdater) {
        try {
            this.f98387.onExceededDatabaseQuota(str, str2, j3, j4, j5, quotaUpdater);
            f98383 = (f98382 + 53) % 128;
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) (TextUtils.getTrimmedLength("") + 20064), 24 - KeyEvent.keyCodeFromString(""), ViewConfiguration.getTapTimeout() >> 16).intern(), m92656((char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 31815), TextUtils.indexOf("", "", 0, 0) + 44, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 484).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            super.onExceededDatabaseQuota(str, str2, j3, j4, j5, quotaUpdater);
        } else {
            webChromeClient.onExceededDatabaseQuota(str, str2, j3, j4, j5, quotaUpdater);
            f98383 = (f98382 + 97) % 128;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsHidePrompt() {
        int i3 = f98383 + 33;
        f98382 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                this.f98387.onGeolocationPermissionsHidePrompt();
                int i4 = 50 / 0;
            } else {
                this.f98387.onGeolocationPermissionsHidePrompt();
            }
            f98382 = (f98383 + 1) % 128;
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) (TextUtils.lastIndexOf("", '0') + 20065), 24 - (ViewConfiguration.getJumpTapTimeout() >> 16), KeyEvent.normalizeMetaState(0)).intern(), m92656((char) (AndroidCharacter.getMirror('0') + 7153), 55 - (KeyEvent.getMaxKeyCode() >> 16), 583 - (ViewConfiguration.getTouchSlop() >> 8)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            super.onGeolocationPermissionsHidePrompt();
            return;
        }
        webChromeClient.onGeolocationPermissionsHidePrompt();
        int i5 = f98383 + 37;
        f98382 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 71 / 0;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        int i3 = f98382 + 31;
        f98383 = i3 % 128;
        try {
            if (i3 % 2 != 0) {
                this.f98387.onGeolocationPermissionsShowPrompt(str, callback);
                throw null;
            }
            this.f98387.onGeolocationPermissionsShowPrompt(str, callback);
            WebChromeClient webChromeClient = this.f98386;
            if (webChromeClient == null) {
                super.onGeolocationPermissionsShowPrompt(str, callback);
            } else {
                webChromeClient.onGeolocationPermissionsShowPrompt(str, callback);
                f98382 = (f98383 + 99) % 128;
            }
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) (20064 - (ViewConfiguration.getPressedStateDuration() >> 16)), 24 - Color.green(0), ViewConfiguration.getJumpTapTimeout() >> 16).intern(), m92656((char) (18074 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 55 - ExpandableListView.getPackedPositionType(0L), 528 - Color.blue(0)).intern(), th, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        f98382 = (f98383 + 77) % 128;
        try {
            this.f98387.onHideCustomView();
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 20065), 24 - (ViewConfiguration.getFadingEdgeLength() >> 16), ViewConfiguration.getFadingEdgeLength() >> 16).intern(), m92656((char) (ViewConfiguration.getLongPressTimeout() >> 16), 37 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (-16777003) - Color.rgb(0, 0, 0)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            super.onHideCustomView();
            return;
        }
        int i3 = f98382 + 25;
        f98383 = i3 % 128;
        if (i3 % 2 == 0) {
            webChromeClient.onHideCustomView();
        } else {
            webChromeClient.onHideCustomView();
            throw null;
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        try {
            this.f98387.onJsAlert(webView, str, str2, jsResult);
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) ((ViewConfiguration.getTouchSlop() >> 8) + 20064), (ViewConfiguration.getJumpTapTimeout() >> 16) + 24, ExpandableListView.getPackedPositionType(0L)).intern(), m92656((char) (8671 - TextUtils.indexOf((CharSequence) "", '0', 0)), View.MeasureSpec.getSize(0) + 30, 355 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            return super.onJsAlert(webView, str, str2, jsResult);
        }
        f98382 = (f98383 + 67) % 128;
        boolean zOnJsAlert = webChromeClient.onJsAlert(webView, str, str2, jsResult);
        int i3 = f98383 + 71;
        f98382 = i3 % 128;
        if (i3 % 2 != 0) {
            return zOnJsAlert;
        }
        throw null;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        try {
            this.f98387.onJsBeforeUnload(webView, str, str2, jsResult);
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 20064), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 24, ViewConfiguration.getLongPressTimeout() >> 16).intern(), m92656((char) TextUtils.getTrimmedLength(""), TextUtils.getOffsetAfter("", 0) + 37, 447 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            return super.onJsBeforeUnload(webView, str, str2, jsResult);
        }
        f98383 = (f98382 + 73) % 128;
        boolean zOnJsBeforeUnload = webChromeClient.onJsBeforeUnload(webView, str, str2, jsResult);
        f98382 = (f98383 + 35) % 128;
        return zOnJsBeforeUnload;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        try {
            this.f98387.onJsConfirm(webView, str, str2, jsResult);
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) (20063 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), TextUtils.indexOf("", "", 0, 0) + 24, ViewConfiguration.getScrollBarFadeDuration() >> 16).intern(), m92656((char) Color.argb(0, 0, 0, 0), 32 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 385 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            boolean zOnJsConfirm = super.onJsConfirm(webView, str, str2, jsResult);
            f98382 = (f98383 + 107) % 128;
            return zOnJsConfirm;
        }
        int i3 = f98383 + 5;
        f98382 = i3 % 128;
        if (i3 % 2 != 0) {
            return webChromeClient.onJsConfirm(webView, str, str2, jsResult);
        }
        webChromeClient.onJsConfirm(webView, str, str2, jsResult);
        throw null;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        try {
            this.f98387.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 20064), View.resolveSizeAndState(0, 0, 0) + 24, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1).intern(), m92656((char) View.MeasureSpec.getSize(0), 31 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + TTAdConstant.PACKAGE_NAME_CODE).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            boolean zOnJsPrompt = super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
            f98382 = (f98383 + 121) % 128;
            return zOnJsPrompt;
        }
        int i3 = f98382 + 51;
        f98383 = i3 % 128;
        if (i3 % 2 == 0) {
            return webChromeClient.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
        webChromeClient.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        throw null;
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public boolean onJsTimeout() {
        f98383 = (f98382 + 113) % 128;
        try {
            this.f98387.onJsTimeout();
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) (20064 - Drawable.resolveOpacity(0, 0)), 24 - (ViewConfiguration.getTouchSlop() >> 8), Color.argb(0, 0, 0, 0)).intern(), m92656((char) TextUtils.indexOf("", ""), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 32, 820 - KeyEvent.normalizeMetaState(0)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            return super.onJsTimeout();
        }
        boolean zOnJsTimeout = webChromeClient.onJsTimeout();
        f98382 = (f98383 + 33) % 128;
        return zOnJsTimeout;
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        int i3 = f98383 + 79;
        f98382 = i3 % 128;
        if (i3 % 2 == 0) {
            try {
                if (Build.VERSION.SDK_INT >= 63) {
                    this.f98387.onPermissionRequest(permissionRequest);
                }
            } catch (Throwable th) {
                C13262jw.m93190(m92656((char) (TextUtils.getOffsetAfter("", 0) + 20064), Color.argb(0, 0, 0, 0) + 24, ViewConfiguration.getScrollDefaultDelay() >> 16).intern(), m92656((char) (Color.blue(0) + 24566), (ViewConfiguration.getJumpTapTimeout() >> 16) + 40, TextUtils.getTrimmedLength("") + 638).intern(), th, false);
            }
        } else {
            this.f98387.onPermissionRequest(permissionRequest);
        }
        try {
            WebChromeClient webChromeClient = this.f98386;
            if (webChromeClient != null) {
                webChromeClient.onPermissionRequest(permissionRequest);
            } else {
                super.onPermissionRequest(permissionRequest);
                f98383 = (f98382 + 73) % 128;
            }
        } catch (Throwable th2) {
            C13262jw.m93190(m92656((char) (20064 - (ViewConfiguration.getJumpTapTimeout() >> 16)), 24 - View.resolveSize(0, 0), Process.myPid() >> 22).intern(), m92656((char) View.resolveSize(0, 0), 43 - TextUtils.indexOf("", ""), (KeyEvent.getMaxKeyCode() >> 16) + 678).intern(), th2, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        int i3 = f98382 + 99;
        f98383 = i3 % 128;
        if (i3 % 2 != 0) {
            try {
                if (Build.VERSION.SDK_INT >= 61) {
                    this.f98387.onPermissionRequestCanceled(permissionRequest);
                }
            } catch (Throwable th) {
                C13262jw.m93190(m92656((char) (20064 - (KeyEvent.getMaxKeyCode() >> 16)), 24 - ((Process.getThreadPriority(0) + 20) >> 6), (-1) - TextUtils.lastIndexOf("", '0', 0)).intern(), m92656((char) View.MeasureSpec.getMode(0), 49 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 720).intern(), th, false);
            }
        } else {
            this.f98387.onPermissionRequestCanceled(permissionRequest);
        }
        try {
            WebChromeClient webChromeClient = this.f98386;
            if (webChromeClient == null) {
                super.onPermissionRequestCanceled(permissionRequest);
            } else {
                f98382 = (f98383 + 87) % 128;
                webChromeClient.onPermissionRequestCanceled(permissionRequest);
            }
        } catch (Throwable th2) {
            C13262jw.m93190(m92656((char) (((byte) KeyEvent.getModifierMetaStateMask()) + 20065), 23 - MotionEvent.axisFromString(""), ViewConfiguration.getJumpTapTimeout() >> 16).intern(), m92656((char) (32367 - TextUtils.indexOf("", "")), 51 - Color.green(0), 769 - KeyEvent.getDeadChar(0, 0)).intern(), th2, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i3) {
        try {
            this.f98387.onProgressChanged(webView, i3);
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) (20064 - Color.alpha(0)), View.getDefaultSize(0, 0) + 24, Gravity.getAbsoluteGravity(0, 0)).intern(), m92656((char) (TextUtils.indexOf((CharSequence) "", '0') + 1), 38 - KeyEvent.normalizeMetaState(0), (ViewConfiguration.getWindowTouchSlop() >> 8) + 24).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            super.onProgressChanged(webView, i3);
            f98382 = (f98383 + 3) % 128;
            return;
        }
        int i4 = f98382 + 125;
        f98383 = i4 % 128;
        if (i4 % 2 == 0) {
            webChromeClient.onProgressChanged(webView, i3);
        } else {
            webChromeClient.onProgressChanged(webView, i3);
            int i5 = 29 / 0;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedIcon(WebView webView, Bitmap bitmap) {
        int i3 = f98382 + 25;
        f98383 = i3 % 128;
        try {
            if (i3 % 2 != 0) {
                this.f98387.onReceivedIcon(webView, bitmap);
                throw null;
            }
            this.f98387.onReceivedIcon(webView, bitmap);
            WebChromeClient webChromeClient = this.f98386;
            if (webChromeClient == null) {
                super.onReceivedIcon(webView, bitmap);
                return;
            }
            int i4 = f98382 + 33;
            f98383 = i4 % 128;
            if (i4 % 2 == 0) {
                webChromeClient.onReceivedIcon(webView, bitmap);
            } else {
                webChromeClient.onReceivedIcon(webView, bitmap);
                throw null;
            }
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) (MotionEvent.axisFromString("") + 20065), 23 - MotionEvent.axisFromString(""), TextUtils.indexOf("", "", 0)).intern(), m92656((char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 45632), Color.green(0) + 35, 99 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern(), th, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        f98382 = (f98383 + 121) % 128;
        try {
            this.f98387.onReceivedTitle(webView, str);
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) ((-16757152) - Color.rgb(0, 0, 0)), 24 - (ViewConfiguration.getEdgeSlop() >> 16), View.resolveSize(0, 0)).intern(), m92656((char) (KeyEvent.keyCodeFromString("") + 8132), Color.rgb(0, 0, 0) + 16777252, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 63).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            super.onReceivedTitle(webView, str);
            return;
        }
        int i3 = f98382 + 19;
        f98383 = i3 % 128;
        if (i3 % 2 == 0) {
            webChromeClient.onReceivedTitle(webView, str);
        } else {
            webChromeClient.onReceivedTitle(webView, str);
            throw null;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTouchIconUrl(WebView webView, String str, boolean z2) {
        try {
            this.f98387.onReceivedTouchIconUrl(webView, str, z2);
            f98382 = (f98383 + 25) % 128;
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 20063), ((Process.getThreadPriority(0) + 20) >> 6) + 24, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern(), m92656((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), 43 - (ViewConfiguration.getScrollBarSize() >> 8), 133 - TextUtils.indexOf("", "", 0)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            super.onReceivedTouchIconUrl(webView, str, z2);
            return;
        }
        int i3 = f98382 + 59;
        f98383 = i3 % 128;
        if (i3 % 2 == 0) {
            webChromeClient.onReceivedTouchIconUrl(webView, str, z2);
        } else {
            webChromeClient.onReceivedTouchIconUrl(webView, str, z2);
            int i4 = 14 / 0;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onRequestFocus(WebView webView) {
        try {
            this.f98387.onRequestFocus(webView);
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) (20112 - AndroidCharacter.getMirror('0')), (Process.myPid() >> 22) + 24, (-1) - TextUtils.lastIndexOf("", '0')).intern(), m92656((char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), Color.argb(0, 0, 0, 0) + 35, TextUtils.indexOf((CharSequence) "", '0', 0) + 286).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient != null) {
            f98382 = (f98383 + 21) % 128;
            webChromeClient.onRequestFocus(webView);
            return;
        }
        super.onRequestFocus(webView);
        int i3 = f98383 + 85;
        f98382 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public void onShowCustomView(View view, int i3, WebChromeClient.CustomViewCallback customViewCallback) {
        f98382 = (f98383 + 9) % 128;
        try {
            this.f98387.onShowCustomView(view, i3, customViewCallback);
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) (Gravity.getAbsoluteGravity(0, 0) + 20064), (ViewConfiguration.getTouchSlop() >> 8) + 24, Process.myTid() >> 22).intern(), m92656((char) ((-1) - TextUtils.lastIndexOf("", '0')), 36 - TextUtils.indexOf((CharSequence) "", '0'), KeyEvent.keyCodeFromString("") + 176).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            super.onShowCustomView(view, i3, customViewCallback);
            return;
        }
        int i4 = f98382 + 75;
        f98383 = i4 % 128;
        if (i4 % 2 != 0) {
            webChromeClient.onShowCustomView(view, i3, customViewCallback);
            throw null;
        }
        webChromeClient.onShowCustomView(view, i3, customViewCallback);
        int i5 = f98383 + 21;
        f98382 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        try {
            this.f98387.onShowCustomView(view, customViewCallback);
            f98382 = (f98383 + 49) % 128;
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 20064), View.MeasureSpec.getSize(0) + 24, KeyEvent.normalizeMetaState(0)).intern(), m92656((char) (Process.myTid() >> 22), 36 - TextUtils.lastIndexOf("", '0', 0), 176 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            super.onShowCustomView(view, customViewCallback);
            return;
        }
        webChromeClient.onShowCustomView(view, customViewCallback);
        int i3 = f98383 + 73;
        f98382 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 35 / 0;
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        try {
            this.f98387.onShowFileChooser(webView, valueCallback, fileChooserParams);
        } catch (Throwable th) {
            C13262jw.m93190(m92656((char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 20064), View.resolveSizeAndState(0, 0, 0) + 24, View.combineMeasuredStates(0, 0)).intern(), m92656((char) (26308 - ExpandableListView.getPackedPositionGroup(0L)), 38 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 1017 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), th, false);
        }
        WebChromeClient webChromeClient = this.f98386;
        if (webChromeClient == null) {
            return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
        }
        f98382 = (f98383 + 45) % 128;
        int i3 = f98382 + 125;
        f98383 = i3 % 128;
        if (i3 % 2 == 0) {
            return webChromeClient.onShowFileChooser(webView, valueCallback, fileChooserParams);
        }
        boolean zOnShowFileChooser = webChromeClient.onShowFileChooser(webView, valueCallback, fileChooserParams);
        int i4 = 76 / 0;
        return zOnShowFileChooser;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006c  */
    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13060cj
    /* JADX INFO: renamed from: ﻛ */
    public final Object mo91210(String str, List<Object> list, InterfaceC13058ch interfaceC13058ch) {
        int iHashCode = str.hashCode();
        byte b3 = 0;
        if (iHashCode != 1395849045) {
            if (iHashCode == 1442029578 && str.equals(m92656((char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 48227), TextUtils.getOffsetAfter("", 0) + 25, 1055 - ExpandableListView.getPackedPositionType(0L)).intern())) {
                f98383 = (f98382 + 31) % 128;
            } else {
                b3 = -1;
            }
        } else if (!(!str.equals(m92656((char) (ViewConfiguration.getPressedStateDuration() >> 16), 20 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), AndroidCharacter.getMirror('0') + 1032).intern()))) {
            b3 = 1;
        } else {
            b3 = -1;
        }
        if (b3 == 0) {
            return m92658();
        }
        if (b3 == 1) {
            return m92657();
        }
        f98382 = (f98383 + 3) % 128;
        return null;
    }
}
