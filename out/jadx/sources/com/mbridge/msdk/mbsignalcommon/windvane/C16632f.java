package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import com.mbridge.msdk.mbsignalcommon.base.C16595e;
import com.mbridge.msdk.mbsignalcommon.communication.BannerSignalPlugin;
import com.mbridge.msdk.mbsignalcommon.mraid.MraidSignalCommunication;
import com.mbridge.msdk.mbsignalcommon.webEnvCheck.WebGLCheckSignal;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.video.signal.communication.RewardSignal;
import com.mbridge.msdk.video.signal.communication.VideoCommunication;
import java.util.HashMap;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.windvane.f */
/* JADX INFO: loaded from: classes11.dex */
public final class C16632f {

    /* JADX INFO: renamed from: a */
    private static HashMap<String, Class> f124161a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private Context f124162b;

    /* JADX INFO: renamed from: c */
    private Object f124163c;

    /* JADX INFO: renamed from: d */
    private WindVaneWebView f124164d;

    public C16632f(Context context, WindVaneWebView windVaneWebView) {
        this.f124162b = context;
        this.f124164d = windVaneWebView;
        try {
            m113556a(C16595e.f124032a, Class.forName("com.mbridge.msdk.interstitial.signalcommon.interstitial"));
        } catch (ClassNotFoundException unused) {
        }
        try {
            int i3 = RewardSignal.f126736g;
            m113556a(C16595e.f124033b, RewardSignal.class);
        } catch (ClassNotFoundException unused2) {
        }
        try {
            int i4 = VideoCommunication.f126762g;
            m113556a(C16595e.f124034c, VideoCommunication.class);
        } catch (ClassNotFoundException unused3) {
        }
        try {
            int i5 = MraidSignalCommunication.f124105g;
            m113556a(C16595e.f124036e, MraidSignalCommunication.class);
        } catch (ClassNotFoundException unused4) {
        }
        try {
            int i6 = BannerSignalPlugin.f124097g;
            m113556a(C16595e.f124037f, BannerSignalPlugin.class);
        } catch (ClassNotFoundException unused5) {
        }
        try {
            m113556a(C16595e.f124038g, Class.forName("com.mbridge.msdk.splash.signal.SplashSignal"));
        } catch (ClassNotFoundException unused6) {
        }
        try {
            int i7 = WebGLCheckSignal.f124117g;
            m113556a(C16595e.f124039h, WebGLCheckSignal.class);
        } catch (ClassNotFoundException unused7) {
        }
        try {
            if (C16299b.m111872a()) {
                Class<?> cls = Class.forName("com.mbridge.msdk.mbsignalcommon.confirmation.bridge.ConfirmationJsBridgePlugin");
                m113556a(cls.getSimpleName(), cls);
            }
        } catch (Exception unused8) {
        }
    }

    /* JADX INFO: renamed from: a */
    private Object m113552a(String str, WindVaneWebView windVaneWebView, Context context) {
        Class cls = f124161a.get(str);
        if (cls == null) {
            return null;
        }
        try {
            if (!AbstractC16634h.class.isAssignableFrom(cls)) {
                return null;
            }
            AbstractC16634h abstractC16634h = (AbstractC16634h) cls.newInstance();
            abstractC16634h.initialize(context, windVaneWebView);
            abstractC16634h.initialize(this.f124163c, windVaneWebView);
            return abstractC16634h;
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Object m113553a(String str) {
        if (f124161a == null) {
            f124161a = new HashMap<>();
        }
        return m113552a(str, this.f124164d, this.f124162b);
    }

    /* JADX INFO: renamed from: a */
    public final void m113554a(Context context) {
        this.f124162b = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m113555a(Object obj) {
        this.f124163c = obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m113556a(String str, Class cls) {
        if (f124161a == null) {
            f124161a = new HashMap<>();
        }
        f124161a.put(str, cls);
    }
}
