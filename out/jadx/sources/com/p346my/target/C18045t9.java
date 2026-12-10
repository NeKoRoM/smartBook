package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.google.android.gms.games.GamesStatusCodes;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.p346my.target.ads.MyTargetView;
import com.p346my.target.common.models.IAdLoadingError;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.my.target.t9 */
/* JADX INFO: loaded from: classes9.dex */
public final class C18045t9 implements InterfaceC17856j2 {

    /* JADX INFO: renamed from: a */
    public final C18009r7 f129223a;

    /* JADX INFO: renamed from: b */
    public final MyTargetView f129224b;

    /* JADX INFO: renamed from: c */
    public final C18011r9 f129225c;

    /* JADX INFO: renamed from: d */
    public final Context f129226d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17704aa.a f129227e = new c(this);

    /* JADX INFO: renamed from: f */
    public final ArrayList f129228f;

    /* JADX INFO: renamed from: g */
    public final C17727bb f129229g;

    /* JADX INFO: renamed from: h */
    public final C18126ya f129230h;

    /* JADX INFO: renamed from: i */
    public final C17751d f129231i;

    /* JADX INFO: renamed from: j */
    public final C18024s5.a f129232j;

    /* JADX INFO: renamed from: k */
    public InterfaceC17704aa f129233k;

    /* JADX INFO: renamed from: l */
    public InterfaceC17856j2.a f129234l;

    /* JADX INFO: renamed from: m */
    public boolean f129235m;

    /* JADX INFO: renamed from: n */
    public C18024s5 f129236n;

    /* JADX INFO: renamed from: com.my.target.t9$a */
    /* JADX INFO: loaded from: classes11.dex */
    public class a extends C17727bb.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC17715b f129237a;

        public a(AbstractC17715b abstractC17715b) {
            this.f129237a = abstractC17715b;
        }

