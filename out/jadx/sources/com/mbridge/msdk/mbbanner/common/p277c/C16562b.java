package com.mbridge.msdk.mbbanner.common.p277c;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16332j;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.C16402c;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.same.report.p270d.p271a.InterfaceC16454a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16499ap;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.mbbanner.common.p275a.C16552a;
import com.mbridge.msdk.mbbanner.common.p275a.C16553b;
import com.mbridge.msdk.mbbanner.common.p275a.C16554c;
import com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16557b;
import com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16559d;
import com.mbridge.msdk.mbbanner.common.p278d.C16571a;
import com.mbridge.msdk.mbbanner.common.p279e.C16572a;
import com.mbridge.msdk.mbbanner.common.p280f.AbstractC16573a;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbanner.common.util.C16574a;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.out.MBridgeIds;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.c.b */
/* JADX INFO: loaded from: classes9.dex */
public class C16562b {

    /* JADX INFO: renamed from: a */
    private static final String f123848a = "b";

    /* JADX INFO: renamed from: b */
    private Context f123849b;

    /* JADX INFO: renamed from: d */
    private C16553b f123851d;

    /* JADX INFO: renamed from: e */
    private C16574a f123852e;

    /* JADX INFO: renamed from: f */
    private InterfaceC16557b f123853f;

    /* JADX INFO: renamed from: g */
    private InterfaceC16559d f123854g;

    /* JADX INFO: renamed from: c */
    private int f123850c = 0;

    /* JADX INFO: renamed from: h */
    private volatile boolean f123855h = false;

    /* JADX INFO: renamed from: i */
    private Timer f123856i = new Timer();

    /* JADX INFO: renamed from: j */
    private volatile List<String> f123857j = new ArrayList();

    /* JADX INFO: renamed from: k */
    private volatile boolean f123858k = false;

    /* JADX INFO: renamed from: l */
    private volatile boolean f123859l = false;

    /* JADX INFO: renamed from: m */
    private volatile boolean f123860m = false;

    /* JADX INFO: renamed from: n */
    private String f123861n = "";

    /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.c.b$a */
    /* JADX INFO: loaded from: classes10.dex */
    private static class a implements InterfaceC16405c {

        /* JADX INFO: renamed from: a */
        private C16562b f123874a;

        /* JADX INFO: renamed from: b */
        private String f123875b;

        /* JADX INFO: renamed from: c */
        private CampaignEx f123876c;

        public a(C16562b c16562b, String str, CampaignEx campaignEx) {
            this.f123874a = c16562b;
            this.f123875b = str;
            this.f123876c = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
        public final void onFailedLoad(String str, String str2) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112969c(C16562b.f123848a, "DownloadImageListener campaign image fail");
            }
            C16562b c16562b = this.f123874a;
            if (c16562b != null) {
                c16562b.m113322a(this.f123875b, 1, str2, false, this.f123876c);
            }
            try {
                C16456c c16456cM113400a = C16571a.m113400a(this.f123875b, this.f123876c.getCurrentLocalRid());
                c16456cM113400a.m112684a(this.f123876c);
                c16456cM113400a.m112682a(10);
                C16458e c16458e = new C16458e();
                c16456cM113400a.m112682a(10);
                c16458e.m112758a("resource_type", 10);
                c16458e.m112758a("result", 3);
                c16458e.m112758a("url", str2);
                C16571a.m113402a("m_download_end", c16456cM113400a, c16458e);
            } catch (Throwable th) {
                C16489af.m112967b(C16562b.f123848a, th.getMessage());
            }
        }

