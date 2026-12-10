package com.mbridge.msdk.video.signal.p338a;

import android.app.Activity;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.json.C14170v8;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.video.signal.InterfaceC17386a;
import com.mbridge.msdk.video.signal.InterfaceC17499d;
import com.mbridge.msdk.videocommon.p342d.C17519c;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC17387a implements InterfaceC17499d {

    /* JADX INFO: renamed from: j */
    protected String f126694j;

    /* JADX INFO: renamed from: k */
    protected C17519c f126695k;

    /* JADX INFO: renamed from: l */
    protected C16185a f126696l;

    /* JADX INFO: renamed from: a */
    protected boolean f126685a = false;

    /* JADX INFO: renamed from: b */
    protected boolean f126686b = false;

    /* JADX INFO: renamed from: c */
    protected int f126687c = 0;

    /* JADX INFO: renamed from: d */
    protected int f126688d = 0;

    /* JADX INFO: renamed from: e */
    protected int f126689e = 0;

    /* JADX INFO: renamed from: f */
    protected int f126690f = 0;

    /* JADX INFO: renamed from: g */
    protected int f126691g = 0;

    /* JADX INFO: renamed from: h */
    protected int f126692h = 1;

    /* JADX INFO: renamed from: i */
    protected int f126693i = -1;

    /* JADX INFO: renamed from: m */
    public InterfaceC17386a.a f126697m = new a();

    /* JADX INFO: renamed from: n */
    protected int f126698n = 2;

    /* JADX INFO: renamed from: o */
    private AdSession f126699o = null;

    /* JADX INFO: renamed from: p */
    private MediaEvents f126700p = null;

    /* JADX INFO: renamed from: q */
    private AdEvents f126701q = null;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.a$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static class a implements InterfaceC17386a.a {
        @Override // com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: a */
        public void mo115025a() {
            C16489af.m112964a("DefaultJSCommon", "onInitSuccess");
        }

        @Override // com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: a */
        public void mo115026a(int i3, String str) {
            C16489af.m112964a("DefaultJSCommon", "onH5Error,code:" + i3 + "，msg:" + str);
        }

        @Override // com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: a */
        public void mo115027a(boolean z2) {
            C16489af.m112964a("DefaultJSCommon", "onStartInstall");
        }

        @Override // com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: b */
        public void mo115028b() {
            C16489af.m112964a("DefaultJSCommon", "videoLocationReady");
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDismissLoading(Campaign campaign) {
            C16489af.m112964a("DefaultJSCommon", "onDismissLoading,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadFinish(Campaign campaign) {
            C16489af.m112964a("DefaultJSCommon", "onDownloadFinish,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadProgress(int i3) {
            C16489af.m112964a("DefaultJSCommon", "onDownloadProgress,progress:" + i3);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadStart(Campaign campaign) {
            C16489af.m112964a("DefaultJSCommon", "onDownloadStart,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign campaign, String str) {
            C16489af.m112964a("DefaultJSCommon", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public boolean onInterceptDefaultLoadingDialog() {
            C16489af.m112964a("DefaultJSCommon", "onInterceptDefaultLoadingDialog");
            return false;
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign campaign, String str) {
            C16489af.m112964a("DefaultJSCommon", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onShowLoading(Campaign campaign) {
            C16489af.m112964a("DefaultJSCommon", "onShowLoading,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign campaign, String str) {
            C16489af.m112964a("DefaultJSCommon", "onStartRedirection,campaign:" + campaign + ",url:" + str);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.a$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static class b implements InterfaceC17386a.a {

        /* JADX INFO: renamed from: a */
        private InterfaceC17499d f126702a;

        /* JADX INFO: renamed from: b */
        private InterfaceC17386a.a f126703b;

        public b(InterfaceC17499d interfaceC17499d, InterfaceC17386a.a aVar) {
            this.f126702a = interfaceC17499d;
            this.f126703b = aVar;
        }

        @Override // com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: a */
        public final void mo115025a() {
            InterfaceC17386a.a aVar = this.f126703b;
            if (aVar != null) {
                aVar.mo115025a();
            }
        }

        @Override // com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: a */
        public final void mo115026a(int i3, String str) {
            InterfaceC17386a.a aVar = this.f126703b;
            if (aVar != null) {
                aVar.mo115026a(i3, str);
            }
        }

        @Override // com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: a */
        public final void mo115027a(boolean z2) {
            InterfaceC17386a.a aVar = this.f126703b;
            if (aVar != null) {
                aVar.mo115027a(z2);
            }
        }

        @Override // com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: b */
        public final void mo115028b() {
            InterfaceC17386a.a aVar = this.f126703b;
            if (aVar != null) {
                aVar.mo115028b();
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final void onDismissLoading(Campaign campaign) {
            InterfaceC17386a.a aVar = this.f126703b;
            if (aVar != null) {
                aVar.onDismissLoading(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final void onDownloadFinish(Campaign campaign) {
            InterfaceC17386a.a aVar = this.f126703b;
            if (aVar != null) {
                aVar.onDownloadFinish(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final void onDownloadProgress(int i3) {
            InterfaceC17386a.a aVar = this.f126703b;
            if (aVar != null) {
                aVar.onDownloadProgress(i3);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final void onDownloadStart(Campaign campaign) {
            InterfaceC17386a.a aVar = this.f126703b;
            if (aVar != null) {
                aVar.onDownloadStart(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public final void onFinishRedirection(Campaign campaign, String str) {
            InterfaceC17386a.a aVar = this.f126703b;
            if (aVar != null) {
                aVar.onFinishRedirection(campaign, str);
            }
            InterfaceC17499d interfaceC17499d = this.f126702a;
            if (interfaceC17499d != null) {
                interfaceC17499d.mo115531d();
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final boolean onInterceptDefaultLoadingDialog() {
            InterfaceC17386a.a aVar = this.f126703b;
            return aVar != null && aVar.onInterceptDefaultLoadingDialog();
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public final void onRedirectionFailed(Campaign campaign, String str) {
            InterfaceC17386a.a aVar = this.f126703b;
            if (aVar != null) {
                aVar.onRedirectionFailed(campaign, str);
            }
            InterfaceC17499d interfaceC17499d = this.f126702a;
            if (interfaceC17499d != null) {
                interfaceC17499d.mo115531d();
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final void onShowLoading(Campaign campaign) {
            InterfaceC17386a.a aVar = this.f126703b;
            if (aVar != null) {
                aVar.onShowLoading(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public final void onStartRedirection(Campaign campaign, String str) {
            InterfaceC17386a.a aVar = this.f126703b;
            if (aVar != null) {
                aVar.onStartRedirection(campaign, str);
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: a */
    public final int mo115514a() {
        return this.f126691g;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: a */
    public final void mo115515a(int i3) {
        this.f126698n = i3;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: a */
    public void mo115516a(int i3, String str) {
        C16489af.m112964a("DefaultJSCommon", "statistics,type:" + i3 + ",json:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: a */
    public void mo115517a(Activity activity) {
        C16489af.m112964a("DefaultJSCommon", "setActivity ");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: a */
    public final void mo115518a(AdEvents adEvents) {
        this.f126701q = adEvents;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: a */
    public final void mo115519a(AdSession adSession) {
        this.f126699o = adSession;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: a */
    public final void mo115520a(MediaEvents mediaEvents) {
        this.f126700p = mediaEvents;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: a */
    public final void mo115521a(InterfaceC17386a.a aVar) {
        C16489af.m112964a("DefaultJSCommon", "setTrackingListener:" + aVar);
        this.f126697m = aVar;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: a */
    public final void mo115522a(C17519c c17519c) {
        C16489af.m112964a("DefaultJSCommon", "setSetting:" + c17519c);
        this.f126695k = c17519c;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: a */
    public final void mo115523a(String str) {
        C16489af.m112964a("DefaultJSCommon", "setUnitId:" + str);
        this.f126694j = str;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: a */
    public final void mo115524a(boolean z2) {
        C16489af.m112964a("DefaultJSCommon", "setIsShowingTransparent:" + z2);
        this.f126686b = z2;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: b */
    public final void mo115525b(int i3) {
        this.f126688d = i3;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: b */
    public void mo115526b(String str) {
        C16489af.m112964a("DefaultJSCommon", "setNotchArea");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: b */
    public final void mo115527b(boolean z2) {
        this.f126685a = z2;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: b */
    public final boolean mo115528b() {
        return this.f126685a;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: c */
    public String mo115529c() {
        C16489af.m112964a("DefaultJSCommon", C14170v8.a.f103990e);
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: c */
    public final void mo115530c(int i3) {
        this.f126687c = i3;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17500e
    public void click(int i3, String str) {
        C16489af.m112964a("DefaultJSCommon", "click:type" + i3 + ",pt:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: d */
    public void mo115531d() {
        C16489af.m112964a("DefaultJSCommon", "finish");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: d */
    public final void mo115532d(int i3) {
        this.f126689e = i3;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: e */
    public final void mo115533e() {
        C16489af.m112964a("DefaultJSCommon", "release");
        C16185a c16185a = this.f126696l;
        if (c16185a != null) {
            c16185a.m111560a(false);
            this.f126696l.m111558a((NativeListener.NativeTrackingListener) null);
            this.f126696l.m111552a();
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: e */
    public final void mo115534e(int i3) {
        this.f126691g = i3;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: f */
    public void mo115535f() {
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: f */
    public final void mo115536f(int i3) {
        this.f126693i = i3;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: g */
    public final int mo115537g() {
        return this.f126693i;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: g */
    public String mo115538g(int i3) {
        C16489af.m112964a("DefaultJSCommon", "getSDKInfo");
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: h */
    public final int mo115539h() {
        C16489af.m112964a("DefaultJSCommon", "getAlertDialogRole " + this.f126692h);
        return this.f126692h;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: h */
    public final void mo115540h(int i3) {
        C16489af.m112964a("DefaultJSCommon", "setAlertDialogRole " + i3);
        this.f126692h = i3;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17500e
    public void handlerH5Exception(int i3, String str) {
        C16489af.m112964a("DefaultJSCommon", "handlerH5Exception,code=" + i3 + ",msg:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: i */
    public String mo115541i() {
        C16489af.m112964a("DefaultJSCommon", "getNotchArea");
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final AdSession m115542j() {
        return this.f126699o;
    }

    /* JADX INFO: renamed from: k */
    public final MediaEvents m115543k() {
        return this.f126700p;
    }

    /* JADX INFO: renamed from: l */
    public final AdEvents m115544l() {
        return this.f126701q;
    }

    /* JADX INFO: renamed from: m */
    public final int m115545m() {
        if (this.f126687c == 0 && this.f126686b) {
            this.f126687c = 1;
        }
        return this.f126687c;
    }

    /* JADX INFO: renamed from: n */
    public final int m115546n() {
        if (this.f126688d == 0 && this.f126686b) {
            this.f126688d = 1;
        }
        return this.f126688d;
    }

    /* JADX INFO: renamed from: o */
    public final int m115547o() {
        if (this.f126689e == 0 && this.f126686b) {
            this.f126689e = 1;
        }
        return this.f126689e;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m115548p() {
        return this.f126686b;
    }
}
