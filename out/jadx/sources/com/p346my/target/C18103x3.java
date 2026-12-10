package com.p346my.target;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.google.android.gms.games.GamesStatusCodes;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.p346my.target.ads.Reward;
import com.p346my.target.common.MyTargetActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.my.target.x3 */
/* JADX INFO: loaded from: classes9.dex */
public final class C18103x3 extends AbstractC18055u3 {

    /* JADX INFO: renamed from: h */
    public final C18087w3 f129464h;

    /* JADX INFO: renamed from: i */
    public final C17807g4 f129465i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f129466j;

    /* JADX INFO: renamed from: k */
    public WeakReference f129467k;

    /* JADX INFO: renamed from: l */
    public C17727bb f129468l;

    /* JADX INFO: renamed from: m */
    public final C18126ya f129469m;

    /* JADX INFO: renamed from: n */
    public C18009r7 f129470n;

    /* JADX INFO: renamed from: com.my.target.x3$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static class a implements InterfaceC18120y4.a {

        /* JADX INFO: renamed from: a */
        public final C18103x3 f129471a;

        /* JADX INFO: renamed from: b */
        public final C18087w3 f129472b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC17805g2.a f129473c;

        public a(C18103x3 c18103x3, C18087w3 c18087w3, InterfaceC17805g2.a aVar) {
            this.f129471a = c18103x3;
            this.f129472b = c18087w3;
            this.f129473c = aVar;
        }

        /* JADX INFO: renamed from: a */
        public void m118210a() {
            this.f129471a.dismiss();
        }

        @Override // com.p346my.target.InterfaceC18120y4.a
        /* JADX INFO: renamed from: a */
        public void mo116584a(WebView webView) {
            this.f129471a.m118205a(webView);
        }

        @Override // com.p346my.target.InterfaceC18120y4.a
        /* JADX INFO: renamed from: a */
        public void mo116585a(C17721b5 c17721b5) {
            this.f129471a.m118005a(this.f129472b, c17721b5);
            m118210a();
        }

        @Override // com.p346my.target.InterfaceC18120y4.a
        /* JADX INFO: renamed from: a */
        public void mo116586a(AbstractC17715b abstractC17715b, float f3, float f4, Context context) {
            this.f129471a.m118203a(f3, f4, context);
        }

        @Override // com.p346my.target.InterfaceC17956o4.a
        /* JADX INFO: renamed from: a */
        public void mo116422a(AbstractC17715b abstractC17715b, Context context) {
            this.f129471a.m118004a(abstractC17715b, context);
        }

        @Override // com.p346my.target.InterfaceC17956o4.a
        /* JADX INFO: renamed from: a */
        public void mo116423a(AbstractC17715b abstractC17715b, View view) {
            AbstractC17864ja.m117087a("InterstitialAdHtmlEngine$InterstitialWebViewPresenterListener: Ad shown, banner Id = " + this.f129472b.getId());
            this.f129471a.m118206a(abstractC17715b, view);
        }

        @Override // com.p346my.target.InterfaceC17956o4.a
        /* JADX INFO: renamed from: a */
        public void mo116424a(AbstractC17715b abstractC17715b, String str, int i3, Context context) {
            C18116y0 c18116y0M118265a = C18116y0.m118265a();
            if (TextUtils.isEmpty(str)) {
                c18116y0M118265a.m118268a(this.f129472b, i3, context);
            } else {
                c18116y0M118265a.m118270a(this.f129472b, str, i3, context);
            }
            this.f129473c.onClick();
        }

        @Override // com.p346my.target.InterfaceC18120y4.a
        /* JADX INFO: renamed from: a */
        public void mo116587a(AbstractC17715b abstractC17715b, String str, Context context) {
            this.f129471a.m118207a(abstractC17715b, str, context);
        }

        @Override // com.p346my.target.InterfaceC18120y4.a
        /* JADX INFO: renamed from: a */
        public void mo116588a(String str) {
            this.f129471a.dismiss();
        }

        @Override // com.p346my.target.InterfaceC18120y4.a
        /* JADX INFO: renamed from: b */
        public void mo116589b(Context context) {
            this.f129471a.m118208b(context);
        }

