package com.mbridge.msdk.video.module.p334a.p335a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.C16316d;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16336n;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;
import com.mbridge.msdk.video.module.p336b.C17383b;
import com.mbridge.msdk.videocommon.download.C17520a;
import com.mbridge.msdk.videocommon.download.C17521b;
import com.mbridge.msdk.videocommon.p340b.C17513c;
import java.io.File;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.a.a.o */
/* JADX INFO: loaded from: classes13.dex */
public class C17381o extends C17377k {

    /* JADX INFO: renamed from: k */
    protected int f126672k;

    /* JADX INFO: renamed from: l */
    private boolean f126673l;

    /* JADX INFO: renamed from: m */
    private boolean f126674m;

    /* JADX INFO: renamed from: n */
    private boolean f126675n;

    /* JADX INFO: renamed from: o */
    private boolean f126676o;

    /* JADX INFO: renamed from: p */
    private boolean f126677p;

    /* JADX INFO: renamed from: q */
    private boolean f126678q;

    /* JADX INFO: renamed from: r */
    private Map<Integer, String> f126679r;

    /* JADX INFO: renamed from: s */
    private MBridgeVideoView.InterfaceC17363a f126680s;

    /* JADX INFO: renamed from: t */
    private int f126681t;

    public C17381o(CampaignEx campaignEx, C17513c c17513c, C17520a c17520a, String str, String str2, InterfaceC17366a interfaceC17366a, int i3, boolean z2) {
        super(campaignEx, c17520a, c17513c, str, str2, interfaceC17366a, i3, z2);
        this.f126678q = false;
        this.f126672k = 0;
        this.f126681t = -1;
        if (this.f126635a) {
            this.f126679r = campaignEx.getAdvImpList();
        }
        this.f126672k = campaignEx.getVideoCompleteTime();
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0156 A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:18:0x0024, B:21:0x002f, B:22:0x005f, B:78:0x0170, B:23:0x006b, B:25:0x007e, B:27:0x0082, B:29:0x0088, B:31:0x008d, B:33:0x0091, B:36:0x00a2, B:38:0x00a6, B:39:0x00aa, B:41:0x00c6, B:42:0x00cf, B:44:0x00d3, B:49:0x00db, B:50:0x00df, B:51:0x00f7, B:54:0x00fd, B:56:0x0101, B:58:0x010a, B:60:0x010e, B:62:0x0120, B:64:0x0124, B:65:0x0134, B:67:0x0138, B:68:0x0142, B:70:0x014c, B:72:0x0150, B:73:0x0156, B:75:0x015a, B:77:0x015e), top: B:82:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x015a A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:18:0x0024, B:21:0x002f, B:22:0x005f, B:78:0x0170, B:23:0x006b, B:25:0x007e, B:27:0x0082, B:29:0x0088, B:31:0x008d, B:33:0x0091, B:36:0x00a2, B:38:0x00a6, B:39:0x00aa, B:41:0x00c6, B:42:0x00cf, B:44:0x00d3, B:49:0x00db, B:50:0x00df, B:51:0x00f7, B:54:0x00fd, B:56:0x0101, B:58:0x010a, B:60:0x010e, B:62:0x0120, B:64:0x0124, B:65:0x0134, B:67:0x0138, B:68:0x0142, B:70:0x014c, B:72:0x0150, B:73:0x0156, B:75:0x015a, B:77:0x015e), top: B:82:0x0004 }] */
    @Override // com.mbridge.msdk.video.module.p334a.p335a.C17377k, com.mbridge.msdk.video.module.p334a.p335a.C17372f, com.mbridge.msdk.video.module.p334a.InterfaceC17366a
    /* JADX INFO: renamed from: a */
    public void mo115024a(int i3, final Object obj) {
        int i4;
        CampaignEx campaignEx;
        try {
            if (i3 != 2) {
                int videoLength = 0;
                if (i3 != 20) {
                    if (i3 != 130) {
                        if (i3 == 6) {
                            if (this.f126635a && !this.f126675n) {
                                this.f126675n = true;
                                m115491d();
                                C17383b.m115512e(C16315c.m112030m().m111984c(), this.f126636b);
                            }
                        } else if (i3 != 7) {
                            if (i3 == 15) {
                                m115494g();
                                m115493f();
                                m115492e();
                                if (C16491ah.m112977a().m112988a("i_l_s_t_r_i", false) && !this.f126676o) {
                                    this.f126676o = true;
                                    MBridgeVideoView.InterfaceC17363a interfaceC17363a = this.f126680s;
                                    if (interfaceC17363a != null) {
                                        interfaceC17363a.mo115020a();
                                    }
                                }
                                if (obj == null || !(obj instanceof MBridgeVideoView.C17364b)) {
                                    i4 = 0;
                                } else {
                                    int i5 = ((MBridgeVideoView.C17364b) obj).f126603a;
                                    videoLength = ((MBridgeVideoView.C17364b) obj).f126604b;
                                    i4 = i5;
                                }
                                if (videoLength == 0 && (campaignEx = this.f126636b) != null) {
                                    videoLength = campaignEx.getVideoLength();
                                }
                                C17383b.m115504a(C16315c.m112030m().m111984c(), this.f126636b, i4, videoLength, this.f126644j);
                                C17383b.m115507a(this.f126636b, this.f126679r, this.f126641g, i4);
                                if (!this.f126677p) {
                                    this.f126677p = true;
                                    C17383b.m115506a(this.f126636b, this.f126641g);
                                }
                                if (!this.f126678q) {
                                    int i6 = this.f126672k;
                                    if (i6 != 0) {
                                        videoLength = i6;
                                    }
                                    if (i4 >= videoLength) {
                                        this.f126678q = true;
                                        i3 = 17;
                                    }
                                }
                                C16489af.m112967b("NotifyListener", "onPlayProgress:" + i4);
                                this.f126681t = i4;
                            } else if (i3 != 16) {
                                switch (i3) {
                                    case 11:
                                        C17521b.getInstance().m115957b(false);
                                        m115491d();
                                        break;
                                    case 12:
                                        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.o.1
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                Object obj2 = obj;
                                                if (obj2 instanceof String) {
                                                    C17381o.this.m115485a((String) obj2);
                                                }
                                            }
                                        };
                                        C16316d.m112031a();
                                        C16416a.m112553b().execute(runnable);
                                        m115491d();
                                        m115487b();
                                        m115490c();
                                        C17377k.AnonymousClass4 anonymousClass4 = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.k.4
                                            AnonymousClass4() {
                                            }

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                C17520a c17520a;
                                                try {
                                                    if (C16491ah.m112977a().m112988a("c_r_v_f_w_s_e", false)) {
                                                        return;
                                                    }
                                                    C17377k c17377k = C17377k.this;
                                                    if (!c17377k.f126635a || (c17520a = c17377k.f126639e) == null) {
                                                        return;
                                                    }
                                                    if (c17520a.m115937l() != null && !TextUtils.isEmpty(C17377k.this.f126639e.m115937l().getVideoUrlEncode())) {
                                                        C16336n.m112223a(C16329g.m112189a(C16315c.m112030m().m111984c())).m112231b(C17377k.this.f126639e.m115937l().getVideoUrlEncode());
                                                    }
                                                    if (TextUtils.isEmpty(C17377k.this.f126639e.m115933h())) {
                                                        return;
                                                    }
                                                    File file = new File(C17377k.this.f126639e.m115933h());
                                                    if (file.exists() && file.isFile() && file.delete()) {
                                                        C16489af.m112964a("NotifyListener", "DEL File :" + file.getAbsolutePath());
                                                    }
                                                } catch (Exception e3) {
                                                    e3.printStackTrace();
                                                }
                                            }
                                        };
                                        C16316d.m112031a();
                                        C16416a.m112553b().execute(anonymousClass4);
                                        C17521b.getInstance().m115957b(false);
                                        break;
                                    case 13:
                                        m115487b();
                                        m115490c();
                                        break;
                                }
                            } else if (this.f126635a) {
                                this.f126675n = true;
                                m115491d();
                                C17383b.m115512e(C16315c.m112030m().m111984c(), this.f126636b);
                            }
                        } else if (this.f126635a && obj != null && (obj instanceof Integer)) {
                            int iIntValue = ((Integer) obj).intValue();
                            if (iIntValue == 2) {
                                if (!this.f126674m) {
                                    this.f126674m = true;
                                    C17383b.m115509b(C16315c.m112030m().m111984c(), this.f126636b);
                                }
                            } else if (iIntValue == 1 && !this.f126673l) {
                                this.f126673l = true;
                                C17383b.m115510c(C16315c.m112030m().m111984c(), this.f126636b);
                            }
                        }
                    } else if (obj instanceof Integer) {
                        this.f126672k = ((Integer) obj).intValue();
                    }
                } else if (C16491ah.m112977a().m112988a("i_l_s_t_r_i", false) && (obj instanceof MBridgeVideoView.InterfaceC17363a)) {
                    this.f126680s = (MBridgeVideoView.InterfaceC17363a) obj;
                }
            } else if (this.f126635a) {
                this.f126675n = true;
                m115491d();
                C17383b.m115512e(C16315c.m112030m().m111984c(), this.f126636b);
            }
            this.f126643i.mo115024a(i3, obj);
        } catch (Throwable th) {
            C16489af.m112968b("NotifyListener", th.getMessage(), th);
        }
    }
}
