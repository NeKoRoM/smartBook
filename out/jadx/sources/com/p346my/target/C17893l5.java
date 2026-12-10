package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.json.C13467f5;
import com.p346my.target.ads.Reward;
import com.p346my.target.common.MyTargetPrivacy;
import com.p346my.target.common.models.IAdLoadingError;
import com.p346my.target.mediation.MediationAdapter;
import com.p346my.target.mediation.MediationInterstitialAdAdapter;
import com.p346my.target.mediation.MyTargetInterstitialAdAdapter;

/* JADX INFO: renamed from: com.my.target.l5 */
/* JADX INFO: loaded from: classes13.dex */
public class C17893l5 extends AbstractC17876k5 implements InterfaceC17805g2 {

    /* JADX INFO: renamed from: k */
    public final InterfaceC17805g2.a f128455k;

    /* JADX INFO: renamed from: l */
    public InterfaceC17805g2.b f128456l;

    /* JADX INFO: renamed from: com.my.target.l5$a */
    /* JADX INFO: loaded from: classes10.dex */
    public class a implements MediationInterstitialAdAdapter.MediationInterstitialAdListener {

        /* JADX INFO: renamed from: a */
        public final C17859j5 f128457a;

        public a(C17859j5 c17859j5) {
            this.f128457a = c17859j5;
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onClick(MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            C17893l5 c17893l5 = C17893l5.this;
            if (c17893l5.f128376d != mediationInterstitialAdAdapter) {
                return;
            }
            Context contextM117127h = c17893l5.m117127h();
            if (contextM117127h != null) {
                C17779ea.m116730a(this.f128457a.m117069h().m116690b("click"), contextM117127h);
            }
            C17893l5.this.f128455k.onClick();
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onDismiss(MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            C17893l5 c17893l5 = C17893l5.this;
            if (c17893l5.f128376d != mediationInterstitialAdAdapter) {
                return;
            }
            c17893l5.f128455k.onDismiss();
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onDisplay(MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            C17893l5 c17893l5 = C17893l5.this;
            if (c17893l5.f128376d != mediationInterstitialAdAdapter) {
                return;
            }
            Context contextM117127h = c17893l5.m117127h();
            if (contextM117127h != null) {
                C17779ea.m116730a(this.f128457a.m117069h().m116690b(C13467f5.f100134u), contextM117127h);
            }
            C17893l5.this.f128455k.onDisplay();
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onLoad(MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            if (C17893l5.this.f128376d != mediationInterstitialAdAdapter) {
                return;
            }
            AbstractC17864ja.m117087a("MediationInterstitialAdEngine$AdapterListener: Data from " + this.f128457a.m117063b() + " ad network loaded successfully");
            C17893l5.this.m117119a(this.f128457a, true);
            C17893l5.this.f128455k.onLoad();
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onNoAd(IAdLoadingError iAdLoadingError, MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            if (C17893l5.this.f128376d != mediationInterstitialAdAdapter) {
                return;
            }
            AbstractC17864ja.m117087a("MediationInterstitialAdEngine$AdapterListener: No data from " + this.f128457a.m117063b() + " ad network - " + iAdLoadingError);
            C17893l5.this.m117119a(this.f128457a, false);
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onVideoCompleted(MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            C17893l5 c17893l5 = C17893l5.this;
            if (c17893l5.f128376d != mediationInterstitialAdAdapter) {
                return;
            }
            c17893l5.f128455k.onVideoCompleted();
            Context contextM117127h = C17893l5.this.m117127h();
            if (contextM117127h != null) {
                C17779ea.m116730a(this.f128457a.m117069h().m116690b("reward"), contextM117127h);
            }
            InterfaceC17805g2.b bVarM117248k = C17893l5.this.m117248k();
            if (bVarM117248k != null) {
                bVarM117248k.onReward(Reward.getDefault());
            }
        }
    }

    public C17893l5(C17842i5 c17842i5, C17853j c17853j, C18024s5.a aVar, InterfaceC17805g2.a aVar2) {
        super(c17842i5, c17853j, aVar);
        this.f128455k = aVar2;
    }

    /* JADX INFO: renamed from: a */
    public static C17893l5 m117245a(C17842i5 c17842i5, C17853j c17853j, C18024s5.a aVar, InterfaceC17805g2.a aVar2) {
        return new C17893l5(c17842i5, c17853j, aVar, aVar2);
    }

    @Override // com.p346my.target.InterfaceC17805g2
    /* JADX INFO: renamed from: a */
    public void mo116824a(Context context) {
        MediationAdapter mediationAdapter = this.f128376d;
        if (mediationAdapter == null) {
            AbstractC17864ja.m117088b("MediationInterstitialAdEngine: Error - can't show ad, adapter is not set");
            return;
        }
        try {
            ((MediationInterstitialAdAdapter) mediationAdapter).show(context);
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("MediationInterstitialAdEngine: Error - " + th);
        }
    }

    @Override // com.p346my.target.InterfaceC17805g2
    /* JADX INFO: renamed from: a */
    public void mo116825a(InterfaceC17805g2.b bVar) {
        this.f128456l = bVar;
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo117120a(MediationInterstitialAdAdapter mediationInterstitialAdAdapter, C17859j5 c17859j5, Context context) {
        AbstractC17876k5.a aVarM117129a = AbstractC17876k5.a.m117129a(c17859j5.m117066e(), c17859j5.m117065d(), c17859j5.m117064c(), this.f128373a.getCustomParams().getAge(), this.f128373a.getCustomParams().getGender(), MyTargetPrivacy.currentPrivacy(), TextUtils.isEmpty(this.f128380h) ? null : this.f128373a.getAdNetworkConfig(this.f128380h));
        if (mediationInterstitialAdAdapter instanceof MyTargetInterstitialAdAdapter) {
            AbstractC17985q abstractC17985qM117068g = c17859j5.m117068g();
            if (abstractC17985qM117068g instanceof C17807g4) {
                ((MyTargetInterstitialAdAdapter) mediationInterstitialAdAdapter).setSection((C17807g4) abstractC17985qM117068g);
            }
        }
        try {
            mediationInterstitialAdAdapter.load(aVarM117129a, new a(c17859j5), context);
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("MediationInterstitialAdEngine: Error - " + th);
        }
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: a */
    public boolean mo117121a(MediationAdapter mediationAdapter) {
        return mediationAdapter instanceof MediationInterstitialAdAdapter;
    }

    @Override // com.p346my.target.InterfaceC17805g2
    public void destroy() {
        MediationAdapter mediationAdapter = this.f128376d;
        if (mediationAdapter == null) {
            AbstractC17864ja.m117088b("MediationInterstitialAdEngine: Error - can't destroy ad, adapter is not set");
            return;
        }
        try {
            ((MediationInterstitialAdAdapter) mediationAdapter).destroy();
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("MediationInterstitialAdEngine: Error - " + th);
        }
        this.f128376d = null;
    }

    @Override // com.p346my.target.InterfaceC17805g2
    public void dismiss() {
        MediationAdapter mediationAdapter = this.f128376d;
        if (mediationAdapter == null) {
            AbstractC17864ja.m117088b("MediationInterstitialAdEngine: Error - can't dismiss ad, adapter is not set");
            return;
        }
        try {
            ((MediationInterstitialAdAdapter) mediationAdapter).dismiss();
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("MediationInterstitialAdEngine: Error - " + th);
        }
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: f */
    public void mo117125f() {
        this.f128455k.onNoAd(C17904m.f128510u);
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public MediationInterstitialAdAdapter mo117126g() {
        return new MyTargetInterstitialAdAdapter();
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC17805g2.b m117248k() {
        return this.f128456l;
    }
}
