package com.mbridge.msdk.click;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.drive.DriveFile;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.p232a.C16186a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16381e;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16326d;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.report.C16465h;
import com.mbridge.msdk.foundation.same.report.C16466i;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16493aj;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.MIMManager;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.LoadingActivity;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.scheme.applet.AppletModelManager;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;
import com.p346my.target.common.StoreType;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.click.a */
/* JADX INFO: loaded from: classes14.dex */
public final class C16185a {

    /* JADX INFO: renamed from: a */
    public static boolean f121904a;

    /* JADX INFO: renamed from: b */
    public static Map<String, Long> f121905b = new HashMap();

    /* JADX INFO: renamed from: c */
    public static Set<String> f121906c = new HashSet();

    /* JADX INFO: renamed from: d */
    private String f121907d;

    /* JADX INFO: renamed from: e */
    private long f121908e;

    /* JADX INFO: renamed from: f */
    private C16329g f121909f;

    /* JADX INFO: renamed from: g */
    private Context f121910g;

    /* JADX INFO: renamed from: h */
    private C16192d f121911h;

    /* JADX INFO: renamed from: j */
    private C16465h f121913j;

    /* JADX INFO: renamed from: k */
    private C16180g f121914k;

    /* JADX INFO: renamed from: l */
    private boolean f121915l;

    /* JADX INFO: renamed from: o */
    private boolean f121918o;

    /* JADX INFO: renamed from: p */
    private InterfaceC16199i f121919p;

    /* JADX INFO: renamed from: i */
    private NativeListener.NativeTrackingListener f121912i = null;

    /* JADX INFO: renamed from: m */
    private boolean f121916m = false;

    /* JADX INFO: renamed from: n */
    private boolean f121917n = true;

    public C16185a(Context context, String str) {
        this.f121909f = null;
        this.f121910g = null;
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(str);
        this.f121914k = c16180gM111490b;
        if (c16180gM111490b == null) {
            C16181h.m111482a();
            this.f121914k = C16182i.m111503a();
        }
        this.f121915l = this.f121914k.m111302aK();
        Context applicationContext = context.getApplicationContext();
        this.f121910g = applicationContext;
        this.f121907d = str;
        if (this.f121909f == null) {
            this.f121909f = C16329g.m112189a(applicationContext);
        }
        this.f121913j = new C16465h(this.f121910g);
    }

    /* JADX INFO: renamed from: a */
    private AppletSchemeCallBack m111524a(NativeListener.NativeTrackingListener nativeTrackingListener, CampaignEx campaignEx, AppletsModel appletsModel, C16185a c16185a) {
        return new C16197g(nativeTrackingListener, campaignEx, appletsModel, c16185a);
    }

