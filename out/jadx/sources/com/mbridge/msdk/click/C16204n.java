package com.mbridge.msdk.click;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.entity.C16194a;
import com.mbridge.msdk.click.entity.C16195b;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.p232a.C16186a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a;
import com.mbridge.msdk.foundation.same.p258e.C16413b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16493aj;
import com.mbridge.msdk.p229c.C16173b;
import com.mbridge.msdk.p244e.C16299b;
import com.unity3d.services.UnityAdsConstants;
import java.net.URI;
import java.util.concurrent.Semaphore;

/* JADX INFO: renamed from: com.mbridge.msdk.click.n */
/* JADX INFO: loaded from: classes10.dex */
public final class C16204n extends C16193e implements AbstractRunnableC16412a.a {

    /* JADX INFO: renamed from: a */
    private InterfaceC16196f f122067a;

    /* JADX INFO: renamed from: b */
    private JumpLoaderResult f122068b;

    /* JADX INFO: renamed from: d */
    private boolean f122070d;

    /* JADX INFO: renamed from: e */
    private Context f122071e;

    /* JADX INFO: renamed from: f */
    private C16413b f122072f;

    /* JADX INFO: renamed from: g */
    private C16194a f122073g;

    /* JADX INFO: renamed from: c */
    private boolean f122069c = true;

    /* JADX INFO: renamed from: h */
    private Handler f122074h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.mbridge.msdk.click.n$a */
    /* JADX INFO: loaded from: classes7.dex */
    private class a extends AbstractRunnableC16412a {

        /* JADX INFO: renamed from: c */
        private final Context f122079c;

        /* JADX INFO: renamed from: d */
        private String f122080d;

        /* JADX INFO: renamed from: e */
        private String f122081e;

        /* JADX INFO: renamed from: f */
        private String f122082f;

        /* JADX INFO: renamed from: g */
        private CampaignEx f122083g;

        /* JADX INFO: renamed from: h */
        private boolean f122084h;

        /* JADX INFO: renamed from: i */
        private boolean f122085i;

        /* JADX INFO: renamed from: j */
        private int f122086j;

        /* JADX INFO: renamed from: b */
        private final Semaphore f122078b = new Semaphore(0);

