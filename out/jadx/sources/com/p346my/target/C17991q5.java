package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.json.C13467f5;
import com.p346my.target.ads.Reward;
import com.p346my.target.common.MyTargetPrivacy;
import com.p346my.target.common.models.IAdLoadingError;
import com.p346my.target.mediation.MediationAdapter;
import com.p346my.target.mediation.MediationRewardedAdAdapter;
import com.p346my.target.mediation.MyTargetRewardedAdAdapter;

/* JADX INFO: renamed from: com.my.target.q5 */
/* JADX INFO: loaded from: classes13.dex */
public class C17991q5 extends AbstractC17876k5 implements InterfaceC17805g2 {

    /* JADX INFO: renamed from: k */
    public final InterfaceC17805g2.a f128900k;

    /* JADX INFO: renamed from: l */
    public InterfaceC17805g2.b f128901l;

    /* JADX INFO: renamed from: com.my.target.q5$a */
    /* JADX INFO: loaded from: classes10.dex */
    public class a implements MediationRewardedAdAdapter.MediationRewardedAdListener {

        /* JADX INFO: renamed from: a */
        public final C17859j5 f128902a;

        public a(C17859j5 c17859j5) {
            this.f128902a = c17859j5;
        }

        @Override // com.my.target.mediation.MediationRewardedAdAdapter.MediationRewardedAdListener
        public void onClick(MediationRewardedAdAdapter mediationRewardedAdAdapter) {
            C17991q5 c17991q5 = C17991q5.this;
            if (c17991q5.f128376d != mediationRewardedAdAdapter) {
                return;
            }
            Context contextM117127h = c17991q5.m117127h();
            if (contextM117127h != null) {
                C17779ea.m116730a(this.f128902a.m117069h().m116690b("click"), contextM117127h);
            }
            C17991q5.this.f128900k.onClick();
        }

        @Override // com.my.target.mediation.MediationRewardedAdAdapter.MediationRewardedAdListener
        public void onDismiss(MediationRewardedAdAdapter mediationRewardedAdAdapter) {
            C17991q5 c17991q5 = C17991q5.this;
            if (c17991q5.f128376d != mediationRewardedAdAdapter) {
                return;
            }
            c17991q5.f128900k.onDismiss();
        }

        @Override // com.my.target.mediation.MediationRewardedAdAdapter.MediationRewardedAdListener
        public void onDisplay(MediationRewardedAdAdapter mediationRewardedAdAdapter) {
            C17991q5 c17991q5 = C17991q5.this;
            if (c17991q5.f128376d != mediationRewardedAdAdapter) {
                return;
            }
            Context contextM117127h = c17991q5.m117127h();
            if (contextM117127h != null) {
                C17779ea.m116730a(this.f128902a.m117069h().m116690b(C13467f5.f100134u), contextM117127h);
            }
            C17991q5.this.f128900k.onDisplay();
        }

        @Override // com.my.target.mediation.MediationRewardedAdAdapter.MediationRewardedAdListener
        public void onLoad(MediationRewardedAdAdapter mediationRewardedAdAdapter) {
            if (C17991q5.this.f128376d != mediationRewardedAdAdapter) {
                return;
            }
            AbstractC17864ja.m117087a("MediationRewardedAdEngine$AdapterListener: Data from " + this.f128902a.m117063b() + " ad network loaded successfully");
            C17991q5.this.m117119a(this.f128902a, true);
            C17991q5.this.f128900k.onLoad();
        }

        @Override // com.my.target.mediation.MediationRewardedAdAdapter.MediationRewardedAdListener
        public void onNoAd(IAdLoadingError iAdLoadingError, MediationRewardedAdAdapter mediationRewardedAdAdapter) {
            if (C17991q5.this.f128376d != mediationRewardedAdAdapter) {
                return;
            }
            AbstractC17864ja.m117087a("MediationRewardedAdEngine$AdapterListener: No data from " + this.f128902a.m117063b() + " ad network - " + iAdLoadingError);
            C17991q5.this.m117119a(this.f128902a, false);
        }

