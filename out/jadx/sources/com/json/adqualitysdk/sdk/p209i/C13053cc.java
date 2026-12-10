package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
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
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.InterfaceC13347c3;
import com.unity3d.ads.IUnityAdsListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.mediation.IUnityAdsExtendedListener;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import com.unity3d.services.banners.BannerErrorCode;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerHide;
import com.unity3d.services.banners.BannerShow;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.BannerViewCache;
import com.unity3d.services.banners.IUnityBannerListener;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.banners.UnityBanners;
import com.unity3d.services.banners.api.Banner;
import com.unity3d.services.banners.api.BannerListener;
import com.unity3d.services.banners.configuration.BannersModuleConfiguration;
import com.unity3d.services.banners.properties.BannerProperties;
import com.unity3d.services.banners.view.BannerEvent;
import com.unity3d.services.banners.view.BannerPosition;
import com.unity3d.services.banners.view.BannerWebPlayerContainer;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.request.WebRequest;
import com.unity3d.services.core.request.WebRequestEvent;
import com.unity3d.services.core.webview.WebView;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.Invocation;
import com.unity3d.services.core.webview.bridge.NativeCallback;
import com.unity3d.services.monetization.UnityMonetization;
import com.unity3d.services.monetization.placementcontent.ads.ShowAdListenerAdapter;
import com.unity3d.services.monetization.placementcontent.core.CustomEvent;
import io.appmetrica.analytics.BuildConfig;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cc */
/* JADX INFO: loaded from: classes14.dex */
public final class C13053cc extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﱟ */
    private static int f97383 = 0;

    /* JADX INFO: renamed from: ﺙ */
    private static int f97384 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static char f97385 = 42493;

    /* JADX INFO: renamed from: ﻛ */
    private static long f97386 = -2123564856059427064L;

    /* JADX INFO: renamed from: ｋ */
    private static char f97387 = 55908;

    /* JADX INFO: renamed from: ﾇ */
    private static char f97388 = 40710;

    /* JADX INFO: renamed from: ﾒ */
    private static char f97389 = 22390;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cc$c */
    /* JADX INFO: loaded from: classes4.dex */
    class c extends WebViewApp implements InterfaceC13183gy<WebViewApp> {

        /* JADX INFO: renamed from: ﱡ */
        private static int f97398 = 1;

        /* JADX INFO: renamed from: ﻏ */
        private static int f97399 = 0;

        /* JADX INFO: renamed from: ﻐ */
        private static long f97400 = 2417864751776092415L;

        /* JADX INFO: renamed from: ﻛ */
        private static int f97401 = 185;

        /* JADX INFO: renamed from: ｋ */
        private InterfaceC13058ch f97402;

        /* JADX INFO: renamed from: ﾇ */
        private WebViewApp f97403;

        c(WebViewApp webViewApp, InterfaceC13058ch interfaceC13058ch) {
            this.f97403 = webViewApp;
            this.f97402 = interfaceC13058ch;
        }

        /* JADX INFO: renamed from: ﻐ */
        private static String m91940(String str, int i3) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (C13212i.f98522) {
                try {
                    char[] cArrM92874 = C13212i.m92874(f97400, cArr, i3);
                    C13212i.f98521 = 4;
                    while (true) {
                        int i4 = C13212i.f98521;
                        if (i4 < cArrM92874.length) {
                            C13212i.f98520 = i4 - 4;
                            int i5 = C13212i.f98521;
                            cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f97400));
                            C13212i.f98521++;
                        } else {
                            str2 = new String(cArrM92874, 4, cArrM92874.length - 4);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ﻛ */
        private static String m91941(boolean z2, String str, int i3, int i4, int i5) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (C12995a.f96254) {
                try {
                    char[] cArr2 = new char[i4];
                    C12995a.f96253 = 0;
                    while (true) {
                        int i6 = C12995a.f96253;
                        if (i6 >= i4) {
                            break;
                        }
                        C12995a.f96251 = cArr[i6];
                        cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                        int i7 = C12995a.f96253;
                        cArr2[i7] = (char) (cArr2[i7] - f97401);
                        C12995a.f96253 = i7 + 1;
                    }
                    if (i5 > 0) {
                        C12995a.f96252 = i5;
                        char[] cArr3 = new char[i4];
                        System.arraycopy(cArr2, 0, cArr3, 0, i4);
                        int i8 = C12995a.f96252;
                        System.arraycopy(cArr3, 0, cArr2, i4 - i8, i8);
                        int i9 = C12995a.f96252;
                        System.arraycopy(cArr3, i9, cArr2, 0, i4 - i9);
                    }
                    if (z2) {
                        char[] cArr4 = new char[i4];
                        C12995a.f96253 = 0;
                        while (true) {
                            int i10 = C12995a.f96253;
                            if (i10 >= i4) {
                                break;
                            }
                            cArr4[i10] = cArr2[(i4 - i10) - 1];
                            C12995a.f96253 = i10 + 1;
                        }
                        cArr2 = cArr4;
                    }
                    str2 = new String(cArr2);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ｋ */
        private WebViewApp m91942() {
            int i3 = f97399 + 45;
            int i4 = i3 % 128;
            f97398 = i4;
            if (i3 % 2 == 0) {
                throw null;
            }
            WebViewApp webViewApp = this.f97403;
            f97399 = (i4 + 67) % 128;
            return webViewApp;
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void addCallback(NativeCallback nativeCallback) {
            f97399 = (f97398 + 29) % 128;
            C13053cc.this.m91214(this, this.f97402, m91941(false, "\u0006\u0003\ufff7\n\u0006\u0018￢\u0011\u0011ￏ\u0002\u0005\u0005￤\u0002\r\r\u0003\u0002\u0004\f\ufff8", 279 - TextUtils.indexOf((CharSequence) "", '0'), (KeyEvent.getMaxKeyCode() >> 16) + 22, 21 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), nativeCallback);
            WebViewApp webViewApp = this.f97403;
            if (webViewApp != null) {
                int i3 = f97398 + 33;
                f97399 = i3 % 128;
                int i4 = i3 % 2;
                webViewApp.addCallback(nativeCallback);
                if (i4 != 0) {
                    throw null;
                }
                f97398 = (f97399 + 29) % 128;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0059, code lost:
        
            if ((r0 % 2) != 0) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0061, code lost:
        
            return r6.f97403.getCallback(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
        
            r6.f97403.getCallback(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0067, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0068, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x002d, code lost:
        
            if (r6.f97403 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x004d, code lost:
        
            if (r6.f97403 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x004f, code lost:
        
            r0 = com.json.adqualitysdk.sdk.p209i.C13053cc.c.f97398 + 123;
            com.json.adqualitysdk.sdk.p209i.C13053cc.c.f97399 = r0 % 128;
         */
        @Override // com.unity3d.services.core.webview.WebViewApp
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public NativeCallback getCallback(String str) {
            int i3 = f97398 + 121;
            f97399 = i3 % 128;
            if (i3 % 2 != 0) {
                C13053cc c13053cc = C13053cc.this;
                InterfaceC13058ch interfaceC13058ch = this.f97402;
                String strIntern = m91940("\ue83b芾㗹鞞\ue86c툤鑥攵ꮮᘠ클ꄦ澳娹ᰡ\ued0c⎪鸹塈⤎\ue7a7\ue23d葵锒뮴☾", 1 - (ViewConfiguration.getScrollBarFadeDuration() + 54)).intern();
                Object[] objArr = new Object[1];
                objArr[1] = str;
                c13053cc.m91214(this, interfaceC13058ch, strIntern, objArr);
            } else {
                C13053cc.this.m91214(this, this.f97402, m91940("\ue83b芾㗹鞞\ue86c툤鑥攵ꮮᘠ클ꄦ澳娹ᰡ\ued0c⎪鸹塈⤎\ue7a7\ue23d葵锒뮴☾", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1).intern(), str);
            }
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public Configuration getConfiguration() {
            f97399 = (f97398 + 71) % 128;
            C13053cc.this.m91214(this, this.f97402, m91941(false, "\u0002\u0005\u0003\u0011\u000e�\u0010\u0005\u000b\n\ufff3\u0001\ufffe\ufff2\u0005\u0001\u0013\uffdd\f\fￊ\u0003\u0001\u0010\uffdf\u000b\n", 285 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 27 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 10 - Color.argb(0, 0, 0, 0)).intern(), new Object[0]);
            WebViewApp webViewApp = this.f97403;
            if (webViewApp == null) {
                int i3 = f97398 + 87;
                f97399 = i3 % 128;
                if (i3 % 2 == 0) {
                    return null;
                }
                throw null;
            }
            int i4 = f97399 + 71;
            f97398 = i4 % 128;
            if (i4 % 2 != 0) {
                return webViewApp.getConfiguration();
            }
            webViewApp.getConfiguration();
            throw null;
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public ErrorState getErrorStateFromWebAppCode() {
            f97398 = (f97399 + 119) % 128;
            C13053cc.this.m91214(this, this.f97402, m91941(true, "\u0012\uffff\u0012\ufff1\u0010\r\u0010\u0010￣\u0012\u0003\u0005ￌ\u000e\u000e\uffdf\u0015\u0003\u0007\ufff4\u0000\u0003\ufff5\u0003\u0002\r￡\u000e\u000e\uffdf\u0000\u0003\ufff5\u000b\r\u0010￤\u0003", 282 - TextUtils.indexOf((CharSequence) "", '0', 0), (ViewConfiguration.getEdgeSlop() >> 16) + 38, (ViewConfiguration.getFadingEdgeLength() >> 16) + 23).intern(), new Object[0]);
            WebViewApp webViewApp = this.f97403;
            if (webViewApp == null) {
                return null;
            }
            int i3 = f97399 + 81;
            f97398 = i3 % 128;
            if (i3 % 2 != 0) {
                return webViewApp.getErrorStateFromWebAppCode();
            }
            webViewApp.getErrorStateFromWebAppCode();
            throw null;
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public int getWebAppFailureCode() {
            f97398 = (f97399 + 73) % 128;
            C13053cc.this.m91214(this, this.f97402, m91940("蝈압੮镺蜟闏꯲柑쓝凋\uefe3ꏂÀ᷒⎶\uefe8䳙\ud9d2柋⯮裚ꗻ믰韧퓢懟￭폿ვⷀ㏭\u1fdc峃\ue9d2矩", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern(), new Object[0]);
            WebViewApp webViewApp = this.f97403;
            if (webViewApp == null) {
                return 0;
            }
            int i3 = f97399 + 65;
            f97398 = i3 % 128;
            if (i3 % 2 != 0) {
                return webViewApp.getWebAppFailureCode();
            }
            webViewApp.getWebAppFailureCode();
            throw null;
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public String getWebAppFailureMessage() {
            C13053cc.this.m91214(this, this.f97402, m91941(false, "\u0003\ufff5\u0003\u0000\ufff4\u0007\u0003\u0015\uffdf\u000e\u000eￌ\u0005\u0003\u0012\ufff5\u0003\u0000\uffdf\u000e\u000e￤\uffff\u0007\n\u0013\u0010\u0003￫\u0003\u0011\u0011\uffff\u0005", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 282, 33 - TextUtils.lastIndexOf("", '0', 0, 0), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1).intern(), new Object[0]);
            WebViewApp webViewApp = this.f97403;
            if (webViewApp == null) {
                f97398 = (f97399 + 89) % 128;
                return null;
            }
            String webAppFailureMessage = webViewApp.getWebAppFailureMessage();
            f97399 = (f97398 + 17) % 128;
            return webAppFailureMessage;
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public WebView getWebView() {
            f97399 = (f97398 + 19) % 128;
            C13053cc.this.m91214(this, this.f97402, m91941(false, "\u0004\u0016￠\u000f\u000fￍ\u0006\u0004\u0013\ufff6\u0004\u0001\ufff5\b\u0004\u0016\ufff6\u0004\u0001\ufff5\b", ((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.ESC, 21 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (Process.myPid() >> 22) + 16).intern(), new Object[0]);
            WebViewApp webViewApp = this.f97403;
            if (webViewApp != null) {
                return webViewApp.getWebView();
            }
            int i3 = f97399 + 117;
            f97398 = i3 % 128;
            if (i3 % 2 != 0) {
                return null;
            }
            throw null;
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public boolean invokeCallback(Invocation invocation) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            f97399 = (f97398 + 39) % 128;
            C13053cc.this.m91214(this, this.f97402, m91941(true, "￡\u0003\t\r\u0014\f\u0007ￌ\u000e\u000e\uffdf\u0015\u0003\u0007\ufff4\u0000\u0003\ufff5\t\u0001\uffff\u0000\n\n\uffff", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 282, Gravity.getAbsoluteGravity(0, 0) + 25, 19 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern(), invocation);
            WebViewApp webViewApp = this.f97403;
            if (webViewApp == null) {
                return false;
            }
            boolean zInvokeCallback = webViewApp.invokeCallback(invocation);
            f97398 = (f97399 + 121) % 128;
            return zInvokeCallback;
        }

        @Override // com.unity3d.services.core.webview.WebViewApp, com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker
        public boolean invokeMethod(String str, String str2, Method method, Object... objArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            C13053cc.this.m91214(this, this.f97402, m91941(true, "\u0013\u000b\u0006ￋ\r\r\uffde\u0014\u0002\u0006\ufff3\uffff\u0002\ufff4\u0001\f\u0005\u0011\u0002￪\u0002\b\f", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 284, 23 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), Color.rgb(0, 0, 0) + 16777230).intern(), str, str2, method, Arrays.asList(objArr));
            WebViewApp webViewApp = this.f97403;
            if (webViewApp == null) {
                int i3 = f97399 + 53;
                f97398 = i3 % 128;
                if (i3 % 2 != 0) {
                    return false;
                }
                throw null;
            }
            int i4 = f97398 + 27;
            f97399 = i4 % 128;
            if (i4 % 2 == 0) {
                return webViewApp.invokeMethod(str, str2, method, objArr);
            }
            webViewApp.invokeMethod(str, str2, method, objArr);
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0056, code lost:
        
            return r6.f97403.isWebAppInitialized();
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0057, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0029, code lost:
        
            if (r6.f97403 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0046, code lost:
        
            if (r6.f97403 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0048, code lost:
        
            com.json.adqualitysdk.sdk.p209i.C13053cc.c.f97398 = (com.json.adqualitysdk.sdk.p209i.C13053cc.c.f97399 + 29) % 128;
         */
        @Override // com.unity3d.services.core.webview.WebViewApp
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean isWebAppInitialized() {
            int i3 = f97399 + 117;
            f97398 = i3 % 128;
            if (i3 % 2 == 0) {
                C13053cc.this.m91214(this, this.f97402, m91940("喝\ud8c0猹\ue876視衚튥\u1add릣䱞隴\udece綾G嫡鋪ㆱ쑤Ắ囥\uf587롟슧\uead2ꦴ籂蚧껶涿か䪶择↷\uf447", -ExpandableListView.getPackedPositionChild(1L)).intern(), new Object[0]);
            } else {
                C13053cc.this.m91214(this, this.f97402, m91940("喝\ud8c0猹\ue876視衚튥\u1add릣䱞隴\udece綾G嫡鋪ㆱ쑤Ắ囥\uf587롟슧\uead2ꦴ籂蚧껶涿か䪶择↷\uf447", -ExpandableListView.getPackedPositionChild(0L)).intern(), new Object[0]);
            }
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public boolean isWebAppLoaded() {
            f97398 = (f97399 + 61) % 128;
            C13053cc.this.m91214(this, this.f97402, m91941(true, "ￎ\u0010\u0010￡\u0017\u0005\t\ufff6\u0002\u0005\ufff7\u0004\u0005\u0004\u0001\u000f￬\u0010\u0010￡\u0002\u0005\ufff7\u0013\t", 281 - KeyEvent.keyCodeFromString(""), TextUtils.indexOf("", "", 0) + 25, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 11).intern(), new Object[0]);
            WebViewApp webViewApp = this.f97403;
            if (webViewApp == null) {
                return false;
            }
            int i3 = f97398 + 33;
            f97399 = i3 % 128;
            if (i3 % 2 == 0) {
                return webViewApp.isWebAppLoaded();
            }
            webViewApp.isWebAppLoaded();
            throw null;
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void removeCallback(NativeCallback nativeCallback) {
            f97399 = (f97398 + 55) % 128;
            C13053cc.this.m91214(this, this.f97402, m91941(true, "\u0010ￌ\u000e\u000e\uffdf\u0015\u0003\u0007\ufff4\u0000\u0003\ufff5\t\u0001\uffff\u0000\n\n\uffff￡\u0003\u0014\r\u000b\u0003", 283 - Color.red(0), 26 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 13 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern(), nativeCallback);
            WebViewApp webViewApp = this.f97403;
            if (webViewApp != null) {
                webViewApp.removeCallback(nativeCallback);
                f97398 = (f97399 + 73) % 128;
            }
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void resetWebViewAppInitialization() {
            f97398 = (f97399 + 25) % 128;
            C13053cc.this.m91214(this, this.f97402, m91941(false, "\u000b\uffc9\r\u0000\u000e\u0000\u000f\ufff2\u0000�\ufff1\u0004\u0000\u0012ￜ\u000b\u000b￤\t\u0004\u000f\u0004￼\u0007\u0004\u0015￼\u000f\u0004\n\t\ufff2\u0000�\ufff1\u0004\u0000\u0012ￜ\u000b", 286 - TextUtils.getCapsMode("", 0, 0), View.MeasureSpec.getMode(0) + 40, ((byte) KeyEvent.getModifierMetaStateMask()) + 32).intern(), new Object[0]);
            WebViewApp webViewApp = this.f97403;
            if (webViewApp != null) {
                f97398 = (f97399 + 65) % 128;
                webViewApp.resetWebViewAppInitialization();
                f97399 = (f97398 + 21) % 128;
            }
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public boolean sendEvent(Enum r9, Enum r10, Object... objArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            f97399 = (f97398 + 119) % 128;
            C13053cc.this.m91214(this, this.f97402, m91941(false, "\u0002￣\u0014\u0003\f\u0012\ufff5\u0003\u0000\ufff4\u0007\u0003\u0015\uffdf\u000e\u000eￌ\u0011\u0003\f", 283 - ((Process.getThreadPriority(0) + 20) >> 6), 20 - ExpandableListView.getPackedPositionType(0L), 5 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), r9, r10, Arrays.asList(objArr));
            WebViewApp webViewApp = this.f97403;
            if (webViewApp == null) {
                f97399 = (f97398 + 35) % 128;
                return false;
            }
            int i3 = f97398 + 85;
            f97399 = i3 % 128;
            if (i3 % 2 == 0) {
                return webViewApp.sendEvent(r9, r10, objArr);
            }
            webViewApp.sendEvent(r9, r10, objArr);
            throw null;
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void setConfiguration(Configuration configuration) {
            C13053cc.this.m91214(this, this.f97402, m91940("\ue0fdᆒ\ue999ࡻ\ue0aa䄈䠅𢡄ꍨ蔌ఔ㻃杵줕쁁狽⭬ക萨뛥\uef63焛堞૱덤딋ᰒ仦睼駱퀑", (KeyEvent.getMaxKeyCode() >> 16) + 1).intern(), configuration);
            WebViewApp webViewApp = this.f97403;
            if (webViewApp != null) {
                f97399 = (f97398 + 35) % 128;
                webViewApp.setConfiguration(configuration);
            }
            int i3 = f97399 + 53;
            f97398 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 25 / 0;
            }
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void setWebAppFailureCode(int i3) {
            f97399 = (f97398 + 19) % 128;
            C13053cc.this.m91214(this, this.f97402, m91941(true, "\u000f￠\u0016\u0004\b\ufff5\u0001\u0004\ufff6\u0004\u0003\u000e￢\u0004\u0011\u0014\u000b\b\u0000￥\u000f\u000f￠\u0001\u0004\ufff6\u0013\u0004\u0012ￍ\u000f", 282 - (Process.myPid() >> 22), 31 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 10 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern(), Integer.valueOf(i3));
            WebViewApp webViewApp = this.f97403;
            if (webViewApp != null) {
                int i4 = f97398 + 17;
                f97399 = i4 % 128;
                int i5 = i4 % 2;
                webViewApp.setWebAppFailureCode(i3);
                if (i5 != 0) {
                    int i6 = 58 / 0;
                }
            }
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void setWebAppFailureMessage(String str) {
            C13053cc.this.m91214(this, this.f97402, m91941(true, "\u0010\u0013\n\u0007\uffff￤\u000e\u000e\uffdf\u0000\u0003\ufff5\u0012\u0003\u0011ￌ\u000e\u000e\uffdf\u0015\u0003\u0007\ufff4\u0000\u0003\ufff5\u0003\u0005\uffff\u0011\u0011\u0003￫\u0003", 283 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (Process.myTid() >> 22) + 34, Color.red(0) + 26).intern(), str);
            WebViewApp webViewApp = this.f97403;
            if (webViewApp != null) {
                f97398 = (f97399 + 73) % 128;
                webViewApp.setWebAppFailureMessage(str);
            }
            int i3 = f97398 + 71;
            f97399 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void setWebAppInitialized(boolean z2) {
            int i3 = f97398 + 79;
            f97399 = i3 % 128;
            if (i3 % 2 != 0) {
                C13053cc c13053cc = C13053cc.this;
                InterfaceC13058ch interfaceC13058ch = this.f97402;
                String strIntern = m91940("阡赝㼉祑陶\uddc7麕诺햴ᧃ\uda84俩ᆩ嗚ᛑϗ嶰釚劬쟅馳\uedf3躗篌얄⧘쪊㿌Ơ旛ڃ\uf3dd䶿ꇛ䊏", -ExpandableListView.getPackedPositionChild(1L)).intern();
                Object[] objArr = new Object[0];
                objArr[0] = Boolean.valueOf(z2);
                c13053cc.m91214(this, interfaceC13058ch, strIntern, objArr);
                if (this.f97403 == null) {
                    return;
                }
            } else {
                C13053cc.this.m91214(this, this.f97402, m91940("阡赝㼉祑陶\uddc7麕诺햴ᧃ\uda84俩ᆩ嗚ᛑϗ嶰釚劬쟅馳\uedf3躗篌얄⧘쪊㿌Ơ旛ڃ\uf3dd䶿ꇛ䊏", -ExpandableListView.getPackedPositionChild(0L)).intern(), Boolean.valueOf(z2));
                if (this.f97403 == null) {
                    return;
                }
            }
            this.f97403.setWebAppInitialized(z2);
            f97398 = (f97399 + 15) % 128;
        }

        @Override // com.unity3d.services.core.webview.WebViewApp
        public void setWebAppLoaded(boolean z2) {
            f97398 = (f97399 + 61) % 128;
            C13053cc.this.m91214(this, this.f97402, m91941(false, "\u0000\u0003\u0004\u0003\ufff6\u0004\u0001\ufff5\b\u0004\u0016￠\u000f\u000fￍ\u0012\u0004\u0013\ufff6\u0004\u0001￠\u000f\u000f￫\u000e", View.combineMeasuredStates(0, 0) + 282, ((Process.getThreadPriority(0) + 20) >> 6) + 26, 4 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), Boolean.valueOf(z2));
            WebViewApp webViewApp = this.f97403;
            if (webViewApp != null) {
                int i3 = f97399 + 117;
                f97398 = i3 % 128;
                int i4 = i3 % 2;
                webViewApp.setWebAppLoaded(z2);
                if (i4 == 0) {
                    throw null;
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:9:0x004e  */
        @Override // com.unity3d.services.core.webview.WebViewApp
        public void setWebView(WebView webView) {
            int i3 = f97398 + 95;
            f97399 = i3 % 128;
            if (i3 % 2 != 0) {
                C13053cc c13053cc = C13053cc.this;
                InterfaceC13058ch interfaceC13058ch = this.f97402;
                String strIntern = m91940("ᵤ䴁ኍ\ue137ᴳᶛ댑\u139c廱\ud99f\uf700힏髬閆㭕鮱훵円缨徣ዶⶸꌊ\ue3bf仿", 0 % ExpandableListView.getPackedPositionType(1L)).intern();
                Object[] objArr = new Object[0];
                objArr[1] = webView;
                c13053cc.m91214(this, interfaceC13058ch, strIntern, objArr);
                if (this.f97403 != null) {
                    f97398 = (f97399 + 95) % 128;
                    this.f97403.setWebView(webView);
                }
            } else {
                C13053cc.this.m91214(this, this.f97402, m91940("ᵤ䴁ኍ\ue137ᴳᶛ댑\u139c廱\ud99f\uf700힏髬閆㭕鮱훵円缨徣ዶⶸꌊ\ue3bf仿", ExpandableListView.getPackedPositionType(0L) + 1).intern(), webView);
                if (this.f97403 != null) {
                    f97398 = (f97399 + 95) % 128;
                    this.f97403.setWebView(webView);
                }
            }
            int i4 = f97399 + 81;
            f97398 = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13183gy
        /* JADX INFO: renamed from: ﾒ */
        public final /* synthetic */ WebViewApp mo91281() {
            int i3 = f97398 + 7;
            f97399 = i3 % 128;
            if (i3 % 2 == 0) {
                return m91942();
            }
            m91942();
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cc$d */
    /* JADX INFO: loaded from: classes12.dex */
    public static class d extends AbstractC13025bb {

        /* JADX INFO: renamed from: ﱟ */
        private static int f97405 = 1;

        /* JADX INFO: renamed from: ﺙ */
        private static int f97406 = 0;

        /* JADX INFO: renamed from: ﻐ */
        private static int f97407 = 1444037827;

        /* JADX INFO: renamed from: ﻛ */
        private static int f97408 = -1534239594;

        /* JADX INFO: renamed from: ｋ */
        private static byte[] f97409 = {5, Ascii.f52493VT, -13, Ascii.f52480CR, -11, 17, 34, -51, Ascii.f52493VT, -5, Ascii.f52481EM, -15, 35, 5, Ascii.f52493VT, -13, Ascii.f52480CR, -11, 17, 34, -51, Ascii.f52493VT, -5, Ascii.f52481EM, -15, 35, 19, -70, Ascii.f52493VT, -5, -7, 17, 3, 51, -69, Ascii.f52489SI, 3, 51, -69, Ascii.f52490SO, 2, -6, -13, 4, Ascii.f52480CR, -14, 69, -54, 49, -70, 5, Ascii.f52493VT, -5, -7, 71, -63, -2, Ascii.f52482FF, Ascii.DC2, -4, 19, -28, Ascii.f52480CR, -9, 0, Ascii.f52480CR, Ascii.f52492US, Ascii.DC2, -4, 19, -28, Ascii.f52480CR, -9, 0, Ascii.f52480CR, Ascii.f52492US, Ascii.DC4, -69, 1, Ascii.f52480CR, -9, 0, Ascii.f52480CR, -1, 52, -69, Ascii.f52490SO, 2, -6, -13, 4, Ascii.f52480CR, -14, 69, -54, 49, -70, 5, Ascii.f52493VT, -5, -7, 71, -63, -2, Ascii.f52482FF, 0, 0, 0, 0, 0};

        /* JADX INFO: renamed from: ﾇ */
        private static int f97410 = 109;

        /* JADX INFO: renamed from: ﾒ */
        private static short[] f97411;

        public d(String str) {
            super(str);
        }

        /* JADX INFO: renamed from: ﾒ */
        private static String m91943(int i3, int i4, int i5, short s2, byte b3) {
            String string;
            synchronized (C13271m.f99031) {
                try {
                    StringBuilder sb = new StringBuilder();
                    int i6 = f97410;
                    int i7 = i5 + i6;
                    int i8 = i7 == -1 ? 1 : 0;
                    if (i8 != 0) {
                        byte[] bArr = f97409;
                        i7 = bArr != null ? (byte) (bArr[f97407 + i4] + i6) : (short) (f97411[f97407 + i4] + i6);
                    }
                    if (i7 > 0) {
                        C13271m.f99036 = ((i4 + i7) - 2) + f97407 + i8;
                        C13271m.f99032 = b3;
                        char c3 = (char) (i3 + f97408);
                        C13271m.f99033 = c3;
                        sb.append(c3);
                        C13271m.f99035 = C13271m.f99033;
                        C13271m.f99034 = 1;
                        while (C13271m.f99034 < i7) {
                            byte[] bArr2 = f97409;
                            if (bArr2 != null) {
                                int i9 = C13271m.f99036;
                                C13271m.f99036 = i9 - 1;
                                C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                            } else {
                                short[] sArr = f97411;
                                int i10 = C13271m.f99036;
                                C13271m.f99036 = i10 - 1;
                                C13271m.f99033 = (char) (C13271m.f99035 + (((short) (sArr[i10] + s2)) ^ C13271m.f99032));
                            }
                            sb.append(C13271m.f99033);
                            C13271m.f99035 = C13271m.f99033;
                            C13271m.f99034++;
                        }
                    }
                    string = sb.toString();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return string;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
        /* JADX INFO: renamed from: ﻐ */
        final Map<String, AbstractC13025bb.a> mo91186() {
            HashMap map = new HashMap();
            int i3 = f97406 + 29;
            f97405 = i3 % 128;
            if (i3 % 2 != 0) {
                return map;
            }
            throw null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
        /* JADX INFO: renamed from: ﾇ */
        public final Class mo91187(String str) {
            byte b3 = -1;
            switch (str.hashCode()) {
                case 252148886:
                    if (str.equals(m91943(1534239659 - (ViewConfiguration.getTapTimeout() >> 16), (-1444037827) - View.combineMeasuredStates(0, 0), (-95) - KeyEvent.getDeadChar(0, 0), (short) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), (byte) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern())) {
                        f97405 = (f97406 + 51) % 128;
                        b3 = 0;
                    }
                    break;
                case 961844241:
                    if (str.equals(m91943((ViewConfiguration.getScrollBarSize() >> 8) + 1534239660, (ViewConfiguration.getLongPressTimeout() >> 16) - 1444037769, (-99) - (ViewConfiguration.getFadingEdgeLength() >> 16), (short) (ViewConfiguration.getScrollBarFadeDuration() >> 16), (byte) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)))).intern())) {
                        f97405 = (f97406 + 79) % 128;
                        b3 = 2;
                    }
                    break;
                case 1067215379:
                    if (str.equals(m91943(1534239693 - (ViewConfiguration.getWindowTouchSlop() >> 8), (-1444037760) - (Process.myTid() >> 22), (-71) - TextUtils.indexOf((CharSequence) "", '0', 0), (short) KeyEvent.keyCodeFromString(""), (byte) Color.alpha(0)).intern())) {
                        int i3 = f97406 + 73;
                        f97405 = i3 % 128;
                        b3 = i3 % 2 != 0 ? (byte) 3 : (byte) 5;
                    }
                    break;
                case 1531208100:
                    if (str.equals(m91943(1534239693 - ExpandableListView.getPackedPositionType(0L), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 1444037814, (-16777279) - Color.rgb(0, 0, 0), (short) ((-1) - ImageFormat.getBitsPerPixel(0)), (byte) Drawable.resolveOpacity(0, 0)).intern())) {
                        b3 = 1;
                    }
                    break;
            }
            if (b3 == 0 || b3 == 1) {
                return AdUnitActivity.class;
            }
            if (b3 != 2 && b3 != 3) {
                return null;
            }
            f97405 = (f97406 + 57) % 128;
            return BannerView.class;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
        /* JADX INFO: renamed from: ﾇ */
        public final String mo91188() {
            int i3 = f97405 + 93;
            f97406 = i3 % 128;
            if (i3 % 2 != 0) {
                UnityAds.getVersion();
                throw null;
            }
            String version = UnityAds.getVersion();
            if (version == null) {
                return null;
            }
            String str = version.split(m91943((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1534239638, TextUtils.getTrimmedLength("") - 1444037827, (ViewConfiguration.getEdgeSlop() >> 16) - 108, (short) Color.blue(0), (byte) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1)).intern())[0];
            int i4 = f97405 + 37;
            f97406 = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            throw null;
        }
    }

    public C13053cc(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﭖ */
    private static Object m91918() {
        IUnityAdsListener listener;
        int i3 = f97383 + 31;
        f97384 = i3 % 128;
        if (i3 % 2 == 0) {
            listener = UnityAds.getListener();
            int i4 = 11 / 0;
        } else {
            listener = UnityAds.getListener();
        }
        f97383 = (f97384 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
        return listener;
    }

    /* JADX INFO: renamed from: ﭸ */
    static /* synthetic */ Object m91919() {
        int i3 = f97383 + 49;
        f97384 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91918();
        }
        int i4 = 44 / 0;
        return m91918();
    }

    /* JADX INFO: renamed from: ﮐ */
    public static String m91920() {
        f97384 = (f97383 + 91) % 128;
        String gameId = ClientProperties.getGameId();
        f97383 = (f97384 + 21) % 128;
        return gameId;
    }

    /* JADX INFO: renamed from: ﱡ */
    public static Object m91921() {
        int i3 = f97384 + 23;
        f97383 = i3 % 128;
        if (i3 % 2 != 0) {
            WebViewApp.getCurrentApp();
            throw null;
        }
        WebViewApp currentApp = WebViewApp.getCurrentApp();
        f97384 = (f97383 + 25) % 128;
        return currentApp;
    }

    /* JADX INFO: renamed from: ﺙ */
    private static void m91922(IUnityAdsListener iUnityAdsListener) {
        int i3 = f97383 + 45;
        f97384 = i3 % 128;
        int i4 = i3 % 2;
        UnityAds.removeListener(iUnityAdsListener);
        if (i4 == 0) {
            int i5 = 54 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻏ */
    public static Enum m91923(String str) {
        int i3 = f97383 + 9;
        f97384 = i3 % 128;
        if (i3 % 2 == 0) {
            str.hashCode();
            throw null;
        }
        int iHashCode = str.hashCode();
        byte b3 = -1;
        if (iHashCode != 183181625) {
            if (iHashCode == 2066319421 && str.equals(m91925("ݎ〔槻ꅓ\uda39\u139d", 14172 - ((byte) KeyEvent.getModifierMetaStateMask())).intern())) {
                f97384 = (f97383 + 23) % 128;
                b3 = 1;
            }
        } else if (str.equals(m91935("ᕥ捩櫻鏢鼊际\u0ea4傪", View.MeasureSpec.makeMeasureSpec(0, 0) + 8).intern())) {
            f97383 = (f97384 + 47) % 128;
            b3 = 0;
        }
        if (b3 == 0) {
            return WebRequestEvent.COMPLETE;
        }
        if (b3 != 1) {
            return null;
        }
        return WebRequestEvent.FAILED;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ String m91924(BannerView bannerView) {
        f97384 = (f97383 + 33) % 128;
        String strM91928 = m91928(bannerView);
        f97383 = (f97384 + 87) % 128;
        return strM91928;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91925(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13131f.f98117) {
            try {
                C13131f.f98116 = i3;
                char[] cArr2 = new char[cArr.length];
                C13131f.f98118 = 0;
                while (true) {
                    int i4 = C13131f.f98118;
                    if (i4 < cArr.length) {
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f97386);
                        C13131f.f98118++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ void m91926(IUnityAdsListener iUnityAdsListener) {
        f97383 = (f97384 + 25) % 128;
        m91922(iUnityAdsListener);
        int i3 = f97384 + 73;
        f97383 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ void m91927(BannerView bannerView, BannerView.IListener iListener) {
        f97383 = (f97384 + 79) % 128;
        m91937(bannerView, iListener);
        int i3 = f97384 + 57;
        f97383 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91928(BannerView bannerView) {
        int i3 = f97384 + 11;
        f97383 = i3 % 128;
        int i4 = i3 % 2;
        String placementId = bannerView.getPlacementId();
        if (i4 != 0) {
            int i5 = 42 / 0;
        }
        f97384 = (f97383 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
        return placementId;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m91929(IUnityAdsListener iUnityAdsListener) {
        f97384 = (f97383 + 91) % 128;
        m91936(iUnityAdsListener);
        int i3 = f97383 + 5;
        f97384 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static BannerView.IListener m91930(BannerView bannerView) {
        int i3 = f97384 + 81;
        f97383 = i3 % 128;
        int i4 = i3 % 2;
        BannerView.IListener listener = bannerView.getListener();
        if (i4 != 0) {
            int i5 = 13 / 0;
        }
        return listener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x011e  */
    /* JADX INFO: renamed from: ｋ */
    public static Enum m91931(String str) {
        byte b3 = 7;
        switch (str.hashCode()) {
            case -1810696374:
                if (!str.equals(m91935("ऄ灡\ued7c㍾微㾓훦\uef80冎梱", TextUtils.indexOf((CharSequence) "", '0', 0) + 10).intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -1166291365:
                if (!str.equals(m91925("ݛkऩዿᮕ⍜Ⰷ", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1847).intern())) {
                    b3 = -1;
                } else {
                    f97383 = (f97384 + 67) % 128;
                    b3 = 6;
                }
                break;
            case -276710660:
                if (!str.equals(m91925("ݞࡆ\u1942⩘㭛䱻嵮湸罩聲鄜", 3847 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    f97384 = (f97383 + 93) % 128;
                    b3 = 1;
                }
                break;
            case -54373961:
                if (!str.equals(m91925("\u074bҼ°ಷࢡᒬႾᲜᢆ⒒ₒⲘ", 1019 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 63879010:
                if (!str.equals(m91925("\u074b邾⢥삥墑", (ViewConfiguration.getTouchSlop() >> 8) + 38903).intern())) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case 1167718561:
                if (!str.equals(m91935("ҟ嶲鳸稙Ꙩ\ue9c2㜉㠽擝♘", 8 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern())) {
                    b3 = -1;
                }
                break;
            case 1813675631:
                if (!str.equals(m91935("ㅹ\ue4f5㺤\ue09e玳\uf8c9擝♘", (ViewConfiguration.getLongPressTimeout() >> 16) + 7).intern())) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 1815350732:
                if (!str.equals(m91925("ݚ\ue984\udac9쬜뱠꺳鿻", TextUtils.lastIndexOf("", '0', 0) + 61130).intern())) {
                    b3 = -1;
                } else {
                    f97383 = (f97384 + 15) % 128;
                    b3 = 3;
                }
                break;
            case 1926303783:
                if (!str.equals(m91935("刉\ue11d\uebbc楚\udaf2띩", 6 - TextUtils.indexOf("", "", 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    f97384 = (f97383 + 43) % 128;
                    b3 = 0;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return WebViewEventCategory.ADUNIT;
            case 1:
                return WebViewEventCategory.VIDEOPLAYER;
            case 2:
                return WebViewEventCategory.REQUEST;
            case 3:
                return WebViewEventCategory.RESOLVE;
            case 4:
                return WebViewEventCategory.CACHE;
            case 5:
                return WebViewEventCategory.CONNECTIVITY;
            case 6:
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.STORAGE;
                f97383 = (f97384 + 3) % 128;
                return webViewEventCategory;
            case 7:
                return WebViewEventCategory.BROADCAST;
            case 8:
                return WebViewEventCategory.LIFECYCLE;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static void m91932(IUnityAdsListener iUnityAdsListener) {
        f97384 = (f97383 + 29) % 128;
        UnityAds.addListener(iUnityAdsListener);
        int i3 = f97384 + 23;
        f97383 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m91933(Object obj) {
        f97383 = (f97384 + 3) % 128;
        WebViewApp.setCurrentApp((c) obj);
        f97384 = (f97383 + 101) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ BannerView.IListener m91934(BannerView bannerView) {
        f97383 = (f97384 + 35) % 128;
        BannerView.IListener iListenerM91930 = m91930(bannerView);
        int i3 = f97384 + 123;
        f97383 = i3 % 128;
        if (i3 % 2 == 0) {
            return iListenerM91930;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m91935(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13265k.f98996) {
            try {
                char[] cArr2 = new char[cArr.length];
                C13265k.f98995 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i4 = C13265k.f98995;
                    if (i4 < cArr.length) {
                        cArr3[0] = cArr[i4];
                        cArr3[1] = cArr[i4 + 1];
                        int i5 = 58224;
                        for (int i6 = 0; i6 < 16; i6++) {
                            char c3 = cArr3[1];
                            char c4 = cArr3[0];
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f97385)) ^ ((c4 >>> 5) + f97387)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f97389) ^ ((c5 + i5) ^ ((c5 << 4) + f97388))));
                            i5 -= 40503;
                        }
                        int i7 = C13265k.f98995;
                        cArr2[i7] = cArr3[0];
                        cArr2[i7 + 1] = cArr3[1];
                        C13265k.f98995 = i7 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static void m91936(IUnityAdsListener iUnityAdsListener) {
        int i3 = f97384 + 61;
        f97383 = i3 % 128;
        int i4 = i3 % 2;
        UnityAds.setListener(iUnityAdsListener);
        if (i4 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static void m91937(BannerView bannerView, BannerView.IListener iListener) {
        f97384 = (f97383 + 11) % 128;
        bannerView.setListener(iListener);
        f97383 = (f97384 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m91938(IUnityAdsListener iUnityAdsListener) {
        f97384 = (f97383 + 73) % 128;
        m91932(iUnityAdsListener);
        f97384 = (f97383 + 31) % 128;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91925("ݯ抎첺㛢郱凞搨치⡾鎇ﶁ枬쇎⯙锋＠奏썚⺎袡", 26082 - TextUtils.indexOf((CharSequence) "", '0')).intern(), new AbstractC13025bb.a(this) { // from class: com.ironsource.adqualitysdk.sdk.i.cc.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13053cc.m91921();
            }
        });
        map.put(m91925("ݫ唛ꎯ\uf04a仸鲈\ue91a䟭鑗\ue204゠赵\udbed⦀蘱퓦Ⅸ缉", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 21090).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.8
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13053cc.this.m91939(list.get(0), interfaceC13058ch);
            }
        });
        map.put(m91935("䊾皈쾐ꚛ噶뜙\u0005誐䄃\ueed4鋫랪\uaaf7\u0bfc㵎皔澮ᔧꭘ鏉", 20 - Color.argb(0, 0, 0, 0)).intern(), new AbstractC13025bb.a(this) { // from class: com.ironsource.adqualitysdk.sdk.i.cc.10
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13053cc.m91933(list.get(0));
                return null;
            }
        });
        map.put(m91935("Ⳳ쐒䈆垆茠⤇\u1aed俲㢲\ue355", 9 - Color.green(0)).intern(), new AbstractC13025bb.a(this) { // from class: com.ironsource.adqualitysdk.sdk.i.cc.7
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13053cc.m91920();
            }
        });
        map.put(m91925("ݯꛈ䐶\ue3b2臲⽘캢泲\u0a61ꦡ圉\uf553铝㈚큺翆ᴶ벘嫠", (ViewConfiguration.getPressedStateDuration() >> 16) + 41381).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13053cc.m91919();
            }
        });
        map.put(m91925("ݻ̰࿆\u0a4aᘒኰᵒ᧺□\u2029ⳙ⢻㌽㿂㩪䘞䊶䵀䧰", 1117 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.6
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13053cc.m91929((IUnityAdsListener) list.get(0));
                return null;
            }
        });
        map.put(m91925("ݩꛛ䐂\ue278膺⿲촶歰૱ꠃ噝\uf599鏵\u3130\udf7e绔ᰖ멊妤", 41398 - ExpandableListView.getPackedPositionChild(0L)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.14
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13053cc.m91938((IUnityAdsListener) list.get(0));
                return null;
            }
        });
        map.put(m91935("\u0005誐逘\u09d6\ue8cb\ud965졧\udee5콘瑬웑춽\uf30c㳶讍쑷揃瘷뢟\uf3e8鍬갇", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 22).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.13
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13053cc.m91926((IUnityAdsListener) list.get(0));
                return null;
            }
        });
        map.put(m91925("ݯ鸾㗚첦戡淋邬㘤췵撔侀釯⢉칑时ﲖ鉙⧿삻晆ﴛ钵⩓", 39252 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), new AbstractC13025bb.a(this) { // from class: com.ironsource.adqualitysdk.sdk.i.cc.11
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13053cc.m91931((String) list.get(0));
            }
        });
        map.put(m91935("Ⳳ쐒쐏㿠P䑇嬏ꨋ㊦긹ᨠ\ue3a7䮡䉦\ue8cb\ud965䄃\ueed4", 18 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), new AbstractC13025bb.a(this) { // from class: com.ironsource.adqualitysdk.sdk.i.cc.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13053cc.m91923((String) list.get(0));
            }
        });
        map.put(m91935("Ⳳ쐒¢즤瀞畹官ミⴇ\uf53e䄃\ueed4\ude5b\uddb7", AndroidCharacter.getMirror('0') - '\"').intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13053cc.m91924((BannerView) list.get(0));
            }
        });
        map.put(m91935("Ⳳ쐒㯱㶭랔\uf6c7ꍅ㷓㦅⓹믝|啒ᕱꍅ㷓⩋㊖", 17 - Color.blue(0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13053cc.m91934((BannerView) list.get(0));
            }
        });
        map.put(m91925("ݻ篎︺犣\uf5e5桉\uecb4漘\ue262替\ud93f屺탘匪힌䫠쵊", View.MeasureSpec.makeMeasureSpec(0, 0) + 31907).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13053cc.m91927((BannerView) list.get(0), (BannerView.IListener) list.get(1));
                return null;
            }
        });
        f97383 = (f97384 + 123) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ｋ */
    public final Object m91939(Object obj, InterfaceC13058ch interfaceC13058ch) {
        c cVar = new c((WebViewApp) obj, interfaceC13058ch);
        f97384 = (f97383 + 21) % 128;
        return cVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:112:0x0425  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final Class mo91187(String str) {
        byte b3;
        switch (str.hashCode()) {
            case -2043984616:
                if (!str.equals(m91925("݊诎Ḩꊓ㗱령䲵\udffc扒\uf687秢ౄ邥⌖뙘㪂촗偱\ue4c2県舘軕ᄷꑻ", 36006 - Process.getGidForName("")).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case -1797664962:
                if (!str.equals(m91935("졧\udee5콘瑬䐵\ue998燜桷☿蕻\uf600̜⧃\uf7beᑣ뎍\u1adb鑣", 17 - (ViewConfiguration.getEdgeSlop() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case -1719935914:
                if (!str.equals(m91935("〶郜⩲鄣鍬갇❭厗꽻\uf7e8龓穱㢲\ue355", (ViewConfiguration.getTapTimeout() >> 16) + 13).intern())) {
                    b3 = -1;
                } else {
                    b3 = 32;
                }
                break;
            case -1673897431:
                if (!str.equals(m91925("݊뚘撄ኵ삩经Ⳬ\udaed裲䘞\uf410ꈐ倫๑뱃", MotionEvent.axisFromString("") + 45554).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.CAN;
                }
                break;
            case -1673719574:
                if (!str.equals(m91935("〶郜⩲鄣鍬갇논ꑷꦇ䗓끘ꍈ擔Ⅻⷣ\uec59", 15 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52481EM;
                }
                break;
            case -1627944928:
                if (!str.equals(m91935("〶郜⩲鄣鍬갇讍쑷揃瘷뢟\uf3e8鍬갇", TextUtils.indexOf("", "", 0) + 14).intern())) {
                    b3 = -1;
                } else {
                    f97384 = (f97383 + BuildConfig.API_LEVEL) % 128;
                    b3 = 19;
                }
                break;
            case -1543737546:
                if (!str.equals(m91925("ݝ\ud9ab뫻鬛籅嵈㾢რ\uf135퉓덣閳盭圠⡚ॸ", 57038 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1347165098:
                if (!str.equals(m91935("\ue687韖鋫랪\uaaf7\u0bfc㵎皔澮ᔧꭘ鏉", 12 - (ViewConfiguration.getTapTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97384 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS;
                    f97383 = i3 % 128;
                    int i4 = i3 % 2;
                    b3 = 4;
                }
                break;
            case -1251710408:
                if (!str.equals(m91935("\udd1d㨥ᘎ亇鸁᱗콘瑬꽢匥颭ꟾ䊾皈⢈挊礪┢ᨠ\ue3a7題ퟧ랔\uf6c7ꍅ㷓돭砅蔕陀㵎皔倢뼵〶郜⩲鄣鍬갇❭厗꽻\uf7e8", (ViewConfiguration.getJumpTapTimeout() >> 16) + 44).intern())) {
                    b3 = -1;
                } else {
                    b3 = 33;
                }
                break;
            case -858834302:
                if (str.equals(m91935("졧\udee5콘瑬䉺䬣랔\uf6c7ꍅ㷓▩㭴\uf600̜\udaf1᭏", Gravity.getAbsoluteGravity(0, 0) + 15).intern())) {
                    b3 = Ascii.f52489SI;
                } else {
                    b3 = -1;
                }
                break;
            case -800280637:
                if (!str.equals(m91935("〶郜⩲鄣鍬갇虩樂\udbac㷏簛\u788ea护燜桷溻욤᷸圯᧧ꛔԱ炛燜桷", 27 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case -618035586:
                if (!str.equals(m91935("졧\udee5콘瑬웑춽\uf30c㳶鋫랪\uaaf7\u0bfc㵎皔넾\ue98a", 14 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case -598903877:
                if (!str.equals(m91925("ݛ\ued71퍅륌꼍锹笢愖埳㷥⏇ঢ়ﾡ\ue5a7쮧놓ꙹ豙牎堮丮", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 59921).intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -327500225:
                if (!str.equals(m91935("鋫랪\uaaf7\u0bfc㵎皔猒옶\ue8cb\ud965䄃\ueed4\ue352꽜啒ᕱ旔콞瘵㠂", TextUtils.indexOf((CharSequence) "", '0') + 21).intern())) {
                    b3 = -1;
                } else {
                    f97384 = (f97383 + 65) % 128;
                    b3 = 6;
                }
                break;
            case -324012869:
                if (!str.equals(m91935("鋫랪謟敉滮怰ퟎ甀揃瘷", (Process.myTid() >> 22) + 10).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case -262912338:
                if (!str.equals(m91925("݊䣌頬\ue989㧹襃\uda93⫽穅쮫ᬎ", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 20388).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case -133620343:
                if (!str.equals(m91935("\ude2b낥揃瘷⒝苅驘홡뢟\uf3e8\uea0eⰼ", 11 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case -30759555:
                if (!str.equals(m91925("ݝ呅ꄧ︕䯽飦\uf5be䊎鹙\ueb66㠸闠\ue2d8㾶貣\ud861㕋舗\udf17Ⳣ秀횲≤罈찲", (ViewConfiguration.getJumpTapTimeout() >> 16) + 21283).intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 252148886:
                if (!str.equals(m91925("݉뮓纣㆛\uf49d랇檳ⶒ\ue084ꎖ暈ᦔ\udc88龂", KeyEvent.getDeadChar(0, 0) + 48383).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 626721475:
                if (!str.equals(m91935("졧\udee5콘瑬웑춽\uf30c㳶鋫랪\uaaf7\u0bfc㵎皔澮ᔧꭘ鏉", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 17).intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 692588017:
                if (!str.equals(m91935("〶郜⩲鄣鍬갇❭厗꽻\uf7e8\ue352꽜řೂ\udaf1᭏", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 15).intern())) {
                    b3 = -1;
                } else {
                    f97383 = (f97384 + 15) % 128;
                    b3 = Ascii.f52483FS;
                }
                break;
            case 819533772:
                if (!str.equals(m91925("݁꜒䟸\ue78c虀⛺욐敀Ԟꖡ䑻\ue41f蓰⍢쌩揝Νꉙ䋣\ue2a7", 41039 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    f97383 = (f97384 + 79) % 128;
                    b3 = Ascii.f52484GS;
                }
                break;
            case 961427118:
                if (!str.equals(m91925("݊\u2d26司禋깑퓱漢⽈唔箪", TextUtils.lastIndexOf("", '0') + 10832).intern())) {
                    b3 = -1;
                } else {
                    f97384 = (f97383 + 65) % 128;
                    b3 = 17;
                }
                break;
            case 961754217:
                if (!str.equals(m91935("〶郜⩲鄣鍬갇粳\uf108⋭髎", ExpandableListView.getPackedPositionChild(0L) + 11).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case 961844241:
                if (!str.equals(m91935("〶郜⩲鄣鍬갇❭厗꽻\uf7e8", (KeyEvent.getMaxKeyCode() >> 16) + 10).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SUB;
                }
                break;
            case 1067215379:
                if (!str.equals(m91925("ݫ叨깻懲啁ꆭﰻ䢕ꌉ︼䫺ꔃ\uf1cf䰮風\uf31f侑騔\uf563䇦鰊\ue8d1䌣龿\uea0e䚚釼\uec6e㢂鍹\uefab㨷隆\ue102㶄裓\ue37d㿆詅", 21647 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ESC;
                }
                break;
            case 1246120607:
                if (!str.equals(m91925("ݟ\ue09c좈낉颩背棛僺㣳\u2005ࠧ\uf025\ud821쁛ꡒ", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 59378).intern())) {
                    b3 = -1;
                } else {
                    f97383 = (f97384 + 49) % 128;
                    b3 = 5;
                }
                break;
            case 1326268204:
                if (!str.equals(m91925("݊ꡎ夨ਓ믱油ᶴ쵰繕⼠탇臩㊵\ue380鍞䐤\uf516\ua6fa埄", Color.green(0) + 44839).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52488RS;
                }
                break;
            case 1374920114:
                if (!str.equals(m91925("ݝ뚵擇ህ쀽繕\u2d9b\udba3觾䜆\uf544ꍪ", 45523 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 1407526303:
                if (!str.equals(m91935("〶郜⩲鄣鍬갇ሤ넑튳ﳝ鍬갇Ա炛ᨠ\ue3a7", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 15).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case 1646468069:
                if (!str.equals(m91935("〶郜⩲鄣鍬갇❭厗꽻\uf7e8讍쑷揃瘷뢟\uf3e8鍬갇", 18 - (ViewConfiguration.getEdgeSlop() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52492US;
                }
                break;
            case 1658279126:
                if (!str.equals(m91925("ݝᬕ㾇別皽襶귞쁞\ue4d9ݖᬘ㾐刘皦褃귑쁋\ue4eeݦ\u1bf5㾑刉皎褸궤쁿\ue4cfݚᯨ㹪刜皀褚", 7282 - ImageFormat.getBitsPerPixel(0)).intern())) {
                    b3 = -1;
                } else {
                    f97384 = (f97383 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
                    b3 = 2;
                }
                break;
            case 1982491468:
                if (!str.equals(m91925("݊ﻊ\uf420\ueb8f\ue1e1\ue755", 63907 - (ViewConfiguration.getScrollBarSize() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 2068667541:
                if (!str.equals(m91925("݊㽈眤꼅\ue7e9῟垞辀왳﹈㘶渊ꛫ\udecb", 14370 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    int i5 = f97383 + 23;
                    f97384 = i5 % 128;
                    b3 = i5 % 2 != 0 ? Ascii.SYN : (byte) 123;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return UnityAds.class;
            case 1:
                return IUnityAdsListener.class;
            case 2:
                return IUnityAdsExtendedListener.class;
            case 3:
                return WebViewApp.class;
            case 4:
                return c.class;
            case 5:
                return WebRequestEvent.class;
            case 6:
                return WebViewEventCategory.class;
            case 7:
                return UnityMonetization.class;
            case 8:
                return ShowAdListenerAdapter.class;
            case 9:
                return CustomEvent.class;
            case 10:
                return WebView.class;
            case 11:
                return WebRequest.class;
            case 12:
                return AdUnitActivity.class;
            case 13:
                return Banner.class;
            case 14:
                return UnityBanners.class;
            case 15:
                int i6 = f97383 + 93;
                f97384 = i6 % 128;
                if (i6 % 2 != 0) {
                    return UnityBannerSize.class;
                }
                throw null;
            case 16:
                return BannerShow.class;
            case 17:
                return BannerHide.class;
            case 18:
                return BannerEvent.class;
            case 19:
                return BannerListener.class;
            case 20:
                return BannersModuleConfiguration.class;
            case 21:
                return BannerProperties.class;
            case 22:
                return BannerPosition.class;
            case 23:
                return BannerWebPlayerContainer.class;
            case 24:
                return BannerErrorCode.class;
            case 25:
                return BannerErrorInfo.class;
            case 26:
            case 27:
                return BannerView.class;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return BannerViewCache.class;
            case 29:
                return IUnityBannerListener.class;
            case 30:
                return BannerView.IListener.class;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                return BannerView.Listener.class;
            case 32:
            case 33:
                return com.unity3d.services.banners.view.BannerView.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        int i3 = f97383 + 91;
        f97384 = i3 % 128;
        if (i3 % 2 == 0) {
            UnityAds.getVersion();
            throw null;
        }
        String version = UnityAds.getVersion();
        if (version != null) {
            f97384 = (f97383 + 121) % 128;
            return version.split(m91925("ܥ", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 25798).intern())[0];
        }
        f97383 = (f97384 + 119) % 128;
        return null;
    }
}
