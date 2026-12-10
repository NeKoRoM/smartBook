package com.p346my.target;

import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.p346my.target.common.models.IAdLoadingError;

/* JADX INFO: renamed from: com.my.target.hb */
/* JADX INFO: loaded from: classes8.dex */
public class C17831hb implements InterfaceC17726ba, C17769e0.a {

    /* JADX INFO: renamed from: a */
    public final C17769e0 f128208a;

    /* JADX INFO: renamed from: b */
    public final C17787f1 f128209b;

    /* JADX INFO: renamed from: c */
    public InterfaceC17704aa.a f128210c;

    /* JADX INFO: renamed from: d */
    public InterfaceC17726ba.a f128211d;

    /* JADX INFO: renamed from: e */
    public C18011r9 f128212e;

    public C17831hb(Context context) {
        this(new C17769e0(context), new C17787f1(context));
    }

    public C17831hb(C17769e0 c17769e0, C17787f1 c17787f1) {
        this.f128208a = c17769e0;
        this.f128209b = c17787f1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 1;
        c17787f1.addView(c17769e0, 0);
        c17769e0.setLayoutParams(layoutParams);
        c17769e0.setBannerWebViewListener(this);
    }

    /* JADX INFO: renamed from: a */
    public static C17831hb m116948a(Context context) {
        return new C17831hb(context);
    }

    /* JADX INFO: renamed from: a */
    private void m116949a(IAdLoadingError iAdLoadingError) {
        InterfaceC17726ba.a aVar = this.f128211d;
        if (aVar != null) {
            aVar.onNoAd(iAdLoadingError);
        }
    }

    @Override // com.p346my.target.InterfaceC17704aa
    /* JADX INFO: renamed from: a */
    public void mo116455a() {
    }

    @Override // com.p346my.target.InterfaceC17704aa
    /* JADX INFO: renamed from: a */
    public void mo116456a(int i3) {
        mo116523a((InterfaceC17726ba.a) null);
        mo116457a((InterfaceC17704aa.a) null);
        if (this.f128208a.getParent() != null) {
            ((ViewGroup) this.f128208a.getParent()).removeView(this.f128208a);
        }
        this.f128208a.m116895a(i3);
    }

    @Override // com.p346my.target.C17769e0.a
    /* JADX INFO: renamed from: a */
    public void mo116703a(WebView webView) {
        InterfaceC17704aa.a aVar = this.f128210c;
        if (aVar != null) {
            aVar.mo116460a(webView);
        }
    }

    @Override // com.p346my.target.InterfaceC17704aa
    /* JADX INFO: renamed from: a */
    public void mo116457a(InterfaceC17704aa.a aVar) {
        this.f128210c = aVar;
    }

    @Override // com.p346my.target.InterfaceC17726ba
    /* JADX INFO: renamed from: a */
    public void mo116523a(InterfaceC17726ba.a aVar) {
        this.f128211d = aVar;
    }

    @Override // com.p346my.target.InterfaceC17704aa
    /* JADX INFO: renamed from: a */
    public void mo116458a(C18011r9 c18011r9) {
        this.f128212e = c18011r9;
        final String source = c18011r9.getSource();
        if (source == null) {
            m116949a(C17904m.f128506q);
            return;
        }
        if (this.f128208a.getMeasuredHeight() == 0 || this.f128208a.getMeasuredWidth() == 0) {
            this.f128208a.setOnLayoutListener(new C17769e0.d() { // from class: com.my.target.ec
                @Override // com.p346my.target.C17769e0.d
                /* JADX INFO: renamed from: a */
                public final void mo116707a() {
                    this.f128076a.m116951d(source);
                }
            });
        } else {
            m116952e(source);
        }
        InterfaceC17726ba.a aVar = this.f128211d;
        if (aVar != null) {
            aVar.onLoad();
        }
    }

    @Override // com.p346my.target.C17769e0.a
    /* JADX INFO: renamed from: a */
    public void mo116704a(String str) {
    }

    @Override // com.p346my.target.InterfaceC17704aa
    /* JADX INFO: renamed from: a */
    public void mo116459a(boolean z2) {
    }

    @Override // com.p346my.target.C17769e0.a
    /* JADX INFO: renamed from: b */
    public void mo116705b() {
        InterfaceC17704aa.a aVar = this.f128210c;
        if (aVar == null) {
            return;
        }
        C17721b5 c17721b5M116498e = C17721b5.m116490a("WebView error").m116498e("WebView renderer crashed");
        C18011r9 c18011r9 = this.f128212e;
        C17721b5 c17721b5M116497d = c17721b5M116498e.m116497d(c18011r9 == null ? null : c18011r9.getSource());
        C18011r9 c18011r10 = this.f128212e;
        aVar.mo116461a(c17721b5M116497d.m116496c(c18011r10 != null ? c18011r10.getId() : null));
    }

    @Override // com.p346my.target.C17769e0.a
    /* JADX INFO: renamed from: b */
    public void mo116706b(String str) {
        if (this.f128212e != null) {
            m116950c(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m116950c(String str) {
        C18011r9 c18011r9;
        InterfaceC17704aa.a aVar = this.f128210c;
        if (aVar == null || (c18011r9 = this.f128212e) == null) {
            return;
        }
        aVar.mo116463a(c18011r9, str);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m116951d(String str) {
        m116952e(str);
        this.f128208a.setOnLayoutListener(null);
    }

    /* JADX INFO: renamed from: e */
    public final void m116952e(String str) {
        this.f128208a.setData(str);
    }

    @Override // com.p346my.target.InterfaceC17704aa
    public C17787f1 getView() {
        return this.f128209b;
    }

    @Override // com.p346my.target.InterfaceC17704aa
    public void pause() {
    }

    @Override // com.p346my.target.InterfaceC17704aa
    public void start() {
        C18011r9 c18011r9;
        InterfaceC17704aa.a aVar = this.f128210c;
        if (aVar == null || (c18011r9 = this.f128212e) == null) {
            return;
        }
        aVar.mo116462a(c18011r9);
    }
}