        /* JADX INFO: renamed from: k */
        private C16203m.a f122087k = new C16203m.a() { // from class: com.mbridge.msdk.click.n.a.1
            /* JADX INFO: renamed from: a */
            private void m111695a() {
                synchronized (C16204n.this) {
                    C16204n.this.f122068b.setSuccess(true);
                    a.m111692a(a.this);
                }
            }

            @Override // com.mbridge.msdk.click.C16203m.a
            /* JADX INFO: renamed from: a */
            public final void mo111646a(int i3, String str, String str2, String str3) {
                if (!TextUtils.isEmpty(str2)) {
                    C16204n.this.f122068b.setExceptionMsg(str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    C16204n.this.f122068b.setContent(str3);
                }
                a.m111693a(a.this, str);
                m111695a();
            }

            @Override // com.mbridge.msdk.click.C16203m.a
            /* JADX INFO: renamed from: a */
            public final void mo111647a(String str, boolean z2, String str2) {
                a.m111693a(a.this, str);
                C16204n.this.f122068b.setContent(str2);
                m111695a();
            }

            @Override // com.mbridge.msdk.click.C16203m.a
            /* JADX INFO: renamed from: a */
            public final boolean mo111648a(String str) {
                boolean zM111693a = a.m111693a(a.this, str);
                if (zM111693a) {
                    m111695a();
                }
                return zM111693a;
            }

            @Override // com.mbridge.msdk.click.C16203m.a
            /* JADX INFO: renamed from: b */
            public final boolean mo111649b(String str) {
                boolean zM111693a = a.m111693a(a.this, str);
                if (zM111693a) {
                    m111695a();
                }
                return zM111693a;
            }

            @Override // com.mbridge.msdk.click.C16203m.a
            /* JADX INFO: renamed from: c */
            public final boolean mo111650c(String str) {
                return false;
            }
        };

        public a(Context context, String str, String str2, String str3, CampaignEx campaignEx, boolean z2, boolean z3, int i3) {
            this.f122079c = context;
            this.f122080d = str;
            this.f122081e = str2;
            this.f122082f = str3;
            this.f122083g = campaignEx;
            this.f122084h = z2;
            this.f122085i = z3;
            this.f122086j = i3;
        }

        /* JADX INFO: renamed from: a */
        private JumpLoaderResult m111691a(String str, boolean z2, boolean z3, CampaignEx campaignEx, int i3) {
            String scheme;
            String str2;
            String str3 = str;
            String host = "";
            if (C16204n.this.f122070d) {
                String strM111259a = C16173b.m111259a(this.f122079c, str3);
                if (!TextUtils.isEmpty(strM111259a)) {
                    str3 = str3 + strM111259a;
                }
            }
            String str4 = str3;
            C16299b.m111872a();
            JumpLoaderResult jumpLoaderResult = new JumpLoaderResult();
            C16198h c16198h = new C16198h();
            try {
                if (m111694a(str4)) {
                    str2 = "";
                } else {
                    URI uriCreate = URI.create(str4);
                    scheme = uriCreate.getScheme();
                    try {
                        host = uriCreate.getHost();
                    } catch (Exception e3) {
                        e = e3;
                        e.printStackTrace();
                    }
                    str2 = host;
                    host = scheme;
                }
            } catch (Exception e4) {
                e = e4;
                scheme = "";
            }
            String str5 = str4;
            String scheme2 = host;
            String host2 = str2;
            for (int i4 = 0; i4 < 10; i4++) {
                if (!C16204n.this.f122069c) {
                    return null;
                }
                C16204n.this.f122073g = c16198h.m111635a(str5, z2, z3, campaignEx);
                if (C16204n.this.f122073g == null) {
                    jumpLoaderResult.setUrl(str5);
                    jumpLoaderResult.setSuccess(false);
                    jumpLoaderResult.setMsg("request url is invalided");
                    break;
                }
                if (!TextUtils.isEmpty(C16204n.this.f122073g.f121997h)) {
                    jumpLoaderResult.setUrl(str5);
                    jumpLoaderResult.setExceptionMsg(C16204n.this.f122073g.f121997h);
                    jumpLoaderResult.setType(1);
                    jumpLoaderResult.setHeader(C16204n.this.f122073g.m111615a());
                    jumpLoaderResult.setSuccess(false);
                    if (i4 != 0) {
                        break;
                    }
                    C16186a.m111564a().m111574a(str5, C16204n.this.f122073g.f121997h, campaignEx, this.f122082f, z2, z3, i3);
                    break;
                }
                jumpLoaderResult.setSuccess(true);
                int i5 = C16204n.this.f122073g.f121995f;
                if (i5 != 301 && i5 != 302 && i5 != 307) {
                    if (C16204n.this.f122073g.f121995f != 200) {
                        jumpLoaderResult.setjumpDone(false);
                        jumpLoaderResult.setUrl(str5);
                        if (i4 != 0) {
                            break;
                        }
                        C16186a.m111564a().m111574a(str5, "error code:" + C16204n.this.f122073g.f121995f, campaignEx, this.f122082f, z2, z3, i3);
                        break;
                    }
                    jumpLoaderResult.setjumpDone(true);
                    jumpLoaderResult.setUrl(str5);
                    jumpLoaderResult.setContent(C16204n.this.f122073g.f121996g);
                    break;
                }
                jumpLoaderResult.setIs302Jump(true);
                if (TextUtils.isEmpty(C16204n.this.f122073g.f121990a)) {
                    jumpLoaderResult.setjumpDone(true);
                    jumpLoaderResult.setUrl(str5);
                    break;
                }
                str5 = C16204n.this.f122073g.f121990a;
                if (m111694a(str5)) {
                    if (!str5.startsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) || TextUtils.isEmpty(scheme2) || TextUtils.isEmpty(host2)) {
                        jumpLoaderResult.setjumpDone(true);
                        jumpLoaderResult.setUrl(str5);
                        break;
                    }
                    str5 = scheme2 + "://" + host2 + str5;
                    host2 = null;
                    scheme2 = null;
                } else if (!m111694a(str5)) {
                    try {
                        URI uriCreate2 = URI.create(str5);
                        scheme2 = uriCreate2.getScheme();
                        host2 = uriCreate2.getHost();
                    } catch (Exception e5) {
                        e5.printStackTrace();
                    }
                }
                if (C16493aj.a.m113014b(str5)) {
                    jumpLoaderResult.setjumpDone(true);
                    jumpLoaderResult.setUrl(str5);
                    break;
                }
                if (C16204n.this.f122070d) {
                    String strM111259a2 = C16173b.m111259a(this.f122079c, str5);
                    if (!TextUtils.isEmpty(strM111259a2)) {
                        str5 = str5 + strM111259a2;
                    }
                }
                C16299b.m111872a();
            }
            return jumpLoaderResult;
        }

        /* JADX INFO: renamed from: a */
        static /* synthetic */ void m111692a(a aVar) {
            aVar.f122078b.release();
        }

        /* JADX INFO: renamed from: a */
        static /* synthetic */ boolean m111693a(a aVar, String str) {
            return C16205o.m111696a(str, aVar.f122083g, C16204n.this.f122068b);
        }

        /* JADX INFO: renamed from: a */
        private boolean m111694a(String str) {
            return !URLUtil.isNetworkUrl(str);
        }

        @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
        public final void cancelTask() {
        }

        @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
        public final void pauseTask(boolean z2) {
        }

