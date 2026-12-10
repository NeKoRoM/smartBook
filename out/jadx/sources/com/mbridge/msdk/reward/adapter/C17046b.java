package com.mbridge.msdk.reward.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C14244x8;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.C16316d;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager;
import com.mbridge.msdk.foundation.download.download.ResourceManager;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16337o;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.C16464g;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.C16517o;
import com.mbridge.msdk.mbsignalcommon.p285b.C16587a;
import com.mbridge.msdk.mbsignalcommon.p285b.C16588b;
import com.mbridge.msdk.mbsignalcommon.windvane.C16627a;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.reward.p309b.C17049a;
import com.mbridge.msdk.video.p315bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.p315bt.module.MBridgeBTLayout;
import com.mbridge.msdk.video.p315bt.module.MBridgeBTRootLayout;
import com.mbridge.msdk.video.p315bt.module.p318b.C17239a;
import com.mbridge.msdk.video.p315bt.p316a.C17200d;
import com.mbridge.msdk.video.signal.p338a.C17397k;
import com.mbridge.msdk.videocommon.C17509a;
import com.mbridge.msdk.videocommon.download.C17521b;
import com.mbridge.msdk.videocommon.listener.InterfaceC17530a;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C17046b {

    /* JADX INFO: renamed from: b */
    private static ConcurrentHashMap<String, a> f125001b;

    /* JADX INFO: renamed from: a */
    private final h f125002a;

    /* JADX INFO: renamed from: c */
    private boolean f125003c;

    /* JADX INFO: renamed from: d */
    private final String f125004d;

    /* JADX INFO: renamed from: e */
    private final String f125005e;

    /* JADX INFO: renamed from: f */
    private final String f125006f;

    /* JADX INFO: renamed from: g */
    private volatile List<WindVaneWebView> f125007g;

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$a */
    /* JADX INFO: loaded from: classes9.dex */
    private static class a {

        /* JADX INFO: renamed from: a */
        boolean f125042a;

        /* JADX INFO: renamed from: b */
        boolean f125043b;

        /* JADX INFO: renamed from: c */
        int f125044c;

        /* JADX INFO: renamed from: d */
        int f125045d;

        /* JADX INFO: renamed from: e */
        String f125046e;

        /* JADX INFO: renamed from: f */
        String f125047f;

        /* JADX INFO: renamed from: g */
        int f125048g;

        /* JADX INFO: renamed from: h */
        CopyOnWriteArrayList<CampaignEx> f125049h;

        /* JADX INFO: renamed from: i */
        CopyOnWriteArrayList<CampaignEx> f125050i;

        public a(boolean z2, boolean z3, int i3, int i4, String str, String str2, int i5, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f125042a = z2;
            this.f125043b = z3;
            this.f125044c = i3;
            this.f125045d = i4;
            this.f125046e = str;
            this.f125047f = str2;
            this.f125048g = i5;
            this.f125049h = copyOnWriteArrayList;
            this.f125050i = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$b */
    /* JADX INFO: loaded from: classes3.dex */
    private static class b extends C16587a {

        /* JADX INFO: renamed from: a */
        private final Handler f125051a;

        /* JADX INFO: renamed from: b */
        private final Runnable f125052b;

        /* JADX INFO: renamed from: c */
        private final boolean f125053c;

        /* JADX INFO: renamed from: d */
        private final boolean f125054d;

        /* JADX INFO: renamed from: e */
        private int f125055e;

        /* JADX INFO: renamed from: f */
        private String f125056f;

        /* JADX INFO: renamed from: g */
        private String f125057g;

        /* JADX INFO: renamed from: h */
        private String f125058h;

        /* JADX INFO: renamed from: i */
        private String f125059i;

        /* JADX INFO: renamed from: j */
        private C17509a.a f125060j;

        /* JADX INFO: renamed from: k */
        private CampaignEx f125061k;

        /* JADX INFO: renamed from: l */
        private CopyOnWriteArrayList<CampaignEx> f125062l;

        /* JADX INFO: renamed from: m */
        private C17519c f125063m;

        /* JADX INFO: renamed from: n */
        private final j f125064n;

        /* JADX INFO: renamed from: o */
        private boolean f125065o;

        /* JADX INFO: renamed from: p */
        private boolean f125066p;

        /* JADX INFO: renamed from: q */
        private boolean f125067q;

        /* JADX INFO: renamed from: r */
        private int f125068r = 0;

        /* JADX INFO: renamed from: s */
        private boolean f125069s;

        /* JADX INFO: renamed from: t */
        private long f125070t;

        public b(boolean z2, Handler handler, Runnable runnable, boolean z3, boolean z4, int i3, String str, String str2, String str3, String str4, C17509a.a aVar, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, C17519c c17519c, j jVar, boolean z5, long j3) {
            this.f125051a = handler;
            this.f125052b = runnable;
            this.f125053c = z3;
            this.f125054d = z4;
            this.f125055e = i3;
            this.f125056f = str;
            this.f125058h = str2;
            this.f125057g = str3;
            this.f125059i = str4;
            this.f125060j = aVar;
            this.f125061k = campaignEx;
            this.f125062l = copyOnWriteArrayList;
            this.f125063m = c17519c;
            this.f125064n = jVar;
            this.f125065o = z5;
            this.f125069s = z2;
            this.f125070t = j3;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16587a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
        /* JADX INFO: renamed from: a */
        public final void mo113374a(WebView webView) {
            if (webView != null) {
                try {
                    try {
                        LinkedHashMap<String, View> linkedHashMapM114909b = C17200d.m114947c().m114909b(this.f125057g, this.f125059i);
                        if (linkedHashMapM114909b != null && !linkedHashMapM114909b.isEmpty()) {
                            for (View view : linkedHashMapM114909b.values()) {
                                if (view instanceof MBridgeBTContainer) {
                                    ((MBridgeBTContainer) view).addNativeCloseButtonWhenWebViewCrash();
                                }
                            }
                        }
                    } catch (Throwable th) {
                        C16489af.m112967b("OperateViews", th.getMessage());
                    }
                } catch (Throwable th2) {
                    C16489af.m112967b("RVWindVaneWebView", th2.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16587a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
        /* JADX INFO: renamed from: a */
        public final void mo113442a(WebView webView, int i3) {
            Runnable runnable;
            try {
                C16458e c16458e = new C16458e();
                c16458e.m112758a("type", 1);
                c16458e.m112758a("result", Integer.valueOf(i3));
                C16457d.m112733a().m112742a("2000155", this.f125061k, c16458e);
            } catch (Throwable th) {
                C16489af.m112967b("RVWindVaneWebView", th.getMessage());
            }
            if (this.f125067q) {
                return;
            }
            String str = this.f125057g + "_" + this.f125056f;
            if (i3 == 1) {
                if (this.f125065o) {
                    C17509a.m115714e(this.f125057g + "_" + this.f125059i);
                } else {
                    C17509a.m115713d(this.f125057g + "_" + this.f125059i);
                }
                C17509a.m115708a(this.f125057g + "_" + this.f125059i + "_" + this.f125056f, this.f125060j, true, this.f125065o);
                Handler handler = this.f125051a;
                if (handler != null && (runnable = this.f125052b) != null) {
                    handler.removeCallbacks(runnable);
                }
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125057g + "_" + this.f125059i + "_" + this.f125056f, true);
                C17509a.a aVar = this.f125060j;
                if (aVar != null) {
                    aVar.m115718a(true);
                }
                j jVar = this.f125064n;
                if (jVar != null) {
                    jVar.mo114287a(str, this.f125058h, this.f125057g, this.f125059i, this.f125056f, this.f125060j);
                }
            } else {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125057g + "_" + this.f125059i + "_" + this.f125056f, false);
                C17509a.a aVar2 = this.f125060j;
                if (aVar2 != null) {
                    aVar2.m115718a(false);
                }
                if (this.f125064n != null) {
                    this.f125064n.mo114286a(str, this.f125059i, this.f125056f, this.f125060j, C17046b.m114257b(880008, new MBridgeIds(this.f125058h, this.f125057g, this.f125059i), "readyState:" + i3, null, this.f125061k));
                }
            }
            this.f125067q = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16587a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
        /* JADX INFO: renamed from: a */
        public final void mo113375a(WebView webView, int i3, String str, String str2) {
            super.mo113375a(webView, i3, str, str2);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125057g + "_" + this.f125059i + "_" + this.f125056f, false);
            if (this.f125064n != null) {
                String str3 = this.f125057g + "_" + this.f125056f;
                C17509a.a aVar = this.f125060j;
                if (aVar != null) {
                    aVar.m115718a(false);
                }
                this.f125064n.mo114286a(str3, this.f125059i, this.f125056f, this.f125060j, C17046b.m114257b(880008, new MBridgeIds(this.f125058h, this.f125057g, this.f125059i), "onReceivedError： " + i3 + "  " + str, null, this.f125061k));
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16587a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
        /* JADX INFO: renamed from: a */
        public final void mo113376a(WebView webView, String str) {
            Runnable runnable;
            super.mo113376a(webView, str);
            if (this.f125066p) {
                return;
            }
            String str2 = this.f125057g + "_" + this.f125056f;
            if (!str.contains("wfr=1")) {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125057g + "_" + this.f125059i + "_" + this.f125056f, true);
                Handler handler = this.f125051a;
                if (handler != null && (runnable = this.f125052b) != null) {
                    handler.removeCallbacks(runnable);
                }
                C17509a.a aVar = this.f125060j;
                if (aVar != null) {
                    aVar.m115718a(true);
                }
                j jVar = this.f125064n;
                if (jVar != null) {
                    jVar.mo114287a(str2, this.f125058h, this.f125057g, this.f125059i, this.f125056f, this.f125060j);
                }
            }
            C16633g.m113557a().m113558a(webView);
            this.f125066p = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16587a
        /* JADX INFO: renamed from: a */
        public final void mo113445a(WebView webView, String str, String str2, int i3, int i4) {
            boolean z2 = true;
            if (i3 == 1) {
                try {
                    C17049a c17049a = new C17049a();
                    c17049a.m114452b(false);
                    if (i4 != 2) {
                        z2 = false;
                    }
                    c17049a.m114447a(z2);
                    c17049a.m114451b(str, str2);
                    c17049a.m114443a(new C17239a(null));
                    c17049a.m114448a(false, C16457d.m112733a().m112737a(0, i4, str2, true, 1));
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("RVWindVaneWebView", e3.getMessage());
                    }
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00fe A[Catch: all -> 0x00ad, TRY_LEAVE, TryCatch #2 {all -> 0x00ad, blocks: (B:15:0x0066, B:17:0x006c, B:20:0x0074, B:22:0x0082, B:23:0x0087, B:28:0x00b3, B:30:0x00b7, B:32:0x00c2, B:34:0x00d0, B:36:0x00e0, B:37:0x00e6, B:38:0x00fe, B:39:0x0103, B:42:0x0129, B:44:0x012d), top: B:55:0x0066, inners: #0, #3 }] */
        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16587a
        /* JADX INFO: renamed from: a */
        public final void mo113447a(Object obj, String str) {
            if (obj != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    final String strOptString = new JSONObject(str).optString("id");
                    C17200d.m114947c().m114902a(obj, strOptString);
                    final String strM114913c = C17200d.m114947c().m114913c(strOptString);
                    final CampaignEx campaignExM114897a = C17200d.m114947c().m114897a(strOptString);
                    final C17519c c17519cM114908b = C17200d.m114947c().m114908b(strOptString);
                    final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    copyOnWriteArrayList.add(campaignExM114897a);
                    final WindVaneWebView windVaneWebView = ((C16627a) obj).f124143b;
                    if (windVaneWebView != null) {
                        final C17046b c17046b = m.f125167a;
                        final boolean z2 = this.f125069s;
                        int i3 = this.f125068r == 0 ? 3 : 6;
                        if (campaignExM114897a == null || c17519cM114908b == null) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("id", strOptString);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("result", 2);
                                jSONObject2.put("error", "data is null");
                                jSONObject.put("data", jSONObject2);
                                C16633g.m113557a().m113559a((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                            } catch (Exception e3) {
                                if (MBridgeConstans.DEBUG) {
                                    C16489af.m112967b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                                }
                            }
                        } else {
                            try {
                                if (campaignExM114897a.getRewardTemplateMode() == null || TextUtils.isEmpty(strM114913c)) {
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("id", strOptString);
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("result", 2);
                                    jSONObject4.put("error", "data is null");
                                    jSONObject3.put("data", jSONObject4);
                                    C16633g.m113557a().m113559a((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                                } else if (TextUtils.isEmpty(campaignExM114897a.getRewardTemplateMode().m112255e())) {
                                    JSONObject jSONObject5 = new JSONObject();
                                    try {
                                        jSONObject5.put("id", strOptString);
                                        JSONObject jSONObject6 = new JSONObject();
                                        jSONObject6.put("result", 1);
                                        jSONObject6.put("error", "data is null");
                                        jSONObject5.put("data", jSONObject6);
                                        C16633g.m113557a().m113559a((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject5.toString().getBytes(), 2));
                                    } catch (Exception e4) {
                                        if (MBridgeConstans.DEBUG) {
                                            C16489af.m112967b("RewardCampaignsResourceManager", e4.getLocalizedMessage());
                                        }
                                    }
                                } else if (TextUtils.isEmpty(campaignExM114897a.getRewardTemplateMode().m112255e()) || !campaignExM114897a.getRewardTemplateMode().m112255e().contains(CampaignEx.KEY_IS_CMPT_ENTRY)) {
                                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.5
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C17397k c17397k;
                                            boolean z3 = z2;
                                            WindVaneWebView windVaneWebView2 = windVaneWebView;
                                            String strM112255e = campaignExM114897a.getRewardTemplateMode().m112255e();
                                            CampaignEx campaignEx = campaignExM114897a;
                                            CopyOnWriteArrayList copyOnWriteArrayList2 = copyOnWriteArrayList;
                                            String h5ResAddress = H5DownLoadManager.getInstance().getH5ResAddress(campaignExM114897a.getRewardTemplateMode().m112255e());
                                            String str2 = strM114913c;
                                            C17519c c17519c = c17519cM114908b;
                                            String str3 = strOptString;
                                            boolean z4 = C17046b.this.f125003c;
                                            try {
                                                C16458e c16458e = new C16458e();
                                                c16458e.m112758a("type", 2);
                                                C16457d.m112733a().m112742a("2000154", campaignEx, c16458e);
                                                C17509a.a aVar = new C17509a.a();
                                                WindVaneWebView windVaneWebView3 = new WindVaneWebView(C16315c.m112030m().m111984c());
                                                if (campaignEx != null) {
                                                    windVaneWebView3.setLocalRequestId(campaignEx.getCurrentLocalRid());
                                                }
                                                windVaneWebView3.setTempTypeForMetrics(2);
                                                aVar.m115716a(windVaneWebView3);
                                                String requestId = "";
                                                if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.size() <= 0) {
                                                    c17397k = new C17397k(null, campaignEx);
                                                    if (campaignEx != null) {
                                                        requestId = campaignEx.getRequestId();
                                                    }
                                                } else {
                                                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM115947a = C17521b.getInstance().m115947a(str2);
                                                    if (copyOnWriteArrayListM115947a != null && copyOnWriteArrayListM115947a.size() > 0) {
                                                        for (int i4 = 0; i4 < copyOnWriteArrayList2.size(); i4++) {
                                                            CampaignEx campaignEx2 = (CampaignEx) copyOnWriteArrayList2.get(i4);
                                                            for (CampaignEx campaignEx3 : copyOnWriteArrayListM115947a) {
                                                                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList3 = copyOnWriteArrayListM115947a;
                                                                if (campaignEx3.getId().equals(campaignEx2.getId()) && campaignEx3.getRequestId().equals(campaignEx2.getRequestId())) {
                                                                    campaignEx2.setReady(true);
                                                                    copyOnWriteArrayList2.set(i4, campaignEx2);
                                                                }
                                                                copyOnWriteArrayListM115947a = copyOnWriteArrayList3;
                                                            }
                                                        }
                                                    }
                                                    c17397k = new C17397k(null, campaignEx, copyOnWriteArrayList2);
                                                    requestId = ((CampaignEx) copyOnWriteArrayList2.get(0)).getRequestId();
                                                }
                                                String str4 = requestId;
                                                c17397k.mo115515a(0);
                                                c17397k.mo115523a(str2);
                                                c17397k.m115586c(str3);
                                                c17397k.mo115522a(c17519c);
                                                c17397k.m115589d(z3);
                                                windVaneWebView3.setWebViewListener(new l(str3, false, windVaneWebView2, strM112255e, str2, aVar, campaignEx, z4, str4));
                                                windVaneWebView3.setObject(c17397k);
                                                windVaneWebView3.loadUrl(h5ResAddress);
                                                windVaneWebView3.setRid(str4);
                                            } catch (Exception e5) {
                                                if (MBridgeConstans.DEBUG) {
                                                    C16489af.m112967b("RewardCampaignsResourceManager", e5.getLocalizedMessage());
                                                }
                                            }
                                        }
                                    }, i3 * 1000);
                                } else {
                                    C16489af.m112964a("RewardCampaignsResourceManager", "getTeamplateUrl contains cmpt=1");
                                }
                            } catch (Throwable th) {
                                th = th;
                            }
                        }
                        this.f125068r++;
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
                C16489af.m112967b("RVWindVaneWebView", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$c */
    /* JADX INFO: loaded from: classes13.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo114265a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList);

        /* JADX INFO: renamed from: a */
        void mo114266a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, C16309b c16309b);
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$d */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class d implements H5DownLoadManager.IH5SourceDownloadListener {

        /* JADX INFO: renamed from: b */
        private int f125072b;

        /* JADX INFO: renamed from: c */
        private final String f125073c;

        /* JADX INFO: renamed from: d */
        private final String f125074d;

        /* JADX INFO: renamed from: e */
        private final String f125075e;

        /* JADX INFO: renamed from: f */
        private CampaignEx f125076f;

        /* JADX INFO: renamed from: g */
        private i f125077g;

        /* JADX INFO: renamed from: h */
        private Handler f125078h;

        /* JADX INFO: renamed from: i */
        private CopyOnWriteArrayList<CampaignEx> f125079i;

        /* JADX INFO: renamed from: a */
        private boolean f125071a = false;

        /* JADX INFO: renamed from: j */
        private final long f125080j = System.currentTimeMillis();

        public d(int i3, String str, String str2, String str3, CampaignEx campaignEx, i iVar, Handler handler, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f125072b = i3;
            this.f125073c = str;
            this.f125074d = str2;
            this.f125075e = str3;
            this.f125076f = campaignEx;
            this.f125077g = iVar;
            this.f125078h = handler;
            this.f125079i = copyOnWriteArrayList;
        }

        /* JADX INFO: renamed from: a */
        private void m114268a(final int i3, final long j3, final String str, final String str2, final String str3) {
            C16416a.m112556e().execute(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (d.this.f125076f == null) {
                        return;
                    }
                    try {
                        C16390n c16390n = new C16390n("m_download_end", i3, j3 + "", str, d.this.f125076f.getId(), d.this.f125074d, str2, "2");
                        c16390n.m112434f(d.this.f125076f.getRequestId());
                        c16390n.m112460s(d.this.f125076f.getCurrentLocalRid());
                        c16390n.m112436g(d.this.f125076f.getRequestIdNotice());
                        c16390n.m112432e(d.this.f125076f.getId());
                        c16390n.m112425c(d.this.f125076f.getAdSpaceT());
                        c16390n.m112419a("scenes", "1");
                        c16390n.m112419a("url", str);
                        if (d.this.f125076f.getAdType() == 287) {
                            c16390n.m112429d("3");
                        } else if (d.this.f125076f.getAdType() == 94) {
                            c16390n.m112429d("1");
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            c16390n.m112462t(str3);
                        }
                        C17046b.m114253a(c16390n, d.this.f125076f);
                        C16464g.m112798a(c16390n, d.this.f125074d, d.this.f125076f);
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                        }
                    }
                }
            });
        }

        /* JADX INFO: renamed from: a */
        public final void m114270a(boolean z2) {
            this.f125071a = z2;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public final void onFailed(String str, String str2) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, false);
            int i3 = this.f125072b;
            if (i3 == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = InterfaceC13347c3.c.b.INSTANCE_LOAD;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125074d);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f125073c);
                bundle.putString(CommonUrlParts.REQUEST_ID, this.f125075e);
                bundle.putString("url", str);
                bundle.putString(PglCryptUtils.KEY_MESSAGE, str2);
                messageObtain.setData(bundle);
                this.f125078h.sendMessage(messageObtain);
                return;
            }
            if (i3 == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = InterfaceC13347c3.c.b.INSTANCE_LOAD;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125074d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f125073c);
                bundle2.putString(CommonUrlParts.REQUEST_ID, this.f125075e);
                bundle2.putString("url", str);
                bundle2.putString(PglCryptUtils.KEY_MESSAGE, str2);
                messageObtain2.setData(bundle2);
                this.f125078h.sendMessage(messageObtain2);
                if (this.f125071a) {
                    m114268a(3, System.currentTimeMillis() - this.f125080j, str, "url download failed", "");
                    return;
                }
                return;
            }
            if (i3 != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = InterfaceC13347c3.c.b.INSTANCE_AUCTION_SUCCESS;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125074d);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f125073c);
            bundle3.putString(CommonUrlParts.REQUEST_ID, this.f125075e);
            bundle3.putString(PglCryptUtils.KEY_MESSAGE, str2);
            messageObtain3.setData(bundle3);
            this.f125078h.sendMessage(messageObtain3);
            if (this.f125077g != null) {
                try {
                    this.f125077g.mo114284a(str, this.f125075e, C17046b.m114257b(880006, new MBridgeIds(this.f125073c, this.f125074d, this.f125075e), str2, null, null));
                } catch (Exception e3) {
                    C16489af.m112967b("RewardCampaignsResourceManager", e3.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public final void onSuccess(String str, String str2, boolean z2) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
            int i3 = this.f125072b;
            if (i3 == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125074d);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f125073c);
                bundle.putString(CommonUrlParts.REQUEST_ID, this.f125075e);
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                this.f125078h.sendMessage(messageObtain);
                return;
            }
            if (i3 == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125074d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f125073c);
                bundle2.putString(CommonUrlParts.REQUEST_ID, this.f125075e);
                bundle2.putString("url", str);
                messageObtain2.setData(bundle2);
                this.f125078h.sendMessage(messageObtain2);
                if (this.f125071a) {
                    m114268a(1, System.currentTimeMillis() - this.f125080j, str, "", str2);
                    return;
                }
                return;
            }
            if (i3 != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 105;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125074d);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f125073c);
            bundle3.putString(CommonUrlParts.REQUEST_ID, this.f125075e);
            messageObtain3.setData(bundle3);
            this.f125078h.sendMessage(messageObtain3);
            i iVar = this.f125077g;
            if (iVar != null) {
                iVar.mo114285a(this.f125073c, this.f125074d, this.f125075e, str);
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$e */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class e implements InterfaceC16405c {

        /* JADX INFO: renamed from: a */
        private Handler f125087a;

        /* JADX INFO: renamed from: b */
        private int f125088b;

        /* JADX INFO: renamed from: c */
        private String f125089c;

        /* JADX INFO: renamed from: d */
        private String f125090d;

        /* JADX INFO: renamed from: e */
        private String f125091e;

        /* JADX INFO: renamed from: f */
        private CampaignEx f125092f;

        public e(Handler handler, int i3, String str, String str2, String str3, CampaignEx campaignEx) {
            this.f125087a = handler;
            this.f125088b = i3;
            this.f125090d = str;
            this.f125089c = str2;
            this.f125091e = str3;
            this.f125092f = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
        public final void onFailedLoad(final String str, String str2) {
            Message messageObtain = Message.obtain();
            messageObtain.what = this.f125088b == 0 ? InterfaceC13347c3.c.b.INSTANCE_LOAD_SUCCESS : 204;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125089c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f125090d);
            bundle.putString(CommonUrlParts.REQUEST_ID, this.f125091e);
            messageObtain.setData(bundle);
            this.f125087a.sendMessage(messageObtain);
            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.e.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (e.this.f125092f != null) {
                        try {
                            C16337o c16337oM112232a = C16337o.m112232a(C16329g.m112189a(C16315c.m112030m().m111984c()));
                            C16489af.m112964a("RewardCampaignsResourceManager", "campaign is null");
                            C16390n c16390n = new C16390n();
                            c16390n.m112418a("2000044");
                            c16390n.m112417a(C16485ab.m112914m(C16315c.m112030m().m111984c()));
                            c16390n.m112432e(e.this.f125092f.getId());
                            c16390n.m112454p(e.this.f125092f.getImageUrl());
                            c16390n.m112434f(e.this.f125092f.getRequestId());
                            c16390n.m112460s(e.this.f125092f.getCurrentLocalRid());
                            c16390n.m112436g(e.this.f125092f.getRequestIdNotice());
                            c16390n.m112426c(e.this.f125089c);
                            c16390n.m112438h(str);
                            c16390n.m112419a("scenes", "1");
                            c16337oM112232a.m112234a(c16390n);
                        } catch (Exception e3) {
                            if (MBridgeConstans.DEBUG) {
                                C16489af.m112967b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                            }
                        }
                    }
                }
            };
            C16316d.m112031a();
            C16416a.m112553b().execute(runnable);
        }

        @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
        public final void onSuccessLoad(Bitmap bitmap, String str) {
            ResDownloadCheckManager.getInstance().setImageDownloadDone(str, true);
            Message messageObtain = Message.obtain();
            messageObtain.what = this.f125088b == 0 ? 102 : 104;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125089c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f125090d);
            bundle.putString(CommonUrlParts.REQUEST_ID, this.f125091e);
            messageObtain.setData(bundle);
            this.f125087a.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$f */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class f implements InterfaceC17530a {

        /* JADX INFO: renamed from: a */
        private Handler f125095a;

        /* JADX INFO: renamed from: b */
        private final String f125096b;

        /* JADX INFO: renamed from: c */
        private final String f125097c;

        /* JADX INFO: renamed from: d */
        private final String f125098d;

        public f(Handler handler, String str, String str2, String str3) {
            this.f125095a = handler;
            this.f125097c = str;
            this.f125096b = str2;
            this.f125098d = str3;
        }

        @Override // com.mbridge.msdk.videocommon.listener.InterfaceC17530a
        /* JADX INFO: renamed from: a */
        public final void mo114273a(String str) {
            ResDownloadCheckManager.getInstance().setVideoDownloadDone(str, true);
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125096b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f125097c);
            bundle.putString(CommonUrlParts.REQUEST_ID, this.f125098d);
            bundle.putString("url", str);
            messageObtain.setData(bundle);
            this.f125095a.sendMessage(messageObtain);
        }

        @Override // com.mbridge.msdk.videocommon.listener.InterfaceC17530a
        /* JADX INFO: renamed from: a */
        public final void mo114274a(String str, String str2) {
            ResDownloadCheckManager.getInstance().setVideoDownloadDone(str2, false);
            Message messageObtain = Message.obtain();
            messageObtain.what = 200;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125096b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f125097c);
            bundle.putString(CommonUrlParts.REQUEST_ID, this.f125098d);
            bundle.putString("url", str2);
            bundle.putString(PglCryptUtils.KEY_MESSAGE, str);
            messageObtain.setData(bundle);
            this.f125095a.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$g */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class g implements H5DownLoadManager.ZipDownloadListener {

        /* JADX INFO: renamed from: b */
        private Context f125100b;

        /* JADX INFO: renamed from: c */
        private String f125101c;

        /* JADX INFO: renamed from: d */
        private String f125102d;

        /* JADX INFO: renamed from: e */
        private String f125103e;

        /* JADX INFO: renamed from: f */
        private CampaignEx f125104f;

        /* JADX INFO: renamed from: g */
        private int f125105g;

        /* JADX INFO: renamed from: h */
        private Handler f125106h;

        /* JADX INFO: renamed from: i */
        private i f125107i;

        /* JADX INFO: renamed from: j */
        private CopyOnWriteArrayList<CampaignEx> f125108j;

        /* JADX INFO: renamed from: a */
        private boolean f125099a = false;

        /* JADX INFO: renamed from: k */
        private long f125109k = System.currentTimeMillis();

        public g(Context context, String str, String str2, String str3, CampaignEx campaignEx, int i3, Handler handler, i iVar, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f125100b = context;
            this.f125102d = str;
            this.f125101c = str2;
            this.f125103e = str3;
            this.f125104f = campaignEx;
            this.f125105g = i3;
            this.f125106h = handler;
            this.f125107i = iVar;
            this.f125108j = copyOnWriteArrayList;
        }

        /* JADX INFO: renamed from: a */
        private void m114276a(final int i3, final long j3, final String str, final String str2, final String str3) {
            C16416a.m112556e().execute(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.g.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (g.this.f125104f == null) {
                        return;
                    }
                    try {
                        C16390n c16390n = new C16390n("m_download_end", i3, j3 + "", str, g.this.f125104f.getId(), g.this.f125101c, str2, "1");
                        c16390n.m112434f(g.this.f125104f.getRequestId());
                        c16390n.m112460s(g.this.f125104f.getCurrentLocalRid());
                        c16390n.m112436g(g.this.f125104f.getRequestIdNotice());
                        c16390n.m112432e(g.this.f125104f.getId());
                        c16390n.m112425c(g.this.f125104f.getAdSpaceT());
                        c16390n.m112462t(str3);
                        c16390n.m112419a("scenes", "1");
                        if (g.this.f125104f.getAdType() == 287) {
                            c16390n.m112429d("3");
                        } else if (g.this.f125104f.getAdType() == 94) {
                            c16390n.m112429d("1");
                        }
                        c16390n.m112419a("url", str);
                        c16390n.m112431e(3);
                        C17046b.m114253a(c16390n, g.this.f125104f);
                        C16464g.m112798a(c16390n, g.this.f125101c, g.this.f125104f);
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                        }
                    }
                }
            });
        }

        /* JADX INFO: renamed from: a */
        private void m114277a(final int i3, final String str, final String str2, final String str3) {
            C16416a.m112556e().execute(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.g.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (g.this.f125104f == null || g.this.f125100b == null) {
                        return;
                    }
                    try {
                        C16390n c16390n = new C16390n();
                        c16390n.m112418a("m_download_end");
                        if (g.this.f125100b != null) {
                            c16390n.m112417a(C16485ab.m112914m(g.this.f125100b.getApplicationContext()));
                        }
                        c16390n.m112422b(i3);
                        if (g.this.f125104f != null) {
                            c16390n.m112432e(g.this.f125104f.getId());
                            c16390n.m112434f(g.this.f125104f.getRequestId());
                            c16390n.m112460s(g.this.f125104f.getCurrentLocalRid());
                            c16390n.m112436g(g.this.f125104f.getRequestIdNotice());
                        }
                        c16390n.m112456q(str);
                        c16390n.m112438h(str2);
                        c16390n.m112426c(g.this.f125101c);
                        if (!TextUtils.isEmpty(str3)) {
                            c16390n.m112462t(str3);
                        }
                        c16390n.m112431e(2);
                        c16390n.m112419a("scenes", "1");
                        c16390n.m112419a("url", str);
                        C17046b.m114253a(c16390n, g.this.f125104f);
                        C16457d.m112733a().m112739a(c16390n, g.this.f125104f);
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                        }
                    }
                }
            });
        }

        /* JADX INFO: renamed from: a */
        public final void m114280a(boolean z2) {
            this.f125099a = z2;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public final void onFailed(String str, String str2) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str2, false);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f125109k;
            int i3 = this.f125105g;
            if (i3 == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125101c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f125102d);
                bundle.putString(CommonUrlParts.REQUEST_ID, this.f125103e);
                bundle.putString("url", str2);
                bundle.putString(PglCryptUtils.KEY_MESSAGE, str);
                messageObtain.setData(bundle);
                this.f125106h.sendMessage(messageObtain);
                return;
            }
            if (i3 == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = InterfaceC13347c3.c.b.INSTANCE_LOAD;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125101c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f125102d);
                bundle2.putString(CommonUrlParts.REQUEST_ID, this.f125103e);
                bundle2.putString("url", str2);
                bundle2.putString(PglCryptUtils.KEY_MESSAGE, str);
                messageObtain2.setData(bundle2);
                this.f125106h.sendMessage(messageObtain2);
                if (this.f125099a) {
                    m114276a(3, jCurrentTimeMillis, str2, "zip download failed", "");
                    return;
                }
                return;
            }
            if (i3 != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = InterfaceC13347c3.c.b.INSTANCE_LOAD_FAILED;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125101c);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f125102d);
            bundle3.putString(CommonUrlParts.REQUEST_ID, this.f125103e);
            bundle3.putString("url", str2);
            bundle3.putString(PglCryptUtils.KEY_MESSAGE, str);
            messageObtain3.setData(bundle3);
            this.f125106h.sendMessage(messageObtain3);
            if (this.f125107i != null) {
                try {
                    this.f125107i.mo114284a(str2, this.f125103e, C17046b.m114257b(880006, new MBridgeIds(this.f125102d, this.f125101c, this.f125103e), "", null, null));
                } catch (Exception e3) {
                    C16489af.m112967b("RewardCampaignsResourceManager", e3.getMessage());
                }
            }
            m114277a(3, str2, str, "");
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public final void onSuccess(String str, String str2, boolean z2) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f125109k;
            int i3 = this.f125105g;
            if (i3 == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125101c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f125102d);
                bundle.putString(CommonUrlParts.REQUEST_ID, this.f125103e);
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                this.f125106h.sendMessage(messageObtain);
                return;
            }
            if (i3 == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125101c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f125102d);
                bundle2.putString(CommonUrlParts.REQUEST_ID, this.f125103e);
                bundle2.putString("url", str);
                messageObtain2.setData(bundle2);
                this.f125106h.sendMessage(messageObtain2);
                if (this.f125099a) {
                    m114276a(1, jCurrentTimeMillis, str, "", str2);
                    return;
                }
                return;
            }
            if (i3 != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125101c);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f125102d);
            bundle3.putString(CommonUrlParts.REQUEST_ID, this.f125103e);
            messageObtain3.setData(bundle3);
            this.f125106h.sendMessage(messageObtain3);
            i iVar = this.f125107i;
            if (iVar != null) {
                iVar.mo114285a(this.f125102d, this.f125101c, this.f125103e, str);
            }
            if (z2) {
                return;
            }
            m114277a(1, str, "", str2);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$h */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class h extends Handler {

        /* JADX INFO: renamed from: a */
        private Context f125121a;

        /* JADX INFO: renamed from: b */
        private ConcurrentHashMap<String, c> f125122b;

        /* JADX INFO: renamed from: c */
        private ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> f125123c;

        public h(Looper looper) {
            super(looper);
            this.f125122b = new ConcurrentHashMap<>();
            this.f125123c = new ConcurrentHashMap<>();
        }

        /* JADX INFO: renamed from: a */
        public final void m114281a(Context context) {
            this.f125121a = context;
        }

        /* JADX INFO: renamed from: a */
        public final void m114282a(String str, String str2, String str3, c cVar) {
            this.f125122b.put(str2 + "_" + str3, cVar);
        }

        /* JADX INFO: renamed from: a */
        public final void m114283a(String str, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f125123c.put(str, copyOnWriteArrayList);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v12 */
        /* JADX WARN: Type inference failed for: r10v27 */
        /* JADX WARN: Type inference failed for: r10v28 */
        /* JADX WARN: Type inference failed for: r10v4, types: [int] */
        /* JADX WARN: Type inference failed for: r10v5 */
        /* JADX WARN: Type inference failed for: r10v8 */
        /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r15v15 */
        /* JADX WARN: Type inference failed for: r15v16 */
        /* JADX WARN: Type inference failed for: r15v2 */
        /* JADX WARN: Type inference failed for: r15v3 */
        /* JADX WARN: Type inference failed for: r15v4 */
        /* JADX WARN: Type inference failed for: r15v5 */
        /* JADX WARN: Type inference failed for: r15v7 */
        /* JADX WARN: Type inference failed for: r15v9 */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean zM115952a;
            char c3;
            ?? r10;
            boolean z2;
            C17521b c17521b;
            String str;
            boolean z3;
            int i3;
            boolean z4;
            Bundle data = message.getData();
            String string = data.getString(MBridgeConstans.PLACEMENT_ID);
            String string2 = data.getString(MBridgeConstans.PROPERTIES_UNIT_ID);
            String string3 = data.getString(CommonUrlParts.REQUEST_ID);
            String str2 = string2 + "_" + string3;
            a aVar = (a) C17046b.f125001b.get(str2);
            c cVar = this.f125122b.get(str2);
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f125123c.get(str2);
            int i4 = message.what;
            ?? r15 = "RewardCampaignsResourceManager";
            switch (i4) {
                case 100:
                case 101:
                case 102:
                case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS /* 103 */:
                case 104:
                case 105:
                case 106:
                    break;
                default:
                    switch (i4) {
                        case 200:
                        case InterfaceC13347c3.c.b.INSTANCE_LOAD /* 201 */:
                        case InterfaceC13347c3.c.b.INSTANCE_LOAD_FAILED /* 203 */:
                        case InterfaceC13347c3.c.b.INSTANCE_AUCTION_SUCCESS /* 205 */:
                            if (aVar != null && cVar != null) {
                                String string4 = data.getString(PglCryptUtils.KEY_MESSAGE);
                                if (string4 == null) {
                                    string4 = "";
                                }
                                int i5 = message.what;
                                if (i5 == 200) {
                                    c3 = 28036;
                                } else if (i5 == 201) {
                                    c3 = 28039;
                                } else if (i5 != 203) {
                                    c3 = i5 != 205 ? (char) 28056 : (char) 28037;
                                } else {
                                    c3 = 28038;
                                }
                                String str3 = "resource download failed " + C17046b.m114258b(message.what) + " " + string4;
                                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = aVar.f125049h;
                                CampaignEx campaignEx = (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.size() <= 0) ? null : aVar.f125049h.get(0);
                                try {
                                    try {
                                        try {
                                            if (aVar.f125042a) {
                                                try {
                                                    if (aVar.f125050i != null) {
                                                        if (aVar.f125044c != 1) {
                                                            String string5 = data.getString("url");
                                                            int i6 = message.what;
                                                            if (i6 == 200) {
                                                                if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                                                                    if (campaignEx.getRsIgnoreCheckRule().contains(0)) {
                                                                        C16489af.m112969c("RewardCampaignsResourceManager", "Is TPL but  video download fail but hit ignoreCheckRule");
                                                                    }
                                                                    break;
                                                                }
                                                                for (int i7 = 0; i7 < aVar.f125050i.size(); i7++) {
                                                                    if (aVar.f125050i.get(i7).getVideoUrlEncode().equals(string5)) {
                                                                        aVar.f125050i.remove(i7);
                                                                    }
                                                                }
                                                                C17046b.f125001b.remove(str2);
                                                                C17046b.f125001b.put(str2, aVar);
                                                            } else if (i6 == 201) {
                                                                if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                                    C16489af.m112969c("RewardCampaignsResourceManager", "Is TPL but download endcard fail but hit ignoreCheckRule");
                                                                } else {
                                                                    for (int i8 = 0; i8 < aVar.f125050i.size(); i8++) {
                                                                        CampaignEx campaignEx2 = aVar.f125050i.get(i8);
                                                                        if (campaignEx2.getRewardTemplateMode() != null && campaignEx2.getRewardTemplateMode().m112253c().equals(string5)) {
                                                                            aVar.f125050i.remove(i8);
                                                                        }
                                                                        if (!TextUtils.isEmpty(campaignEx2.getendcard_url()) && campaignEx2.getendcard_url().equals(string5)) {
                                                                            aVar.f125050i.remove(i8);
                                                                        }
                                                                    }
                                                                    C17046b.f125001b.remove(str2);
                                                                    C17046b.f125001b.put(str2, aVar);
                                                                }
                                                            } else if (i6 == 203) {
                                                                if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
                                                                    C16489af.m112969c("RewardCampaignsResourceManager", "Is TPL but download template fail but hit ignoreCheckRule");
                                                                } else {
                                                                    for (int i9 = 0; i9 < aVar.f125050i.size(); i9++) {
                                                                        CampaignEx campaignEx3 = aVar.f125050i.get(i9);
                                                                        if (campaignEx3.getRewardTemplateMode() != null && campaignEx3.getRewardTemplateMode().m112255e().equals(string5)) {
                                                                            aVar.f125050i.remove(i9);
                                                                        }
                                                                    }
                                                                    C17046b.f125001b.remove(str2);
                                                                    C17046b.f125001b.put(str2, aVar);
                                                                }
                                                            } else if (i6 == 205) {
                                                                if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(3)) {
                                                                    C16489af.m112969c("RewardCampaignsResourceManager", "Is TPL but download BTL Template fail but hit ignoreCheckRule");
                                                                } else {
                                                                    aVar.f125050i.clear();
                                                                    C17046b.f125001b.remove(str2);
                                                                    C17046b.f125001b.put(str2, aVar);
                                                                }
                                                            }
                                                            C17521b c17521b2 = C17521b.getInstance();
                                                            String str4 = aVar.f125046e;
                                                            boolean z5 = aVar.f125043b;
                                                            int i10 = aVar.f125045d;
                                                            boolean z6 = aVar.f125042a;
                                                            int i11 = aVar.f125044c;
                                                            boolean z7 = c3 == true ? 1 : 0;
                                                            try {
                                                                if (c17521b2.m115952a(94, str4, z5, i10, z6, i11, copyOnWriteArrayList)) {
                                                                    try {
                                                                        cVar.mo114265a(string, string2, string3, aVar.f125049h);
                                                                        this.f125122b.remove(str2);
                                                                        C17046b.f125001b.remove(str2);
                                                                        this.f125123c.remove(str2);
                                                                    } catch (Exception e3) {
                                                                        e = e3;
                                                                        r10 = z7 ? 1 : 0;
                                                                    }
                                                                } else if (aVar.f125050i.size() == 0) {
                                                                    MBridgeIds mBridgeIds = new MBridgeIds(string, string2, string3);
                                                                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList3 = aVar.f125049h;
                                                                    boolean z8 = z7 ? 1 : 0;
                                                                    cVar.mo114266a(copyOnWriteArrayList3, C17046b.m114257b(z8 ? 1 : 0, mBridgeIds, str3, null, null));
                                                                    this.f125122b.remove(str2);
                                                                    C17046b.f125001b.remove(str2);
                                                                    this.f125123c.remove(str2);
                                                                    r15 = z8;
                                                                }
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                r15 = z7 ? 1 : 0;
                                                                r10 = r15;
                                                            }
                                                            break;
                                                        } else {
                                                            if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                                                                int i12 = message.what;
                                                                if (i12 != 200) {
                                                                    if (i12 != 201) {
                                                                        if (i12 != 203) {
                                                                            if (i12 == 205) {
                                                                                if (!campaignEx.getRsIgnoreCheckRule().contains(3)) {
                                                                                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList4 = aVar.f125049h;
                                                                                    if (copyOnWriteArrayList4 != null && copyOnWriteArrayList4.size() > 0) {
                                                                                        CampaignEx campaignEx4 = aVar.f125049h.get(0);
                                                                                        if (campaignEx4.getCMPTEntryUrl().equals(campaignEx4.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else if (campaignEx.getRsIgnoreCheckRule().contains(1)) {
                                                                        }
                                                                    } else if (campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                                    }
                                                                } else if (campaignEx.getRsIgnoreCheckRule().contains(0)) {
                                                                }
                                                            }
                                                            try {
                                                                cVar.mo114266a(aVar.f125049h, C17046b.m114257b(c3 == true ? 1 : 0, new MBridgeIds(string, string2, string3), str3, null, null));
                                                                this.f125122b.remove(str2);
                                                                C17046b.f125001b.remove(str2);
                                                                this.f125123c.remove(str2);
                                                            } catch (Exception e5) {
                                                                e = e5;
                                                                r10 = c3;
                                                            }
                                                        }
                                                        cVar.mo114266a(aVar.f125049h, C17046b.m114257b(r10, new MBridgeIds(string, string2, string3), str3, e, null));
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    r15 = c3 == true ? 1 : 0;
                                                }
                                            }
                                            if (c17521b.m115952a(94, str, z3, i3, z4, aVar.f125044c, copyOnWriteArrayList)) {
                                                cVar.mo114265a(string, string2, string3, aVar.f125049h);
                                            } else {
                                                if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                                                    int i13 = message.what;
                                                    if (i13 != 200) {
                                                        if (i13 != 201) {
                                                            if (i13 != 203) {
                                                                if (i13 == 205 && campaignEx.getRsIgnoreCheckRule().contains(3)) {
                                                                }
                                                            } else if (campaignEx.getRsIgnoreCheckRule().contains(1)) {
                                                            }
                                                        } else if (campaignEx.getRsIgnoreCheckRule().contains(2)) {
                                                        }
                                                    } else if (campaignEx.getRsIgnoreCheckRule().contains(0)) {
                                                    }
                                                }
                                                cVar.mo114266a(aVar.f125049h, C17046b.m114257b(z2 ? 1 : 0, new MBridgeIds(string, string2, string3), str3, null, null));
                                            }
                                            this.f125122b.remove(str2);
                                            C17046b.f125001b.remove(str2);
                                            this.f125123c.remove(str2);
                                            r15 = z4;
                                        } catch (Exception e7) {
                                            e = e7;
                                            r10 = z2 ? 1 : 0;
                                        }
                                        z2 = c3 == true ? 1 : 0;
                                        c17521b = C17521b.getInstance();
                                        str = aVar.f125046e;
                                        z3 = aVar.f125043b;
                                        i3 = aVar.f125045d;
                                        z4 = aVar.f125042a;
                                    } catch (Exception e8) {
                                        e = e8;
                                    }
                                } catch (Exception e9) {
                                    e = e9;
                                    r10 = c3;
                                }
                                break;
                            }
                            break;
                    }
                    return;
            }
            if (aVar == null || cVar == null) {
                return;
            }
            try {
                try {
                    zM115952a = C17521b.getInstance().m115952a(94, aVar.f125046e, aVar.f125043b, aVar.f125045d, aVar.f125042a, aVar.f125044c, copyOnWriteArrayList);
                } catch (Exception e10) {
                    e = e10;
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                    }
                    zM115952a = false;
                }
            } catch (Exception e11) {
                e = e11;
            }
            if (zM115952a) {
                cVar.mo114265a(string, string2, string3, aVar.f125049h);
                this.f125122b.remove(str2);
                C17046b.f125001b.remove(str2);
                this.f125123c.remove(str2);
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$i */
    /* JADX INFO: loaded from: classes14.dex */
    public interface i {
        /* JADX INFO: renamed from: a */
        void mo114284a(String str, String str2, C16309b c16309b);

        /* JADX INFO: renamed from: a */
        void mo114285a(String str, String str2, String str3, String str4);
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$j */
    /* JADX INFO: loaded from: classes14.dex */
    public interface j {
        /* JADX INFO: renamed from: a */
        void mo114286a(String str, String str2, String str3, C17509a.a aVar, C16309b c16309b);

        /* JADX INFO: renamed from: a */
        void mo114287a(String str, String str2, String str3, String str4, String str5, C17509a.a aVar);
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$k */
    /* JADX INFO: loaded from: classes14.dex */
    private static class k extends C16588b {

        /* JADX INFO: renamed from: a */
        private Handler f125124a;

        /* JADX INFO: renamed from: b */
        private Runnable f125125b;

        /* JADX INFO: renamed from: c */
        private final boolean f125126c;

        /* JADX INFO: renamed from: d */
        private final boolean f125127d;

        /* JADX INFO: renamed from: e */
        private String f125128e;

        /* JADX INFO: renamed from: f */
        private final j f125129f;

        /* JADX INFO: renamed from: g */
        private final WindVaneWebView f125130g;

        /* JADX INFO: renamed from: h */
        private final String f125131h;

        /* JADX INFO: renamed from: i */
        private final String f125132i;

        /* JADX INFO: renamed from: j */
        private final String f125133j;

        /* JADX INFO: renamed from: k */
        private final C17509a.a f125134k;

        /* JADX INFO: renamed from: l */
        private final CampaignEx f125135l;

        /* JADX INFO: renamed from: m */
        private CopyOnWriteArrayList<CampaignEx> f125136m;

        /* JADX INFO: renamed from: n */
        private long f125137n;

        /* JADX INFO: renamed from: o */
        private boolean f125138o;

        /* JADX INFO: renamed from: p */
        private boolean f125139p;

        /* JADX INFO: renamed from: q */
        private final Runnable f125140q;

        /* JADX INFO: renamed from: r */
        private final Runnable f125141r;

        public k(Handler handler, Runnable runnable, boolean z2, boolean z3, final String str, final j jVar, WindVaneWebView windVaneWebView, final String str2, final String str3, final String str4, final C17509a.a aVar, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, long j3) {
            this.f125124a = handler;
            this.f125125b = runnable;
            this.f125126c = z2;
            this.f125127d = z3;
            this.f125128e = str;
            this.f125129f = jVar;
            this.f125130g = windVaneWebView;
            this.f125131h = str2;
            this.f125132i = str4;
            this.f125133j = str3;
            this.f125134k = aVar;
            this.f125135l = campaignEx;
            this.f125136m = copyOnWriteArrayList;
            this.f125137n = j3;
            Runnable runnable2 = new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.k.1
                @Override // java.lang.Runnable
                public final void run() {
                    WindVaneWebView windVaneWebViewM115715a;
                    C17509a.a aVar2;
                    if (jVar != null && (aVar2 = aVar) != null) {
                        aVar2.m115718a(true);
                        ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(str4 + "_" + str + "_" + str2, true);
                        j jVar2 = jVar;
                        StringBuilder sb = new StringBuilder();
                        sb.append(str4);
                        sb.append("_");
                        sb.append(str2);
                        jVar2.mo114287a(sb.toString(), str3, str4, str, str2, aVar);
                    }
                    C17509a.a aVar3 = aVar;
                    if (aVar3 == null || (windVaneWebViewM115715a = aVar3.m115715a()) == null) {
                        return;
                    }
                    try {
                        windVaneWebViewM115715a.release();
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("WindVaneWebView", e3.getMessage());
                        }
                    }
                }
            };
            this.f125141r = runnable2;
            this.f125140q = new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.k.2
                @Override // java.lang.Runnable
                public final void run() {
                    WindVaneWebView windVaneWebViewM115715a;
                    C17509a.a aVar2;
                    if (jVar != null && (aVar2 = aVar) != null) {
                        aVar2.m115718a(true);
                        ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(str4 + "_" + str + "_" + str2, true);
                        j jVar2 = jVar;
                        StringBuilder sb = new StringBuilder();
                        sb.append(str4);
                        sb.append("_");
                        sb.append(str2);
                        jVar2.mo114287a(sb.toString(), str3, str4, str, str2, aVar);
                    }
                    C17509a.a aVar3 = aVar;
                    if (aVar3 == null || (windVaneWebViewM115715a = aVar3.m115715a()) == null) {
                        return;
                    }
                    try {
                        windVaneWebViewM115715a.release();
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("WindVaneWebView", e3.getMessage());
                        }
                    }
                }
            };
            if (handler != null) {
                handler.postDelayed(runnable2, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
        /* JADX INFO: renamed from: a */
        public final void mo113442a(WebView webView, int i3) {
            Handler handler;
            Runnable runnable;
            Runnable runnable2;
            super.mo113442a(webView, i3);
            Handler handler2 = this.f125124a;
            if (handler2 != null && (runnable2 = this.f125140q) != null) {
                handler2.removeCallbacks(runnable2);
            }
            Handler handler3 = this.f125124a;
            if (handler3 != null && (runnable = this.f125141r) != null) {
                handler3.removeCallbacks(runnable);
            }
            try {
                C16458e c16458e = new C16458e();
                c16458e.m112758a("type", 2);
                c16458e.m112758a("result", Integer.valueOf(i3));
                C16457d.m112733a().m112742a("2000155", this.f125135l, c16458e);
            } catch (Throwable th) {
                C16489af.m112967b("WindVaneWebView", th.getMessage());
            }
            if (this.f125139p) {
                return;
            }
            String str = this.f125132i + "_" + this.f125131h;
            if (i3 == 1) {
                Runnable runnable3 = this.f125125b;
                if (runnable3 != null && (handler = this.f125124a) != null) {
                    handler.removeCallbacks(runnable3);
                }
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125132i + "_" + this.f125128e + "_" + this.f125131h, true);
                C17509a.a aVar = this.f125134k;
                if (aVar != null) {
                    aVar.m115718a(true);
                }
                if (this.f125126c) {
                    if (this.f125127d) {
                        C17509a.m115707a(287, this.f125135l.getRequestIdNotice(), this.f125134k);
                    } else {
                        C17509a.m115710b(287, this.f125135l.getRequestIdNotice(), this.f125134k);
                    }
                } else if (this.f125127d) {
                    C17509a.m115707a(94, this.f125135l.getRequestIdNotice(), this.f125134k);
                } else {
                    C17509a.m115710b(94, this.f125135l.getRequestIdNotice(), this.f125134k);
                }
                j jVar = this.f125129f;
                if (jVar != null) {
                    jVar.mo114287a(str, this.f125133j, this.f125132i, this.f125128e, this.f125131h, this.f125134k);
                }
            } else if (this.f125129f != null) {
                this.f125129f.mo114286a(str, this.f125128e, this.f125131h, this.f125134k, C17046b.m114257b(880009, new MBridgeIds(this.f125133j, this.f125132i, this.f125128e), "readyState:" + i3, null, this.f125135l));
            }
            this.f125139p = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
        /* JADX INFO: renamed from: a */
        public final void mo113375a(WebView webView, int i3, String str, String str2) {
            super.mo113375a(webView, i3, str, str2);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125132i + "_" + this.f125128e + "_" + this.f125131h, false);
            Handler handler = this.f125124a;
            if (handler != null) {
                if (this.f125140q != null) {
                    handler.removeCallbacks(this.f125141r);
                }
                Runnable runnable = this.f125140q;
                if (runnable != null) {
                    this.f125124a.removeCallbacks(runnable);
                }
            }
            try {
                String str3 = this.f125132i + "_" + this.f125131h;
                C17509a.a aVar = this.f125134k;
                if (aVar != null) {
                    aVar.m115718a(false);
                }
                if (this.f125129f != null) {
                    this.f125129f.mo114286a(str3, this.f125128e, str2, this.f125134k, C17046b.m114257b(880009, new MBridgeIds(this.f125133j, this.f125132i, this.f125128e), i3 + "#" + str, null, this.f125135l));
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("WindVaneWebView", e3.getLocalizedMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
        /* JADX INFO: renamed from: a */
        public final void mo113443a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.mo113443a(webView, sslErrorHandler, sslError);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125132i + "_" + this.f125128e + "_" + this.f125131h, false);
            Handler handler = this.f125124a;
            if (handler != null) {
                if (this.f125140q != null) {
                    handler.removeCallbacks(this.f125141r);
                }
                Runnable runnable = this.f125140q;
                if (runnable != null) {
                    this.f125124a.removeCallbacks(runnable);
                }
            }
            try {
                String str = this.f125132i + "_" + this.f125131h;
                C17509a.a aVar = this.f125134k;
                if (aVar != null) {
                    aVar.m115718a(false);
                }
                if (this.f125129f != null) {
                    MBridgeIds mBridgeIds = new MBridgeIds(this.f125133j, this.f125132i, this.f125128e);
                    StringBuilder sb = new StringBuilder();
                    sb.append("onReceivedSslError:");
                    sb.append(sslError == null ? "" : Integer.valueOf(sslError.getPrimaryError()));
                    this.f125129f.mo114286a(str, this.f125128e, this.f125131h, this.f125134k, C17046b.m114257b(880009, mBridgeIds, sb.toString(), null, this.f125135l));
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("WindVaneWebView", e3.getLocalizedMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
        /* JADX INFO: renamed from: a */
        public final void mo113376a(WebView webView, String str) {
            Runnable runnable;
            Handler handler;
            Runnable runnable2;
            super.mo113376a(webView, str);
            Handler handler2 = this.f125124a;
            if (handler2 != null && (runnable2 = this.f125141r) != null) {
                handler2.removeCallbacks(runnable2);
            }
            if (this.f125138o) {
                return;
            }
            if (str.contains("wfr=1")) {
                Handler handler3 = this.f125124a;
                if (handler3 != null && (runnable = this.f125140q) != null) {
                    handler3.postDelayed(runnable, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                }
            } else {
                String str2 = this.f125132i + "_" + this.f125131h;
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125132i + "_" + this.f125128e + "_" + this.f125131h, true);
                Runnable runnable3 = this.f125125b;
                if (runnable3 != null && (handler = this.f125124a) != null) {
                    handler.removeCallbacks(runnable3);
                }
                C17509a.a aVar = this.f125134k;
                if (aVar != null) {
                    aVar.m115718a(true);
                }
                if (this.f125126c) {
                    if (this.f125135l.isBidCampaign()) {
                        C17509a.m115707a(287, this.f125135l.getRequestIdNotice(), this.f125134k);
                    } else {
                        C17509a.m115710b(287, this.f125135l.getRequestIdNotice(), this.f125134k);
                    }
                } else if (this.f125135l.isBidCampaign()) {
                    C17509a.m115707a(94, this.f125135l.getRequestIdNotice(), this.f125134k);
                } else {
                    C17509a.m115710b(94, this.f125135l.getRequestIdNotice(), this.f125134k);
                }
                j jVar = this.f125129f;
                if (jVar != null) {
                    jVar.mo114287a(str2, this.f125133j, this.f125132i, this.f125128e, this.f125131h, this.f125134k);
                }
            }
            C16633g.m113557a().m113558a(webView);
            this.f125138o = true;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$l */
    /* JADX INFO: loaded from: classes2.dex */
    private static class l extends C16588b {

        /* JADX INFO: renamed from: a */
        private String f125156a;

        /* JADX INFO: renamed from: b */
        private final boolean f125157b;

        /* JADX INFO: renamed from: c */
        private final WindVaneWebView f125158c;

        /* JADX INFO: renamed from: d */
        private final String f125159d;

        /* JADX INFO: renamed from: e */
        private final String f125160e;

        /* JADX INFO: renamed from: f */
        private final C17509a.a f125161f;

        /* JADX INFO: renamed from: g */
        private final CampaignEx f125162g;

        /* JADX INFO: renamed from: h */
        private boolean f125163h;

        /* JADX INFO: renamed from: i */
        private String f125164i;

        /* JADX INFO: renamed from: j */
        private boolean f125165j;

        /* JADX INFO: renamed from: k */
        private boolean f125166k;

        public l(String str, boolean z2, WindVaneWebView windVaneWebView, String str2, String str3, C17509a.a aVar, CampaignEx campaignEx, boolean z3, String str4) {
            this.f125157b = z2;
            this.f125158c = windVaneWebView;
            this.f125159d = str2;
            this.f125160e = str3;
            this.f125161f = aVar;
            this.f125162g = campaignEx;
            this.f125156a = str;
            this.f125163h = z3;
            this.f125164i = str4;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
        /* JADX INFO: renamed from: a */
        public final void mo113442a(WebView webView, int i3) {
            try {
                C16458e c16458e = new C16458e();
                c16458e.m112758a("type", 2);
                c16458e.m112758a("result", Integer.valueOf(i3));
                C16457d.m112733a().m112742a("2000155", this.f125162g, c16458e);
            } catch (Throwable th) {
                C16489af.m112967b("WindVaneWebView", th.getMessage());
            }
            if (this.f125166k) {
                return;
            }
            if (this.f125158c != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.f125156a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", i3);
                    jSONObject2.put("error", "");
                    jSONObject.put("data", jSONObject2);
                    C16633g.m113557a().m113559a((WebView) this.f125158c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("WindVaneWebView", e3.getLocalizedMessage());
                    }
                }
            }
            String str = this.f125160e + "_" + this.f125162g.getId() + "_" + this.f125162g.getRequestId() + "_" + this.f125159d;
            if (i3 == 1) {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125160e + "_" + this.f125164i + "_" + this.f125159d, true);
                C17509a.a aVar = this.f125161f;
                if (aVar != null) {
                    aVar.m115718a(true);
                }
                if (this.f125157b) {
                    if (this.f125162g.isBidCampaign()) {
                        C17509a.m115708a(str, this.f125161f, false, this.f125163h);
                    } else {
                        C17509a.m115708a(str, this.f125161f, false, this.f125163h);
                    }
                } else if (this.f125162g.isBidCampaign()) {
                    C17509a.m115708a(str, this.f125161f, false, this.f125163h);
                } else {
                    C17509a.m115708a(str, this.f125161f, false, this.f125163h);
                }
            } else {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125160e + "_" + this.f125164i + "_" + this.f125159d, false);
                C17509a.a aVar2 = this.f125161f;
                if (aVar2 != null) {
                    aVar2.m115718a(false);
                }
            }
            this.f125166k = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
        /* JADX INFO: renamed from: a */
        public final void mo113375a(WebView webView, int i3, String str, String str2) {
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125160e + "_" + this.f125164i + "_" + this.f125159d, false);
            C17509a.a aVar = this.f125161f;
            if (aVar != null) {
                aVar.m115718a(false);
            }
            if (this.f125158c != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.f125156a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", 2);
                    jSONObject2.put("error", str);
                    jSONObject.put("data", jSONObject2);
                    C16633g.m113557a().m113559a((WebView) this.f125158c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("WindVaneWebView", e3.getLocalizedMessage());
                    }
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
        /* JADX INFO: renamed from: a */
        public final void mo113376a(WebView webView, String str) {
            if (this.f125165j) {
                return;
            }
            if (!str.contains("wfr=1")) {
                if (this.f125158c != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", this.f125156a);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "");
                        jSONObject.put("data", jSONObject2);
                        C16633g.m113557a().m113559a((WebView) this.f125158c, "componentReact", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("WindVaneWebView", e3.getLocalizedMessage());
                        }
                    }
                }
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125160e + "_" + this.f125164i + "_" + this.f125159d, true);
                C17509a.a aVar = this.f125161f;
                if (aVar != null) {
                    aVar.m115718a(true);
                }
                String str2 = this.f125160e + "_" + this.f125162g.getId() + "_" + this.f125162g.getRequestId() + "_" + this.f125159d;
                if (this.f125157b) {
                    if (this.f125162g.isBidCampaign()) {
                        C17509a.m115707a(287, this.f125162g.getRequestIdNotice(), this.f125161f);
                    } else {
                        C17509a.m115708a(str2, this.f125161f, false, this.f125163h);
                    }
                } else if (this.f125162g.isBidCampaign()) {
                    C17509a.m115707a(94, this.f125162g.getRequestIdNotice(), this.f125161f);
                } else {
                    C17509a.m115708a(str2, this.f125161f, false, this.f125163h);
                }
            }
            C16633g.m113557a().m113558a(webView);
            this.f125165j = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$m */
    /* JADX INFO: loaded from: classes5.dex */
    static final class m {

        /* JADX INFO: renamed from: a */
        private static final C17046b f125167a = new C17046b();
    }

    private C17046b() {
        this.f125004d = CampaignEx.JSON_KEY_LOCAL_REQUEST_ID;
        this.f125005e = "down_type";
        this.f125006f = "h3c";
        this.f125007g = new ArrayList(6);
        HandlerThread handlerThread = new HandlerThread("mb-reward-load-thread");
        f125001b = new ConcurrentHashMap<>();
        handlerThread.start();
        this.f125002a = new h(handlerThread.getLooper());
    }

    /* JADX INFO: renamed from: a */
    private int m114245a(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 0;
        }
        try {
            if (campaignEx.getAabEntity() != null) {
                return campaignEx.getAabEntity().h3c;
            }
            return 0;
        } catch (Throwable th) {
            C16489af.m112967b("RewardCampaignsResourceManager", th.getMessage());
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public C16456c m114247a(CampaignEx campaignEx, int i3) {
        C16456c c16456cM112736a = campaignEx != null ? C16457d.m112733a().m112736a(campaignEx.getCurrentLocalRid(), "") : null;
        if (c16456cM112736a == null) {
            c16456cM112736a = new C16456c();
        }
        c16456cM112736a.m112684a(campaignEx);
        c16456cM112736a.m112697c(m114245a(campaignEx));
        c16456cM112736a.m112682a(i3);
        return c16456cM112736a;
    }

    /* JADX INFO: renamed from: a */
    public static C17046b m114250a() {
        return m.f125167a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m114252a(final int i3, final CampaignEx campaignEx, String str, String str2) {
        C16517o.m113146a(i3, str, str2, new C16517o.a() { // from class: com.mbridge.msdk.reward.adapter.b.2
            @Override // com.mbridge.msdk.foundation.tools.C16517o.a
            /* JADX INFO: renamed from: a */
            public final void mo113149a(String str3, DownloadError downloadError) {
                String message = "";
                if (downloadError != null) {
                    try {
                        if (downloadError.getException() != null) {
                            message = downloadError.getException().getMessage();
                        }
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            e3.printStackTrace();
                            return;
                        }
                        return;
                    }
                }
                C16390n c16390n = new C16390n();
                int i4 = i3;
                if (i4 == 0) {
                    c16390n.m112431e(1);
                    c16390n.m112422b(3);
                    c16390n.m112418a("m_download_end");
                } else if (i4 == 1) {
                    c16390n.m112431e(2);
                    c16390n.m112422b(3);
                    c16390n.m112418a("m_download_end");
                } else if (i4 == 2) {
                    c16390n.m112431e(3);
                    c16390n.m112422b(3);
                    c16390n.m112418a("m_download_end");
                    c16390n.m112428d(campaignEx.isMraid() ? C16390n.f123011a : C16390n.f123012b);
                    c16390n.m112452o("1");
                }
                C17046b.m114253a(c16390n, campaignEx);
                c16390n.m112436g(campaignEx.getRequestIdNotice());
                c16390n.m112438h(message);
                c16390n.m112419a("scenes", "1");
                c16390n.m112419a("url", str3);
                C16457d.m112733a().m112739a(c16390n, campaignEx);
            }

            @Override // com.mbridge.msdk.foundation.tools.C16517o.a
            /* JADX INFO: renamed from: a */
            public final void mo113150a(String str3, String str4, String str5, String str6, boolean z2) {
                if (z2) {
                    return;
                }
                try {
                    C16390n c16390n = new C16390n();
                    int i4 = i3;
                    if (i4 == 0) {
                        c16390n.m112431e(1);
                        c16390n.m112422b(1);
                        c16390n.m112418a("m_download_end");
                    } else if (i4 == 1) {
                        c16390n.m112431e(2);
                        c16390n.m112422b(1);
                        c16390n.m112418a("m_download_end");
                    } else if (i4 == 2) {
                        c16390n.m112431e(3);
                        c16390n.m112422b(1);
                        c16390n.m112418a("m_download_end");
                        c16390n.m112428d(campaignEx.isMraid() ? C16390n.f123011a : C16390n.f123012b);
                        c16390n.m112452o("1");
                    }
                    c16390n.m112436g(campaignEx.getRequestIdNotice());
                    c16390n.m112419a("url", str3);
                    c16390n.m112419a("scenes", "1");
                    C16457d.m112733a().m112739a(c16390n, campaignEx);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("RewardCampaignsResourceManager", e3.getMessage());
                    }
                }
            }
        }, campaignEx);
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114253a(C16390n c16390n, CampaignEx campaignEx) {
        try {
            C17519c c17519cM115785a = C17518b.m115780a().m115785a(C16315c.m112030m().m111997k(), campaignEx.getCampaignUnitId());
            if (c17519cM115785a != null) {
                c16390n.m112466v(c17519cM115785a.m115844l());
            }
            C17517a c17517aM115791b = C17518b.m115780a().m115791b();
            if (c17517aM115791b != null) {
                c16390n.m112464u(c17517aM115791b.m115768c());
            }
        } catch (Exception e3) {
            C16489af.m112967b("RewardCampaignsResourceManager", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114255a(C17046b c17046b, final Context context, final int i3, final CampaignEx campaignEx, final String str, final String str2, final String str3, final String str4) {
        C16416a.m112556e().execute(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.4
            @Override // java.lang.Runnable
            public final void run() {
                if (campaignEx == null || context == null) {
                    return;
                }
                try {
                    C16390n c16390n = new C16390n();
                    c16390n.m112418a("m_download_end");
                    Context context2 = context;
                    if (context2 != null) {
                        c16390n.m112417a(C16485ab.m112914m(context2.getApplicationContext()));
                    }
                    c16390n.m112422b(i3);
                    CampaignEx campaignEx2 = campaignEx;
                    if (campaignEx2 != null) {
                        c16390n.m112432e(campaignEx2.getId());
                        c16390n.m112434f(campaignEx.getRequestId());
                        c16390n.m112460s(campaignEx.getCurrentLocalRid());
                        c16390n.m112436g(campaignEx.getRequestIdNotice());
                    }
                    c16390n.m112419a("url", str);
                    c16390n.m112456q(str);
                    c16390n.m112438h(str2);
                    c16390n.m112426c(str3);
                    if (!TextUtils.isEmpty(str4)) {
                        c16390n.m112462t(str4);
                    }
                    c16390n.m112431e(1);
                    c16390n.m112419a("scenes", "1");
                    C16457d.m112733a().m112739a(c16390n, campaignEx);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114256a(C17046b c17046b, Context context, String str, String str2, String str3, CampaignEx campaignEx, String str4, i iVar, CopyOnWriteArrayList copyOnWriteArrayList) {
        if (TextUtils.isEmpty(str4) || campaignEx.isMraid()) {
            return;
        }
        C16456c c16456cM114247a = c17046b.m114247a(campaignEx, 3);
        if (str4.contains(".zip") && str4.contains(ResourceManager.KEY_MD5FILENAME)) {
            boolean zIsEmpty = TextUtils.isEmpty(H5DownLoadManager.getInstance().getH5ResAddress(str4));
            try {
                g gVar = new g(context, str, str2, str3, campaignEx, 497, c17046b.f125002a, iVar, copyOnWriteArrayList);
                gVar.m114280a(zIsEmpty);
                H5DownLoadManager.getInstance().downloadH5Res(c16456cM114247a, str4, gVar);
                return;
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                    return;
                }
                return;
            }
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(HTMLResourceManager.getInstance().getHtmlContentFromUrl(str4));
        try {
            d dVar = new d(497, str, str2, str3, campaignEx, iVar, c17046b.f125002a, copyOnWriteArrayList);
            dVar.m114270a(zIsEmpty2);
            H5DownLoadManager.getInstance().downloadH5Res(c16456cM114247a, str4, dVar);
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardCampaignsResourceManager", e4.getLocalizedMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static C16309b m114257b(int i3, MBridgeIds mBridgeIds, String str, Throwable th, CampaignEx campaignEx) {
        C16309b c16309b = new C16309b(i3);
        c16309b.m111947a(mBridgeIds);
        c16309b.m111950a(th);
        c16309b.m111949a(str);
        c16309b.m111946a(campaignEx);
        return c16309b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX INFO: renamed from: b */
    public static synchronized String m114258b(int i3) {
        if (i3 == 200) {
            return "video";
        }
        if (i3 == 201) {
            return "zip/html";
        }
        if (i3 != 203) {
            return i3 != 205 ? "unknown" : "tpl";
        }
        return C14244x8.f104551D;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m114261a(final Context context, final CampaignEx campaignEx, final String str, final String str2, final String str3, final i iVar) {
        try {
            this.f125002a.m114281a(context);
            if (campaignEx != null) {
                String cMPTEntryUrl = campaignEx.getCMPTEntryUrl();
                if (campaignEx.isDynamicView()) {
                    if (C16494ak.m113039a("dyview", cMPTEntryUrl)) {
                        m114252a(0, campaignEx, campaignEx.getMof_tplid() + "", cMPTEntryUrl);
                    }
                    ResDownloadCheckManager.getInstance().setZipDownloadDone(cMPTEntryUrl, true);
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 105;
                    Bundle bundle = new Bundle();
                    bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                    bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                    bundle.putString(CommonUrlParts.REQUEST_ID, str3);
                    bundle.putString("url", cMPTEntryUrl);
                    messageObtain.setData(bundle);
                    this.f125002a.sendMessage(messageObtain);
                    if (iVar != null) {
                        iVar.mo114285a(str, str2, str3, cMPTEntryUrl);
                    }
                    return;
                }
            }
            if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
                try {
                    C16456c c16456cM112736a = C16457d.m112733a().m112736a(campaignEx.getCurrentLocalRid(), "");
                    if (c16456cM112736a == null) {
                        c16456cM112736a = new C16456c();
                    }
                    C16456c c16456c = c16456cM112736a;
                    c16456c.m112684a(campaignEx);
                    c16456c.m112682a(1);
                    c16456c.m112697c(m114245a(campaignEx));
                    H5DownLoadManager.getInstance().downloadH5Res(c16456c, campaignEx.getCMPTEntryUrl(), new H5DownLoadManager.ZipDownloadListener() { // from class: com.mbridge.msdk.reward.adapter.b.3
                        /* JADX WARN: Code duplicated, block: B:28:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
                        public final void onFailed(String str4, String str5) {
                            Exception exc;
                            String str6;
                            String str7 = "RewardCampaignsResourceManager";
                            try {
                                ResDownloadCheckManager.getInstance().setZipDownloadDone(str5, false);
                                Message messageObtain2 = Message.obtain();
                                messageObtain2.what = InterfaceC13347c3.c.b.INSTANCE_AUCTION_SUCCESS;
                                Bundle bundle2 = new Bundle();
                                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                                bundle2.putString(MBridgeConstans.PLACEMENT_ID, str);
                                bundle2.putString(CommonUrlParts.REQUEST_ID, str3);
                                bundle2.putString("url", str5);
                                bundle2.putString(PglCryptUtils.KEY_MESSAGE, str4);
                                messageObtain2.setData(bundle2);
                                C17046b.this.f125002a.sendMessage(messageObtain2);
                                if (iVar != null) {
                                    try {
                                        iVar.mo114284a(str5, str3, C17046b.m114257b(880005, new MBridgeIds(str, str2, str3), "", null, null));
                                    } catch (Exception e3) {
                                        try {
                                            C16489af.m112967b("RewardCampaignsResourceManager", e3.getMessage());
                                        } catch (Exception e4) {
                                            exc = e4;
                                            str7 = "RewardCampaignsResourceManager";
                                            ResDownloadCheckManager.getInstance().setZipDownloadDone(str5, false);
                                            Message messageObtain3 = Message.obtain();
                                            messageObtain3.what = 105;
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                                            bundle3.putString(MBridgeConstans.PLACEMENT_ID, str);
                                            bundle3.putString(CommonUrlParts.REQUEST_ID, str3);
                                            bundle3.putString("url", str5);
                                            bundle3.putString(PglCryptUtils.KEY_MESSAGE, exc.getMessage());
                                            messageObtain3.setData(bundle3);
                                            C17046b.this.f125002a.sendMessage(messageObtain3);
                                            if (iVar != null) {
                                                try {
                                                    iVar.mo114284a(str5, str3, C17046b.m114257b(880005, new MBridgeIds(str, str2, str3), "", exc, null));
                                                } catch (Exception e5) {
                                                    str6 = str7;
                                                    C16489af.m112967b(str6, e5.getMessage());
                                                    C16489af.m112967b(str6, exc.getLocalizedMessage());
                                                }
                                            }
                                            str6 = str7;
                                            C16489af.m112967b(str6, exc.getLocalizedMessage());
                                        }
                                    }
                                }
                                try {
                                    C17046b.m114255a(C17046b.this, context, 3, campaignEx, str5, str4, str2, "");
                                } catch (Exception e6) {
                                    e = e6;
                                    exc = e;
                                    ResDownloadCheckManager.getInstance().setZipDownloadDone(str5, false);
                                    Message messageObtain4 = Message.obtain();
                                    messageObtain4.what = 105;
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                                    bundle4.putString(MBridgeConstans.PLACEMENT_ID, str);
                                    bundle4.putString(CommonUrlParts.REQUEST_ID, str3);
                                    bundle4.putString("url", str5);
                                    bundle4.putString(PglCryptUtils.KEY_MESSAGE, exc.getMessage());
                                    messageObtain4.setData(bundle4);
                                    C17046b.this.f125002a.sendMessage(messageObtain4);
                                    if (iVar != null) {
                                        iVar.mo114284a(str5, str3, C17046b.m114257b(880005, new MBridgeIds(str, str2, str3), "", exc, null));
                                    }
                                    str6 = str7;
                                    C16489af.m112967b(str6, exc.getLocalizedMessage());
                                }
                            } catch (Exception e7) {
                                e = e7;
                            }
                        }

                        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
                        public final void onSuccess(String str4, String str5, boolean z2) {
                            try {
                                C16489af.m112964a("RewardCampaignsResourceManager", "zip btl template download success");
                                ResDownloadCheckManager.getInstance().setZipDownloadDone(str4, true);
                                Message messageObtain2 = Message.obtain();
                                messageObtain2.what = 105;
                                Bundle bundle2 = new Bundle();
                                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                                bundle2.putString(MBridgeConstans.PLACEMENT_ID, str);
                                bundle2.putString(CommonUrlParts.REQUEST_ID, str3);
                                bundle2.putString("url", str4);
                                messageObtain2.setData(bundle2);
                                C17046b.this.f125002a.sendMessage(messageObtain2);
                                i iVar2 = iVar;
                                if (iVar2 != null) {
                                    iVar2.mo114285a(str, str2, str3, str4);
                                }
                                if (z2) {
                                    return;
                                }
                                C17046b.m114255a(C17046b.this, context, 1, campaignEx, str4, "", str2, str5);
                            } catch (Exception e3) {
                                ResDownloadCheckManager.getInstance().setZipDownloadDone(str4, false);
                                Message messageObtain3 = Message.obtain();
                                messageObtain3.what = InterfaceC13347c3.c.b.INSTANCE_AUCTION_SUCCESS;
                                Bundle bundle3 = new Bundle();
                                bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                                bundle3.putString(MBridgeConstans.PLACEMENT_ID, str);
                                bundle3.putString(CommonUrlParts.REQUEST_ID, str3);
                                bundle3.putString("url", str4);
                                messageObtain3.setData(bundle3);
                                C17046b.this.f125002a.sendMessage(messageObtain3);
                                if (iVar != null) {
                                    try {
                                        iVar.mo114284a(str4, str3, C17046b.m114257b(880005, new MBridgeIds(str, str2, str3), "", e3, null));
                                    } catch (Exception e4) {
                                        C16489af.m112967b("RewardCampaignsResourceManager", e4.getMessage());
                                    }
                                }
                                C17046b.m114255a(C17046b.this, context, 3, campaignEx, str4, e3.getLocalizedMessage(), str2, str5);
                                if (MBridgeConstans.DEBUG) {
                                    C16489af.m112967b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                                }
                            }
                        }
                    });
                } catch (Exception e3) {
                    C16489af.m112967b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m114262a(final Context context, boolean z2, int i3, boolean z3, final int i4, final String str, final String str2, final String str3, final CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, c cVar, final i iVar) {
        String str4 = str2 + "_" + str3;
        f125001b.put(str4, new a(z2, z3, i3, copyOnWriteArrayList.size(), str2, str3, i4, copyOnWriteArrayList));
        this.f125002a.m114282a(str, str2, str3, cVar);
        this.f125002a.m114281a(context);
        this.f125002a.m114283a(str4, copyOnWriteArrayList);
        this.f125002a.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.b.1
            /* JADX WARN: Code duplicated, block: B:110:0x02bd  */
            /* JADX WARN: Code duplicated, block: B:112:0x02c7  */
            /* JADX WARN: Code duplicated, block: B:139:0x035f  */
            /* JADX WARN: Code duplicated, block: B:142:0x0367  */
            /* JADX WARN: Code duplicated, block: B:147:0x0377  */
            /* JADX WARN: Code duplicated, block: B:169:0x0291 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:175:0x0203 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:189:0x025d A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:204:0x037f A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:208:0x0371 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:59:0x0168  */
            /* JADX WARN: Code duplicated, block: B:60:0x0172  */
            /* JADX WARN: Code duplicated, block: B:76:0x01cf A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:77:0x01d1  */
            /* JADX WARN: Code duplicated, block: B:78:0x01e4  */
            /* JADX WARN: Code duplicated, block: B:79:0x01e7 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:80:0x01e9  */
            /* JADX WARN: Code duplicated, block: B:81:0x01fd  */
            /* JADX WARN: Code duplicated, block: B:90:0x023b  */
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it;
                CharSequence charSequence;
                CampaignEx.C16376c c16376c;
                AnonymousClass1 anonymousClass1;
                String str5;
                String str6;
                boolean zIsDynamicView;
                boolean zM113084l;
                CampaignEx campaignEx;
                String iconUrl;
                String imageUrl;
                String strM112253c;
                CampaignEx campaignEx2;
                List<CampaignEx.C16376c.a> listM112250a;
                List<String> list;
                int i5;
                AnonymousClass1 anonymousClass2 = this;
                String str7 = "RewardCampaignsResourceManager";
                CopyOnWriteArrayList copyOnWriteArrayList2 = copyOnWriteArrayList;
                if (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.size() > 0) {
                    try {
                        ResDownloadCheckManager.getInstance().setCampaignList(copyOnWriteArrayList);
                        C17521b.getInstance().createUnitCache(context, str2, copyOnWriteArrayList, i4, new f(C17046b.this.f125002a, str, str2, str3));
                        C17521b.getInstance().load(str2);
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                        }
                    }
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    while (it2.hasNext()) {
                        CampaignEx campaignEx3 = (CampaignEx) it2.next();
                        if (campaignEx3 != null) {
                            try {
                                Message messageObtain = Message.obtain();
                                messageObtain.what = 106;
                                Bundle bundle = new Bundle();
                                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                                bundle.putString(CommonUrlParts.REQUEST_ID, str3);
                                messageObtain.setData(bundle);
                                C17046b.this.f125002a.sendMessage(messageObtain);
                            } catch (Exception unused) {
                            }
                            CampaignEx.C16376c rewardTemplateMode = campaignEx3.getRewardTemplateMode();
                            String str8 = "";
                            String str9 = "dyview";
                            if (rewardTemplateMode != null) {
                                String strM112255e = rewardTemplateMode.m112255e();
                                int iM112256f = rewardTemplateMode.m112256f();
                                if (campaignEx3.isDynamicView() && C16494ak.m113039a("dyview", strM112255e)) {
                                    C17046b.this.m114252a(1, campaignEx3, iM112256f + "", strM112255e);
                                } else if (!TextUtils.isEmpty(strM112255e) && !strM112255e.contains(CampaignEx.KEY_IS_CMPT_ENTRY)) {
                                    C16456c c16456cM114247a = C17046b.this.m114247a(campaignEx3, 2);
                                    if (strM112255e.contains(".zip")) {
                                        try {
                                            it = it2;
                                            try {
                                                try {
                                                    c16376c = rewardTemplateMode;
                                                    try {
                                                        str7 = str7;
                                                        campaignEx3 = campaignEx3;
                                                        str8 = "";
                                                        str9 = "dyview";
                                                        charSequence = ".zip";
                                                        try {
                                                            H5DownLoadManager.getInstance().downloadH5Res(c16456cM114247a, strM112255e, new g(context, str, str2, str3, campaignEx3, 859, C17046b.this.f125002a, iVar, copyOnWriteArrayList));
                                                            anonymousClass1 = this;
                                                            str5 = str7;
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            if (MBridgeConstans.DEBUG) {
                                                                str5 = str7;
                                                                C16489af.m112967b(str5, e.getLocalizedMessage());
                                                            } else {
                                                                str5 = str7;
                                                            }
                                                            anonymousClass1 = this;
                                                        }
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        charSequence = ".zip";
                                                        if (MBridgeConstans.DEBUG) {
                                                            str5 = str7;
                                                            C16489af.m112967b(str5, e.getLocalizedMessage());
                                                        } else {
                                                            str5 = str7;
                                                        }
                                                        anonymousClass1 = this;
                                                        str6 = campaignEx3.getendcard_url();
                                                        zIsDynamicView = campaignEx3.isDynamicView();
                                                        zM113084l = C16494ak.m113084l(str6);
                                                        if (TextUtils.isEmpty(str6)) {
                                                            campaignEx = campaignEx3;
                                                        } else {
                                                            if (!zIsDynamicView) {
                                                                C17046b.m114256a(C17046b.this, context, str, str2, str3, campaignEx3, str6, iVar, copyOnWriteArrayList);
                                                            } else if (zM113084l) {
                                                                C17046b.m114256a(C17046b.this, context, str, str2, str3, campaignEx3, str6, iVar, copyOnWriteArrayList);
                                                            } else if (C16494ak.m113039a(str9, str6)) {
                                                                try {
                                                                    i5 = Integer.parseInt(C16500aq.m113098a(str6, "ecid"));
                                                                } catch (Throwable th) {
                                                                    C16489af.m112967b(str5, th.getMessage());
                                                                    i5 = 404;
                                                                }
                                                                campaignEx = campaignEx3;
                                                                C17046b.this.m114252a(2, campaignEx, i5 + str8, str6);
                                                            }
                                                            campaignEx = campaignEx3;
                                                        }
                                                        if (!TextUtils.isEmpty(campaignEx.getEndScreenUrl())) {
                                                            H5DownLoadManager.getInstance().download(C17046b.this.m114247a(campaignEx, 6), campaignEx.getEndScreenUrl());
                                                        }
                                                        iconUrl = campaignEx.getIconUrl();
                                                        if (!TextUtils.isEmpty(iconUrl)) {
                                                            try {
                                                                C16404b.m112516a(context).m112518a(iconUrl, new e(C17046b.this.f125002a, 0, str, str2, str3, campaignEx));
                                                            } catch (Exception e6) {
                                                                if (MBridgeConstans.DEBUG) {
                                                                    C16489af.m112967b(str5, e6.getLocalizedMessage());
                                                                }
                                                            }
                                                        }
                                                        imageUrl = campaignEx.getImageUrl();
                                                        if (!TextUtils.isEmpty(imageUrl)) {
                                                            try {
                                                                C16404b.m112516a(context).m112518a(imageUrl, new e(C17046b.this.f125002a, 0, str, str2, str3, campaignEx));
                                                            } catch (Exception e7) {
                                                                if (MBridgeConstans.DEBUG) {
                                                                    C16489af.m112967b(str5, e7.getLocalizedMessage());
                                                                }
                                                            }
                                                        }
                                                        if (c16376c != null) {
                                                            strM112253c = c16376c.m112253c();
                                                            if (TextUtils.isEmpty(strM112253c)) {
                                                                campaignEx2 = campaignEx;
                                                            } else {
                                                                campaignEx2 = campaignEx;
                                                            }
                                                            listM112250a = c16376c.m112250a();
                                                            if (listM112250a != null) {
                                                                while (r2.hasNext()) {
                                                                    if (aVar == null) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        str7 = str5;
                                                        anonymousClass2 = anonymousClass1;
                                                        it2 = it;
                                                    }
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    c16376c = rewardTemplateMode;
                                                }
                                            } catch (Exception e9) {
                                                e = e9;
                                                str9 = "dyview";
                                                str8 = "";
                                                charSequence = ".zip";
                                                campaignEx3 = campaignEx3;
                                                c16376c = rewardTemplateMode;
                                                if (MBridgeConstans.DEBUG) {
                                                    str5 = str7;
                                                    C16489af.m112967b(str5, e.getLocalizedMessage());
                                                } else {
                                                    str5 = str7;
                                                }
                                                anonymousClass1 = this;
                                                str6 = campaignEx3.getendcard_url();
                                                zIsDynamicView = campaignEx3.isDynamicView();
                                                zM113084l = C16494ak.m113084l(str6);
                                                if (TextUtils.isEmpty(str6)) {
                                                    campaignEx = campaignEx3;
                                                } else {
                                                    if (!zIsDynamicView) {
                                                        C17046b.m114256a(C17046b.this, context, str, str2, str3, campaignEx3, str6, iVar, copyOnWriteArrayList);
                                                    } else if (zM113084l) {
                                                        C17046b.m114256a(C17046b.this, context, str, str2, str3, campaignEx3, str6, iVar, copyOnWriteArrayList);
                                                    } else if (C16494ak.m113039a(str9, str6)) {
                                                        i5 = Integer.parseInt(C16500aq.m113098a(str6, "ecid"));
                                                        campaignEx = campaignEx3;
                                                        C17046b.this.m114252a(2, campaignEx, i5 + str8, str6);
                                                    }
                                                    campaignEx = campaignEx3;
                                                }
                                                if (!TextUtils.isEmpty(campaignEx.getEndScreenUrl())) {
                                                    H5DownLoadManager.getInstance().download(C17046b.this.m114247a(campaignEx, 6), campaignEx.getEndScreenUrl());
                                                }
                                                iconUrl = campaignEx.getIconUrl();
                                                if (!TextUtils.isEmpty(iconUrl)) {
                                                    C16404b.m112516a(context).m112518a(iconUrl, new e(C17046b.this.f125002a, 0, str, str2, str3, campaignEx));
                                                }
                                                imageUrl = campaignEx.getImageUrl();
                                                if (!TextUtils.isEmpty(imageUrl)) {
                                                    C16404b.m112516a(context).m112518a(imageUrl, new e(C17046b.this.f125002a, 0, str, str2, str3, campaignEx));
                                                }
                                                if (c16376c != null) {
                                                    strM112253c = c16376c.m112253c();
                                                    if (TextUtils.isEmpty(strM112253c)) {
                                                        campaignEx2 = campaignEx;
                                                    } else {
                                                        campaignEx2 = campaignEx;
                                                    }
                                                    listM112250a = c16376c.m112250a();
                                                    if (listM112250a != null) {
                                                        while (r2.hasNext()) {
                                                            if (aVar == null) {
                                                            }
                                                        }
                                                    }
                                                }
                                                str7 = str5;
                                                anonymousClass2 = anonymousClass1;
                                                it2 = it;
                                            }
                                        } catch (Exception e10) {
                                            e = e10;
                                            it = it2;
                                        }
                                    } else {
                                        str5 = str7;
                                        it = it2;
                                        str9 = "dyview";
                                        str8 = "";
                                        charSequence = ".zip";
                                        campaignEx3 = campaignEx3;
                                        c16376c = rewardTemplateMode;
                                        C16489af.m112964a(str5, "开始下载 html 类型的 template");
                                        try {
                                            anonymousClass1 = this;
                                            try {
                                                H5DownLoadManager.getInstance().downloadH5Res(c16456cM114247a, strM112255e, new d(859, str, str2, str3, campaignEx3, iVar, C17046b.this.f125002a, copyOnWriteArrayList));
                                            } catch (Exception e11) {
                                                e = e11;
                                                if (MBridgeConstans.DEBUG) {
                                                    C16489af.m112967b(str5, e.getLocalizedMessage());
                                                }
                                            }
                                        } catch (Exception e12) {
                                            e = e12;
                                            anonymousClass1 = this;
                                        }
                                    }
                                }
                                it = it2;
                                str9 = "dyview";
                                str8 = "";
                                charSequence = ".zip";
                                campaignEx3 = campaignEx3;
                                c16376c = rewardTemplateMode;
                                anonymousClass1 = anonymousClass2;
                                str5 = str7;
                            } else {
                                it = it2;
                                str9 = "dyview";
                                str8 = "";
                                charSequence = ".zip";
                                campaignEx3 = campaignEx3;
                                c16376c = rewardTemplateMode;
                                anonymousClass1 = anonymousClass2;
                                str5 = str7;
                            }
                            str6 = campaignEx3.getendcard_url();
                            zIsDynamicView = campaignEx3.isDynamicView();
                            zM113084l = C16494ak.m113084l(str6);
                            if (TextUtils.isEmpty(str6)) {
                                campaignEx = campaignEx3;
                            } else {
                                if (!zIsDynamicView) {
                                    C17046b.m114256a(C17046b.this, context, str, str2, str3, campaignEx3, str6, iVar, copyOnWriteArrayList);
                                } else if (zM113084l) {
                                    C17046b.m114256a(C17046b.this, context, str, str2, str3, campaignEx3, str6, iVar, copyOnWriteArrayList);
                                } else if (C16494ak.m113039a(str9, str6)) {
                                    i5 = Integer.parseInt(C16500aq.m113098a(str6, "ecid"));
                                    campaignEx = campaignEx3;
                                    C17046b.this.m114252a(2, campaignEx, i5 + str8, str6);
                                }
                                campaignEx = campaignEx3;
                            }
                            if (!TextUtils.isEmpty(campaignEx.getEndScreenUrl()) && !campaignEx.isDynamicView()) {
                                H5DownLoadManager.getInstance().download(C17046b.this.m114247a(campaignEx, 6), campaignEx.getEndScreenUrl());
                            }
                            iconUrl = campaignEx.getIconUrl();
                            if (!TextUtils.isEmpty(iconUrl)) {
                                C16404b.m112516a(context).m112518a(iconUrl, new e(C17046b.this.f125002a, 0, str, str2, str3, campaignEx));
                            }
                            imageUrl = campaignEx.getImageUrl();
                            if (!TextUtils.isEmpty(imageUrl)) {
                                C16404b.m112516a(context).m112518a(imageUrl, new e(C17046b.this.f125002a, 0, str, str2, str3, campaignEx));
                            }
                            if (c16376c != null) {
                                strM112253c = c16376c.m112253c();
                                if (TextUtils.isEmpty(strM112253c) || campaignEx.isDynamicView()) {
                                    campaignEx2 = campaignEx;
                                } else {
                                    int i6 = campaignEx.getAabEntity() != null ? campaignEx.getAabEntity().h3c : 0;
                                    C16456c c16456c = new C16456c(true);
                                    c16456c.m112697c(i6);
                                    if (strM112253c.contains(charSequence)) {
                                        C16489af.m112964a(str5, "开始下载 zip 类型的 pause");
                                        try {
                                            campaignEx2 = campaignEx;
                                            try {
                                                H5DownLoadManager.getInstance().downloadH5Res(c16456c, strM112253c, new g(context, str, str2, str3, campaignEx, 313, C17046b.this.f125002a, iVar, copyOnWriteArrayList));
                                            } catch (Exception e13) {
                                                e = e13;
                                                if (MBridgeConstans.DEBUG) {
                                                    C16489af.m112967b(str5, e.getLocalizedMessage());
                                                }
                                            }
                                        } catch (Exception e14) {
                                            e = e14;
                                            campaignEx2 = campaignEx;
                                        }
                                    } else {
                                        campaignEx2 = campaignEx;
                                        try {
                                            H5DownLoadManager.getInstance().downloadH5Res(c16456c, strM112253c, new d(313, str, str2, str3, campaignEx2, iVar, C17046b.this.f125002a, copyOnWriteArrayList));
                                        } catch (Exception e15) {
                                            if (MBridgeConstans.DEBUG) {
                                                C16489af.m112967b(str5, e15.getLocalizedMessage());
                                            }
                                        }
                                    }
                                }
                                listM112250a = c16376c.m112250a();
                                if (listM112250a != null && listM112250a.size() > 0) {
                                    for (CampaignEx.C16376c.a aVar : listM112250a) {
                                        if (aVar == null && (list = aVar.f122913a) != null && list.size() > 0) {
                                            for (String str10 : aVar.f122913a) {
                                                if (!TextUtils.isEmpty(str10)) {
                                                    try {
                                                        C16404b.m112516a(context).m112518a(str10, new e(C17046b.this.f125002a, 1, str, str2, str3, campaignEx2));
                                                    } catch (Exception e16) {
                                                        if (MBridgeConstans.DEBUG) {
                                                            C16489af.m112967b(str5, e16.getLocalizedMessage());
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            str7 = str5;
                            anonymousClass2 = anonymousClass1;
                            it2 = it;
                        }
                    }
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01c4 A[Catch: all -> 0x003c, TryCatch #9 {, blocks: (B:4:0x000b, B:5:0x0023, B:8:0x002b, B:16:0x0047, B:26:0x008c, B:29:0x0092, B:31:0x0098, B:34:0x00a7, B:36:0x00dd, B:38:0x00f3, B:65:0x01c0, B:67:0x01c4, B:69:0x01cf, B:33:0x00a1, B:48:0x0118, B:50:0x0128, B:52:0x013a, B:62:0x0176), top: B:84:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01cf A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #9 {, blocks: (B:4:0x000b, B:5:0x0023, B:8:0x002b, B:16:0x0047, B:26:0x008c, B:29:0x0092, B:31:0x0098, B:34:0x00a7, B:36:0x00dd, B:38:0x00f3, B:65:0x01c0, B:67:0x01c4, B:69:0x01cf, B:33:0x00a1, B:48:0x0118, B:50:0x0128, B:52:0x013a, B:62:0x0176), top: B:84:0x000b }] */
    /* JADX INFO: renamed from: a */
    public final synchronized void m114263a(boolean z2, Handler handler, boolean z3, boolean z4, WindVaneWebView windVaneWebView, String str, int i3, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str2, String str3, String str4, String str5, String str6, C17519c c17519c, j jVar) {
        String str7;
        C17509a.a aVar;
        String str8;
        String str9;
        String str10 = str5;
        synchronized (this) {
            String str11 = str4 + "_" + str;
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                if (C16494ak.m113077i(str)) {
                    if (jVar != null) {
                        jVar.mo114287a(str11, str3, str4, str5, str, null);
                    }
                    return;
                }
                C16458e c16458e = new C16458e();
                c16458e.m112758a("type", 2);
                C16457d.m112733a().m112742a("2000154", campaignEx, c16458e);
                C17509a.a aVar2 = new C17509a.a();
                try {
                    try {
                        try {
                            try {
                                try {
                                    WindVaneWebView windVaneWebView2 = new WindVaneWebView(C16315c.m112030m().m111984c());
                                    if (campaignEx != null) {
                                        try {
                                            windVaneWebView2.setLocalRequestId(campaignEx.getCurrentLocalRid());
                                        } catch (Exception unused) {
                                            aVar = aVar2;
                                            str8 = str4;
                                            str9 = str;
                                            if (jVar != null) {
                                                aVar.m115718a(true);
                                                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(str8 + "_" + str10 + "_" + str9, true);
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(str8);
                                                sb.append("_");
                                                sb.append(str9);
                                                jVar.mo114287a(sb.toString(), str3, str4, str5, str, aVar);
                                            }
                                            return;
                                        } catch (Throwable unused2) {
                                            if (jVar != null) {
                                                aVar2.m115718a(true);
                                                ResDownloadCheckManager resDownloadCheckManager = ResDownloadCheckManager.getInstance();
                                                StringBuilder sb2 = new StringBuilder();
                                                str7 = str4;
                                                try {
                                                    sb2.append(str7);
                                                    sb2.append("_");
                                                    sb2.append(str10);
                                                    sb2.append("_");
                                                    sb2.append(str);
                                                    resDownloadCheckManager.setTemplatePreLoadDone(sb2.toString(), true);
                                                    jVar.mo114287a(str7 + "_" + str, str3, str4, str5, str, aVar2);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    if (MBridgeConstans.DEBUG) {
                                                        C16489af.m112967b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                                                    }
                                                    if (jVar != null) {
                                                        jVar.mo114286a(str11, str5, str, null, m114257b(880009, new MBridgeIds(str3, str7, str10), "", e, campaignEx));
                                                    }
                                                }
                                            }
                                            return;
                                        }
                                    }
                                    windVaneWebView2.setTempTypeForMetrics(2);
                                    try {
                                        aVar2.m115716a(windVaneWebView2);
                                        C17397k c17397k = (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) ? new C17397k(null, campaignEx) : new C17397k(null, campaignEx, copyOnWriteArrayList);
                                        c17397k.mo115515a(i3);
                                        c17397k.mo115523a(str4);
                                        c17397k.mo115522a(c17519c);
                                        c17397k.m115589d(z2);
                                        try {
                                            windVaneWebView2.setWebViewListener(new k(handler, null, z3, z4, str5, jVar, windVaneWebView, str, str3, str4, aVar2, campaignEx, copyOnWriteArrayList, jCurrentTimeMillis));
                                            windVaneWebView2.setObject(c17397k);
                                            windVaneWebView2.loadUrl(str2);
                                            windVaneWebView2.setRid(str5);
                                        } catch (Exception e4) {
                                            e = e4;
                                            str10 = str5;
                                            str7 = str4;
                                            if (MBridgeConstans.DEBUG) {
                                                C16489af.m112967b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                                            }
                                            if (jVar != null) {
                                                jVar.mo114286a(str11, str5, str, null, m114257b(880009, new MBridgeIds(str3, str7, str10), "", e, campaignEx));
                                            }
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        str10 = str10;
                                    }
                                } catch (Exception unused3) {
                                    aVar = aVar2;
                                    str9 = str;
                                    str8 = str4;
                                }
                            } catch (Exception unused4) {
                                aVar = aVar2;
                                str8 = str4;
                                str9 = str;
                            }
                        } catch (Throwable unused5) {
                        }
                    } catch (Exception e6) {
                        e = e6;
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                        }
                        if (jVar != null) {
                            jVar.mo114286a(str11, str5, str, null, m114257b(880009, new MBridgeIds(str3, str7, str10), "", e, campaignEx));
                        }
                    }
                } catch (Exception e7) {
                    e = e7;
                }
            } catch (Exception e8) {
                e = e8;
                str10 = str10;
                str7 = str4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x01db A[Catch: all -> 0x0046, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x000d, B:7:0x0033, B:13:0x004b, B:15:0x007e, B:18:0x008b, B:20:0x00a6, B:22:0x00ac, B:24:0x00b6, B:27:0x00bd, B:29:0x00c3, B:30:0x00cd, B:32:0x00d3, B:34:0x00e7, B:36:0x00f5, B:38:0x00fe, B:39:0x0102, B:42:0x0113, B:44:0x0161, B:46:0x0175, B:48:0x0195, B:57:0x01db, B:58:0x01fd, B:60:0x0201, B:41:0x010c), top: B:67:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0201 A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x000d, B:7:0x0033, B:13:0x004b, B:15:0x007e, B:18:0x008b, B:20:0x00a6, B:22:0x00ac, B:24:0x00b6, B:27:0x00bd, B:29:0x00c3, B:30:0x00cd, B:32:0x00d3, B:34:0x00e7, B:36:0x00f5, B:38:0x00fe, B:39:0x0102, B:42:0x0113, B:44:0x0161, B:46:0x0175, B:48:0x0195, B:57:0x01db, B:58:0x01fd, B:60:0x0201, B:41:0x010c), top: B:67:0x000d }] */
    /* JADX INFO: renamed from: a */
    public final synchronized void m114264a(boolean z2, Handler handler, boolean z3, boolean z4, String str, String str2, String str3, String str4, String str5, int i3, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str6, String str7, C17519c c17519c, j jVar, boolean z5) {
        String str8;
        String str9;
        C17397k c17397k;
        this.f125003c = z5;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str10 = str4 + "_" + str5;
        this.f125003c = z5;
        if (C16494ak.m113077i(str5)) {
            if (jVar != null) {
                jVar.mo114287a(str10, str3, str4, str, str5, null);
            }
            return;
        }
        try {
            C16489af.m112964a("RewardCampaignsResourceManager", "开始预加载大模板资源");
            C16458e c16458e = new C16458e();
            c16458e.m112758a("type", 1);
            C16457d.m112733a().m112742a("2000154", campaignEx, c16458e);
            C17509a.a aVar = new C17509a.a();
            WindVaneWebView windVaneWebView = new WindVaneWebView(C16315c.m112030m().m111984c());
            if (campaignEx != null) {
                windVaneWebView.setLocalRequestId(campaignEx.getCurrentLocalRid());
            }
            windVaneWebView.setTempTypeForMetrics(1);
            aVar.m115716a(windVaneWebView);
            String strM114898a = C17200d.m114947c().m114898a();
            String strM114898a2 = C17200d.m114947c().m114898a();
            aVar.m115717a(strM114898a2);
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
                c17397k = new C17397k(null, campaignEx);
            } else {
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM115947a = C17521b.getInstance().m115947a(str4);
                if (copyOnWriteArrayListM115947a != null && copyOnWriteArrayListM115947a.size() > 0) {
                    for (int i4 = 0; i4 < copyOnWriteArrayList.size(); i4++) {
                        CampaignEx campaignEx2 = copyOnWriteArrayList.get(i4);
                        for (CampaignEx campaignEx3 : copyOnWriteArrayListM115947a) {
                            if (campaignEx3.getId().equals(campaignEx2.getId()) && campaignEx3.getRequestId().equals(campaignEx2.getRequestId())) {
                                campaignEx2.setReady(true);
                                copyOnWriteArrayList.set(i4, campaignEx2);
                            }
                        }
                    }
                }
                c17397k = new C17397k(null, campaignEx, copyOnWriteArrayList);
            }
            C17397k c17397k2 = c17397k;
            c17397k2.mo115515a(i3);
            c17397k2.mo115523a(str7);
            c17397k2.m115586c(strM114898a2);
            c17397k2.m115588d(strM114898a);
            c17397k2.m115587c(true);
            c17397k2.mo115522a(c17519c);
            c17397k2.m115589d(z2);
            try {
                windVaneWebView.setWebViewListener(new b(z2, handler, null, z3, z4, i3, str5, str3, str4, str, aVar, campaignEx, copyOnWriteArrayList, c17519c, jVar, z5, jCurrentTimeMillis));
                windVaneWebView.setObject(c17397k2);
                windVaneWebView.loadUrl(str6);
                str9 = str;
                try {
                    windVaneWebView.setRid(str9);
                    MBridgeBTRootLayout mBridgeBTRootLayout = new MBridgeBTRootLayout(C16315c.m112030m().m111984c());
                    mBridgeBTRootLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    mBridgeBTRootLayout.setInstanceId(strM114898a);
                    str8 = str4;
                    try {
                        mBridgeBTRootLayout.setUnitId(str8);
                        MBridgeBTLayout mBridgeBTLayout = new MBridgeBTLayout(C16315c.m112030m().m111984c());
                        mBridgeBTLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                        mBridgeBTLayout.setInstanceId(strM114898a2);
                        mBridgeBTLayout.setUnitId(str8);
                        mBridgeBTLayout.setWebView(windVaneWebView);
                        AbstractMap abstractMapM114909b = C17200d.m114947c().m114909b(str8, str9);
                        abstractMapM114909b.put(strM114898a2, mBridgeBTLayout);
                        abstractMapM114909b.put(strM114898a, mBridgeBTRootLayout);
                        mBridgeBTRootLayout.addView(mBridgeBTLayout, new FrameLayout.LayoutParams(-1, -1));
                    } catch (Exception e3) {
                        e = e3;
                        if (jVar != null) {
                            jVar.mo114286a(str10, str, str5, null, m114257b(880008, new MBridgeIds(str3, str8, str9), "", e, campaignEx));
                        }
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    str8 = str4;
                    if (jVar != null) {
                        jVar.mo114286a(str10, str, str5, null, m114257b(880008, new MBridgeIds(str3, str8, str9), "", e, campaignEx));
                    }
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                    }
                }
            } catch (Exception e5) {
                e = e5;
                str9 = str;
            }
        } catch (Exception e6) {
            e = e6;
            str8 = str4;
            str9 = str;
        }
    }
}
