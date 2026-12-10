package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.network.C5052a;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.json.C13293am;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.applovin.impl.dn */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC4295dn extends AbstractRunnableC5321yl implements C4276d4.e {

    /* JADX INFO: renamed from: h */
    private final C5052a f54015h;

    /* JADX INFO: renamed from: i */
    private final C4276d4.e f54016i;

    /* JADX INFO: renamed from: j */
    private C5137tm.b f54017j;

    /* JADX INFO: renamed from: k */
    private C5097sj f54018k;

    /* JADX INFO: renamed from: l */
    private C5097sj f54019l;

    /* JADX INFO: renamed from: m */
    protected C4276d4.b f54020m;

    /* JADX INFO: renamed from: com.applovin.impl.dn$a */
    /* JADX INFO: loaded from: classes.dex */
    class a implements C4276d4.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5018j f54021a;

        a(C5018j c5018j) {
            this.f54021a = c5018j;
        }

        @Override // com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a */
        public void mo47088a(String str, int i3, String str2, Object obj) {
            long millis;
            boolean z2 = false;
            boolean z3 = i3 < 200 || i3 >= 500;
            boolean z4 = i3 == 429;
            boolean z5 = i3 != -1009 || AbstractC4295dn.this.f54015h.m52279q();
            boolean z6 = (i3 == -900 || i3 == -1000) ? false : true;
            if (!z5 || !z6 || (!z3 && !z4 && !AbstractC4295dn.this.f54015h.m52278p())) {
                AbstractC4295dn abstractC4295dn = AbstractC4295dn.this;
                abstractC4295dn.mo47088a(abstractC4295dn.f54015h.m52268f(), i3, str2, obj);
                return;
            }
            String strM52260a = AbstractC4295dn.this.f54015h.m52260a();
            if (AbstractC4295dn.this.f54015h.m52272j() <= 0) {
                if (strM52260a == null || !strM52260a.equals(AbstractC4295dn.this.f54015h.m52268f())) {
                    AbstractC4295dn abstractC4295dn2 = AbstractC4295dn.this;
                    abstractC4295dn2.m47366a(abstractC4295dn2.f54018k);
                } else {
                    AbstractC4295dn abstractC4295dn3 = AbstractC4295dn.this;
                    abstractC4295dn3.m47366a(abstractC4295dn3.f54019l);
                }
                AbstractC4295dn abstractC4295dn4 = AbstractC4295dn.this;
                abstractC4295dn4.mo47088a(abstractC4295dn4.f54015h.m52268f(), i3, str2, obj);
                return;
            }
            C5030n c5030n = AbstractC4295dn.this.f60698c;
            if (C5030n.m52216a()) {
                AbstractC4295dn abstractC4295dn5 = AbstractC4295dn.this;
                abstractC4295dn5.f60698c.m52234k(abstractC4295dn5.f60697b, "Unable to send request due to server failure (code " + i3 + "). " + AbstractC4295dn.this.f54015h.m52272j() + " attempts left, retrying in " + TimeUnit.MILLISECONDS.toSeconds(AbstractC4295dn.this.f54015h.m52273k()) + " seconds...");
            }
            int iM52272j = AbstractC4295dn.this.f54015h.m52272j() - 1;
            AbstractC4295dn.this.f54015h.m52261a(iM52272j);
            if (iM52272j == 0) {
                AbstractC4295dn abstractC4295dn6 = AbstractC4295dn.this;
                abstractC4295dn6.m47366a(abstractC4295dn6.f54018k);
                if (StringUtils.isValidString(strM52260a) && strM52260a.length() >= 4) {
                    C5030n c5030n2 = AbstractC4295dn.this.f60698c;
                    if (C5030n.m52216a()) {
                        AbstractC4295dn abstractC4295dn7 = AbstractC4295dn.this;
                        abstractC4295dn7.f60698c.m52231d(abstractC4295dn7.f60697b, "Switching to backup endpoint " + strM52260a);
                    }
                    AbstractC4295dn.this.f54015h.m52262a(strM52260a);
                    z2 = true;
                }
            }
            if (((Boolean) this.f54021a.m52027a(C5097sj.f58970i3)).booleanValue() && z2) {
                millis = 0;
            } else {
                millis = AbstractC4295dn.this.f54015h.m52276n() ? TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, AbstractC4295dn.this.f54015h.m52265c())) : AbstractC4295dn.this.f54015h.m52273k();
            }
            C5137tm c5137tmM52066i0 = this.f54021a.m52066i0();
            AbstractC4295dn abstractC4295dn8 = AbstractC4295dn.this;
            c5137tmM52066i0.m52700a(abstractC4295dn8, abstractC4295dn8.f54017j, millis);
        }

        @Override // com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a */
        public void mo47089a(String str, Object obj, int i3) {
            AbstractC4295dn.this.f54015h.m52261a(0);
            AbstractC4295dn.this.mo47089a(str, obj, i3);
        }
    }

    public AbstractC4295dn(C5052a c5052a, C5018j c5018j) {
        this(c5052a, c5018j, false);
    }

    public AbstractC4295dn(C5052a c5052a, C5018j c5018j, boolean z2) {
        super("TaskRepeatRequest", c5018j, z2);
        this.f54017j = C5137tm.b.OTHER;
        this.f54018k = null;
        this.f54019l = null;
        if (c5052a == null) {
            throw new IllegalArgumentException("No request specified");
        }
        m54184a(c5052a.m52268f());
        this.f54015h = c5052a;
        this.f54020m = new C4276d4.b();
        this.f54016i = new a(c5018j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m47366a(C5097sj c5097sj) {
        if (c5097sj != null) {
            m54187b().m52061g0().m52658a(c5097sj, c5097sj.m52517a());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m47370a(C5137tm.b bVar) {
        this.f54017j = bVar;
    }

    @Override // com.applovin.impl.C4276d4.e
    /* JADX INFO: renamed from: a */
    public abstract void mo47088a(String str, int i3, String str2, Object obj);

    @Override // com.applovin.impl.C4276d4.e
    /* JADX INFO: renamed from: a */
    public abstract void mo47089a(String str, Object obj, int i3);

    /* JADX INFO: renamed from: b */
    public void m47371b(C5097sj c5097sj) {
        this.f54019l = c5097sj;
    }

    /* JADX INFO: renamed from: c */
    public void m47372c(C5097sj c5097sj) {
        this.f54018k = c5097sj;
    }

    @Override // java.lang.Runnable
    public void run() {
        C4276d4 c4276d4M52085t = m54187b().m52085t();
        if (!m54187b().m52090v0() && !m54187b().m52084s0()) {
            C5030n.m52223h("AppLovinSdk", "AppLovin SDK is disabled");
            mo47088a(this.f54015h.m52268f(), -22, null, null);
        } else if (!StringUtils.isValidString(this.f54015h.m52268f()) || this.f54015h.m52268f().length() < 4) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Task has an invalid or null request endpoint.");
            }
            mo47088a(this.f54015h.m52268f(), AppLovinErrorCodes.INVALID_URL, null, null);
        } else {
            if (TextUtils.isEmpty(this.f54015h.m52270h())) {
                this.f54015h.m52264b(this.f54015h.m52263b() != null ? C13293am.f99295b : C13293am.f99294a);
            }
            c4276d4M52085t.m47075a(this.f54015h, this.f54020m, this.f54016i);
        }
    }
}
