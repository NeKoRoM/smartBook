package com.p346my.target;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.p346my.target.ads.Reward;
import com.p346my.target.common.MyTargetActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.my.target.c4 */
/* JADX INFO: loaded from: classes9.dex */
public final class C17737c4 extends AbstractC18055u3 {

    /* JADX INFO: renamed from: h */
    public final C17807g4 f127936h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f127937i;

    /* JADX INFO: renamed from: j */
    public final boolean f127938j;

    /* JADX INFO: renamed from: k */
    public C18009r7 f127939k;

    /* JADX INFO: renamed from: l */
    public C17720b4 f127940l;

    /* JADX INFO: renamed from: m */
    public WeakReference f127941m;

    /* JADX INFO: renamed from: n */
    public final C18126ya f127942n;

    /* JADX INFO: renamed from: o */
    public C17727bb f127943o;

    /* JADX INFO: renamed from: com.my.target.c4$a */
    /* JADX INFO: loaded from: classes10.dex */
    public class a extends C17727bb.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f127944a;

        public a(View view) {
            this.f127944a = view;
        }

        @Override // com.p346my.target.C17727bb.a
        /* JADX INFO: renamed from: a */
        public void mo116421a() {
            View closeButton;
            super.mo116421a();
            C18009r7 c18009r7 = C17737c4.this.f127939k;
            if (c18009r7 == null || c18009r7.m117763b()) {
                return;
            }
            C17737c4.this.f127939k.m117759a(this.f127944a, new C18009r7.b[0]);
            InterfaceC17956o4 interfaceC17956o4M116581e = C17737c4.this.m116581e();
            if (interfaceC17956o4M116581e != null && (closeButton = interfaceC17956o4M116581e.getCloseButton()) != null) {
                C17737c4.this.f127939k.m117761a(new C18009r7.b(closeButton, 0));
            }
            C17737c4.this.f127939k.m117764c();
        }
    }

    /* JADX INFO: renamed from: com.my.target.c4$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static class b implements C18023s4.c, InterfaceC18120y4.a, C18040t4.b {

        /* JADX INFO: renamed from: a */
        public final C17737c4 f127946a;

        public b(C17737c4 c17737c4) {
            this.f127946a = c17737c4;
        }

        @Override // com.p346my.target.C18023s4.c, com.p346my.target.C18040t4.b
        /* JADX INFO: renamed from: a */
        public void mo116583a(Context context) {
            this.f127946a.m116578b(context);
        }

        @Override // com.p346my.target.InterfaceC18120y4.a
        /* JADX INFO: renamed from: a */
        public void mo116584a(WebView webView) {
            this.f127946a.m116571a(webView);
        }

        @Override // com.p346my.target.InterfaceC18120y4.a
        /* JADX INFO: renamed from: a */
        public void mo116585a(C17721b5 c17721b5) {
            C17737c4 c17737c4 = this.f127946a;
            c17737c4.m118005a(c17737c4.f127940l, c17721b5);
            this.f127946a.m116582f();
        }

        @Override // com.p346my.target.InterfaceC18120y4.a
        /* JADX INFO: renamed from: a */
        public void mo116586a(AbstractC17715b abstractC17715b, float f3, float f4, Context context) {
            this.f127946a.m116570a(f3, f4, context);
        }

        @Override // com.p346my.target.InterfaceC17956o4.a
        /* JADX INFO: renamed from: a */
        public void mo116422a(AbstractC17715b abstractC17715b, Context context) {
            this.f127946a.m118004a(abstractC17715b, context);
        }

        @Override // com.p346my.target.InterfaceC17956o4.a
        /* JADX INFO: renamed from: a */
        public void mo116423a(AbstractC17715b abstractC17715b, View view) {
            this.f127946a.m116573a(abstractC17715b, view);
        }

        @Override // com.p346my.target.InterfaceC17956o4.a
        /* JADX INFO: renamed from: a */
        public void mo116424a(AbstractC17715b abstractC17715b, String str, int i3, Context context) {
            if (abstractC17715b != null) {
                this.f127946a.m116574a(abstractC17715b, str, i3, context);
            }
        }

        @Override // com.p346my.target.InterfaceC18120y4.a
        /* JADX INFO: renamed from: a */
        public void mo116587a(AbstractC17715b abstractC17715b, String str, Context context) {
            this.f127946a.m116575a(abstractC17715b, str, context);
        }

        @Override // com.p346my.target.InterfaceC18120y4.a
        /* JADX INFO: renamed from: a */
        public void mo116588a(String str) {
        }

        @Override // com.p346my.target.InterfaceC18120y4.a
        /* JADX INFO: renamed from: b */
        public void mo116589b(Context context) {
        }

        @Override // com.p346my.target.InterfaceC17956o4.a
        /* JADX INFO: renamed from: b */
        public void mo116425b(AbstractC17715b abstractC17715b, Context context) {
            this.f127946a.m116579b(abstractC17715b, context);
        }
    }

    public C17737c4(C17720b4 c17720b4, C17807g4 c17807g4, boolean z2, InterfaceC17805g2.a aVar) {
        super(aVar);
        this.f127940l = c17720b4;
        this.f127936h = c17807g4;
        this.f127938j = z2;
        this.f127942n = C18126ya.m118371a(c17720b4.getStatHolder());
        ArrayList arrayList = new ArrayList();
        this.f127937i = arrayList;
        arrayList.addAll(c17720b4.getStatHolder().m116684a());
    }

    /* JADX INFO: renamed from: a */
    public static C17737c4 m116569a(C17720b4 c17720b4, C17807g4 c17807g4, boolean z2, InterfaceC17805g2.a aVar) {
        return new C17737c4(c17720b4, c17807g4, z2, aVar);
    }

    /* JADX INFO: renamed from: a */
    public void m116570a(float f3, float f4, Context context) {
        if (this.f127937i.isEmpty()) {
            return;
        }
        float f5 = f4 - f3;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f127937i.iterator();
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
    public void m116571a(WebView webView) {
        C18009r7 c18009r7 = this.f127939k;
        if (c18009r7 == null || !c18009r7.m117763b()) {
            return;
        }
        this.f127939k.m117759a(webView, new C18009r7.b[0]);
        InterfaceC17956o4 interfaceC17956o4M116581e = m116581e();
        if (interfaceC17956o4M116581e == null) {
            return;
        }
        View closeButton = interfaceC17956o4M116581e.getCloseButton();
        if (closeButton != null) {
            this.f127939k.m117761a(new C18009r7.b(closeButton, 0));
        }
        this.f127939k.m117764c();
    }

    /* JADX INFO: renamed from: a */
    public final void m116572a(C17720b4 c17720b4, ViewGroup viewGroup) {
        InterfaceC17956o4 interfaceC17956o4M117886a;
        C18009r7 c18009r7 = this.f127939k;
        if (c18009r7 != null) {
            c18009r7.m117754a();
        }
        C17757d5 videoBanner = c17720b4.getVideoBanner();
        this.f127939k = C18009r7.m117750a(c17720b4, videoBanner != null ? 3 : 2, videoBanner, viewGroup.getContext());
        if (c17720b4.getStyle() != 2) {
            C17862j8 c17862j8M117078a = C17862j8.m117078a(this.f127939k, viewGroup.getContext());
            c17862j8M117078a.m117082a(this.f127938j);
            interfaceC17956o4M117886a = C18023s4.m117886a(c17862j8M117078a, c17720b4, new b(this), viewGroup.getContext());
        } else {
            C17879k8 c17879k8M117139a = C17879k8.m117139a(c17720b4.getPromoStyleSettings(), this.f127939k, viewGroup.getContext());
            c17879k8M117139a.m117147a(this.f127938j);
            C18040t4 c18040t4M117953a = C18040t4.m117953a(c17879k8M117139a, c17720b4, new b(this));
            c18040t4M117953a.m117963s();
            interfaceC17956o4M117886a = c18040t4M117953a;
        }
        this.f127941m = new WeakReference(interfaceC17956o4M117886a);
        viewGroup.addView(interfaceC17956o4M117886a.mo116988j(), new FrameLayout.LayoutParams(-1, -1));
        this.f127940l = c17720b4;
    }

    /* JADX INFO: renamed from: a */
    public void m116573a(AbstractC17715b abstractC17715b, View view) {
        C17727bb c17727bb = this.f127943o;
        if (c17727bb != null) {
            c17727bb.m116537d();
        }
        C17727bb c17727bbM116526b = C17727bb.m116526b(abstractC17715b.getViewability(), abstractC17715b.getStatHolder());
        this.f127943o = c17727bbM116526b;
        c17727bbM116526b.m116529a(new a(view));
        if (this.f129257b) {
            this.f127943o.m116535b(view);
        }
        AbstractC17864ja.m117087a("InterstitialAdPromoEngine: Ad shown, banner Id = " + abstractC17715b.getId());
    }

    /* JADX INFO: renamed from: a */
    public void m116574a(AbstractC17715b abstractC17715b, String str, int i3, Context context) {
        if (m116581e() == null) {
            return;
        }
        C18116y0 c18116y0M118265a = C18116y0.m118265a();
        if (TextUtils.isEmpty(str)) {
            c18116y0M118265a.m118268a(abstractC17715b, i3, context);
        } else {
            c18116y0M118265a.m118270a(abstractC17715b, str, i3, context);
        }
        boolean z2 = abstractC17715b instanceof C18039t3;
        if (z2) {
            C17779ea.m116730a(this.f127940l.getStatHolder().m116690b((i3 != 2 || this.f127940l.getCtaLink() == null) ? "click" : "ctaClick"), context);
        }
        this.f129256a.onClick();
        if ((z2 || (abstractC17715b instanceof C17720b4)) && this.f127940l.isCloseOnClick()) {
            dismiss();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m116575a(AbstractC17715b abstractC17715b, String str, Context context) {
        C17779ea.m116730a(abstractC17715b.getStatHolder().m116690b(str), context);
    }

    /* JADX INFO: renamed from: a */
    public final void m116576a(AbstractC18005r3 abstractC18005r3, ViewGroup viewGroup) {
        InterfaceC17956o4 interfaceC17956o4M116581e = m116581e();
        if (interfaceC17956o4M116581e != null) {
            interfaceC17956o4M116581e.destroy();
        }
        if (abstractC18005r3 instanceof C18087w3) {
            viewGroup.removeAllViews();
            m116580b(abstractC18005r3, viewGroup);
        } else if (abstractC18005r3 instanceof C18119y3) {
            viewGroup.removeAllViews();
            m116577a((C18119y3) abstractC18005r3, viewGroup);
        } else if (abstractC18005r3 instanceof C17720b4) {
            viewGroup.removeAllViews();
            m116572a((C17720b4) abstractC18005r3, viewGroup);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116577a(C18119y3 c18119y3, ViewGroup viewGroup) {
        C18009r7 c18009r7 = this.f127939k;
        if (c18009r7 != null) {
            c18009r7.m117754a();
        }
        this.f127939k = C18009r7.m117750a(c18119y3, 2, null, viewGroup.getContext());
        C17858j4 c17858j4M117050a = C17858j4.m117050a(viewGroup.getContext(), new b(this));
        this.f127941m = new WeakReference(c17858j4M117050a);
        c17858j4M117050a.m117053a(c18119y3);
        viewGroup.addView(c17858j4M117050a.mo116988j(), new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: b */
    public void m116578b(Context context) {
        this.f129256a.onVideoCompleted();
        if (!this.f129258c) {
            this.f129258c = true;
            C17779ea.m116730a(this.f127940l.getStatHolder().m116690b("reward"), context);
            InterfaceC17805g2.b bVarM118002a = m118002a();
            if (bVarM118002a != null) {
                bVarM118002a.onReward(Reward.getDefault());
            }
        }
        AbstractC18005r3 endCard = this.f127940l.getEndCard();
        InterfaceC17956o4 interfaceC17956o4M116581e = m116581e();
        ViewParent parent = interfaceC17956o4M116581e != null ? interfaceC17956o4M116581e.mo116988j().getParent() : null;
        if (endCard == null || !(parent instanceof ViewGroup)) {
            return;
        }
        m116576a(endCard, (ViewGroup) parent);
    }

    /* JADX INFO: renamed from: b */
    public void m116579b(AbstractC17715b abstractC17715b, Context context) {
        C17779ea.m116730a(abstractC17715b.getStatHolder().m116690b("closedByUser"), context);
        dismiss();
    }

    /* JADX INFO: renamed from: b */
    public final void m116580b(AbstractC18005r3 abstractC18005r3, ViewGroup viewGroup) {
        C18009r7 c18009r7 = this.f127939k;
        if (c18009r7 != null) {
            c18009r7.m117754a();
        }
        this.f127939k = C18009r7.m117750a(abstractC18005r3, 2, null, viewGroup.getContext());
        InterfaceC18120y4 interfaceC18120y4M117370a = CampaignEx.JSON_KEY_MRAID.equals(abstractC18005r3.getType()) ? C17926n4.m117370a(viewGroup.getContext()) : C17841i4.m116977a(viewGroup.getContext());
        this.f127941m = new WeakReference(interfaceC18120y4M117370a);
        interfaceC18120y4M117370a.mo116983a(new b(this));
        interfaceC18120y4M117370a.mo116982a(this.f127936h, (C18087w3) abstractC18005r3);
        viewGroup.addView(interfaceC18120y4M117370a.mo116988j(), new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.p346my.target.AbstractC18055u3
    /* JADX INFO: renamed from: d */
    public boolean mo116420d() {
        return this.f127940l.isAllowBackButton();
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC17956o4 m116581e() {
        WeakReference weakReference = this.f127941m;
        if (weakReference != null) {
            return (InterfaceC17956o4) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public void m116582f() {
        dismiss();
    }

    @Override // com.p346my.target.AbstractC18055u3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityCreate(MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
        super.onActivityCreate(myTargetActivity, intent, frameLayout);
        m116572a(this.f127940l, (ViewGroup) frameLayout);
    }

    @Override // com.p346my.target.AbstractC18055u3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityDestroy() {
        super.onActivityDestroy();
        WeakReference weakReference = this.f127941m;
        if (weakReference != null) {
            InterfaceC17956o4 interfaceC17956o4 = (InterfaceC17956o4) weakReference.get();
            if (interfaceC17956o4 != null) {
                View viewMo116988j = interfaceC17956o4.mo116988j();
                ViewParent parent = viewMo116988j.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(viewMo116988j);
                }
                interfaceC17956o4.destroy();
            }
            this.f127941m.clear();
            this.f127941m = null;
        }
        C17727bb c17727bb = this.f127943o;
        if (c17727bb != null) {
            c17727bb.m116537d();
            this.f127943o = null;
        }
        C18009r7 c18009r7 = this.f127939k;
        if (c18009r7 != null) {
            c18009r7.m117754a();
        }
    }

    @Override // com.p346my.target.AbstractC18055u3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityPause() {
        super.onActivityPause();
        InterfaceC17956o4 interfaceC17956o4M116581e = m116581e();
        if (interfaceC17956o4M116581e != null) {
            interfaceC17956o4M116581e.pause();
        }
        C17727bb c17727bb = this.f127943o;
        if (c17727bb != null) {
            c17727bb.m116537d();
        }
        this.f127942n.m118375a((View) null);
    }

    @Override // com.p346my.target.AbstractC18055u3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityResume() {
        super.onActivityResume();
        InterfaceC17956o4 interfaceC17956o4M116581e = m116581e();
        if (interfaceC17956o4M116581e != null) {
            interfaceC17956o4M116581e.mo116978a();
            C17727bb c17727bb = this.f127943o;
            if (c17727bb != null) {
                c17727bb.m116535b(interfaceC17956o4M116581e.mo116988j());
            }
            this.f127942n.m118375a(interfaceC17956o4M116581e.mo116988j());
            this.f127942n.m118376b();
        }
    }

    @Override // com.p346my.target.AbstractC18055u3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityStop() {
        super.onActivityStop();
        InterfaceC17956o4 interfaceC17956o4M116581e = m116581e();
        if (interfaceC17956o4M116581e != null) {
            interfaceC17956o4M116581e.stop();
        }
    }
}