        @Override // com.my.target.mediation.MediationRewardedAdAdapter.MediationRewardedAdListener
        public void onReward(Reward reward, MediationRewardedAdAdapter mediationRewardedAdAdapter) {
        }
    }

    public C17991q5(C17842i5 c17842i5, C17853j c17853j, C18024s5.a aVar, InterfaceC17805g2.a aVar2) {
        super(c17842i5, c17853j, aVar);
        this.f128900k = aVar2;
    }

    /* JADX INFO: renamed from: a */
    public static C17991q5 m117668a(C17842i5 c17842i5, C17853j c17853j, C18024s5.a aVar, InterfaceC17805g2.a aVar2) {
        return new C17991q5(c17842i5, c17853j, aVar, aVar2);
    }

    @Override // com.p346my.target.InterfaceC17805g2
    /* JADX INFO: renamed from: a */
    public void mo116824a(Context context) {
        MediationAdapter mediationAdapter = this.f128376d;
        if (mediationAdapter == null) {
            AbstractC17864ja.m117088b("MediationRewardedAdEngine: Error - can't show ad, adapter is not set");
            return;
        }
        try {
            ((MediationRewardedAdAdapter) mediationAdapter).show(context);
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("MediationRewardedAdEngine: Error - " + th);
        }
    }

    @Override // com.p346my.target.InterfaceC17805g2
    /* JADX INFO: renamed from: a */
    public void mo116825a(InterfaceC17805g2.b bVar) {
        this.f128901l = bVar;
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo117120a(MediationRewardedAdAdapter mediationRewardedAdAdapter, C17859j5 c17859j5, Context context) {
        AbstractC17876k5.a aVarM117129a = AbstractC17876k5.a.m117129a(c17859j5.m117066e(), c17859j5.m117065d(), c17859j5.m117064c(), this.f128373a.getCustomParams().getAge(), this.f128373a.getCustomParams().getGender(), MyTargetPrivacy.currentPrivacy(), TextUtils.isEmpty(this.f128380h) ? null : this.f128373a.getAdNetworkConfig(this.f128380h));
        if (mediationRewardedAdAdapter instanceof MyTargetRewardedAdAdapter) {
            AbstractC17985q abstractC17985qM117068g = c17859j5.m117068g();
            if (abstractC17985qM117068g instanceof C17807g4) {
                ((MyTargetRewardedAdAdapter) mediationRewardedAdAdapter).setSection((C17807g4) abstractC17985qM117068g);
            }
        }
        try {
            mediationRewardedAdAdapter.load(aVarM117129a, new a(c17859j5), context);
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("MediationRewardedAdEngine: Error - " + th);
        }
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: a */
    public boolean mo117121a(MediationAdapter mediationAdapter) {
        return mediationAdapter instanceof MediationRewardedAdAdapter;
    }

    @Override // com.p346my.target.InterfaceC17805g2
    public void destroy() {
        MediationAdapter mediationAdapter = this.f128376d;
        if (mediationAdapter == null) {
            AbstractC17864ja.m117088b("MediationRewardedAdEngine: Error - can't destroy ad, adapter is not set");
            return;
        }
        try {
            ((MediationRewardedAdAdapter) mediationAdapter).destroy();
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("MediationRewardedAdEngine: Error - " + th);
        }
        this.f128376d = null;
    }

    @Override // com.p346my.target.InterfaceC17805g2
    public void dismiss() {
        MediationAdapter mediationAdapter = this.f128376d;
        if (mediationAdapter == null) {
            AbstractC17864ja.m117088b("MediationRewardedAdEngine: Error - can't dismiss ad, adapter is not set");
            return;
        }
        try {
            ((MediationRewardedAdAdapter) mediationAdapter).dismiss();
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("MediationRewardedAdEngine: Error - " + th);
        }
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: f */
    public void mo117125f() {
        this.f128900k.onNoAd(C17904m.f128510u);
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public MediationRewardedAdAdapter mo117126g() {
        return new MyTargetRewardedAdAdapter();
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC17805g2.b m117671k() {
        return this.f128901l;
    }
}
