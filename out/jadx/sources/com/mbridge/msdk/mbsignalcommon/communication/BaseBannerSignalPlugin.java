package com.mbridge.msdk.mbsignalcommon.communication;

import android.content.Context;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;

/* JADX INFO: loaded from: classes11.dex */
public abstract class BaseBannerSignalPlugin extends BannerSignalPluginDiff {

    /* JADX INFO: renamed from: a */
    public InterfaceC16619e f124098a;

    /* JADX INFO: renamed from: e */
    private final String f124099e = "BannerSignalPlugin";

    public void click(Object obj, String str) {
        try {
            C16489af.m112967b("BannerSignalPlugin", "click");
            InterfaceC16619e interfaceC16619e = this.f124098a;
            if (interfaceC16619e != null) {
                interfaceC16619e.mo113393b(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", "click", th);
        }
    }

    public void getFileInfo(Object obj, String str) {
        try {
            C16489af.m112967b("BannerSignalPlugin", "getFileInfo");
            InterfaceC16619e interfaceC16619e = this.f124098a;
            if (interfaceC16619e != null) {
                interfaceC16619e.mo113398j(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", "getFileInfo", th);
        }
    }

    public void getNetstat(Object obj, String str) {
        try {
            C16489af.m112967b("BannerSignalPlugin", "getNetstat");
            InterfaceC16619e interfaceC16619e = this.f124098a;
            if (interfaceC16619e != null) {
                interfaceC16619e.mo113512o(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", "getNetstat", th);
        }
    }

    public void handlerH5Exception(Object obj, String str) {
        try {
            C16489af.m112967b("BannerSignalPlugin", "handlerH5Exception");
            InterfaceC16619e interfaceC16619e = this.f124098a;
            if (interfaceC16619e != null) {
                interfaceC16619e.mo113510m(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", "handlerH5Exception", th);
        }
    }

    public void increaseOfferFrequence(Object obj, String str) {
        try {
            C16489af.m112967b("BannerSignalPlugin", "increaseOfferFrequence");
            InterfaceC16619e interfaceC16619e = this.f124098a;
            if (interfaceC16619e != null) {
                interfaceC16619e.mo113509l(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", "increaseOfferFrequence", th);
        }
    }

    public void init(Object obj, String str) {
        try {
            C16489af.m112967b("BannerSignalPlugin", C14170v8.a.f103990e);
            InterfaceC16619e interfaceC16619e = this.f124098a;
            if (interfaceC16619e != null) {
                interfaceC16619e.mo113391a(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", C14170v8.a.f103990e, th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mbridge.msdk.mbsignalcommon.windvane.AbstractC16634h
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        super.initialize(context, windVaneWebView);
        try {
            if (context instanceof InterfaceC16619e) {
                this.f124098a = (InterfaceC16619e) context;
            } else if (windVaneWebView.getObject() != null && (windVaneWebView.getObject() instanceof InterfaceC16619e)) {
                this.f124098a = (InterfaceC16619e) windVaneWebView.getObject();
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", MobileAdsBridgeBase.initializeMethodName, th);
        }
    }

    public void install(Object obj, String str) {
        try {
            C16489af.m112967b("BannerSignalPlugin", "install");
            InterfaceC16619e interfaceC16619e = this.f124098a;
            if (interfaceC16619e != null) {
                interfaceC16619e.mo113507g(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", "install", th);
        }
    }

    public void onSignalCommunication(Object obj, String str) {
        try {
            C16489af.m112967b("BannerSignalPlugin", "onSignalCommunication");
            InterfaceC16619e interfaceC16619e = this.f124098a;
            if (interfaceC16619e != null) {
                interfaceC16619e.mo113506f(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", "onSignalCommunication", th);
        }
    }

    public void openURL(Object obj, String str) {
        try {
            C16489af.m112967b("BannerSignalPlugin", "openURL");
            InterfaceC16619e interfaceC16619e = this.f124098a;
            if (interfaceC16619e != null) {
                interfaceC16619e.mo113511n(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", "openURL", th);
        }
    }

    public void readyStatus(Object obj, String str) {
        try {
            C16489af.m112967b("BannerSignalPlugin", "readyStatus");
            InterfaceC16619e interfaceC16619e = this.f124098a;
            if (interfaceC16619e != null) {
                interfaceC16619e.mo113394c(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", "readyStatus", th);
        }
    }

    public void reportUrls(Object obj, String str) {
        try {
            C16489af.m112967b("BannerSignalPlugin", "reportUrls");
            InterfaceC16619e interfaceC16619e = this.f124098a;
            if (interfaceC16619e != null) {
                interfaceC16619e.mo113399k(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", "reportUrls", th);
        }
    }

    public void resetCountdown(Object obj, String str) {
        try {
            C16489af.m112967b("BannerSignalPlugin", "resetCountdown");
            InterfaceC16619e interfaceC16619e = this.f124098a;
            if (interfaceC16619e != null) {
                interfaceC16619e.mo113508h(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", "resetCountdown", th);
        }
    }

    public void sendImpressions(Object obj, String str) {
        try {
            C16489af.m112967b("BannerSignalPlugin", "sendImpressions");
            InterfaceC16619e interfaceC16619e = this.f124098a;
            if (interfaceC16619e != null) {
                interfaceC16619e.mo113397i(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", "sendImpressions", th);
        }
    }

    public void toggleCloseBtn(Object obj, String str) {
        try {
            C16489af.m112967b("BannerSignalPlugin", "toggleCloseBtn");
            InterfaceC16619e interfaceC16619e = this.f124098a;
            if (interfaceC16619e != null) {
                interfaceC16619e.mo113395d(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", "toggleCloseBtn", th);
        }
    }

    public void triggerCloseBtn(Object obj, String str) {
        try {
            C16489af.m112967b("BannerSignalPlugin", "triggerCloseBtn");
            InterfaceC16619e interfaceC16619e = this.f124098a;
            if (interfaceC16619e != null) {
                interfaceC16619e.mo113396e(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalPlugin", "triggerCloseBtn", th);
        }
    }
}
