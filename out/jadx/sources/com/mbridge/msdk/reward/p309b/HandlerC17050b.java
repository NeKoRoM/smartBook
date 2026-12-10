package com.mbridge.msdk.reward.p309b;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.reward.adapter.C17047c;
import com.mbridge.msdk.videocommon.C17509a;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.reward.b.b */
/* JADX INFO: loaded from: classes7.dex */
public final class HandlerC17050b extends Handler {

    /* JADX INFO: renamed from: a */
    private final C17049a f125388a;

    public HandlerC17050b(C17049a c17049a) {
        super(Looper.getMainLooper());
        this.f125388a = c17049a;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i3 = message.what;
        Object obj = message.obj;
        C16456c c16456cM114438a = this.f125388a.m114438a(message);
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM114457e = this.f125388a.m114457e();
        List<CampaignEx> listM114458f = this.f125388a.m114458f();
        C17047c c17047cM114459g = this.f125388a.m114459g();
        boolean zM114460h = this.f125388a.m114460h();
        String strM114462j = this.f125388a.m114462j();
        String strM114461i = this.f125388a.m114461i();
        C17049a.c cVarM114463k = this.f125388a.m114463k();
        InterVideoOutListener interVideoOutListenerM114464l = this.f125388a.m114464l();
        boolean zM114465m = this.f125388a.m114465m();
        MBridgeIds mBridgeIdsM114466n = this.f125388a.m114466n();
        boolean zM114467o = this.f125388a.m114467o();
        switch (i3) {
            case 8:
                if (copyOnWriteArrayListM114457e != null && copyOnWriteArrayListM114457e.size() > 0) {
                    boolean z2 = (listM114458f == null || listM114458f.size() <= 0) ? false : !TextUtils.isEmpty(listM114458f.get(0).getCMPTEntryUrl());
                    int nscpt = copyOnWriteArrayListM114457e.get(0).getNscpt();
                    if (c17047cM114459g != null && c17047cM114459g.m114363a(copyOnWriteArrayListM114457e, z2, nscpt)) {
                        if (cVarM114463k != null && zM114460h) {
                            cVarM114463k.m114482a(strM114462j, strM114461i, c16456cM114438a);
                            break;
                        }
                    } else if (cVarM114463k != null && zM114460h) {
                        C17509a.m115712c(strM114461i);
                        C17509a.m115706a();
                        C16309b c16309bM111942b = C16308a.m111942b(880010, "load timeout");
                        if (c16456cM114438a != null) {
                            c16456cM114438a.m112683a(c16309bM111942b);
                        }
                        cVarM114463k.m114481a(c16309bM111942b, c16456cM114438a);
                        break;
                    }
                }
                break;
            case 9:
                if (interVideoOutListenerM114464l != null && zM114460h) {
                    if (zM114465m) {
                        this.f125388a.m114453c();
                    }
                    interVideoOutListenerM114464l.onVideoLoadSuccess(mBridgeIdsM114466n);
                    break;
                }
                break;
            case 16:
            case 18:
                if (interVideoOutListenerM114464l != null && zM114460h) {
                    String string = obj instanceof String ? obj.toString() : "";
                    if (c16456cM114438a != null && c16456cM114438a.m112727o() != null) {
                        string = c16456cM114438a.m112727o().m111952b();
                    }
                    C17509a.m115712c(strM114461i);
                    C17509a.m115706a();
                    if (zM114465m) {
                        this.f125388a.m114453c();
                    }
                    interVideoOutListenerM114464l.onVideoLoadFail(mBridgeIdsM114466n, string);
                    break;
                }
                break;
            case 17:
                if (interVideoOutListenerM114464l != null && zM114460h) {
                    if (zM114465m) {
                        this.f125388a.m114453c();
                    }
                    interVideoOutListenerM114464l.onLoadSuccess(mBridgeIdsM114466n);
                    break;
                }
                break;
            case 1001001:
                this.f125388a.m114448a(false, C16457d.m112733a().m112737a(0, zM114467o ? 287 : 94, strM114461i, true, 1));
                break;
            case 1001002:
                if (c17047cM114459g != null) {
                    if (!c17047cM114459g.m114366b()) {
                        if (!c17047cM114459g.m114376h(false)) {
                            if (c17047cM114459g.m114376h(true)) {
                                if (!c17047cM114459g.m114366b()) {
                                    c17047cM114459g.m114375g(true);
                                } else if (cVarM114463k != null) {
                                    c17047cM114459g.m114374f(true);
                                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM114369d = c17047cM114459g.m114369d();
                                    if (copyOnWriteArrayListM114369d != null && copyOnWriteArrayListM114369d.size() == 0) {
                                        copyOnWriteArrayListM114369d = c17047cM114459g.m114371e();
                                    }
                                    this.f125388a.m114446a(copyOnWriteArrayListM114369d);
                                    C16456c c16456cM114439a = this.f125388a.m114439a(copyOnWriteArrayListM114369d, c16456cM114438a);
                                    if (c16456cM114439a != null) {
                                        c16456cM114439a.m112694b(copyOnWriteArrayListM114369d);
                                    }
                                    cVarM114463k.m114484b(strM114462j, strM114461i, c16456cM114439a);
                                }
                            }
                        } else if (!c17047cM114459g.m114366b()) {
                            c17047cM114459g.m114375g(false);
                            if (c17047cM114459g.m114376h(true)) {
                                if (!c17047cM114459g.m114366b()) {
                                    c17047cM114459g.m114375g(true);
                                } else if (cVarM114463k != null) {
                                    c17047cM114459g.m114374f(true);
                                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM114369d2 = c17047cM114459g.m114369d();
                                    if (copyOnWriteArrayListM114369d2 != null && copyOnWriteArrayListM114369d2.size() == 0) {
                                        copyOnWriteArrayListM114369d2 = c17047cM114459g.m114371e();
                                    }
                                    this.f125388a.m114446a(copyOnWriteArrayListM114369d2);
                                    C16456c c16456cM114439a2 = this.f125388a.m114439a(copyOnWriteArrayListM114369d2, c16456cM114438a);
                                    if (c16456cM114439a2 != null) {
                                        c16456cM114439a2.m112694b(copyOnWriteArrayListM114369d2);
                                    }
                                    cVarM114463k.m114484b(strM114462j, strM114461i, c16456cM114439a2);
                                }
                            }
                        } else if (cVarM114463k != null) {
                            c17047cM114459g.m114374f(false);
                            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM114369d3 = c17047cM114459g.m114369d();
                            if (copyOnWriteArrayListM114369d3 != null && copyOnWriteArrayListM114369d3.size() == 0) {
                                copyOnWriteArrayListM114369d3 = c17047cM114459g.m114371e();
                            }
                            this.f125388a.m114446a(copyOnWriteArrayListM114369d3);
                            C16456c c16456cM114439a3 = this.f125388a.m114439a(copyOnWriteArrayListM114369d3, c16456cM114438a);
                            if (c16456cM114439a3 != null) {
                                c16456cM114439a3.m112694b(copyOnWriteArrayListM114369d3);
                            }
                            cVarM114463k.m114484b(strM114462j, strM114461i, c16456cM114439a3);
                        }
                    } else if (cVarM114463k != null) {
                        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM114369d4 = c17047cM114459g.m114369d();
                        if (copyOnWriteArrayListM114369d4 != null && copyOnWriteArrayListM114369d4.size() == 0) {
                            copyOnWriteArrayListM114369d4 = c17047cM114459g.m114371e();
                        }
                        this.f125388a.m114446a(copyOnWriteArrayListM114369d4);
                        C16456c c16456cM114439a4 = this.f125388a.m114439a(copyOnWriteArrayListM114369d4, c16456cM114438a);
                        if (c16456cM114439a4 != null) {
                            c16456cM114439a4.m112694b(copyOnWriteArrayListM114369d4);
                        }
                        cVarM114463k.m114484b(strM114462j, strM114461i, c16456cM114439a4);
                    }
                }
                break;
        }
    }
}