        @Override // com.p346my.target.InterfaceC17956o4.a
        /* JADX INFO: renamed from: b */
        public void mo116425b(AbstractC17715b abstractC17715b, Context context) {
            C17779ea.m116730a(abstractC17715b.getStatHolder().m116690b("closedByUser"), context);
            this.f129471a.dismiss();
        }
    }

    public C18103x3(C18087w3 c18087w3, C17807g4 c17807g4, InterfaceC17805g2.a aVar) {
        super(aVar);
        this.f129464h = c18087w3;
        this.f129465i = c17807g4;
        this.f129469m = C18126ya.m118371a(c18087w3.getStatHolder());
        ArrayList arrayList = new ArrayList();
        this.f129466j = arrayList;
        arrayList.addAll(c18087w3.getStatHolder().m116684a());
    }

    /* JADX INFO: renamed from: a */
    public static C18103x3 m118202a(C18087w3 c18087w3, C17807g4 c17807g4, InterfaceC17805g2.a aVar) {
        return new C18103x3(c18087w3, c17807g4, aVar);
    }

    /* JADX INFO: renamed from: a */
    public void m118203a(float f3, float f4, Context context) {
        if (this.f129466j.isEmpty()) {
            return;
        }
        float f5 = f4 - f3;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f129466j.iterator();
        while (it.hasNext()) {
            C17724b8 c17724b8 = (C17724b8) it.next();
            float fM116515e = c17724b8.m116515e();
            if (fM116515e < 0.0f && c17724b8.m116514d() >= 0.0f) {
                fM116515e = (f4 / 100.0f) * c17724b8.m116514d();
            }
            if (fM116515e >= 0.0f && fM116515e <= f5) {
                arrayList.add(c17724b8);
                it.remove();
            }
        }
        C17779ea.m116730a(arrayList, context);
    }

    /* JADX INFO: renamed from: a */
    public final void m118204a(ViewGroup viewGroup) {
        this.f129470n = C18009r7.m117750a(this.f129464h, 1, null, viewGroup.getContext());
        InterfaceC18120y4 interfaceC18120y4M117370a = CampaignEx.JSON_KEY_MRAID.equals(this.f129464h.getType()) ? C17926n4.m117370a(viewGroup.getContext()) : C17841i4.m116977a(viewGroup.getContext());
        this.f129467k = new WeakReference(interfaceC18120y4M117370a);
        interfaceC18120y4M117370a.mo116983a(new a(this, this.f129464h, this.f129256a));
        interfaceC18120y4M117370a.mo116982a(this.f129465i, this.f129464h);
        viewGroup.addView(interfaceC18120y4M117370a.mo116988j(), new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: a */
    public void m118205a(WebView webView) {
        InterfaceC18120y4 interfaceC18120y4M118209e;
        if (this.f129470n == null || (interfaceC18120y4M118209e = m118209e()) == null) {
            return;
        }
        this.f129470n.m117759a(webView, new C18009r7.b[0]);
        View closeButton = interfaceC18120y4M118209e.getCloseButton();
        if (closeButton != null) {
            this.f129470n.m117761a(new C18009r7.b(closeButton, 0));
        }
        this.f129470n.m117764c();
    }

    /* JADX INFO: renamed from: a */
    public void m118206a(AbstractC17715b abstractC17715b, View view) {
        C17727bb c17727bb = this.f129468l;
        if (c17727bb != null) {
            c17727bb.m116537d();
        }
        C17727bb c17727bbM116526b = C17727bb.m116526b(this.f129464h.getViewability(), this.f129464h.getStatHolder());
        this.f129468l = c17727bbM116526b;
        if (this.f129257b) {
            c17727bbM116526b.m116535b(view);
        }
        AbstractC17864ja.m117087a("InterstitialAdHtmlEngine: Ad shown, banner Id = " + abstractC17715b.getId());
    }

    /* JADX INFO: renamed from: a */
    public void m118207a(AbstractC17715b abstractC17715b, String str, Context context) {
        C17779ea.m116730a(abstractC17715b.getStatHolder().m116690b(str), context);
    }

    /* JADX INFO: renamed from: b */
    public void m118208b(Context context) {
        if (this.f129258c) {
            return;
        }
        this.f129258c = true;
        this.f129256a.onVideoCompleted();
        C17779ea.m116730a(this.f129464h.getStatHolder().m116690b("reward"), context);
        InterfaceC17805g2.b bVarM118002a = m118002a();
        if (bVarM118002a != null) {
            bVarM118002a.onReward(Reward.getDefault());
        }
    }

    @Override // com.p346my.target.AbstractC18055u3
    /* JADX INFO: renamed from: d */
    public boolean mo116420d() {
        return this.f129464h.isAllowBackButton();
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC18120y4 m118209e() {
        WeakReference weakReference = this.f129467k;
        if (weakReference != null) {
            return (InterfaceC18120y4) weakReference.get();
        }
        return null;
    }

    @Override // com.p346my.target.AbstractC18055u3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityCreate(MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
        super.onActivityCreate(myTargetActivity, intent, frameLayout);
        m118204a(frameLayout);
    }

    @Override // com.p346my.target.AbstractC18055u3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityDestroy() {
        InterfaceC18120y4 interfaceC18120y4;
        super.onActivityDestroy();
        C17727bb c17727bb = this.f129468l;
        if (c17727bb != null) {
            c17727bb.m116537d();
            this.f129468l = null;
        }
        C18009r7 c18009r7 = this.f129470n;
        if (c18009r7 != null) {
            c18009r7.m117754a();
        }
        WeakReference weakReference = this.f129467k;
        if (weakReference != null && (interfaceC18120y4 = (InterfaceC18120y4) weakReference.get()) != null) {
            interfaceC18120y4.mo116979a(this.f129470n != null ? GamesStatusCodes.STATUS_REAL_TIME_CONNECTION_FAILED : 0);
        }
        this.f129467k = null;
        this.f129469m.m118375a((View) null);
        this.f129469m.m118377c();
    }

    @Override // com.p346my.target.AbstractC18055u3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityPause() {
        InterfaceC18120y4 interfaceC18120y4;
        super.onActivityPause();
        WeakReference weakReference = this.f129467k;
        if (weakReference != null && (interfaceC18120y4 = (InterfaceC18120y4) weakReference.get()) != null) {
            interfaceC18120y4.pause();
        }
        C17727bb c17727bb = this.f129468l;
        if (c17727bb != null) {
            c17727bb.m116537d();
        }
        this.f129469m.m118375a((View) null);
    }

    @Override // com.p346my.target.AbstractC18055u3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityResume() {
        InterfaceC18120y4 interfaceC18120y4;
        super.onActivityResume();
        WeakReference weakReference = this.f129467k;
        if (weakReference == null || (interfaceC18120y4 = (InterfaceC18120y4) weakReference.get()) == null) {
            return;
        }
        interfaceC18120y4.mo116978a();
        C17727bb c17727bb = this.f129468l;
        if (c17727bb != null) {
            c17727bb.m116535b(interfaceC18120y4.mo116988j());
        }
        this.f129469m.m118375a(interfaceC18120y4.mo116988j());
        this.f129469m.m118376b();
    }
}