    /* JADX INFO: renamed from: a */
    private void m111526a(int i3, String str, CampaignEx campaignEx, NativeListener.NativeTrackingListener nativeTrackingListener, List<String> list) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (i3 == 2) {
                    C16493aj.m113002a(this.f121910g, str, campaignEx, nativeTrackingListener, list);
                } else {
                    C16493aj.m113004a(this.f121910g, str, nativeTrackingListener, campaignEx, list);
                }
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("CommonClickControl", th.getMessage(), th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m111527a(Context context, CampaignEx campaignEx, String str, String str2, boolean z2, boolean z3) {
        if (context == null) {
            return;
        }
        new C16192d(context.getApplicationContext()).m111614a(str, campaignEx, null, str2, z2, z3, C16186a.f121942f);
    }

    /* JADX INFO: renamed from: a */
    public static void m111528a(Context context, final CampaignEx campaignEx, String str, final String str2, boolean z2, boolean z3, final int i3) {
        final int i4;
        if (context == null) {
            return;
        }
        if (campaignEx != null) {
            try {
                String strM111546b = m111546b(i3);
                C16458e c16458e = new C16458e();
                c16458e.m112758a("result", 3);
                C16457d.m112733a().m112742a(strM111546b, campaignEx, c16458e);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
        if (TextUtils.isEmpty(str2)) {
            i4 = -1;
        } else {
            i4 = str2.startsWith("tcp") ? 1 : 0;
        }
        new C16192d(context.getApplicationContext()).m111614a(str, campaignEx, new InterfaceC16196f() { // from class: com.mbridge.msdk.click.a.1
            @Override // com.mbridge.msdk.click.InterfaceC16196f
            /* JADX INFO: renamed from: a */
            public final void mo111561a(Object obj) {
            }

            @Override // com.mbridge.msdk.click.InterfaceC16196f
            /* JADX INFO: renamed from: a */
            public final void mo111562a(Object obj, String str3) {
                try {
                    String strM111546b2 = C16185a.m111546b(i3);
                    C16458e c16458e2 = new C16458e();
                    c16458e2.m112758a("result", 2);
                    if (obj instanceof JumpLoaderResult) {
                        JumpLoaderResult jumpLoaderResult = (JumpLoaderResult) obj;
                        String exceptionMsg = jumpLoaderResult.getExceptionMsg();
                        if (!TextUtils.isEmpty(exceptionMsg)) {
                            str3 = exceptionMsg;
                        }
                        c16458e2.m112758a("reason", str3);
                        c16458e2.m112758a("status_code", Integer.valueOf(jumpLoaderResult.getStatusCode()));
                    }
                    c16458e2.m112758a("code", "");
                    c16458e2.m112758a("failingURL", C16500aq.m113101d(str2));
                    c16458e2.m112758a("net_ty", String.valueOf(i4));
                    if (campaignEx != null) {
                        C16457d.m112733a().m112742a(strM111546b2, campaignEx, c16458e2);
                    }
                } catch (Exception e4) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("CommonClickControl", e4.getMessage());
                    }
                }
            }

            @Override // com.mbridge.msdk.click.InterfaceC16196f
            /* JADX INFO: renamed from: b */
            public final void mo111563b(Object obj) {
                try {
                    C16458e c16458e2 = new C16458e();
                    c16458e2.m112758a("result", 2);
                    c16458e2.m112758a("net_ty", String.valueOf(i4));
                    if (obj != null && (obj instanceof JumpLoaderResult)) {
                        JumpLoaderResult jumpLoaderResult = (JumpLoaderResult) obj;
                        String str3 = jumpLoaderResult.getStatusCode() + "";
                        c16458e2.m112758a("status_code", str3);
                        if (str3.startsWith("2")) {
                            c16458e2.m112758a("result", 1);
                        } else {
                            String exceptionMsg = jumpLoaderResult.getExceptionMsg();
                            if (TextUtils.isEmpty(exceptionMsg)) {
                                exceptionMsg = "UNKNOWN EXCEPTION and Status Code is : " + str3;
                            }
                            c16458e2.m112758a("failingURL", C16500aq.m113101d(str2));
                            c16458e2.m112758a("reason", exceptionMsg);
                        }
                    }
                    String strM111546b2 = C16185a.m111546b(i3);
                    if (campaignEx != null) {
                        C16457d.m112733a().m112742a(strM111546b2, campaignEx, c16458e2);
                    }
                } catch (Exception e4) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("CommonClickControl", e4.getMessage());
                    }
                }
            }
        }, str2, z2, z3, i3);
    }

    /* JADX INFO: renamed from: a */
    public static void m111529a(Context context, CampaignEx campaignEx, String str, String[] strArr, boolean z2, boolean z3) {
        if (context == null || campaignEx == null || TextUtils.isEmpty(str) || strArr == null) {
            return;
        }
        C16192d c16192d = new C16192d(context.getApplicationContext());
        for (String str2 : strArr) {
            c16192d.m111614a(str, campaignEx, new InterfaceC16196f() { // from class: com.mbridge.msdk.click.a.2
                @Override // com.mbridge.msdk.click.InterfaceC16196f
                /* JADX INFO: renamed from: a */
                public final void mo111561a(Object obj) {
                }

                @Override // com.mbridge.msdk.click.InterfaceC16196f
                /* JADX INFO: renamed from: a */
                public final void mo111562a(Object obj, String str3) {
                }

                @Override // com.mbridge.msdk.click.InterfaceC16196f
                /* JADX INFO: renamed from: b */
                public final void mo111563b(Object obj) {
                }
            }, str2, z2, z3, C16186a.f121942f);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m111530a(Context context, CampaignEx campaignEx, List<String> list) {
        if (context == null) {
            C16466i.m112817a(C16315c.m112030m().m111984c(), campaignEx, 2, "context is null", this.f121907d);
            return;
        }
        boolean z2 = C16485ab.m112940z() == 1;
        boolean z3 = C16485ab.m112933v(context) == 1;
        if (!z2 || !z3) {
            C16466i.m112817a(context, campaignEx, 2, "integrated:" + z2 + "-hasWx:" + z3, this.f121907d);
            m111538a(campaignEx, list);
            return;
        }
        String ghId = campaignEx.getGhId();
        String ghPath = campaignEx.getGhPath();
        String bindId = campaignEx.getBindId();
        String strM111994h = C16315c.m112030m().m111994h();
        if (TextUtils.isEmpty(ghId)) {
            m111538a(campaignEx, list);
            C16466i.m112817a(context, campaignEx, 2, "ghid is empty", this.f121907d);
            return;
        }
        try {
            if (!TextUtils.isEmpty(strM111994h)) {
                bindId = strM111994h;
            }
            Object objM112893b = C16485ab.m112893b(bindId);
            Class<?> cls = Class.forName("com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram$Req");
            Object objNewInstance = cls.newInstance();
            cls.getField("userName").set(objNewInstance, ghId);
            cls.getField("path").set(objNewInstance, ghPath);
            cls.getField("miniprogramType").set(objNewInstance, cls.getField("MINIPTOGRAM_TYPE_RELEASE").get(null));
            Class.forName("com.tencent.mm.opensdk.openapi.IWXAPI").getMethod("sendReq", Class.forName("com.tencent.mm.opensdk.modelbase.BaseReq")).invoke(objM112893b, objNewInstance);
            C16466i.m112817a(context, campaignEx, 1, "", this.f121907d);
        } catch (Throwable th) {
            C16466i.m112817a(context, campaignEx, 2, th.getMessage(), this.f121907d);
            m111538a(campaignEx, list);
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m111532a(C16185a c16185a, CampaignEx campaignEx) {
        try {
            Intent intent = new Intent(c16185a.f121910g, (Class<?>) LoadingActivity.class);
            intent.setFlags(DriveFile.MODE_READ_ONLY);
            intent.putExtra(CampaignEx.JSON_KEY_ICON_URL, campaignEx.getIconUrl());
            c16185a.f121910g.startActivity(intent);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("CommonClickControl", "Exception", e3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m111534a(C16185a c16185a, final boolean z2, final Campaign campaign) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mbridge.msdk.click.a.5
            @Override // java.lang.Runnable
            public final void run() {
                if (z2 && !C16185a.f121904a && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                    C16185a.m111551f(C16185a.this);
                }
                if (C16185a.this.f121912i == null || C16185a.f121904a || !MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                    return;
                }
                C16185a.this.f121912i.onDismissLoading(campaign);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m111535a(JumpLoaderResult jumpLoaderResult, CampaignEx campaignEx, boolean z2) {
        m111553a(jumpLoaderResult, campaignEx, 1, z2);
    }

    /* JADX INFO: renamed from: a */
    private void m111536a(CampaignEx campaignEx, int i3, int i4, List<String> list) {
        try {
            C16458e c16458e = new C16458e();
            c16458e.m112758a("type", Integer.valueOf(i3));
            c16458e.m112758a("result", Integer.valueOf(i4));
            if (list != null) {
                c16458e.m112758a("click_path", list.toString());
            }
            C16457d.m112733a().m112742a("2000150", campaignEx, c16458e);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("CommonClickControl", e3.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1 A[Catch: Exception -> 0x0028, TryCatch #0 {Exception -> 0x0028, blocks: (B:3:0x000a, B:10:0x0017, B:12:0x0021, B:17:0x002b, B:20:0x0039, B:22:0x003f, B:25:0x0053, B:27:0x0057, B:29:0x0069, B:32:0x0073, B:34:0x007d, B:36:0x0087, B:39:0x0097, B:47:0x00d1, B:48:0x00e0, B:51:0x00e6, B:74:0x0155, B:76:0x0163, B:78:0x016b, B:82:0x0173, B:77:0x0168, B:43:0x00a8, B:45:0x00b2, B:55:0x00f4, B:57:0x010b, B:60:0x0111, B:63:0x011d, B:65:0x0123, B:67:0x0127, B:69:0x012d, B:71:0x013f, B:73:0x014e, B:84:0x017d, B:86:0x0184), top: B:90:0x000a }] */
    /* JADX INFO: renamed from: a */
    public void m111537a(CampaignEx campaignEx, JumpLoaderResult jumpLoaderResult, boolean z2, boolean z3, Boolean bool, List<String> list) {
        boolean z4;
        try {
            if (this.f121917n) {
                if (campaignEx == null || jumpLoaderResult == null) {
                    if (z2) {
                        m111535a(jumpLoaderResult, campaignEx, true);
                        NativeListener.NativeTrackingListener nativeTrackingListener = this.f121912i;
                        if (nativeTrackingListener != null) {
                            nativeTrackingListener.onRedirectionFailed(null, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                int iM111544b = m111544b();
                int code = jumpLoaderResult.getCode();
                if (bool == null || bool.booleanValue()) {
                    if (TextUtils.isEmpty(jumpLoaderResult.getUrl()) && z2) {
                        int linkType = campaignEx.getLinkType();
                        if (linkType == 2) {
                            m111542a(campaignEx, jumpLoaderResult, z2, m111544b(), list);
                            return;
                        }
                        if (linkType == 3) {
                            m111543a(campaignEx, jumpLoaderResult, z2, list);
                            return;
                        }
                        C16493aj.m113004a(this.f121910g, campaignEx.getClickURL(), this.f121912i, campaignEx, list);
                        m111535a(jumpLoaderResult, campaignEx, true);
                        NativeListener.NativeTrackingListener nativeTrackingListener2 = this.f121912i;
                        if (nativeTrackingListener2 != null) {
                            nativeTrackingListener2.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
                            return;
                        }
                        return;
                    }
                    if (code == 1) {
                        if (TextUtils.isEmpty(campaignEx.getPackageName()) || TextUtils.isEmpty(jumpLoaderResult.getUrl()) || !jumpLoaderResult.getUrl().contains(campaignEx.getPackageName()) || !z2) {
                            if (z2) {
                                if (TextUtils.isEmpty(campaignEx.getPackageName())) {
                                    m111526a(iM111544b, jumpLoaderResult.getUrl(), campaignEx, this.f121912i, list);
                                } else {
                                    if (!C16493aj.a.m113011a(this.f121910g, "market://details?id=" + campaignEx.getPackageName(), this.f121912i)) {
                                        m111526a(iM111544b, jumpLoaderResult.getUrl(), campaignEx, this.f121912i, list);
                                    }
                                }
                            }
                        } else if (!C16493aj.a.m113011a(this.f121910g, jumpLoaderResult.getUrl(), this.f121912i)) {
                            m111526a(iM111544b, jumpLoaderResult.getUrl(), campaignEx, this.f121912i, list);
                        }
                        NativeListener.NativeTrackingListener nativeTrackingListener3 = this.f121912i;
                        if (nativeTrackingListener3 != null && z2) {
                            nativeTrackingListener3.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
                        }
                        z4 = true;
                    } else if (code == 3) {
                        if (z2) {
                            z4 = true;
                            C16189b.m111598a(this.f121910g, campaignEx, this.f121907d, jumpLoaderResult, bool, this.f121912i, list);
                        } else {
                            z4 = true;
                        }
                        NativeListener.NativeTrackingListener nativeTrackingListener4 = this.f121912i;
                        if (nativeTrackingListener4 != null && z2) {
                            nativeTrackingListener4.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
                        }
                    } else {
                        z4 = true;
                        if (z2) {
                            if (3 == campaignEx.getLinkType()) {
                                m111543a(campaignEx, jumpLoaderResult, z2, list);
                                return;
                            } else {
                                if (2 == campaignEx.getLinkType()) {
                                    m111542a(campaignEx, jumpLoaderResult, z2, m111544b(), list);
                                    return;
                                }
                                C16493aj.m113004a(this.f121910g, jumpLoaderResult.getUrl(), this.f121912i, campaignEx, list);
                                NativeListener.NativeTrackingListener nativeTrackingListener5 = this.f121912i;
                                if (nativeTrackingListener5 != null) {
                                    nativeTrackingListener5.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
                                }
                            }
                        }
                    }
                    if (m111540a(campaignEx.getLinkType(), jumpLoaderResult.getUrl())) {
                        m111535a(jumpLoaderResult, campaignEx, false);
                    } else {
                        m111535a(jumpLoaderResult, campaignEx, z4);
                    }
                    NativeListener.NativeTrackingListener nativeTrackingListener6 = this.f121912i;
                    if (nativeTrackingListener6 == null || z2 || !z3) {
                        return;
                    }
                    nativeTrackingListener6.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m111538a(CampaignEx campaignEx, List<String> list) {
        if (m111544b() == 2) {
            C16493aj.m113002a(this.f121910g, campaignEx.getClickURL(), campaignEx, this.f121912i, list);
        } else {
            C16493aj.m113004a(this.f121910g, campaignEx.getClickURL(), this.f121912i, campaignEx, list);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m111539a(final CampaignEx campaignEx, final boolean z2, final Boolean bool, final List<String> list) {
        final boolean z3;
        try {
            this.f121908e = System.currentTimeMillis();
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f121912i;
            if (nativeTrackingListener == null || z2) {
                z3 = true;
            } else {
                nativeTrackingListener.onStartRedirection(campaignEx, campaignEx.getClickURL());
                z3 = !this.f121912i.onInterceptDefaultLoadingDialog();
            }
            this.f121918o = false;
            final boolean z4 = true;
            if (campaignEx.getJumpResult() != null) {
                if (!z2) {
                    m111537a(campaignEx, campaignEx.getJumpResult(), true, this.f121916m, bool, list);
                }
                this.f121918o = true;
                this.f121916m = false;
                z4 = false;
            }
            if (!C16326d.m112134a(this.f121909f).m112138a(campaignEx.getId(), this.f121907d) || campaignEx.getJumpResult() == null) {
                C16326d c16326dM112134a = C16326d.m112134a(this.f121909f);
                c16326dM112134a.m112137a();
                JumpLoaderResult jumpLoaderResultM112139b = c16326dM112134a.m112139b(campaignEx.getId(), this.f121907d);
                if (jumpLoaderResultM112139b == null || z2) {
                    if (campaignEx.getClick_mode().equals("6") && !campaignEx.getPackageName().isEmpty() && campaignEx.getLinkType() == 2 && !z2) {
                        boolean zM113011a = C16493aj.a.m113011a(this.f121910g, "market://details?id=" + campaignEx.getPackageName(), this.f121912i);
                        if (list != null) {
                            list.add(StoreType.GOOGLE_PLAY);
                        }
                        if (zM113011a) {
                            m111536a(campaignEx, 1, 1, list);
                        }
                        NativeListener.NativeTrackingListener nativeTrackingListener2 = this.f121912i;
                        if (nativeTrackingListener2 != null && z4) {
                            nativeTrackingListener2.onDismissLoading(campaignEx);
                            this.f121912i.onFinishRedirection(campaignEx, null);
                        }
                        this.f121918o = true;
                        z4 = false;
                    }
                    if (z2) {
                        this.f121918o = true;
                        this.f121916m = false;
                        z4 = false;
                    }
                } else {
                    campaignEx.setJumpResult(jumpLoaderResultM112139b);
                    if (z4) {
                        m111537a(campaignEx, jumpLoaderResultM112139b, z4, this.f121916m, bool, list);
                        this.f121918o = true;
                        this.f121916m = false;
                        z4 = false;
                    }
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mbridge.msdk.click.a.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z3 && !C16185a.f121904a && !C16185a.this.f121918o && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER && !z2) {
                            C16185a.m111532a(C16185a.this, campaignEx);
                        }
                        if (z3 || C16185a.this.f121912i == null || C16185a.f121904a || C16185a.this.f121918o || !MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                            return;
                        }
                        C16185a.this.f121912i.onShowLoading(campaignEx);
                    }
                });
                C16192d c16192d = this.f121911h;
                if (c16192d != null) {
                    c16192d.mo111612a();
                }
                Set<String> set = f121906c;
                if (set != null && set.contains(campaignEx.getId())) {
                    NativeListener.NativeTrackingListener nativeTrackingListener3 = this.f121912i;
                    if (nativeTrackingListener3 != null) {
                        nativeTrackingListener3.onDismissLoading(campaignEx);
                        this.f121912i.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                        return;
                    }
                    return;
                }
                Set<String> set2 = f121906c;
                if (set2 != null) {
                    set2.add(campaignEx.getId());
                }
                C16192d c16192d2 = new C16192d(this.f121910g);
                this.f121911h = c16192d2;
                final boolean z5 = z3;
                c16192d2.m111613a(this.f121907d, campaignEx, new InterfaceC16196f() { // from class: com.mbridge.msdk.click.a.4
                    @Override // com.mbridge.msdk.click.InterfaceC16196f
                    /* JADX INFO: renamed from: a */
                    public final void mo111561a(Object obj) {
                    }

                    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r6v10, types: [int] */
                    /* JADX WARN: Type inference failed for: r6v21 */
                    /* JADX WARN: Type inference failed for: r6v9 */
                    @Override // com.mbridge.msdk.click.InterfaceC16196f
                    /* JADX INFO: renamed from: a */
                    public final void mo111562a(Object obj, String str) {
                        ?? StartsWith;
                        Set<String> set3 = C16185a.f121906c;
                        if (set3 != null) {
                            set3.remove(campaignEx.getId());
                        }
                        JumpLoaderResult jumpLoaderResult = null;
                        if (obj != null) {
                            try {
                                if (obj instanceof JumpLoaderResult) {
                                    JumpLoaderResult jumpLoaderResult2 = (JumpLoaderResult) obj;
                                    try {
                                        C16185a.this.m111535a((JumpLoaderResult) obj, campaignEx, true);
                                        jumpLoaderResult = jumpLoaderResult2;
                                    } catch (Throwable th) {
                                        th = th;
                                        jumpLoaderResult = jumpLoaderResult2;
                                        C16489af.m112967b("CommonClickControl", th.getMessage());
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        if (C16185a.this.f121912i != null) {
                            C16185a.this.f121912i.onRedirectionFailed(campaignEx, str);
                        }
                        C16185a.m111534a(C16185a.this, z5, campaignEx);
                        try {
                            CampaignEx campaignEx2 = campaignEx;
                            if (campaignEx2 != null) {
                                String clickURL = campaignEx2.getClickURL();
                                if (TextUtils.isEmpty(clickURL)) {
                                    StartsWith = -1;
                                } else {
                                    StartsWith = clickURL.startsWith("tcp");
                                }
                            } else {
                                StartsWith = -1;
                            }
                            C16458e c16458e = new C16458e();
                            c16458e.m112758a("result", "2");
                            c16458e.m112758a("net_ty", Integer.valueOf((int) StartsWith));
                            if (jumpLoaderResult != null) {
                                c16458e.m112758a("status_code", Integer.valueOf(jumpLoaderResult.getStatusCode()));
                            }
                            C16457d.m112733a().m112742a("2000138", campaignEx, c16458e);
                        } catch (Throwable th3) {
                            if (MBridgeConstans.DEBUG) {
                                C16489af.m112967b("CommonClickControl", th3.getMessage());
                            }
                        }
                    }

                    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v14 */
                    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
                    /* JADX WARN: Type inference failed for: r1v23 */
                    @Override // com.mbridge.msdk.click.InterfaceC16196f
                    /* JADX INFO: renamed from: b */
                    public final void mo111563b(Object obj) {
                        Throwable th;
                        JumpLoaderResult jumpLoaderResult;
                        ?? StartsWith;
                        Set<String> set3 = C16185a.f121906c;
                        if (set3 != null) {
                            set3.remove(campaignEx.getId());
                        }
                        JumpLoaderResult jumpLoaderResult2 = null;
                        if (obj != null) {
                            try {
                                if (obj instanceof JumpLoaderResult) {
                                    jumpLoaderResult = (JumpLoaderResult) obj;
                                    try {
                                        campaignEx.setJumpResult(jumpLoaderResult);
                                        C16185a c16185a = C16185a.this;
                                        c16185a.m111537a(campaignEx, jumpLoaderResult, z4, c16185a.f121916m, bool, (List<String>) list);
                                        if (jumpLoaderResult.isjumpDone()) {
                                            C16326d.m112134a(C16185a.this.f121909f).m112136a(campaignEx, C16185a.this.f121907d);
                                        }
                                        C16185a.m111534a(C16185a.this, z5, campaignEx);
                                        jumpLoaderResult2 = jumpLoaderResult;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        C16489af.m112967b("CommonClickControl", th.getMessage());
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                jumpLoaderResult = null;
                            }
                        }
                        jumpLoaderResult = jumpLoaderResult2;
                        try {
                            CampaignEx campaignEx2 = campaignEx;
                            if (campaignEx2 != null) {
                                String clickURL = campaignEx2.getClickURL();
                                if (TextUtils.isEmpty(clickURL)) {
                                    StartsWith = -1;
                                } else {
                                    StartsWith = clickURL.startsWith("tcp");
                                }
                            } else {
                                StartsWith = -1;
                            }
                            C16458e c16458e = new C16458e();
                            c16458e.m112758a("result", "1");
                            if (jumpLoaderResult != null) {
                                c16458e.m112758a("status_code", Integer.valueOf(jumpLoaderResult.getStatusCode()));
                            }
                            c16458e.m112758a("net_ty", Integer.valueOf((int) StartsWith));
                            C16457d.m112733a().m112742a("2000138", campaignEx, c16458e);
                        } catch (Throwable th4) {
                            if (MBridgeConstans.DEBUG) {
                                C16489af.m112967b("CommonClickControl", th4.getMessage());
                            }
                        }
                    }
                });
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    /* JADX INFO: renamed from: a */
    private boolean m111540a(int i3, String str) {
        boolean z2 = true;
        boolean z3 = false;
        try {
            if (i3 == 2) {
                if (!C16493aj.a.m113014b(str)) {
                    z2 = false;
                }
            } else if (TextUtils.isEmpty(str)) {
                z2 = false;
            }
            z3 = z2;
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX INFO: renamed from: a */
    private boolean m111542a(CampaignEx campaignEx, JumpLoaderResult jumpLoaderResult, boolean z2, int i3, List<String> list) {
        boolean z3 = true;
        boolean z4 = false;
        if (z2) {
            try {
                int i4 = Integer.parseInt(campaignEx.getLandingType());
                if (i4 == 1) {
                    C16493aj.m113004a(this.f121910g, jumpLoaderResult.getUrl(), this.f121912i, campaignEx, list);
                } else if (i4 == 2) {
                    C16493aj.m113002a(this.f121910g, jumpLoaderResult.getUrl(), campaignEx, this.f121912i, list);
                } else if (campaignEx.getPackageName() != null) {
                    if (C16493aj.a.m113011a(this.f121910g, "market://details?id=" + campaignEx.getPackageName(), this.f121912i)) {
                        if (list != null) {
                            try {
                                list.add(StoreType.GOOGLE_PLAY);
                            } catch (Throwable th) {
                                th = th;
                                if (MBridgeConstans.DEBUG) {
                                    C16489af.m112968b("CommonClickControl", th.getMessage(), th);
                                }
                                return z3;
                            }
                        }
                        m111536a(campaignEx, 1, 1, list);
                    } else {
                        m111526a(i3, jumpLoaderResult.getUrl(), campaignEx, this.f121912i, list);
                    }
                } else {
                    m111526a(i3, jumpLoaderResult.getUrl(), campaignEx, this.f121912i, list);
                }
                z4 = true;
            } catch (Throwable th2) {
                th = th2;
                z3 = false;
            }
        }
        try {
            if (z4) {
                m111535a(jumpLoaderResult, campaignEx, true);
                NativeListener.NativeTrackingListener nativeTrackingListener = this.f121912i;
                if (nativeTrackingListener != null) {
                    nativeTrackingListener.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
                }
            } else {
                m111535a(jumpLoaderResult, campaignEx, true);
                NativeListener.NativeTrackingListener nativeTrackingListener2 = this.f121912i;
                if (nativeTrackingListener2 != null && z2) {
                    nativeTrackingListener2.onRedirectionFailed(campaignEx, jumpLoaderResult.getUrl());
                }
            }
            return z4;
        } catch (Throwable th3) {
            th = th3;
            z3 = z4;
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("CommonClickControl", th.getMessage(), th);
            }
            return z3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:4:0x0004, B:6:0x000a, B:9:0x001a, B:10:0x0026, B:12:0x002b, B:14:0x002f, B:15:0x0037, B:17:0x003d, B:18:0x0040, B:20:0x0044), top: B:26:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x002f A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:4:0x0004, B:6:0x000a, B:9:0x001a, B:10:0x0026, B:12:0x002b, B:14:0x002f, B:15:0x0037, B:17:0x003d, B:18:0x0040, B:20:0x0044), top: B:26:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:4:0x0004, B:6:0x000a, B:9:0x001a, B:10:0x0026, B:12:0x002b, B:14:0x002f, B:15:0x0037, B:17:0x003d, B:18:0x0040, B:20:0x0044), top: B:26:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x003d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:4:0x0004, B:6:0x000a, B:9:0x001a, B:10:0x0026, B:12:0x002b, B:14:0x002f, B:15:0x0037, B:17:0x003d, B:18:0x0040, B:20:0x0044), top: B:26:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0044 A[Catch: all -> 0x0018, TRY_LEAVE, TryCatch #0 {all -> 0x0018, blocks: (B:4:0x0004, B:6:0x000a, B:9:0x001a, B:10:0x0026, B:12:0x002b, B:14:0x002f, B:15:0x0037, B:17:0x003d, B:18:0x0040, B:20:0x0044), top: B:26:0x0004 }] */
    /* JADX INFO: renamed from: a */
    private boolean m111543a(CampaignEx campaignEx, JumpLoaderResult jumpLoaderResult, boolean z2, List<String> list) {
        NativeListener.NativeTrackingListener nativeTrackingListener;
        NativeListener.NativeTrackingListener nativeTrackingListener2;
        boolean z3 = false;
        if (z2) {
            try {
                if (C16299b.m111872a()) {
                    C16189b.m111599a(this.f121910g, this.f121907d, campaignEx, campaignEx.getNoticeUrl(), C16393a.f123065M);
                }
                C16493aj.m113004a(this.f121910g, campaignEx.getClickURL(), this.f121912i, campaignEx, list);
                z3 = true;
                m111535a(jumpLoaderResult, campaignEx, true);
                if (z3) {
                    nativeTrackingListener2 = this.f121912i;
                    if (nativeTrackingListener2 != null) {
                        nativeTrackingListener2.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
                    }
                } else {
                    if (C16299b.m111872a()) {
                        m111535a(jumpLoaderResult, campaignEx, true);
                    }
                    nativeTrackingListener = this.f121912i;
                    if (nativeTrackingListener != null) {
                        nativeTrackingListener.onRedirectionFailed(campaignEx, jumpLoaderResult.getUrl());
                    }
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("CommonClickControl", th.getMessage(), th);
                }
            }
        } else {
            m111535a(jumpLoaderResult, campaignEx, true);
            if (z3) {
                nativeTrackingListener2 = this.f121912i;
                if (nativeTrackingListener2 != null) {
                    nativeTrackingListener2.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
                }
            } else {
                if (C16299b.m111872a()) {
                    m111535a(jumpLoaderResult, campaignEx, true);
                }
                nativeTrackingListener = this.f121912i;
                if (nativeTrackingListener != null) {
                    nativeTrackingListener.onRedirectionFailed(campaignEx, jumpLoaderResult.getUrl());
                }
            }
        }
        return z3;
    }

    /* JADX INFO: renamed from: b */
    private int m111544b() {
        try {
            C16180g c16180g = this.f121914k;
            if (c16180g != null) {
                return c16180g.m111285Y();
            }
            return 1;
        } catch (Exception e3) {
            e3.printStackTrace();
            return 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static String m111546b(int i3) {
        if (i3 == 1) {
            return "2000136";
        }
        if (i3 == 2) {
            return "2000137";
        }
        if (i3 != 3) {
            return i3 != 4 ? "" : "2000138";
        }
        return "2000139";
    }

    /* JADX INFO: renamed from: b */
    private boolean m111547b(CampaignEx campaignEx) {
        Long l2;
        if (campaignEx == null) {
            return true;
        }
        try {
            if (2 != campaignEx.getLinkType() && 3 != campaignEx.getLinkType()) {
                return true;
            }
            String id = campaignEx.getId();
            Map<String, Long> map = f121905b;
            if (map == null) {
                return true;
            }
            if (map.containsKey(id) && (l2 = f121905b.get(id)) != null) {
                if (l2.longValue() > System.currentTimeMillis() || f121906c.contains(campaignEx.getId())) {
                    return false;
                }
            }
            f121905b.put(campaignEx.getId(), Long.valueOf(System.currentTimeMillis() + ((long) (campaignEx.getClickTimeOutInterval() * 1000))));
            return true;
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return true;
            }
            e3.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ void m111551f(C16185a c16185a) {
        try {
            Intent intent = new Intent();
            intent.setAction("ExitApp");
            c16185a.f121910g.sendBroadcast(intent);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("CommonClickControl", "Exception", e3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111552a() {
        try {
            this.f121912i = null;
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111553a(JumpLoaderResult jumpLoaderResult, CampaignEx campaignEx, int i3, boolean z2) {
        if (campaignEx == null || jumpLoaderResult == null) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f121908e;
            C16381e c16381e = new C16381e();
            int iM112914m = C16485ab.m112914m(this.f121910g);
            c16381e.m112288a(iM112914m);
            c16381e.m112293c(C16485ab.m112890a(this.f121910g, iM112914m));
            c16381e.m112291b(campaignEx.getRequestId());
            c16381e.m112304k(campaignEx.getRequestIdNotice());
            c16381e.m112290b(i3);
            c16381e.m112302i(jCurrentTimeMillis + "");
            c16381e.m112303j(campaignEx.getId());
            c16381e.m112292c(jumpLoaderResult.getType());
            if (!TextUtils.isEmpty(jumpLoaderResult.getUrl())) {
                c16381e.m112301h(URLEncoder.encode(jumpLoaderResult.getUrl(), C13832nb.f102272N));
            }
            c16381e.m112297e((this.f121908e / 1000) + "");
            c16381e.m112294d(Integer.parseInt(campaignEx.getLandingType()));
            c16381e.m112296e(campaignEx.getLinkType());
            c16381e.m112289a(this.f121907d);
            c16381e.m112292c(jumpLoaderResult.getType());
            if (!TextUtils.isEmpty(jumpLoaderResult.getUrl())) {
                c16381e.m112301h(URLEncoder.encode(jumpLoaderResult.getUrl(), C13832nb.f102272N));
            }
            if (this.f121915l) {
                c16381e.m112298f(jumpLoaderResult.getStatusCode());
                if (!TextUtils.isEmpty(jumpLoaderResult.getHeader())) {
                    c16381e.m112299f(URLEncoder.encode(jumpLoaderResult.getHeader(), C13832nb.f102272N));
                }
                if (!TextUtils.isEmpty(jumpLoaderResult.getContent())) {
                    c16381e.m112300g(URLEncoder.encode(jumpLoaderResult.getContent(), C16907C.UTF8_NAME));
                }
                if (!TextUtils.isEmpty(jumpLoaderResult.getExceptionMsg())) {
                    c16381e.m112295d(URLEncoder.encode(jumpLoaderResult.getExceptionMsg(), C13832nb.f102272N));
                }
            }
            if (z2) {
                JSONObject jSONObjectM112287a = C16381e.m112287a(c16381e);
                if (jSONObjectM112287a != null) {
                    C16457d.m112733a().m112748a(jSONObjectM112287a);
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(c16381e);
            ArrayList<JSONObject> arrayListM112286a = C16381e.m112286a(arrayList);
            if (arrayListM112286a == null || arrayListM112286a.isEmpty()) {
                return;
            }
            Iterator<JSONObject> it = arrayListM112286a.iterator();
            while (it.hasNext()) {
                C16457d.m112733a().m112748a(it.next());
            }
        } catch (Throwable th) {
            C16489af.m112967b("CommonClickControl", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111554a(InterfaceC16199i interfaceC16199i) {
        this.f121919p = interfaceC16199i;
    }

    /* JADX INFO: renamed from: a */
    public final void m111555a(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return;
        }
        try {
            if (m111547b(campaignEx)) {
                C16457d.m112733a().m112741a("2000149", campaignEx);
                String noticeUrl = campaignEx.getNoticeUrl();
                C16326d c16326dM112134a = C16326d.m112134a(this.f121909f);
                c16326dM112134a.m112137a();
                JumpLoaderResult jumpLoaderResultM112139b = c16326dM112134a.m112139b(campaignEx.getId(), this.f121907d);
                if (jumpLoaderResultM112139b != null) {
                    if (jumpLoaderResultM112139b.getNoticeurl() != null) {
                        jumpLoaderResultM112139b.setNoticeurl(null);
                    }
                    campaignEx.setJumpResult(jumpLoaderResultM112139b);
                    c16326dM112134a.m112136a(campaignEx, this.f121907d);
                }
                ArrayList arrayList = new ArrayList();
                AppletsModel appletsModel = AppletModelManager.getInstance().get(campaignEx);
                if (C16494ak.m113051b(campaignEx)) {
                    MIMManager.m112865a().m112874a(campaignEx);
                    arrayList.add(CampaignEx.JSON_KEY_DEEP_LINK_URL);
                    if (C16191c.m111610e(this.f121910g, campaignEx.getDeepLinkURL())) {
                        NativeListener.NativeTrackingListener nativeTrackingListener = this.f121912i;
                        if (nativeTrackingListener != null) {
                            nativeTrackingListener.onStartRedirection(campaignEx, campaignEx.getClickURL());
                        }
                        C16189b.m111599a(this.f121910g, this.f121907d, campaignEx, noticeUrl + "&opdptype=1", -1);
                        NativeListener.NativeTrackingListener nativeTrackingListener2 = this.f121912i;
                        if (nativeTrackingListener2 != null) {
                            nativeTrackingListener2.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                        }
                        m111536a(campaignEx, 3, 1, arrayList);
                        return;
                    }
                    noticeUrl = noticeUrl + "&opdptype=0";
                    MIMManager.m112865a().m112876b(campaignEx);
                }
                String str = noticeUrl;
                if (campaignEx.getLinkType() == 12) {
                    NativeListener.NativeTrackingListener nativeTrackingListener3 = this.f121912i;
                    if (nativeTrackingListener3 != null) {
                        nativeTrackingListener3.onStartRedirection(campaignEx, campaignEx.getClickURL());
                    }
                    C16189b.m111599a(this.f121910g, this.f121907d, campaignEx, str, -1);
                    m111530a(this.f121910g, campaignEx, arrayList);
                    NativeListener.NativeTrackingListener nativeTrackingListener4 = this.f121912i;
                    if (nativeTrackingListener4 != null) {
                        nativeTrackingListener4.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                        return;
                    }
                    return;
                }
                if (appletsModel != null && appletsModel.isSupportWxScheme()) {
                    if (appletsModel.isRequestSuccess()) {
                        if (C16191c.m111610e(this.f121910g, appletsModel.getDeepLink())) {
                            NativeListener.NativeTrackingListener nativeTrackingListener5 = this.f121912i;
                            if (nativeTrackingListener5 != null) {
                                nativeTrackingListener5.onStartRedirection(campaignEx, campaignEx.getClickURL());
                            }
                            if (this.f121910g != null) {
                                Intent intent = new Intent();
                                intent.setAction("mb_dp_close_broadcast_receiver");
                                try {
                                    this.f121910g.sendBroadcast(intent);
                                } catch (Exception e3) {
                                    if (MBridgeConstans.DEBUG) {
                                        C16489af.m112967b("CommonClickControl", e3.getMessage());
                                    }
                                }
                            }
                            C16189b.m111599a(this.f121910g, this.f121907d, campaignEx, str + "&opdptype=1", -1);
                            NativeListener.NativeTrackingListener nativeTrackingListener6 = this.f121912i;
                            if (nativeTrackingListener6 != null) {
                                nativeTrackingListener6.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                                return;
                            }
                            return;
                        }
                        str = str + "&opdptype=0";
                    } else {
                        if (appletsModel.isRequesting()) {
                            NativeListener.NativeTrackingListener nativeTrackingListener7 = this.f121912i;
                            if (nativeTrackingListener7 != null) {
                                nativeTrackingListener7.onStartRedirection(campaignEx, campaignEx.getClickURL());
                            }
                            appletsModel.setAppletSchemeCallBack(m111524a(this.f121912i, campaignEx, appletsModel, this));
                            return;
                        }
                        if (appletsModel.can(1)) {
                            if (!appletsModel.isRequestTimesMaxPerDay()) {
                                NativeListener.NativeTrackingListener nativeTrackingListener8 = this.f121912i;
                                if (nativeTrackingListener8 != null) {
                                    nativeTrackingListener8.onStartRedirection(campaignEx, campaignEx.getClickURL());
                                }
                                appletsModel.requestWxAppletsScheme(1, m111524a(this.f121912i, campaignEx, appletsModel, this));
                                return;
                            }
                            if (!TextUtils.isEmpty(appletsModel.getReBuildClickUrl())) {
                                campaignEx.setClickURL(appletsModel.getReBuildClickUrl());
                            }
                        }
                    }
                }
                if (C16299b.m111873b()) {
                    C16189b.m111599a(this.f121910g, this.f121907d, campaignEx, str, -1);
                }
                if (!campaignEx.getUserActivation() && C16191c.m111608c(this.f121910g, campaignEx.getPackageName())) {
                    C16191c.m111607b(this.f121910g, campaignEx.getPackageName());
                    if (C16299b.m111872a()) {
                        C16189b.m111599a(this.f121910g, this.f121907d, campaignEx, str, C16393a.f123066N);
                    }
                    NativeListener.NativeTrackingListener nativeTrackingListener9 = this.f121912i;
                    if (nativeTrackingListener9 != null) {
                        nativeTrackingListener9.onStartRedirection(campaignEx, campaignEx.getClickURL());
                    }
                    if (C16299b.m111872a()) {
                        m111539a(campaignEx, true, Boolean.TRUE, (List<String>) arrayList);
                    } else {
                        m111539a(campaignEx, true, (Boolean) null, (List<String>) arrayList);
                    }
                    NativeListener.NativeTrackingListener nativeTrackingListener10 = this.f121912i;
                    if (nativeTrackingListener10 != null) {
                        nativeTrackingListener10.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                        C16493aj.m113006a(this.f121912i);
                        return;
                    }
                    return;
                }
                int linkType = campaignEx.getLinkType();
                int iM111544b = m111544b();
                if (C16299b.m111872a() && linkType != 3) {
                    C16189b.m111599a(this.f121910g, this.f121907d, campaignEx, str, -1);
                }
                boolean z2 = linkType == 8 || linkType == 9 || linkType == 4;
                String clickURL = campaignEx.getClickURL();
                if (!TextUtils.isEmpty(clickURL) && (clickURL.startsWith("market://") || clickURL.startsWith("https://play.google.com/"))) {
                    arrayList.add(StoreType.GOOGLE_PLAY);
                    NativeListener.NativeTrackingListener nativeTrackingListener11 = this.f121912i;
                    if (nativeTrackingListener11 != null) {
                        nativeTrackingListener11.onStartRedirection(campaignEx, campaignEx.getClickURL());
                    }
                    if (C16493aj.a.m113011a(this.f121910g, campaignEx.getClickURL(), this.f121912i)) {
                        m111535a(jumpLoaderResultM112139b, campaignEx, false);
                        NativeListener.NativeTrackingListener nativeTrackingListener12 = this.f121912i;
                        if (nativeTrackingListener12 != null) {
                            nativeTrackingListener12.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                        }
                        m111536a(campaignEx, 1, 1, arrayList);
                        return;
                    }
                    m111526a(iM111544b, campaignEx.getClickURL(), campaignEx, this.f121912i, arrayList);
                    m111535a(jumpLoaderResultM112139b, campaignEx, false);
                    NativeListener.NativeTrackingListener nativeTrackingListener13 = this.f121912i;
                    if (nativeTrackingListener13 != null) {
                        nativeTrackingListener13.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                        return;
                    }
                    return;
                }
                if (!z2) {
                    if (linkType == 2) {
                        if (C16299b.m111872a()) {
                            m111539a(campaignEx, false, Boolean.TRUE, (List<String>) arrayList);
                            return;
                        } else {
                            m111539a(campaignEx, false, (Boolean) null, (List<String>) arrayList);
                            return;
                        }
                    }
                    if (linkType == 3) {
                        arrayList.add("apk");
                        if (!C16299b.m111872a()) {
                            m111539a(campaignEx, false, (Boolean) null, (List<String>) arrayList);
                            return;
                        } else {
                            m111539a(campaignEx, false, Boolean.TRUE, (List<String>) arrayList);
                            m111536a(campaignEx, 2, 1, arrayList);
                            return;
                        }
                    }
                    String clickURL2 = campaignEx.getClickURL();
                    NativeListener.NativeTrackingListener nativeTrackingListener14 = this.f121912i;
                    if (nativeTrackingListener14 != null) {
                        nativeTrackingListener14.onStartRedirection(campaignEx, clickURL2);
                    }
                    if (TextUtils.isEmpty(clickURL2)) {
                        NativeListener.NativeTrackingListener nativeTrackingListener15 = this.f121912i;
                        if (nativeTrackingListener15 != null) {
                            nativeTrackingListener15.onRedirectionFailed(campaignEx, clickURL2);
                        }
                        m111535a(jumpLoaderResultM112139b, campaignEx, true);
                        return;
                    }
                    NativeListener.NativeTrackingListener nativeTrackingListener16 = this.f121912i;
                    if (nativeTrackingListener16 != null) {
                        nativeTrackingListener16.onFinishRedirection(campaignEx, clickURL2);
                    }
                    C16493aj.m113004a(this.f121910g, clickURL2, this.f121912i, campaignEx, arrayList);
                    if (C16299b.m111872a()) {
                        m111535a(jumpLoaderResultM112139b, campaignEx, false);
                        return;
                    } else {
                        m111535a(jumpLoaderResultM112139b, campaignEx, true);
                        return;
                    }
                }
                String clickURL3 = campaignEx.getClickURL();
                NativeListener.NativeTrackingListener nativeTrackingListener17 = this.f121912i;
                if (nativeTrackingListener17 != null) {
                    nativeTrackingListener17.onStartRedirection(campaignEx, clickURL3);
                }
                if (TextUtils.isEmpty(clickURL3)) {
                    NativeListener.NativeTrackingListener nativeTrackingListener18 = this.f121912i;
                    if (nativeTrackingListener18 != null) {
                        nativeTrackingListener18.onRedirectionFailed(campaignEx, clickURL3);
                    }
                    m111535a(jumpLoaderResultM112139b, campaignEx, true);
                    return;
                }
                if (linkType == 8) {
                    if (campaignEx.getAabEntity() == null || campaignEx.getAabEntity().getHlp() != 1) {
                        C16493aj.m113002a(this.f121910g, clickURL3, campaignEx, this.f121912i, arrayList);
                        NativeListener.NativeTrackingListener nativeTrackingListener19 = this.f121912i;
                        if (nativeTrackingListener19 != null) {
                            nativeTrackingListener19.onFinishRedirection(campaignEx, clickURL3);
                        }
                    } else {
                        BaseTrackingListener baseTrackingListener = this.f121912i;
                        if (baseTrackingListener == null && (baseTrackingListener = this.f121919p) != null) {
                            baseTrackingListener.onStartRedirection(campaignEx, clickURL3);
                        }
                        C16493aj.m113001a(this.f121910g, clickURL3, campaignEx, this, baseTrackingListener, arrayList);
                    }
                    m111535a(jumpLoaderResultM112139b, campaignEx, false);
                    return;
                }
                if (linkType == 9) {
                    C16493aj.m113004a(this.f121910g, clickURL3, this.f121912i, campaignEx, arrayList);
                    m111535a(jumpLoaderResultM112139b, campaignEx, false);
                    NativeListener.NativeTrackingListener nativeTrackingListener20 = this.f121912i;
                    if (nativeTrackingListener20 != null) {
                        nativeTrackingListener20.onFinishRedirection(campaignEx, clickURL3);
                        return;
                    }
                    return;
                }
                if (linkType == 4) {
                    if (iM111544b == 2) {
                        C16493aj.m113002a(this.f121910g, clickURL3, campaignEx, this.f121912i, arrayList);
                    } else {
                        C16493aj.m113004a(this.f121910g, clickURL3, this.f121912i, campaignEx, arrayList);
                    }
                }
                NativeListener.NativeTrackingListener nativeTrackingListener21 = this.f121912i;
                if (nativeTrackingListener21 != null) {
                    nativeTrackingListener21.onFinishRedirection(campaignEx, clickURL3);
                }
                m111535a(jumpLoaderResultM112139b, campaignEx, false);
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("CommonClickControl", th.getMessage(), th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111556a(CampaignEx campaignEx, NativeListener.NativeAdListener nativeAdListener) {
        if (nativeAdListener != null && campaignEx != null) {
            nativeAdListener.onAdClick(campaignEx);
        }
        m111555a(campaignEx);
    }

    /* JADX INFO: renamed from: a */
    public final void m111557a(Campaign campaign, String str) {
        try {
            if (!TextUtils.isEmpty(str) && campaign != null) {
                CampaignEx campaignEx = campaign instanceof CampaignEx ? (CampaignEx) campaign : null;
                if ((!str.startsWith("market://") && !str.startsWith("https://play.google.com/")) || C16493aj.a.m113011a(this.f121910g, str, this.f121912i) || campaignEx == null) {
                    return;
                }
                if (TextUtils.isEmpty(campaignEx.getPackageName())) {
                    if (m111544b() == 2) {
                        C16493aj.m113002a(this.f121910g, campaignEx.getClickURL(), campaignEx, this.f121912i, new ArrayList());
                        return;
                    } else {
                        C16493aj.m113004a(this.f121910g, campaignEx.getClickURL(), this.f121912i, campaignEx, new ArrayList());
                        return;
                    }
                }
                C16493aj.a.m113011a(this.f121910g, "market://details?id=" + campaignEx.getPackageName(), this.f121912i);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111558a(NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.f121912i = nativeTrackingListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m111559a(String str) {
        this.f121907d = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m111560a(boolean z2) {
        this.f121917n = z2;
    }
}
