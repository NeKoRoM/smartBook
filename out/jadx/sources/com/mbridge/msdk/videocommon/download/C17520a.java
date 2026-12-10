package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadProgress;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.DownloadStatus;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.OnProgressStateListener;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.download.utils.Utils;
import com.mbridge.msdk.foundation.entity.C16389m;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16336n;
import com.mbridge.msdk.foundation.p252db.C16337o;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16184k;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mbridge.msdk.reward.p309b.C17049a;
import com.mbridge.msdk.videocommon.listener.InterfaceC17530a;
import com.mbridge.msdk.videocommon.p339a.C17510a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.io.File;
import java.io.Serializable;
import java.net.URL;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.download.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C17520a implements Serializable {

    /* JADX INFO: renamed from: A */
    private int f127146A;

    /* JADX INFO: renamed from: B */
    private File f127147B;

    /* JADX INFO: renamed from: D */
    private int f127149D;

    /* JADX INFO: renamed from: E */
    private int f127150E;

    /* JADX INFO: renamed from: F */
    private int f127151F;

    /* JADX INFO: renamed from: G */
    private boolean f127152G;

    /* JADX INFO: renamed from: H */
    private C16184k f127153H;

    /* JADX INFO: renamed from: I */
    private C17519c f127154I;

    /* JADX INFO: renamed from: J */
    private C16184k f127155J;

    /* JADX INFO: renamed from: b */
    private int f127166b;

    /* JADX INFO: renamed from: c */
    private int f127167c;

    /* JADX INFO: renamed from: e */
    private volatile int f127169e;

    /* JADX INFO: renamed from: g */
    private InterfaceC17530a f127171g;

    /* JADX INFO: renamed from: h */
    private InterfaceC17530a f127172h;

    /* JADX INFO: renamed from: i */
    private CampaignEx f127173i;

    /* JADX INFO: renamed from: j */
    private String f127174j;

    /* JADX INFO: renamed from: k */
    private Context f127175k;

    /* JADX INFO: renamed from: l */
    private long f127176l;

    /* JADX INFO: renamed from: m */
    private String f127177m;

    /* JADX INFO: renamed from: n */
    private String f127178n;

    /* JADX INFO: renamed from: o */
    private long f127179o;

    /* JADX INFO: renamed from: p */
    private String f127180p;

    /* JADX INFO: renamed from: r */
    private long f127182r;

    /* JADX INFO: renamed from: u */
    private C16336n f127185u;

    /* JADX INFO: renamed from: w */
    private String f127187w;

    /* JADX INFO: renamed from: x */
    private DownloadRequest f127188x;

    /* JADX INFO: renamed from: y */
    private int f127189y;

    /* JADX INFO: renamed from: z */
    private boolean f127190z;

    /* JADX INFO: renamed from: a */
    private boolean f127165a = false;

    /* JADX INFO: renamed from: d */
    private boolean f127168d = false;

    /* JADX INFO: renamed from: f */
    private CopyOnWriteArrayList<InterfaceC17522c> f127170f = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: q */
    private boolean f127181q = false;

    /* JADX INFO: renamed from: s */
    private int f127183s = 100;

    /* JADX INFO: renamed from: t */
    private boolean f127184t = false;

    /* JADX INFO: renamed from: v */
    private boolean f127186v = false;

    /* JADX INFO: renamed from: C */
    private int f127148C = 1;

    /* JADX INFO: renamed from: K */
    private boolean f127156K = false;

    /* JADX INFO: renamed from: L */
    private boolean f127157L = false;

    /* JADX INFO: renamed from: M */
    private boolean f127158M = false;

    /* JADX INFO: renamed from: N */
    private boolean f127159N = false;

    /* JADX INFO: renamed from: O */
    private boolean f127160O = false;

    /* JADX INFO: renamed from: P */
    private boolean f127161P = false;

    /* JADX INFO: renamed from: Q */
    private boolean f127162Q = false;

    /* JADX INFO: renamed from: R */
    private OnDownloadStateListener f127163R = new OnDownloadStateListener() { // from class: com.mbridge.msdk.videocommon.download.a.1
        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onCancelDownload(DownloadMessage downloadMessage) {
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadComplete(DownloadMessage downloadMessage) {
            String str;
            try {
                C16489af.m112967b("CampaignDownLoadTask", "onDownloadComplete callback : " + C17520a.this.f127179o + "    " + C17520a.this.f127176l);
                if (C17520a.this.f127185u == null) {
                    C17520a.this.f127185u = C16336n.m112223a(C16329g.m112189a(C16315c.m112030m().m111984c()));
                }
                C17520a.this.f127185u.m112226a(C17520a.this.f127177m, C17520a.this.f127179o, 5);
                if (downloadMessage != null) {
                    try {
                        str = (String) downloadMessage.getExtra("responseHeaders");
                    } catch (Throwable th) {
                        C16489af.m112967b("CampaignDownLoadTask", th.getMessage());
                        str = "";
                    }
                } else {
                    str = "";
                }
                C17520a c17520a = C17520a.this;
                c17520a.m115907a(c17520a.f127179o, true, str);
                C17520a.this.f127185u.m112226a(C17520a.this.f127177m, C17520a.this.f127179o, 5);
                C17520a c17520a2 = C17520a.this;
                c17520a2.m115907a(c17520a2.f127179o, true, "");
                C17520a.m115881a(C17520a.this, 1, true, "");
            } catch (Exception e3) {
                C16489af.m112967b("CampaignDownLoadTask", e3.getMessage());
            }
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadError(DownloadMessage downloadMessage, DownloadError downloadError) {
            if (C17520a.this.f127188x == null || C17520a.this.f127188x.getStatus() == DownloadStatus.CANCELLED) {
                return;
            }
            C16458e c16458e = new C16458e();
            c16458e.m112758a("cache", C17520a.this.f127188x.get("cache", "2"));
            C17520a c17520a = C17520a.this;
            c17520a.m115879a(c17520a.f127173i, c16458e);
            String message = (downloadError == null || downloadError.getException() == null) ? "Video Download Error" : downloadError.getException().getMessage();
            C17520a.this.m115904v();
            C17520a.this.m115877a(3, message, "");
            C17520a.this.m115911a(message);
            C17520a c17520a2 = C17520a.this;
            C17520a.m115881a(c17520a2, 3, c17520a2.f127190z, message);
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadStart(DownloadMessage downloadMessage) {
            C17520a.this.f127169e = 1;
            if (C17520a.this.f127185u == null) {
                C17520a.this.f127185u = C16336n.m112223a(C16329g.m112189a(C16315c.m112030m().m111984c()));
            }
            C17520a.this.f127185u.m112225a(C17520a.this.f127173i, C17520a.this.f127176l, C17520a.this.f127180p, C17520a.this.f127169e);
        }
    };

    /* JADX INFO: renamed from: S */
    private OnProgressStateListener f127164S = new OnProgressStateListener() { // from class: com.mbridge.msdk.videocommon.download.a.2
        @Override // com.mbridge.msdk.foundation.download.OnProgressStateListener
        public final void onProgress(DownloadMessage downloadMessage, DownloadProgress downloadProgress) {
            try {
                C16458e c16458e = new C16458e();
                c16458e.m112758a("cache", C17520a.this.f127188x.get("cache", "2"));
                C17520a c17520a = C17520a.this;
                c17520a.m115879a(c17520a.f127173i, c16458e);
                C17520a.this.f127179o = downloadProgress.getCurrent();
                C17520a.this.f127176l = downloadProgress.getTotal();
                C17520a.this.f127189y = downloadProgress.getCurrentDownloadRate();
                if (C17520a.this.f127183s != 100 && downloadProgress.getCurrentDownloadRate() >= C17520a.this.f127183s) {
                    C16489af.m112967b("CampaignDownLoadTask", "Rate : " + downloadProgress.getCurrentDownloadRate() + " ReadyRate & cdRate = " + C17520a.this.f127183s + " " + C17520a.this.f127167c);
                    if (C17520a.this.f127168d) {
                        return;
                    }
                    C17520a.this.f127168d = true;
                    if (!C17520a.this.f127190z) {
                        C17520a.m115881a(C17520a.this, 1, true, "");
                        C17520a.this.m115907a(downloadProgress.getCurrent(), false, "");
                    }
                    if (C17520a.this.f127188x == null || C17520a.this.f127148C != 2 || C17520a.this.f127190z) {
                        return;
                    }
                    C17520a.this.f127188x.cancel(downloadMessage);
                }
            } catch (Exception e3) {
                C16489af.m112967b("CampaignDownLoadTask", e3.getMessage());
            }
        }
    };

    public C17520a(Context context, CampaignEx campaignEx, String str, int i3) {
        File file;
        File file2;
        this.f127166b = 1;
        this.f127169e = 0;
        this.f127179o = 0L;
        int iM115884b = 100;
        this.f127152G = false;
        if (context == null && campaignEx == null) {
            return;
        }
        C16180g c16180gM111485a = C16181h.m111482a().m111485a(C16315c.m112030m().m111997k());
        if (c16180gM111485a != null) {
            this.f127152G = c16180gM111485a.m111298aG();
        }
        this.f127149D = C16393a.f123097u;
        this.f127150E = C16393a.f123098v;
        this.f127151F = C16393a.f123096t;
        this.f127182r = System.currentTimeMillis();
        this.f127175k = C16315c.m112030m().m111984c();
        this.f127173i = campaignEx;
        this.f127174j = str;
        this.f127166b = i3;
        if (campaignEx != null) {
            this.f127177m = campaignEx.getVideoUrlEncode();
        }
        this.f127187w = C16487ad.m112955c(this.f127177m);
        this.f127178n = C16401e.m112503a(EnumC16399c.MBRIDGE_VC) + File.separator;
        this.f127180p = this.f127178n + this.f127187w;
        C16489af.m112969c("CampaignDownLoadTask", this.f127173i.getAppName() + " videoLocalPath:" + this.f127180p + " videoUrl: " + this.f127173i.getVideoUrlEncode() + " " + this.f127183s);
        try {
            if (TextUtils.isEmpty(this.f127177m)) {
                return;
            }
            if (TextUtils.isEmpty(this.f127178n)) {
                file = null;
            } else {
                file = new File(this.f127178n);
                if (!file.exists()) {
                    file.mkdirs();
                }
            }
            if (file != null && file.exists() && ((file2 = this.f127147B) == null || !file2.exists())) {
                File file3 = new File(file + "/.nomedia");
                this.f127147B = file3;
                if (!file3.exists()) {
                    this.f127147B.createNewFile();
                }
            }
            C16336n c16336nM112223a = C16336n.m112223a(C16329g.m112189a(C16315c.m112030m().m111984c()));
            C16389m c16389mM112228a = c16336nM112223a.m112228a(this.f127177m, "");
            if (c16389mM112228a != null) {
                this.f127179o = c16389mM112228a.m112407c();
                if (this.f127169e != 2) {
                    this.f127169e = c16389mM112228a.m112403b();
                }
                if (this.f127169e == 1) {
                    this.f127169e = 2;
                }
                this.f127176l = c16389mM112228a.m112408d();
                if (c16389mM112228a.m112399a() > 0) {
                    this.f127182r = c16389mM112228a.m112399a();
                }
                if (this.f127169e == 5) {
                    if (Objects.exists(new File(this.f127178n + this.f127187w), this.f127178n, this.f127187w)) {
                        this.f127180p = this.f127178n + this.f127187w;
                    } else {
                        m115903u();
                    }
                } else if (this.f127169e != 0) {
                    this.f127180p = this.f127178n + this.f127187w;
                }
            } else {
                c16336nM112223a.m112229a(this.f127177m, this.f127182r);
            }
            try {
                long j3 = this.f127176l;
                if (j3 > 0 && this.f127179o * 100 >= j3 * ((long) m115884b(this.f127173i)) && (m115884b(this.f127173i) == 100 || this.f127169e == 5)) {
                    C16458e c16458e = new C16458e();
                    c16458e.m112758a("cache", 1);
                    m115879a(this.f127173i, c16458e);
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
            String str2 = this.f127177m;
            if (TextUtils.isEmpty(str2)) {
                this.f127172h.mo114274a("VideoUrl is NULL, Please check it.", "");
                return;
            }
            if (this.f127169e == 1) {
                C16489af.m112964a("CampaignDownLoadTask", "Run : Task is RUNNING, Will return.");
                return;
            }
            if (this.f127169e == 5 && Utils.getDownloadRate(this.f127176l, this.f127179o) >= this.f127183s) {
                C16489af.m112964a("CampaignDownLoadTask", "Run : Video Done, Will callback.");
                InterfaceC17530a interfaceC17530a = this.f127171g;
                if (interfaceC17530a != null) {
                    interfaceC17530a.mo114273a(this.f127177m);
                }
                InterfaceC17530a interfaceC17530a2 = this.f127172h;
                if (interfaceC17530a2 != null) {
                    interfaceC17530a2.mo114273a(this.f127177m);
                }
                try {
                    File file4 = new File(this.f127180p);
                    if (Objects.exists(file4, this.f127178n, this.f127187w) && file4.isFile()) {
                        file4.setLastModified(System.currentTimeMillis());
                    }
                } catch (Exception e4) {
                    C16489af.m112967b("CampaignDownLoadTask", e4.getMessage());
                }
                C16458e c16458e2 = new C16458e();
                c16458e2.m112758a("cache", 1);
                m115879a(this.f127173i, c16458e2);
                return;
            }
            if (this.f127166b == 3) {
                C16489af.m112964a("CampaignDownLoadTask", "Run : Dlnet is 3, Will callback.");
                m115907a(0L, false, "");
                C16458e c16458e3 = new C16458e();
                c16458e3.m112758a("cache", 1);
                m115879a(this.f127173i, c16458e3);
                return;
            }
            try {
                iM115884b = m115884b(this.f127173i);
            } catch (Exception unused) {
            }
            m115919c(iM115884b);
            if (iM115884b == 0) {
                InterfaceC17530a interfaceC17530a3 = this.f127171g;
                if (interfaceC17530a3 != null) {
                    interfaceC17530a3.mo114273a(this.f127177m);
                }
                InterfaceC17530a interfaceC17530a4 = this.f127172h;
                if (interfaceC17530a4 != null) {
                    interfaceC17530a4.mo114273a(this.f127177m);
                }
            }
            DownloadMessage downloadMessage = new DownloadMessage(this.f127173i, str2, this.f127187w, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
            downloadMessage.setUseCronetDownload(m115892e(this.f127173i));
            downloadMessage.addExtra("resource_type", 4);
            this.f127188x = m115876a(downloadMessage, this.f127163R, this.f127164S, "1");
        } catch (Exception e5) {
            C16489af.m112969c("CampaignDownLoadTask", e5.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private DownloadRequest<?> m115876a(DownloadMessage downloadMessage, OnDownloadStateListener onDownloadStateListener, OnProgressStateListener onProgressStateListener, String str) {
        return MBDownloadManager.getInstance().download(downloadMessage).withReadTimeout(this.f127149D).withConnectTimeout(this.f127151F).withWriteTimeout(this.f127150E).withDownloadPriority(DownloadPriority.HIGH).withHttpRetryCounter(1).withDirectoryPathInternal(this.f127178n).withDownloadStateListener(onDownloadStateListener).withProgressStateListener(onProgressStateListener).withTimeout(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS).with("do_us_fi_re", Boolean.toString(this.f127152G)).with("download_scene", "download_video").with(CampaignEx.JSON_KEY_READY_RATE, String.valueOf(this.f127183s)).with("scenes", str).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m115877a(int i3, String str, String str2) {
        C16390n c16390n = new C16390n(this.f127175k, this.f127173i, i3, Long.toString(this.f127182r != 0 ? System.currentTimeMillis() - this.f127182r : 0L), this.f127176l, this.f127146A);
        c16390n.m112432e(this.f127173i.getId());
        c16390n.m112448m(this.f127173i.getVideoUrlEncode());
        c16390n.m112438h(str);
        c16390n.m112434f(this.f127173i.getRequestId());
        c16390n.m112460s(this.f127173i.getCurrentLocalRid());
        c16390n.m112436g(this.f127173i.getRequestIdNotice());
        c16390n.m112426c(this.f127174j);
        c16390n.m112462t(str2);
        c16390n.m112419a(CampaignEx.JSON_KEY_READY_RATE, String.valueOf(this.f127183s));
        c16390n.m112419a("url", this.f127173i.getVideoUrlEncode());
        c16390n.m112431e(4);
        DownloadRequest downloadRequest = this.f127188x;
        if (downloadRequest != null) {
            c16390n.m112419a("scenes", downloadRequest.get("scenes", ""));
            c16390n.m112419a("resumed_breakpoint", this.f127188x.get("resumed_breakpoint", ""));
        }
        int i4 = this.f127146A;
        if (i4 == 94 || i4 == 287) {
            return;
        }
        C16337o.m112232a(C16329g.m112189a(C16315c.m112030m().m111984c())).m112234a(c16390n);
    }

    /* JADX INFO: renamed from: a */
    private void m115878a(long j3, int i3) {
        this.f127179o = j3;
        int i4 = this.f127183s;
        if (100 * j3 >= ((long) i4) * this.f127176l && !this.f127184t && i3 != 4) {
            if (i4 == 100 && i3 != 5) {
                this.f127169e = 5;
                return;
            }
            this.f127184t = true;
            C16489af.m112967b("CampaignDownLoadTask", "UpdateListener : state: " + i3 + " progress : " + j3);
            String strM115942q = m115942q();
            if (TextUtils.isEmpty(strM115942q)) {
                InterfaceC17530a interfaceC17530a = this.f127171g;
                if (interfaceC17530a != null) {
                    interfaceC17530a.mo114273a(this.f127177m);
                }
                InterfaceC17530a interfaceC17530a2 = this.f127172h;
                if (interfaceC17530a2 != null) {
                    interfaceC17530a2.mo114273a(this.f127177m);
                }
            } else {
                InterfaceC17530a interfaceC17530a3 = this.f127171g;
                if (interfaceC17530a3 != null) {
                    interfaceC17530a3.mo114274a("file is not effective " + strM115942q, this.f127177m);
                }
                InterfaceC17530a interfaceC17530a4 = this.f127172h;
                if (interfaceC17530a4 != null) {
                    interfaceC17530a4.mo114274a("file is not effective " + strM115942q, this.f127177m);
                }
            }
        }
        if (!this.f127165a && j3 > 0) {
            this.f127165a = true;
            if (this.f127185u == null) {
                this.f127185u = C16336n.m112223a(C16329g.m112189a(C16315c.m112030m().m111984c()));
            }
            this.f127185u.m112226a(this.f127177m, j3, this.f127169e);
        }
        CopyOnWriteArrayList<InterfaceC17522c> copyOnWriteArrayList = this.f127170f;
        if (copyOnWriteArrayList != null) {
            for (InterfaceC17522c interfaceC17522c : copyOnWriteArrayList) {
                if (interfaceC17522c != null) {
                    interfaceC17522c.mo115959a(j3, i3);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m115879a(CampaignEx campaignEx, C16458e c16458e) {
        if (this.f127160O || campaignEx == null || c16458e == null) {
            return;
        }
        this.f127160O = true;
        try {
            c16458e.m112758a("resource_type", 4);
            DownloadRequest downloadRequest = this.f127188x;
            if (downloadRequest != null) {
                c16458e.m112758a("scenes", downloadRequest.get("scenes", "1"));
                c16458e.m112758a("resumed_breakpoint", this.f127188x.get("resumed_breakpoint", "2"));
            } else {
                c16458e.m112758a("scenes", "1");
                c16458e.m112758a("resumed_breakpoint", "1");
            }
            c16458e.m112758a("url", campaignEx.getVideoUrlEncode());
            c16458e.m112758a(CampaignEx.JSON_KEY_READY_RATE, Integer.valueOf(this.f127183s));
            C16457d.m112733a().m112742a("m_download_start", campaignEx, c16458e);
        } catch (Exception e3) {
            C16489af.m112967b("CampaignDownLoadTask", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m115881a(C17520a c17520a, int i3, boolean z2, String str) {
        if (c17520a.f127161P) {
            return;
        }
        try {
            c17520a.f127161P = true;
            C16458e c16458e = new C16458e();
            DownloadRequest downloadRequest = c17520a.f127188x;
            if (downloadRequest != null) {
                c16458e.m112758a("scenes", downloadRequest.get("scenes", ""));
                c16458e.m112758a("url", c17520a.f127177m);
                c16458e.m112758a("resumed_breakpoint", c17520a.f127188x.get("resumed_breakpoint", ""));
                c16458e.m112758a("h3c", "");
            }
            c16458e.m112758a("resource_type", 4);
            c16458e.m112758a("file_size", Long.valueOf(c17520a.f127176l));
            c16458e.m112758a(CampaignEx.JSON_KEY_READY_RATE, Integer.valueOf(c17520a.f127183s));
            c16458e.m112758a("result", Integer.valueOf(i3));
            c16458e.m112758a("reason", str);
            C16457d.m112733a().m112742a("m_download_end", c17520a.f127173i, c16458e);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private int m115884b(CampaignEx campaignEx) {
        int iM115888c;
        if (campaignEx == null) {
            return 100;
        }
        if (campaignEx.getReady_rate() != -1) {
            iM115888c = campaignEx.getReady_rate();
            C16489af.m112964a("CampaignDownLoadTask", "ready_rate(campaign): " + iM115888c);
        } else {
            iM115888c = m115888c(campaignEx);
            C16489af.m112964a("CampaignDownLoadTask", "ready_rate(reward_unit_setting): " + iM115888c);
        }
        try {
            return Math.max(iM115888c, 0);
        } catch (Exception unused) {
            return 100;
        }
    }

    /* JADX INFO: renamed from: c */
    private int m115888c(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 100;
        }
        try {
            if (campaignEx.getAdType() == 298) {
                if (this.f127153H == null) {
                    this.f127153H = C16181h.m111482a().m111492c(C16315c.m112030m().m111997k(), this.f127174j);
                }
                return this.f127153H.m111455p();
            }
            if (campaignEx.getAdType() == 42) {
                if (this.f127155J == null) {
                    this.f127155J = C16181h.m111482a().m111494d(C16315c.m112030m().m111997k(), this.f127174j);
                }
                return m115890d((CampaignEx) null);
            }
            if (this.f127154I == null) {
                this.f127154I = C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), this.f127174j, false);
            }
            return this.f127154I.m115856r();
        } catch (Throwable th) {
            C16489af.m112968b("CampaignDownLoadTask", th.getMessage(), th);
            return 100;
        }
    }

    /* JADX INFO: renamed from: d */
    private int m115890d(CampaignEx campaignEx) {
        try {
            C16184k c16184k = this.f127155J;
            if (c16184k != null) {
                return c16184k.m111455p();
            }
            return 100;
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return 100;
            }
            C16489af.m112967b("CampaignDownLoadTask", e3.getMessage());
            return 100;
        }
    }

    /* JADX INFO: renamed from: e */
    private int m115892e(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 0;
        }
        try {
            if (campaignEx.getAabEntity() != null) {
                return campaignEx.getAabEntity().h3c;
            }
            return 0;
        } catch (Throwable th) {
            C16489af.m112967b("CampaignDownLoadTask", th.getMessage());
            return 0;
        }
    }

    /* JADX INFO: renamed from: u */
    private void m115903u() {
        if (this.f127185u == null) {
            this.f127185u = C16336n.m112223a(C16329g.m112189a(C16315c.m112030m().m111984c()));
        }
        try {
            try {
                this.f127185u.m112231b(this.f127177m);
                if (!C16491ah.m112977a().m112988a("r_d_v_b_l", true)) {
                    File file = new File(this.f127180p);
                    if (file.exists() && file.isFile()) {
                        file.delete();
                    }
                }
            } catch (Throwable unused) {
                C16489af.m112967b("CampaignDownLoadTask", "del DB or file failed");
            }
        } finally {
            this.f127169e = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public void m115904v() {
        try {
            String str = C17049a.f125275b;
            C17049a.class.getMethod("insertExcludeId", String.class, CampaignEx.class).invoke(C17049a.class.newInstance(), this.f127174j, this.f127173i);
            Class<?> cls = Class.forName("com.mbridge.msdk.mbnative.controller.NativeController");
            cls.getMethod("insertExcludeId", String.class, CampaignEx.class).invoke(cls.newInstance(), this.f127174j, this.f127173i);
        } catch (Exception e3) {
            C16489af.m112967b("CampaignDownLoadTask", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115905a(int i3) {
        this.f127166b = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m115906a(int i3, int i4) {
        this.f127169e = i3;
        if (this.f127185u == null) {
            this.f127185u = C16336n.m112223a(C16329g.m112189a(C16315c.m112030m().m111984c()));
        }
        this.f127185u.m112226a(this.f127177m, i4, i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m115907a(long j3, boolean z2, String str) {
        C16336n c16336n;
        C16489af.m112967b("CampaignDownLoadTask", "setStateToDone 下载完成  ： mProgressSize" + this.f127179o + "  progressSize " + j3 + "  " + this.f127189y + "%   FileSize : " + this.f127176l + "  " + this.f127173i.getAppName());
        if (this.f127183s != 100 || this.f127166b == 3 || j3 == this.f127176l || z2) {
            this.f127169e = 5;
            if (j3 == this.f127176l) {
                m115877a(1, "", str);
            }
            long j4 = this.f127176l;
            if (j4 != 0 && (c16336n = this.f127185u) != null) {
                c16336n.m112230b(this.f127177m, j4);
            }
            this.f127165a = false;
            m115878a(j3, this.f127169e);
            return;
        }
        File file = new File(this.f127180p);
        C16489af.m112967b("CampaignDownLoadTask", "progressSize = " + j3 + " fileSize = " + this.f127176l + " " + z2 + " absFileSize = " + (Objects.exists(file, this.f127178n, this.f127187w) ? file.length() : 0L));
        m115911a("File size is not match witch download size.");
    }

    /* JADX INFO: renamed from: a */
    public final void m115908a(CampaignEx campaignEx) {
        this.f127173i = campaignEx;
    }

    /* JADX INFO: renamed from: a */
    public final void m115909a(InterfaceC17522c interfaceC17522c) {
        CopyOnWriteArrayList<InterfaceC17522c> copyOnWriteArrayList = this.f127170f;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(interfaceC17522c);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115910a(InterfaceC17530a interfaceC17530a) {
        this.f127171g = interfaceC17530a;
    }

    /* JADX INFO: renamed from: a */
    public final void m115911a(String str) {
        InterfaceC17530a interfaceC17530a = this.f127171g;
        if (interfaceC17530a != null) {
            interfaceC17530a.mo114274a(str, this.f127177m);
        }
        InterfaceC17530a interfaceC17530a2 = this.f127172h;
        if (interfaceC17530a2 != null) {
            interfaceC17530a2.mo114274a(str, this.f127177m);
        }
        C16489af.m112967b("CampaignDownLoadTask", "Video download stop : " + str);
        if (this.f127169e == 4 || this.f127169e == 2 || this.f127169e == 5) {
            return;
        }
        this.f127169e = 4;
        CampaignEx campaignEx = this.f127173i;
        if (campaignEx == null || campaignEx.getRsIgnoreCheckRule() == null || this.f127173i.getRsIgnoreCheckRule().size() <= 0 || !this.f127173i.getRsIgnoreCheckRule().contains(0)) {
            m115878a(this.f127179o, this.f127169e);
        } else {
            C16489af.m112969c("CampaignDownLoadTask", "Is not check video download status");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115912a(boolean z2) {
        this.f127156K = z2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m115913a() {
        return this.f127156K;
    }

    /* JADX INFO: renamed from: b */
    public final void m115914b(int i3) {
        this.f127167c = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m115915b(InterfaceC17530a interfaceC17530a) {
        this.f127172h = interfaceC17530a;
    }

    /* JADX INFO: renamed from: b */
    public final void m115916b(String str) {
        m115904v();
        m115877a(2, str, "");
        this.f127169e = 4;
    }

    /* JADX INFO: renamed from: b */
    public final void m115917b(boolean z2) {
        this.f127157L = z2;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m115918b() {
        return this.f127157L;
    }

    /* JADX INFO: renamed from: c */
    public final void m115919c(int i3) {
        C16489af.m112964a("CampaignDownLoadTask", "set ready rate: " + i3);
        this.f127183s = i3;
    }

    /* JADX INFO: renamed from: c */
    public final void m115920c(String str) {
        this.f127180p = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m115921c(boolean z2) {
        this.f127158M = z2;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m115922c() {
        return this.f127158M;
    }

    /* JADX INFO: renamed from: d */
    public final void m115923d(int i3) {
        this.f127146A = i3;
    }

    /* JADX INFO: renamed from: d */
    public final void m115924d(String str) {
        this.f127177m = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m115925d(boolean z2) {
        this.f127159N = z2;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m115926d() {
        return this.f127159N;
    }

    /* JADX INFO: renamed from: e */
    public final String m115927e() {
        return this.f127177m;
    }

    /* JADX INFO: renamed from: e */
    public final void m115928e(int i3) {
        this.f127148C = i3;
    }

    /* JADX INFO: renamed from: e */
    public final void m115929e(boolean z2) {
        this.f127186v = z2;
    }

    /* JADX INFO: renamed from: f */
    public final void m115930f(boolean z2) {
        this.f127181q = z2;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m115931f() {
        return this.f127186v;
    }

    /* JADX INFO: renamed from: g */
    public final long m115932g() {
        return this.f127182r;
    }

    /* JADX INFO: renamed from: h */
    public final String m115933h() {
        return this.f127180p;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m115934i() {
        return this.f127162Q;
    }

    /* JADX INFO: renamed from: j */
    public final long m115935j() {
        return this.f127176l;
    }

    /* JADX INFO: renamed from: k */
    public final int m115936k() {
        return this.f127169e;
    }

    /* JADX INFO: renamed from: l */
    public final CampaignEx m115937l() {
        return this.f127173i;
    }

    /* JADX INFO: renamed from: m */
    public final long m115938m() {
        return this.f127179o;
    }

    /* JADX INFO: renamed from: n */
    public final void m115939n() {
        C16489af.m112967b("CampaignDownLoadTask", "startForLoadRefactor()");
        try {
            if (TextUtils.isEmpty(this.f127177m)) {
                InterfaceC17530a interfaceC17530a = this.f127171g;
                if (interfaceC17530a != null) {
                    interfaceC17530a.mo114273a(this.f127177m);
                    return;
                }
                return;
            }
            if (this.f127177m != null) {
                C16489af.m112967b("CampaignDownLoadTask", new URL(this.f127177m).getPath());
            }
            if (this.f127166b == 3) {
                C16489af.m112967b("CampaignDownLoadTask", "startForLoadRefactor: Dlnet is 3, Will callback.");
                InterfaceC17530a interfaceC17530a2 = this.f127171g;
                if (interfaceC17530a2 != null) {
                    interfaceC17530a2.mo114273a(this.f127177m);
                    return;
                }
                return;
            }
            if (this.f127183s == 0 && this.f127148C == 2) {
                C16489af.m112967b("CampaignDownLoadTask", "Can not start download because readyRate is 0 and videoCtnType is 2");
                InterfaceC17530a interfaceC17530a3 = this.f127171g;
                if (interfaceC17530a3 != null) {
                    interfaceC17530a3.mo114273a(this.f127177m);
                    return;
                }
                return;
            }
            try {
                if (this.f127169e == 5 && Utils.getDownloadRate(this.f127176l, this.f127179o) >= this.f127183s) {
                    if (Objects.exists(new File(this.f127178n + this.f127187w), this.f127178n, this.f127187w)) {
                        this.f127180p = this.f127178n + this.f127187w;
                        InterfaceC17530a interfaceC17530a4 = this.f127171g;
                        if (interfaceC17530a4 != null) {
                            interfaceC17530a4.mo114273a(this.f127177m);
                            return;
                        }
                        return;
                    }
                }
            } catch (Exception e3) {
                C16489af.m112967b("CampaignDownLoadTask", "startForLoadRefactor: " + e3.getMessage());
            }
            DownloadRequest downloadRequest = this.f127188x;
            if (downloadRequest != null) {
                downloadRequest.start();
            }
        } catch (Throwable unused) {
            InterfaceC17530a interfaceC17530a5 = this.f127171g;
            if (interfaceC17530a5 != null) {
                interfaceC17530a5.mo114274a("VideoUrl is not illegal, Please check it.", "");
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m115940o() {
        C16489af.m112967b("CampaignDownLoadTask", "start()");
        try {
            if (TextUtils.isEmpty(this.f127177m)) {
                return;
            }
            if (this.f127177m != null) {
                C16489af.m112967b("CampaignDownLoadTask", new URL(this.f127177m).getPath());
            }
            if (this.f127183s == 0 && this.f127148C == 2) {
                C16489af.m112967b("CampaignDownLoadTask", "Can not start download because readyRate is 0 and videoCtnType is 2");
                return;
            }
            DownloadRequest downloadRequest = this.f127188x;
            if (downloadRequest != null) {
                downloadRequest.start();
            }
        } catch (Throwable unused) {
            InterfaceC17530a interfaceC17530a = this.f127171g;
            if (interfaceC17530a != null) {
                interfaceC17530a.mo114274a("VideoUrl is not illegal, Please check it.", "");
            }
            InterfaceC17530a interfaceC17530a2 = this.f127172h;
            if (interfaceC17530a2 != null) {
                interfaceC17530a2.mo114274a("VideoUrl is not illegal, Please check it.", "");
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m115941p() {
        if (this.f127162Q) {
            return;
        }
        try {
            this.f127190z = true;
            if (this.f127148C == 1) {
                C16489af.m112967b("CampaignDownLoadTask", "Can not call resume(), because videoCtnType = " + this.f127148C);
                return;
            }
            if (this.f127166b == 3) {
                C16489af.m112967b("CampaignDownLoadTask", "Can not call resume(), because dlnet = " + this.f127166b);
                return;
            }
            C16489af.m112967b("CampaignDownLoadTask", "resume()");
            this.f127160O = false;
            this.f127161P = false;
            DownloadMessage downloadMessage = new DownloadMessage(new Object(), this.f127177m, this.f127187w, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
            downloadMessage.setUseCronetDownload(m115892e(this.f127173i));
            DownloadRequest<?> downloadRequestM115876a = m115876a(downloadMessage, this.f127163R, this.f127164S, "2");
            this.f127188x = downloadRequestM115876a;
            downloadRequestM115876a.start();
        } catch (Exception e3) {
            C16489af.m112967b("CampaignDownLoadTask", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: q */
    public final String m115942q() {
        String message = "";
        if (this.f127166b == 3) {
            return "";
        }
        String str = this.f127178n + this.f127187w;
        File file = new File(str);
        try {
            if (!Objects.exists(file, this.f127178n, this.f127187w)) {
                message = "file is not exist ";
            } else if (!file.isFile()) {
                message = "file is not file ";
            } else if (!file.canRead()) {
                message = "file can not read ";
            } else if (file.length() > 0) {
                this.f127180p = str;
            } else {
                message = "file length is 0 ";
            }
        } catch (Throwable th) {
            C16489af.m112967b("CampaignDownLoadTask", th.getMessage());
            message = th.getMessage();
        }
        if (this.f127169e == 5 && !TextUtils.isEmpty(message)) {
            m115903u();
        }
        return message;
    }

    /* JADX INFO: renamed from: r */
    public final void m115943r() {
        if (this.f127170f != null) {
            this.f127170f = null;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m115944s() {
        try {
            try {
                m115903u();
                CampaignEx campaignEx = this.f127173i;
                if (campaignEx == null || campaignEx.getPlayable_ads_without_video() != 2) {
                    C17510a c17510aM115721a = C17510a.m115721a();
                    if (c17510aM115721a != null) {
                        c17510aM115721a.m115728a(this.f127173i);
                    }
                }
            } catch (Exception unused) {
                C16489af.m112967b("CampaignDownLoadTask", "del file is failed");
            }
        } finally {
            this.f127169e = 0;
        }
    }

    /* JADX INFO: renamed from: t */
    public final String m115945t() {
        if (this.f127162Q) {
            try {
                File file = new File(this.f127180p);
                return (file.exists() && file.isFile()) ? this.f127180p : this.f127177m;
            } catch (Exception e3) {
                C16489af.m112967b("CampaignDownLoadTask", e3.getMessage());
                return this.f127177m;
            }
        }
        try {
            File file2 = new File(this.f127180p);
            if (Objects.exists(file2, this.f127178n, this.f127187w) && file2.isFile()) {
                return this.f127180p;
            }
        } catch (Exception e4) {
            C16489af.m112967b("CampaignDownLoadTask", e4.getMessage());
        }
        return this.f127177m;
    }
}
