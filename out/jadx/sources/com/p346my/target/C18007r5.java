package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.json.C13467f5;
import com.p346my.target.ads.MyTargetView;
import com.p346my.target.common.MyTargetPrivacy;
import com.p346my.target.common.models.IAdLoadingError;
import com.p346my.target.mediation.MediationAdapter;
import com.p346my.target.mediation.MediationStandardAdAdapter;
import com.p346my.target.mediation.MyTargetStandardAdAdapter;

/* JADX INFO: renamed from: com.my.target.r5 */
/* JADX INFO: loaded from: classes11.dex */
public class C18007r5 extends AbstractC17876k5 implements InterfaceC17856j2 {

    /* JADX INFO: renamed from: k */
    public final MyTargetView f129029k;

    /* JADX INFO: renamed from: l */
    public InterfaceC17856j2.a f129030l;

    /* JADX INFO: renamed from: com.my.target.r5$a */
    /* JADX INFO: loaded from: classes9.dex */
    public class a implements MediationStandardAdAdapter.MediationStandardAdListener {

        /* JADX INFO: renamed from: a */
        public final C17859j5 f129031a;

        public a(C17859j5 c17859j5) {
            this.f129031a = c17859j5;
        }

        @Override // com.my.target.mediation.MediationStandardAdAdapter.MediationStandardAdListener
        public void onClick(MediationStandardAdAdapter mediationStandardAdAdapter) {
            C18007r5 c18007r5 = C18007r5.this;
            if (c18007r5.f128376d != mediationStandardAdAdapter) {
                return;
            }
            Context contextM117127h = c18007r5.m117127h();
            if (contextM117127h != null) {
                C17779ea.m116730a(this.f129031a.m117069h().m116690b("click"), contextM117127h);
            }
            InterfaceC17856j2.a aVar = C18007r5.this.f129030l;
            if (aVar != null) {
                aVar.onClick();
            }
        }

        @Override // com.my.target.mediation.MediationStandardAdAdapter.MediationStandardAdListener
        public void onLoad(View view, MediationStandardAdAdapter mediationStandardAdAdapter) {
            if (C18007r5.this.f128376d != mediationStandardAdAdapter) {
                return;
            }
            AbstractC17864ja.m117087a("MediationStandardAdEngine: Data from " + this.f129031a.m117063b() + " ad network loaded successfully");
            C18007r5.this.m117119a(this.f129031a, true);
            C18007r5.this.m117740a(view);
            InterfaceC17856j2.a aVar = C18007r5.this.f129030l;
            if (aVar != null) {
                aVar.onLoad();
            }
        }

        @Override // com.my.target.mediation.MediationStandardAdAdapter.MediationStandardAdListener
        public void onNoAd(IAdLoadingError iAdLoadingError, MediationStandardAdAdapter mediationStandardAdAdapter) {
            if (C18007r5.this.f128376d != mediationStandardAdAdapter) {
                return;
            }
            AbstractC17864ja.m117087a("MediationStandardAdEngine: No data from " + this.f129031a.m117063b() + " ad network - " + iAdLoadingError);
            C18007r5.this.m117119a(this.f129031a, false);
        }

        @Override // com.my.target.mediation.MediationStandardAdAdapter.MediationStandardAdListener
        public void onShow(MediationStandardAdAdapter mediationStandardAdAdapter) {
            C18007r5 c18007r5 = C18007r5.this;
            if (c18007r5.f128376d != mediationStandardAdAdapter) {
                return;
            }
            Context contextM117127h = c18007r5.m117127h();
            if (contextM117127h != null) {
                C17779ea.m116730a(this.f129031a.m117069h().m116690b(C13467f5.f100134u), contextM117127h);
            }
            InterfaceC17856j2.a aVar = C18007r5.this.f129030l;
            if (aVar != null) {
                aVar.mo117032d();
            }
        }
    }

    public C18007r5(MyTargetView myTargetView, C17842i5 c17842i5, C17853j c17853j, C18024s5.a aVar) {
        super(c17842i5, c17853j, aVar);
        this.f129029k = myTargetView;
    }

    /* JADX INFO: renamed from: a */
    public static C18007r5 m117739a(MyTargetView myTargetView, C17842i5 c17842i5, C17853j c17853j, C18024s5.a aVar) {
        return new C18007r5(myTargetView, c17842i5, c17853j, aVar);
    }

    @Override // com.p346my.target.InterfaceC17856j2
    /* JADX INFO: renamed from: a */
    public void mo117023a() {
    }

    /* JADX INFO: renamed from: a */
    public void m117740a(View view) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        view.setLayoutParams(layoutParams);
        this.f129029k.removeAllViews();
        this.f129029k.addView(view);
    }

    @Override // com.p346my.target.InterfaceC17856j2
    /* JADX INFO: renamed from: a */
    public void mo117024a(MyTargetView.AdSize adSize) {
    }

    @Override // com.p346my.target.InterfaceC17856j2
    /* JADX INFO: renamed from: a */
    public void mo117025a(InterfaceC17856j2.a aVar) {
        this.f129030l = aVar;
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo117120a(MediationStandardAdAdapter mediationStandardAdAdapter, C17859j5 c17859j5, Context context) {
        AbstractC17876k5.a aVarM117129a = AbstractC17876k5.a.m117129a(c17859j5.m117066e(), c17859j5.m117065d(), c17859j5.m117064c(), this.f128373a.getCustomParams().getAge(), this.f128373a.getCustomParams().getGender(), MyTargetPrivacy.currentPrivacy(), TextUtils.isEmpty(this.f128380h) ? null : this.f128373a.getAdNetworkConfig(this.f128380h));
        if (mediationStandardAdAdapter instanceof MyTargetStandardAdAdapter) {
            AbstractC17985q abstractC17985qM117068g = c17859j5.m117068g();
            if (abstractC17985qM117068g instanceof C18125y9) {
                ((MyTargetStandardAdAdapter) mediationStandardAdAdapter).setSection((C18125y9) abstractC17985qM117068g);
            }
        }
        try {
            mediationStandardAdAdapter.load(aVarM117129a, this.f129029k.getSize(), new a(c17859j5), context);
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("MediationStandardAdEngine: Error - " + th);
        }
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: a */
    public boolean mo117121a(MediationAdapter mediationAdapter) {
        return mediationAdapter instanceof MediationStandardAdAdapter;
    }

    @Override // com.p346my.target.InterfaceC17856j2
    public void destroy() {
        if (this.f128376d == null) {
            AbstractC17864ja.m117088b("MediationStandardAdEngine: Error - can't destroy ad, adapter is not set");
            return;
        }
        this.f129029k.removeAllViews();
        try {
            ((MediationStandardAdAdapter) this.f128376d).destroy();
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("MediationStandardAdEngine: Error - " + th);
        }
        this.f128376d = null;
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: f */
    public void mo117125f() {
        InterfaceC17856j2.a aVar = this.f129030l;
        if (aVar != null) {
            aVar.onNoAd(C17904m.f128510u);
        }
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public MediationStandardAdAdapter mo117126g() {
        return new MyTargetStandardAdAdapter();
    }

    @Override // com.p346my.target.InterfaceC17856j2
    public void pause() {
    }

    @Override // com.p346my.target.InterfaceC17856j2
    public void prepare() {
        super.m117123b(this.f129029k.getContext());
    }

    @Override // com.p346my.target.InterfaceC17856j2
    public void start() {
    }

    @Override // com.p346my.target.InterfaceC17856j2
    public void stop() {
    }
}