        @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
        public final void onSuccessLoad(Bitmap bitmap, String str) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112969c(C16562b.f123848a, "DownloadImageListener campaign image success");
            }
            C16562b c16562b = this.f123874a;
            if (c16562b != null) {
                c16562b.m113322a(this.f123875b, 1, str, true, this.f123876c);
            }
            try {
                C16456c c16456cM113400a = C16571a.m113400a(this.f123875b, this.f123876c.getCurrentLocalRid());
                c16456cM113400a.m112684a(this.f123876c);
                c16456cM113400a.m112682a(10);
                c16456cM113400a.m112682a(10);
                C16458e c16458e = new C16458e();
                c16458e.m112758a("resource_type", 10);
                c16458e.m112758a("result", 1);
                c16458e.m112758a("url", str);
                C16571a.m113402a("m_download_end", c16456cM113400a, c16458e);
            } catch (Throwable th) {
                C16489af.m112967b(C16562b.f123848a, th.getMessage());
            }
        }
    }

    public C16562b(Context context, C16553b c16553b, InterfaceC16557b interfaceC16557b, C16574a c16574a) {
        this.f123849b = context.getApplicationContext();
        this.f123851d = c16553b;
        this.f123853f = interfaceC16557b;
        this.f123852e = c16574a;
    }

    /* JADX INFO: renamed from: a */
    private int m113309a(String str) {
        try {
            int iM113286b = this.f123851d.m113286b();
            if (iM113286b > this.f123851d.m113288c()) {
                return 0;
            }
            return iM113286b;
        } catch (Exception e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0098  */
    /* JADX INFO: renamed from: a */
    private String m113311a(String str, String str2, CampaignEx campaignEx) throws Throwable {
        File file;
        Throwable th;
        String absolutePath = "";
        if (!TextUtils.isEmpty(str2)) {
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    try {
                        String strM112503a = C16401e.m112503a(EnumC16399c.MBRIDGE_700_HTML);
                        String md5 = SameMD5.getMD5(C16500aq.m113099b(str2));
                        if (TextUtils.isEmpty(md5)) {
                            md5 = String.valueOf(System.currentTimeMillis());
                        }
                        File file2 = new File(strM112503a, md5.concat(".html"));
                        Uri.parse(str2).getPath();
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                        try {
                            fileOutputStream2.write(str2.getBytes());
                            fileOutputStream2.flush();
                            absolutePath = file2.getAbsolutePath();
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            e = e3;
                            fileOutputStream = fileOutputStream2;
                            C16489af.m112967b(f123848a, e.getMessage());
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            } else {
                                file = new File(absolutePath);
                                if (!file.exists()) {
                                    m113322a(str, 2, str2, false, campaignEx);
                                } else {
                                    m113322a(str, 2, str2, false, campaignEx);
                                }
                            }
                            return absolutePath;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream == null) {
                                throw th;
                            }
                            try {
                                fileOutputStream.close();
                                throw th;
                            } catch (Exception e4) {
                                C16489af.m112967b(f123848a, e4.getMessage());
                                throw th;
                            }
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e6) {
                C16489af.m112967b(f123848a, e6.getMessage());
            }
            file = new File(absolutePath);
            if (!file.exists() && file.isFile() && file.canRead()) {
                m113322a(str, 2, str2, true, campaignEx);
            } else {
                m113322a(str, 2, str2, false, campaignEx);
            }
        }
        return absolutePath;
    }

    /* JADX INFO: renamed from: a */
    private List<CampaignEx> m113312a(final String str, CampaignUnit campaignUnit) {
        ArrayList arrayList = new ArrayList();
        if (campaignUnit != null) {
            try {
                if (campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
                    ArrayList<CampaignEx> ads = campaignUnit.getAds();
                    C16489af.m112969c(f123848a, "getNeedShowList 总共返回的campaign有：" + ads.size());
                    for (int i3 = 0; i3 < ads.size(); i3++) {
                        final CampaignEx campaignEx = ads.get(i3);
                        if (campaignEx != null && campaignEx.getOfferType() != 99 && (!TextUtils.isEmpty(campaignEx.getBannerUrl()) || !TextUtils.isEmpty(campaignEx.getBannerHtml()) || !TextUtils.isEmpty(campaignEx.getImageUrl()))) {
                            if (C16494ak.m113057c(campaignEx)) {
                                campaignEx.setRtinsType(C16494ak.m113056c(this.f123849b, campaignEx.getPackageName()) ? 1 : 2);
                            }
                            if (C16402c.m112512a(this.f123849b, campaignEx)) {
                                arrayList.add(campaignEx);
                            } else {
                                C16494ak.m113037a(str, campaignEx, C16393a.f123100x);
                                this.f123861n = "APP ALREADY INSTALLED";
                            }
                            final Context context = this.f123849b;
                            try {
                                final InterfaceC16454a interfaceC16454a = null;
                                C16402c.m112511a(campaignEx, context, null, new C16402c.a() { // from class: com.mbridge.msdk.mbbanner.common.c.b.3
                                    @Override // com.mbridge.msdk.foundation.same.C16402c.a
                                    /* JADX INFO: renamed from: a */
                                    public final void mo112514a(String str2, C16456c c16456c) {
                                        if (TextUtils.isEmpty(str2)) {
                                            return;
                                        }
                                        C16458e c16458e = new C16458e();
                                        c16458e.m112758a(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                                        c16456c.m112686a(str2, c16458e);
                                        try {
                                            C16457d.m112733a().m112744a(str2, c16456c, campaignEx, context, interfaceC16454a);
                                        } catch (Exception e3) {
                                            C16489af.m112967b("BannerReport", e3.getMessage());
                                        }
                                    }
                                });
                            } catch (Exception e3) {
                                C16489af.m112967b(f123848a, e3.getMessage());
                            }
                        }
                    }
                    C16489af.m112969c(f123848a, "getNeedShowList 返回有以下带有视频素材的campaign：" + arrayList.size());
                }
            } catch (Exception e4) {
                C16489af.m112967b(f123848a, e4.getMessage());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m113313a(C16562b c16562b, final String str, String str2, final CampaignUnit campaignUnit) throws Throwable {
        CampaignEx campaignEx;
        if (campaignUnit == null) {
            C16309b c16309b = new C16309b(880003);
            MBridgeIds mBridgeIds = new MBridgeIds();
            mBridgeIds.setUnitId(str);
            c16309b.m111947a(mBridgeIds);
            c16309b.m111953b(str2);
            c16562b.f123852e.m113406a(c16562b.f123853f, c16309b);
            c16562b.f123854g.mo113298a(str);
            return;
        }
        List<CampaignEx> listM113312a = c16562b.m113312a(str, campaignUnit);
        new Thread(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.c.b.4
            @Override // java.lang.Runnable
            public final void run() {
                C16489af.m112969c(C16562b.f123848a, "在单独子线程保存数据库 开始");
                C16332j.m112201a(C16329g.m112189a(C16562b.this.f123849b)).m112203a();
                CampaignUnit campaignUnit2 = campaignUnit;
                if (campaignUnit2 != null && campaignUnit2.getAds() != null && campaignUnit.getAds().size() > 0) {
                    BannerUtils.uisList(C16562b.this.f123849b, campaignUnit.getAds());
                }
                C16489af.m112969c(C16562b.f123848a, "在单独子线程保存数据库 完成");
            }
        }).start();
        int i3 = 0;
        if (listM113312a == null || listM113312a.size() == 0) {
            C16489af.m112969c(f123848a, "tryDownloadOnLoadSuccess 返回的campaign 没有符合下载规则的");
            C16309b c16309b2 = c16562b.f123861n.contains("INSTALLED") ? new C16309b(880021, "APP ALREADY INSTALLED") : new C16309b(880003);
            MBridgeIds mBridgeIds2 = new MBridgeIds();
            mBridgeIds2.setUnitId(str);
            c16309b2.m111947a(mBridgeIds2);
            c16309b2.m111953b(str2);
            if (campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0 && (campaignEx = campaignUnit.getAds().get(0)) != null) {
                c16309b2.m111946a(campaignEx);
            }
            c16562b.f123852e.m113406a(c16562b.f123853f, c16309b2);
            c16562b.f123854g.mo113298a(str);
            return;
        }
        String str3 = f123848a;
        C16489af.m112969c(str3, "在子线程处理业务逻辑 开始");
        final CampaignEx campaignEx2 = listM113312a.get(0);
        c16562b.f123856i.schedule(new TimerTask() { // from class: com.mbridge.msdk.mbbanner.common.c.b.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                if (C16562b.this.f123855h) {
                    return;
                }
                C16562b.this.f123855h = true;
                C16562b.this.m113322a(str, -1, "", false, campaignEx2);
            }
        }, MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
        c16562b.f123851d.m113285a(campaignUnit.getSessionId());
        int size = c16562b.f123850c;
        try {
            if (listM113312a.size() > 0) {
                size += listM113312a.size();
            }
            if (size > c16562b.f123851d.m113288c()) {
                C16489af.m112969c(str3, "saveNextOffset 重置offset为0");
                size = 0;
            }
            C16489af.m112969c(str3, "saveNextOffset 算出 下次的offset是:" + size);
            if (C16499ap.m113096b(str)) {
                c16562b.f123851d.m113284a(size);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        String strTrim = campaignEx2.getBannerUrl().trim();
        if (TextUtils.isEmpty(strTrim)) {
            String strTrim2 = campaignEx2.getBannerHtml().trim();
            if (TextUtils.isEmpty(strTrim2)) {
                c16562b.f123859l = true;
                c16562b.f123858k = true;
            } else {
                String strM113311a = c16562b.m113311a(str, strTrim2, campaignEx2);
                if (listM113312a.size() > 0) {
                    while (i3 < listM113312a.size()) {
                        listM113312a.get(i3).setBannerHtml(strM113311a);
                        listM113312a.get(i3).setHasMBTplMark(strTrim2.contains("<MBTPLMARK>"));
                        i3++;
                    }
                }
            }
        } else {
            if (!TextUtils.isEmpty(strTrim)) {
                c16562b.m113322a(str, 3, strTrim, true, campaignEx2);
            }
            if (listM113312a.size() > 0) {
                while (i3 < listM113312a.size()) {
                    listM113312a.get(i3).setBannerUrl(campaignEx2.getBannerUrl());
                    listM113312a.get(i3).setHasMBTplMark(true);
                    i3++;
                }
            }
        }
        c16562b.m113315a(str, listM113312a);
    }

    /* JADX INFO: renamed from: a */
    private void m113314a(String str, int i3) {
        if (this.f123860m) {
            return;
        }
        if ((this.f123858k || this.f123859l) && this.f123857j.size() == 0) {
            C16489af.m112969c(f123848a, "在子线程处理业务逻辑 完成");
            this.f123855h = true;
            this.f123860m = true;
            this.f123856i.cancel();
            this.f123852e.m113408a(this.f123853f, str, i3);
            this.f123854g.mo113298a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m113315a(String str, List<CampaignEx> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (CampaignEx campaignEx : list) {
            if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
                this.f123857j.add(campaignEx.getImageUrl());
                C16404b.m112516a(this.f123849b).m112518a(campaignEx.getImageUrl(), new a(this, str, campaignEx));
                C16456c c16456cM113400a = C16571a.m113400a(str, campaignEx.getCurrentLocalRid());
                c16456cM113400a.m112684a(campaignEx);
                c16456cM113400a.m112682a(10);
                C16458e c16458e = new C16458e();
                c16458e.m112758a("resource_type", 10);
                C16571a.m113402a("m_download_start", c16456cM113400a, c16458e);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113322a(String str, int i3, String str2, boolean z2, CampaignEx campaignEx) {
        if (z2) {
            if (i3 == 1) {
                C16489af.m112969c(f123848a, "downloadResource--> Success Image");
                synchronized (this) {
                    try {
                        this.f123857j.remove(str2);
                        if (this.f123857j.size() == 0) {
                            m113314a(str, i3);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            if (i3 == 2) {
                C16489af.m112969c(f123848a, "downloadResource--> Success banner_html");
                this.f123859l = true;
                m113314a(str, i3);
                return;
            } else {
                if (i3 == 3) {
                    C16489af.m112969c(f123848a, "downloadResource--> Success banner_url");
                    this.f123858k = true;
                    m113314a(str, i3);
                    return;
                }
                return;
            }
        }
        if (i3 == -1) {
            C16489af.m112967b(f123848a, " unitId =" + str + " --> time out!");
        }
        this.f123856i.cancel();
        String str3 = f123848a;
        C16489af.m112969c(str3, "在子线程处理业务逻辑 完成");
        C16489af.m112969c(str3, "downloadResource--> Fail");
        this.f123855h = true;
        C16309b c16309b = new C16309b(880027);
        MBridgeIds mBridgeIds = new MBridgeIds();
        mBridgeIds.setUnitId(str);
        c16309b.m111947a(mBridgeIds);
        c16309b.m111953b(this.f123851d.m113289d());
        c16309b.m111946a(campaignEx);
        this.f123852e.m113410b(this.f123853f, c16309b);
        this.f123854g.mo113298a(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m113323a(String str, String str2, final C16552a c16552a, InterfaceC16559d interfaceC16559d) {
        boolean z2;
        try {
            C16489af.m112969c(f123848a, "requestCampaign--> started");
            this.f123854g = interfaceC16559d;
            AbstractC16573a abstractC16573a = new AbstractC16573a() { // from class: com.mbridge.msdk.mbbanner.common.c.b.2
                @Override // com.mbridge.msdk.mbbanner.common.p280f.AbstractC16573a
                /* JADX INFO: renamed from: a */
                public final void mo113324a(int i3, String str3) {
                    C16489af.m112969c(C16562b.f123848a, "requestCampaign--> Fail errorCode:" + i3 + " msg:" + str3);
                    C16309b c16309b = new C16309b(880003);
                    c16309b.m111949a(i3 + "#" + str3);
                    c16309b.m111947a(new MBridgeIds(this.placementId, this.unitId));
                    c16309b.m111953b(c16552a.m113281e());
                    C16562b.this.f123852e.m113406a(C16562b.this.f123853f, c16309b);
                    C16562b.this.f123854g.mo113298a(this.unitId);
                }

                @Override // com.mbridge.msdk.mbbanner.common.p280f.AbstractC16573a
                /* JADX INFO: renamed from: a */
                public final void mo113325a(CampaignUnit campaignUnit) throws Throwable {
                    try {
                        C16489af.m112969c(C16562b.f123848a, "requestCampaign--> Succeed");
                        campaignUnit.setLocalRequestId(c16552a.m113281e());
                        C16562b.this.f123852e.m113407a(C16562b.this.f123853f, campaignUnit, this.unitId);
                        C16562b.m113313a(C16562b.this, this.unitId, c16552a.m113281e(), campaignUnit);
                    } catch (Exception e3) {
                        C16489af.m112969c(C16562b.f123848a, "requestCampaign--> Fail with exception = " + e3.getMessage());
                        C16309b c16309b = new C16309b(880000);
                        c16309b.m111947a(new MBridgeIds(this.placementId, this.unitId));
                        c16309b.m111953b(c16552a.m113281e());
                        c16309b.m111946a((campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().isEmpty()) ? null : campaignUnit.getAds().get(0));
                        c16309b.m111950a((Throwable) e3);
                        C16562b.this.f123852e.m113406a(C16562b.this.f123853f, c16309b);
                        C16562b.this.f123854g.mo113298a(this.unitId);
                    }
                }
            };
            abstractC16573a.setUnitId(str2);
            abstractC16573a.setPlacementId(str);
            abstractC16573a.setAdType(296);
            C16572a c16572a = new C16572a(this.f123849b);
            this.f123850c = m113309a(str2);
            C16436e c16436eM113290a = C16554c.m113290a(false, this.f123849b, str2, this.f123851d.m113283a(), this.f123850c, c16552a);
            String strM113062d = C16494ak.m113062d(str2);
            if (!TextUtils.isEmpty(strM113062d)) {
                c16436eM113290a.m112603a("j", strM113062d);
            }
            String strM113278c = c16552a.m113278c();
            if (TextUtils.isEmpty(strM113278c)) {
                z2 = false;
            } else {
                abstractC16573a.m113404a(strM113278c);
                z2 = true;
            }
            this.f123852e.m113409a(z2);
            c16572a.choiceV3OrV5BySetting(1, c16436eM113290a, abstractC16573a, strM113278c, 30000L);
        } catch (Exception e3) {
            C16489af.m112967b(f123848a, e3.getMessage());
            C16309b c16309b = new C16309b(880002);
            c16309b.m111947a(new MBridgeIds(str, str2));
            this.f123852e.m113406a(this.f123853f, c16309b);
            this.f123854g.mo113298a(str2);
        }
    }
}
