package com.mbridge.msdk.click;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.entity.C16194a;
import com.mbridge.msdk.click.entity.C16195b;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.p232a.C16186a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16493aj;
import com.mbridge.msdk.p229c.C16173b;
import com.mbridge.msdk.p244e.C16299b;
import com.unity3d.services.UnityAdsConstants;
import java.net.URI;
import java.util.concurrent.Semaphore;

/* JADX INFO: renamed from: com.mbridge.msdk.click.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C16201k extends AbstractRunnableC16412a {

    /* JADX INFO: renamed from: b */
    private Context f122018b;

    /* JADX INFO: renamed from: c */
    private String f122019c;

    /* JADX INFO: renamed from: d */
    private String f122020d;

    /* JADX INFO: renamed from: e */
    private String f122021e;

    /* JADX INFO: renamed from: f */
    private CampaignEx f122022f;

    /* JADX INFO: renamed from: g */
    private boolean f122023g;

    /* JADX INFO: renamed from: h */
    private boolean f122024h;

    /* JADX INFO: renamed from: i */
    private int f122025i;

    /* JADX INFO: renamed from: j */
    private boolean f122026j;

    /* JADX INFO: renamed from: k */
    private C16194a f122027k;

    /* JADX INFO: renamed from: l */
    private JumpLoaderResult f122028l;

    /* JADX INFO: renamed from: m */
    private InterfaceC16196f f122029m;

    /* JADX INFO: renamed from: n */
    private InterfaceC16200j f122030n;

    /* JADX INFO: renamed from: a */
    private final Semaphore f122017a = new Semaphore(0);

    /* JADX INFO: renamed from: o */
    private final C16203m.a f122031o = new C16203m.a() { // from class: com.mbridge.msdk.click.k.1
        /* JADX INFO: renamed from: a */
        private void m111645a() {
            synchronized (this) {
                try {
                    C16201k.this.f122028l.setSuccess(true);
                    if (C16201k.this.f122030n != null) {
                        C16201k.this.f122030n.mo111636a(C16201k.this.f122028l);
                    }
                    C16201k.m111642c(C16201k.this);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.mbridge.msdk.click.C16203m.a
        /* JADX INFO: renamed from: a */
        public final void mo111646a(int i3, String str, String str2, String str3) {
            if (!TextUtils.isEmpty(str2)) {
                C16201k.this.f122028l.setExceptionMsg(str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                C16201k.this.f122028l.setContent(str3);
            }
            C16201k.m111639a(C16201k.this, str);
            m111645a();
        }

        @Override // com.mbridge.msdk.click.C16203m.a
        /* JADX INFO: renamed from: a */
        public final void mo111647a(String str, boolean z2, String str2) {
            C16201k.m111639a(C16201k.this, str);
            C16201k.this.f122028l.setContent(str2);
            m111645a();
        }

        @Override // com.mbridge.msdk.click.C16203m.a
        /* JADX INFO: renamed from: a */
        public final boolean mo111648a(String str) {
            boolean zM111639a = C16201k.m111639a(C16201k.this, str);
            if (zM111639a) {
                m111645a();
            }
            return zM111639a;
        }

        @Override // com.mbridge.msdk.click.C16203m.a
        /* JADX INFO: renamed from: b */
        public final boolean mo111649b(String str) {
            boolean zM111639a = C16201k.m111639a(C16201k.this, str);
            if (zM111639a) {
                m111645a();
            }
            return zM111639a;
        }

        @Override // com.mbridge.msdk.click.C16203m.a
        /* JADX INFO: renamed from: c */
        public final boolean mo111650c(String str) {
            return false;
        }
    };

    public C16201k(C16195b c16195b) {
        this.f122018b = c16195b.m111616a();
        this.f122019c = c16195b.m111622b();
        this.f122020d = c16195b.m111625c();
        this.f122021e = c16195b.m111628d();
        this.f122022f = c16195b.m111629e();
        this.f122023g = c16195b.m111630f();
        this.f122024h = c16195b.m111631g();
        this.f122025i = c16195b.m111633i();
        this.f122026j = c16195b.m111632h();
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0162 A[LOOP:0: B:16:0x003d->B:66:0x0162, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x015b A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private JumpLoaderResult m111638a(String str) {
        String scheme;
        String str2;
        int i3;
        String strM111641b = m111641b(str);
        JumpLoaderResult jumpLoaderResult = new JumpLoaderResult();
        C16202l c16202l = new C16202l();
        C16198h c16198h = new C16198h();
        String host = "";
        try {
            if (URLUtil.isNetworkUrl(strM111641b)) {
                URI uriCreate = URI.create(strM111641b);
                scheme = uriCreate.getScheme();
                try {
                    host = uriCreate.getHost();
                } catch (Exception e3) {
                    e = e3;
                    C16489af.m112967b("SocketRequestTask", e.getMessage());
                }
                str2 = host;
                host = scheme;
            } else {
                str2 = "";
            }
        } catch (Exception e4) {
            e = e4;
            scheme = "";
        }
        String strM111641b2 = strM111641b;
        for (int i4 = 0; i4 < 10; i4++) {
            if (this.mState != AbstractRunnableC16412a.b.RUNNING) {
                return null;
            }
            if (strM111641b2.startsWith("tcp")) {
                this.f122027k = c16202l.m111654a(strM111641b2, this.f122022f, this.f122023g, this.f122024h);
                i3 = 3;
            } else {
                this.f122027k = c16198h.m111635a(strM111641b2, this.f122023g, this.f122024h, this.f122022f);
                i3 = 1;
            }
            C16194a c16194a = this.f122027k;
            if (c16194a == null) {
                jumpLoaderResult.setUrl(strM111641b2);
                jumpLoaderResult.setSuccess(false);
                break;
            }
            if (!TextUtils.isEmpty(c16194a.f121997h)) {
                jumpLoaderResult.setUrl(strM111641b2);
                jumpLoaderResult.setExceptionMsg(this.f122027k.f121997h);
                jumpLoaderResult.setType(i3);
                jumpLoaderResult.setHeader(this.f122027k.m111615a());
                jumpLoaderResult.setSuccess(false);
                if (i4 != 0) {
                    break;
                }
                C16186a.m111564a().m111574a(strM111641b2, this.f122027k.f121997h, this.f122022f, this.f122021e, this.f122023g, this.f122024h, this.f122025i);
                break;
            }
            int i5 = this.f122027k.f121995f;
            if (i5 == 200) {
                jumpLoaderResult.setjumpDone(true);
                jumpLoaderResult.setUrl(strM111641b2);
                jumpLoaderResult.setSuccess(true);
                String str3 = this.f122027k.f121996g;
                jumpLoaderResult.setContent(str3 != null ? str3 : null);
                break;
            }
            if (i5 != 301 && i5 != 302 && i5 != 307) {
                jumpLoaderResult.setjumpDone(false);
                jumpLoaderResult.setUrl(strM111641b2);
                if (i4 != 0) {
                    break;
                }
                C16186a.m111564a().m111574a(strM111641b2, this.f122027k.f121997h, this.f122022f, this.f122021e, this.f122023g, this.f122024h, this.f122025i);
                break;
            }
            jumpLoaderResult.setSuccess(true);
            jumpLoaderResult.setIs302Jump(true);
            if (TextUtils.isEmpty(this.f122027k.f121990a)) {
                jumpLoaderResult.setjumpDone(true);
                jumpLoaderResult.setUrl(strM111641b2);
                break;
            }
            String str4 = this.f122027k.f121990a;
            if (str4.startsWith("http")) {
                if (C16493aj.a.m113014b(str4)) {
                    jumpLoaderResult.setjumpDone(true);
                    jumpLoaderResult.setUrl(str4);
                    break;
                }
                strM111641b2 = m111641b(str4);
            } else {
                if (!str4.startsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) || TextUtils.isEmpty(host) || TextUtils.isEmpty(str2)) {
                    jumpLoaderResult.setjumpDone(true);
                    jumpLoaderResult.setUrl(str4);
                    break;
                }
                str4 = host + "://" + str2 + str4;
                host = null;
                str2 = null;
                if (C16493aj.a.m113014b(str4)) {
                    jumpLoaderResult.setjumpDone(true);
                    jumpLoaderResult.setUrl(str4);
                    break;
                }
                strM111641b2 = m111641b(str4);
            }
        }
        return jumpLoaderResult;
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ boolean m111639a(C16201k c16201k, String str) {
        CampaignEx campaignEx = c16201k.f122022f;
        JumpLoaderResult jumpLoaderResult = c16201k.f122028l;
        if (!C16493aj.a.m113014b(jumpLoaderResult.getUrl())) {
            jumpLoaderResult.setCode(2);
            jumpLoaderResult.setUrl(str);
            return false;
        }
        jumpLoaderResult.setCode(1);
        jumpLoaderResult.setUrl(str);
        jumpLoaderResult.setjumpDone(true);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private String m111641b(String str) {
        if (this.f122026j) {
            String strM111259a = C16173b.m111259a(this.f122018b, str);
            if (!TextUtils.isEmpty(strM111259a)) {
                str = str + strM111259a;
            }
        }
        C16299b.m111872a();
        return str;
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ void m111642c(C16201k c16201k) {
        c16201k.f122017a.release();
    }

    /* JADX INFO: renamed from: a */
    public final void m111643a(InterfaceC16196f interfaceC16196f) {
        this.f122029m = interfaceC16196f;
    }

    /* JADX INFO: renamed from: a */
    public final void m111644a(InterfaceC16200j interfaceC16200j) {
        this.f122030n = interfaceC16200j;
    }

    @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
    public final void cancelTask() {
    }

    @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
    public final void pauseTask(boolean z2) {
    }

    @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
    public final void runTask() {
        InterfaceC16196f interfaceC16196f = this.f122029m;
        if (interfaceC16196f != null) {
            interfaceC16196f.mo111561a(null);
        }
        JumpLoaderResult jumpLoaderResult = new JumpLoaderResult();
        this.f122028l = jumpLoaderResult;
        jumpLoaderResult.setUrl(this.f122019c);
        JumpLoaderResult jumpLoaderResultM111638a = m111638a(this.f122019c);
        this.f122028l = jumpLoaderResultM111638a;
        if (jumpLoaderResultM111638a != null && !TextUtils.isEmpty(jumpLoaderResultM111638a.getExceptionMsg())) {
            this.f122028l.setSuccess(true);
        }
        if (this.mState != AbstractRunnableC16412a.b.RUNNING) {
            InterfaceC16200j interfaceC16200j = this.f122030n;
            if (interfaceC16200j != null) {
                interfaceC16200j.mo111636a(this.f122028l);
                return;
            }
            return;
        }
        if (!this.f122028l.isSuccess()) {
            InterfaceC16200j interfaceC16200j2 = this.f122030n;
            if (interfaceC16200j2 != null) {
                interfaceC16200j2.mo111636a(this.f122028l);
                return;
            }
            return;
        }
        C16194a c16194a = this.f122027k;
        if (c16194a != null) {
            this.f122028l.setStatusCode(c16194a.f121995f);
        }
        JumpLoaderResult jumpLoaderResult2 = this.f122028l;
        C16194a c16194a2 = this.f122027k;
        String str = this.f122020d;
        String str2 = this.f122021e;
        Context context = this.f122018b;
        C16203m.a aVar = this.f122031o;
        InterfaceC16200j interfaceC16200j3 = this.f122030n;
        Semaphore semaphore = this.f122017a;
        if (!C16493aj.a.m113014b(jumpLoaderResult2.getUrl()) && 200 == c16194a2.f121995f && !TextUtils.isEmpty(jumpLoaderResult2.getContent()) && !jumpLoaderResult2.getContent().contains("EXCEPTION_CAMPAIGN_NOT_ACTIVE")) {
            jumpLoaderResult2.setType(2);
            if (TextUtils.isEmpty(jumpLoaderResult2.getContent())) {
                try {
                    new C16203m().m111680a(str, str2, context, jumpLoaderResult2.getUrl(), aVar);
                } catch (Exception unused) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("TAG", "webview spider start error");
                    }
                }
            } else {
                new C16203m().m111681a(str, str2, context, jumpLoaderResult2.getUrl(), jumpLoaderResult2.getContent(), aVar);
            }
            semaphore.acquireUninterruptibly();
            return;
        }
        if (c16194a2 != null) {
            jumpLoaderResult2.setType(1);
            jumpLoaderResult2.setExceptionMsg(c16194a2.f121997h);
            jumpLoaderResult2.setStatusCode(c16194a2.f121995f);
            jumpLoaderResult2.setHeader(c16194a2.m111615a());
            jumpLoaderResult2.setContent(c16194a2.f121996g);
        }
        String url = jumpLoaderResult2.getUrl();
        if (C16493aj.a.m113014b(url)) {
            jumpLoaderResult2.setCode(1);
            jumpLoaderResult2.setUrl(url);
            jumpLoaderResult2.setjumpDone(true);
        } else {
            jumpLoaderResult2.setCode(2);
            jumpLoaderResult2.setUrl(url);
        }
        if (interfaceC16200j3 != null) {
            interfaceC16200j3.mo111636a(jumpLoaderResult2);
        }
    }
}