        @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
        public final void runTask() {
            if (C16204n.this.f122067a != null) {
                C16204n.this.f122067a.mo111561a(null);
            }
            C16204n.this.f122068b = new JumpLoaderResult();
            C16204n.this.f122068b.setUrl(this.f122080d);
            C16204n.this.f122068b = m111691a(this.f122080d, this.f122084h, this.f122085i, this.f122083g, this.f122086j);
            if (!TextUtils.isEmpty(C16204n.this.f122068b.getExceptionMsg())) {
                C16204n.this.f122068b.setSuccess(true);
            }
            if (C16204n.this.f122069c && C16204n.this.f122068b.isSuccess()) {
                if (C16204n.this.f122073g != null) {
                    C16204n.this.f122068b.setStatusCode(C16204n.this.f122073g.f121995f);
                }
                CampaignEx campaignEx = this.f122083g;
                JumpLoaderResult jumpLoaderResult = C16204n.this.f122068b;
                C16194a c16194a = C16204n.this.f122073g;
                String str = this.f122081e;
                String str2 = this.f122082f;
                Context context = this.f122079c;
                C16203m.a aVar = this.f122087k;
                Semaphore semaphore = this.f122078b;
                if (C16493aj.a.m113014b(jumpLoaderResult.getUrl()) || 200 != c16194a.f121995f || TextUtils.isEmpty(jumpLoaderResult.getContent()) || jumpLoaderResult.getContent().contains("EXCEPTION_CAMPAIGN_NOT_ACTIVE")) {
                    if (c16194a != null) {
                        jumpLoaderResult.setType(1);
                        jumpLoaderResult.setExceptionMsg(c16194a.f121997h);
                        jumpLoaderResult.setStatusCode(c16194a.f121995f);
                        jumpLoaderResult.setHeader(c16194a.m111615a());
                        jumpLoaderResult.setContent(c16194a.f121996g);
                    }
                    C16205o.m111696a(jumpLoaderResult.getUrl(), campaignEx, jumpLoaderResult);
                    return;
                }
                jumpLoaderResult.setType(2);
                if (TextUtils.isEmpty(jumpLoaderResult.getContent())) {
                    try {
                        new C16203m().m111680a(str, str2, context, jumpLoaderResult.getUrl(), aVar);
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("WebViewSpiderLoaderDiff", e3.getMessage());
                        }
                    }
                } else {
                    new C16203m().m111681a(str, str2, context, jumpLoaderResult.getUrl(), jumpLoaderResult.getContent(), aVar);
                }
                semaphore.acquireUninterruptibly();
            }
        }
    }

    public C16204n(Context context) {
        this.f122071e = context;
        this.f122072f = new C16413b(context, 2);
    }

    @Override // com.mbridge.msdk.click.C16193e
    /* JADX INFO: renamed from: a */
    public final void mo111612a() {
        this.f122069c = false;
    }

    @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a.a
    /* JADX INFO: renamed from: a */
    public final void mo111689a(AbstractRunnableC16412a.b bVar) {
        if (bVar == AbstractRunnableC16412a.b.FINISH && this.f122069c) {
            this.f122074h.post(new Runnable() { // from class: com.mbridge.msdk.click.n.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (C16204n.this.f122067a != null) {
                        if (C16204n.this.f122068b.isSuccess()) {
                            C16204n.this.f122067a.mo111563b(C16204n.this.f122068b);
                        } else {
                            C16204n.this.f122067a.mo111562a(C16204n.this.f122068b, C16204n.this.f122068b.getMsg());
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public final void m111690a(String str, InterfaceC16196f interfaceC16196f, boolean z2, String str2, String str3, CampaignEx campaignEx, boolean z3, boolean z4, int i3) {
        AbstractRunnableC16412a aVar;
        this.f122067a = interfaceC16196f;
        this.f122070d = z2;
        C16195b c16195b = new C16195b();
        c16195b.m111618a(this.f122071e);
        c16195b.m111620a(str);
        c16195b.m111627c(z2);
        c16195b.m111623b(str2);
        c16195b.m111626c(str3);
        c16195b.m111619a(campaignEx);
        c16195b.m111621a(z3);
        c16195b.m111624b(z4);
        c16195b.m111617a(i3);
        if (str.startsWith("tcp")) {
            C16201k c16201k = new C16201k(c16195b);
            c16201k.m111643a(this.f122067a);
            c16201k.m111644a(new InterfaceC16200j() { // from class: com.mbridge.msdk.click.n.1
                @Override // com.mbridge.msdk.click.InterfaceC16200j
                /* JADX INFO: renamed from: a */
                public final void mo111636a(JumpLoaderResult jumpLoaderResult) {
                    C16204n.this.f122068b = jumpLoaderResult;
                }
            });
            aVar = c16201k;
        } else {
            aVar = new a(this.f122071e, str, str2, str3, campaignEx, z3, z4, i3);
        }
        this.f122072f.m112548a(aVar, this);
    }
}