        @Override // com.p346my.target.C17727bb.a
        /* JADX INFO: renamed from: a */
        public void mo116421a() {
            AbstractC17864ja.m117087a("StandardAdEngine: Ad shown, banner Id = " + this.f129237a.getId());
            C18024s5 c18024s5 = C18045t9.this.f129236n;
            if (c18024s5 != null) {
                c18024s5.m117901b();
                C18045t9 c18045t9 = C18045t9.this;
                c18045t9.f129236n.m117903b(c18045t9.f129226d);
            }
            InterfaceC17856j2.a aVar = C18045t9.this.f129234l;
            if (aVar != null) {
                aVar.mo117032d();
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.t9$b */
    /* JADX INFO: loaded from: classes10.dex */
    public class b implements C17751d.a {
        public b() {
        }

        @Override // com.p346my.target.C17751d.a
        /* JADX INFO: renamed from: a */
        public void mo116641a(Context context) {
            C18045t9.this.m117981d();
        }
    }

    /* JADX INFO: renamed from: com.my.target.t9$c */
    /* JADX INFO: loaded from: classes.dex */
    public static class c implements InterfaceC17704aa.a {

        /* JADX INFO: renamed from: a */
        public final C18045t9 f129240a;

        public c(C18045t9 c18045t9) {
            this.f129240a = c18045t9;
        }

        @Override // com.p346my.target.InterfaceC17704aa.a
        /* JADX INFO: renamed from: a */
        public void mo116460a(WebView webView) {
            this.f129240a.m117974a(webView);
        }

        @Override // com.p346my.target.InterfaceC17704aa.a
        /* JADX INFO: renamed from: a */
        public void mo116461a(C17721b5 c17721b5) {
            this.f129240a.m117975a(c17721b5);
        }

        @Override // com.p346my.target.InterfaceC17704aa.a
        /* JADX INFO: renamed from: a */
        public void mo116462a(AbstractC17715b abstractC17715b) {
            this.f129240a.m117976a(abstractC17715b);
        }

        @Override // com.p346my.target.InterfaceC17704aa.a
        /* JADX INFO: renamed from: a */
        public void mo116463a(AbstractC17715b abstractC17715b, String str) {
            this.f129240a.m117977a(abstractC17715b, str);
        }
    }

    /* JADX INFO: renamed from: com.my.target.t9$d */
    /* JADX INFO: loaded from: classes3.dex */
    public static class d implements InterfaceC17726ba.a {

        /* JADX INFO: renamed from: a */
        public final C18045t9 f129241a;

        public d(C18045t9 c18045t9) {
            this.f129241a = c18045t9;
        }

        @Override // com.p346my.target.InterfaceC17726ba.a
        public void onLoad() {
            this.f129241a.m117984g();
        }

        @Override // com.p346my.target.InterfaceC17726ba.a
        public void onNoAd(IAdLoadingError iAdLoadingError) {
            this.f129241a.m117978a(iAdLoadingError);
        }
    }

    /* JADX INFO: renamed from: com.my.target.t9$e */
    /* JADX INFO: loaded from: classes10.dex */
    public static class e implements C18105x5.c {

        /* JADX INFO: renamed from: a */
        public final C18045t9 f129242a;

        public e(C18045t9 c18045t9) {
            this.f129242a = c18045t9;
        }

        @Override // com.p346my.target.C18105x5.c
        /* JADX INFO: renamed from: a */
        public void mo117987a() {
            this.f129242a.m117983f();
        }

        @Override // com.p346my.target.C18105x5.c
        /* JADX INFO: renamed from: a */
        public void mo117988a(float f3, float f4, C18011r9 c18011r9, Context context) {
            this.f129242a.m117973a(f3, f4, context);
        }

        @Override // com.p346my.target.C18105x5.c
        /* JADX INFO: renamed from: a */
        public void mo117989a(String str, C18011r9 c18011r9, Context context) {
            this.f129242a.m117980a(str, c18011r9, context);
        }

        @Override // com.p346my.target.C18105x5.c
        /* JADX INFO: renamed from: b */
        public void mo117990b() {
            this.f129242a.m117982e();
        }

        @Override // com.p346my.target.C18105x5.c
        public void onLoad() {
            this.f129242a.m117984g();
        }

        @Override // com.p346my.target.C18105x5.c
        public void onNoAd(IAdLoadingError iAdLoadingError) {
            this.f129242a.m117978a(iAdLoadingError);
        }
    }

    public C18045t9(MyTargetView myTargetView, C18011r9 c18011r9, C18024s5.a aVar) {
        this.f129224b = myTargetView;
        this.f129225c = c18011r9;
        this.f129226d = myTargetView.getContext();
        this.f129232j = aVar;
        ArrayList arrayList = new ArrayList();
        this.f129228f = arrayList;
        arrayList.addAll(c18011r9.getStatHolder().m116684a());
        this.f129229g = C17727bb.m116526b(c18011r9.getViewability(), c18011r9.getStatHolder());
        this.f129230h = C18126ya.m118371a(c18011r9.getStatHolder());
        this.f129231i = C17751d.m116634a(c18011r9.getAdChoices());
        this.f129223a = C18009r7.m117750a(c18011r9, 1, null, myTargetView.getContext());
    }

    /* JADX INFO: renamed from: a */
    public static C18045t9 m117972a(MyTargetView myTargetView, C18011r9 c18011r9, C18024s5.a aVar) {
        return new C18045t9(myTargetView, c18011r9, aVar);
    }

    @Override // com.p346my.target.InterfaceC17856j2
    /* JADX INFO: renamed from: a */
    public void mo117023a() {
        InterfaceC17704aa interfaceC17704aa = this.f129233k;
        if (interfaceC17704aa != null) {
            interfaceC17704aa.mo116455a();
        }
        this.f129235m = true;
        this.f129229g.m116535b(this.f129224b);
        this.f129230h.m118375a(this.f129224b);
        this.f129230h.m118376b();
    }

    /* JADX INFO: renamed from: a */
    public void m117973a(float f3, float f4, Context context) {
        if (this.f129228f.isEmpty()) {
            return;
        }
        float f5 = f4 - f3;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f129228f.iterator();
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
    public void m117974a(WebView webView) {
        InterfaceC17704aa interfaceC17704aa;
        if (this.f129223a == null || (interfaceC17704aa = this.f129233k) == null) {
            return;
        }
        this.f129223a.m117759a(webView, new C18009r7.b(interfaceC17704aa.getView().getAdChoicesView(), 3));
        this.f129223a.m117764c();
    }

    @Override // com.p346my.target.InterfaceC17856j2
    /* JADX INFO: renamed from: a */
    public void mo117024a(MyTargetView.AdSize adSize) {
        InterfaceC17704aa interfaceC17704aa = this.f129233k;
        if (interfaceC17704aa == null) {
            return;
        }
        interfaceC17704aa.getView().m116750a(adSize.getWidthPixels(), adSize.getHeightPixels());
    }

    /* JADX INFO: renamed from: a */
    public void m117975a(C17721b5 c17721b5) {
        C17779ea.m116730a(this.f129225c.getStatHolder().m116690b("error"), this.f129224b.getContext());
        InterfaceC17856j2.a aVar = this.f129234l;
        if (aVar == null) {
            return;
        }
        aVar.mo117029a(c17721b5);
    }

    /* JADX INFO: renamed from: a */
    public void m117976a(AbstractC17715b abstractC17715b) {
        this.f129229g.m116537d();
        this.f129229g.m116529a(new a(abstractC17715b));
        if (this.f129235m) {
            this.f129229g.m116535b(this.f129224b);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117977a(AbstractC17715b abstractC17715b, String str) {
        InterfaceC17856j2.a aVar = this.f129234l;
        if (aVar != null) {
            aVar.onClick();
        }
        C18116y0 c18116y0M118265a = C18116y0.m118265a();
        if (TextUtils.isEmpty(str)) {
            c18116y0M118265a.m118268a(abstractC17715b, 1, this.f129224b.getContext());
        } else {
            c18116y0M118265a.m118270a(abstractC17715b, str, 1, this.f129224b.getContext());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117978a(IAdLoadingError iAdLoadingError) {
        InterfaceC17856j2.a aVar = this.f129234l;
        if (aVar != null) {
            aVar.onNoAd(iAdLoadingError);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117979a(C17787f1 c17787f1) {
        if (this.f129233k != null) {
            MyTargetView.AdSize size = this.f129224b.getSize();
            this.f129233k.getView().m116750a(size.getWidthPixels(), size.getHeightPixels());
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        c17787f1.setLayoutParams(layoutParams);
        this.f129224b.removeAllViews();
        this.f129224b.addView(c17787f1);
        if (this.f129225c.getAdChoices() == null) {
            return;
        }
        this.f129231i.m116640a(c17787f1.getAdChoicesView(), new b());
    }

    @Override // com.p346my.target.InterfaceC17856j2
    /* JADX INFO: renamed from: a */
    public void mo117025a(InterfaceC17856j2.a aVar) {
        this.f129234l = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m117980a(String str, C18011r9 c18011r9, Context context) {
        C17779ea.m116730a(c18011r9.getStatHolder().m116690b(str), context);
    }

    @Override // com.p346my.target.InterfaceC17856j2
    /* JADX INFO: renamed from: b */
    public String mo117026b() {
        return "myTarget";
    }

    @Override // com.p346my.target.InterfaceC17856j2
    /* JADX INFO: renamed from: c */
    public float mo117027c() {
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public void m117981d() {
        C17779ea.m116730a(this.f129225c.getStatHolder().m116690b("closedByUser"), this.f129226d);
        InterfaceC17856j2.a aVar = this.f129234l;
        if (aVar == null) {
            return;
        }
        aVar.mo117031c();
    }

    @Override // com.p346my.target.InterfaceC17856j2
    public void destroy() {
        this.f129229g.m116537d();
        this.f129230h.m118377c();
        this.f129231i.m116636a();
        C18009r7 c18009r7 = this.f129223a;
        if (c18009r7 != null) {
            c18009r7.m117754a();
        }
        InterfaceC17704aa interfaceC17704aa = this.f129233k;
        if (interfaceC17704aa != null) {
            interfaceC17704aa.mo116456a(this.f129223a != null ? GamesStatusCodes.STATUS_REAL_TIME_CONNECTION_FAILED : 0);
            this.f129233k = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m117982e() {
        InterfaceC17856j2.a aVar = this.f129234l;
        if (aVar != null) {
            aVar.mo117030b();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m117983f() {
        InterfaceC17856j2.a aVar = this.f129234l;
        if (aVar != null) {
            aVar.mo117028a();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m117984g() {
        InterfaceC17856j2.a aVar = this.f129234l;
        if (aVar != null) {
            aVar.onLoad();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m117985h() {
        C18105x5 c18105x5M118211a;
        InterfaceC17704aa interfaceC17704aa = this.f129233k;
        if (interfaceC17704aa instanceof C18105x5) {
            c18105x5M118211a = (C18105x5) interfaceC17704aa;
        } else {
            if (interfaceC17704aa != null) {
                interfaceC17704aa.mo116457a((InterfaceC17704aa.a) null);
                this.f129233k.mo116456a(this.f129223a != null ? GamesStatusCodes.STATUS_REAL_TIME_CONNECTION_FAILED : 0);
            }
            c18105x5M118211a = C18105x5.m118211a(this.f129224b);
            c18105x5M118211a.mo116457a(this.f129227e);
            this.f129233k = c18105x5M118211a;
            m117979a(c18105x5M118211a.getView());
        }
        c18105x5M118211a.m118214a(new e(this));
        c18105x5M118211a.mo116458a(this.f129225c);
    }

    /* JADX INFO: renamed from: i */
    public final void m117986i() {
        InterfaceC17726ba interfaceC17726baM116948a;
        InterfaceC17704aa interfaceC17704aa = this.f129233k;
        if (interfaceC17704aa instanceof C17831hb) {
            interfaceC17726baM116948a = (InterfaceC17726ba) interfaceC17704aa;
        } else {
            if (interfaceC17704aa != null) {
                interfaceC17704aa.mo116457a((InterfaceC17704aa.a) null);
                this.f129233k.mo116456a(this.f129223a != null ? GamesStatusCodes.STATUS_REAL_TIME_CONNECTION_FAILED : 0);
            }
            interfaceC17726baM116948a = C17831hb.m116948a(this.f129226d);
            interfaceC17726baM116948a.mo116457a(this.f129227e);
            this.f129233k = interfaceC17726baM116948a;
            m117979a(interfaceC17726baM116948a.getView());
        }
        interfaceC17726baM116948a.mo116523a(new d(this));
        interfaceC17726baM116948a.mo116458a(this.f129225c);
    }

    @Override // com.p346my.target.InterfaceC17856j2
    public void pause() {
        InterfaceC17704aa interfaceC17704aa = this.f129233k;
        if (interfaceC17704aa != null) {
            interfaceC17704aa.pause();
        }
        this.f129235m = false;
        this.f129229g.m116537d();
        this.f129230h.m118375a((View) null);
    }

    @Override // com.p346my.target.InterfaceC17856j2
    public void prepare() {
        this.f129236n = this.f129232j.m117907b();
        if (CampaignEx.JSON_KEY_MRAID.equals(this.f129225c.getType())) {
            m117985h();
        } else {
            m117986i();
        }
    }

    @Override // com.p346my.target.InterfaceC17856j2
    public void start() {
        this.f129235m = true;
        InterfaceC17704aa interfaceC17704aa = this.f129233k;
        if (interfaceC17704aa != null) {
            interfaceC17704aa.start();
        }
        this.f129230h.m118375a(this.f129224b);
        this.f129230h.m118376b();
    }

    @Override // com.p346my.target.InterfaceC17856j2
    public void stop() {
        InterfaceC17704aa interfaceC17704aa = this.f129233k;
        if (interfaceC17704aa != null) {
            interfaceC17704aa.mo116459a(this.f129223a == null);
        }
        this.f129230h.m118375a((View) null);
    }
}
