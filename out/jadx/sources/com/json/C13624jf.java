package com.json;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.jf */
/* JADX INFO: loaded from: classes7.dex */
public class C13624jf extends FrameLayout implements InterfaceC13552hg {

    /* JADX INFO: renamed from: b */
    private static final String f100819b = "IronSourceAdContainer";

    /* JADX INFO: renamed from: a */
    private C13873of f100820a;

    /* JADX INFO: renamed from: com.ironsource.jf$a */
    /* JADX INFO: loaded from: classes4.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f100821a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f100822b;

        a(String str, String str2) {
            this.f100821a = str;
            this.f100822b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13624jf c13624jf = C13624jf.this;
            c13624jf.removeView(c13624jf.f100820a.getPresentingView());
            C13624jf.this.f100820a.mo95165a(this.f100821a, this.f100822b);
            C13624jf.this.f100820a = null;
        }
    }

    public C13624jf(Context context) {
        super(context);
    }

    public C13624jf(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public C13624jf(C13873of c13873of, Context context) {
        super(context);
        setLayoutParams(new FrameLayout.LayoutParams(c13873of.m97259d().m95162c(), c13873of.m97259d().m95160a()));
        this.f100820a = c13873of;
        addView(c13873of.getPresentingView());
    }

    /* JADX INFO: renamed from: b */
    private void m95498b() throws Exception {
        JSONObject jSONObject;
        try {
            jSONObject = this.f100820a.m97258c().m96942a().getJSONObject(C13588if.f100694p).getJSONObject(C13588if.f100697s);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            jSONObject = new JSONObject();
        }
        jSONObject.put("adViewId", this.f100820a.m97256b());
        this.f100820a.m97258c().m96948a(C14170v8.g.f104086R, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m95499a() throws Exception {
        C13873of c13873of = this.f100820a;
        if (c13873of == null || c13873of.m97258c() == null) {
            throw new Exception("mAdPresenter or mAdPresenter.getAdViewLogic() are null");
        }
        m95498b();
    }

    @Override // com.json.InterfaceC13552hg
    /* JADX INFO: renamed from: a */
    public synchronized void mo95165a(String str, String str2) {
        C13873of c13873of = this.f100820a;
        if (c13873of != null && c13873of.m97258c() != null && this.f100820a.getPresentingView() != null) {
            this.f100820a.m97258c().m96954e();
            C14176ve.f104298a.m98660d(new a(str, str2));
        }
    }

    @Override // com.json.InterfaceC13552hg
    /* JADX INFO: renamed from: a */
    public void mo95166a(String str, String str2, String str3) {
        C13873of c13873of = this.f100820a;
        if (c13873of == null) {
            return;
        }
        c13873of.mo95166a(str, str2, str3);
    }

    @Override // com.json.InterfaceC13552hg
    /* JADX INFO: renamed from: a */
    public void mo95167a(JSONObject jSONObject, String str, String str2) {
        this.f100820a.mo95167a(jSONObject, str, str2);
    }

    @Override // com.json.InterfaceC13552hg
    /* JADX INFO: renamed from: b */
    public void mo95168b(JSONObject jSONObject, String str, String str2) {
        this.f100820a.mo95168b(jSONObject, str, str2);
    }

    @Override // com.json.InterfaceC13552hg
    /* JADX INFO: renamed from: c */
    public void mo95169c(JSONObject jSONObject, String str, String str2) throws Exception {
        this.f100820a.mo95169c(jSONObject, str, str2);
    }

    @Override // com.json.InterfaceC13552hg
    public WebView getPresentingView() {
        return this.f100820a.getPresentingView();
    }

    public C13551hf getSize() {
        C13873of c13873of = this.f100820a;
        return c13873of != null ? c13873of.m97259d() : new C13551hf();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i3) {
        Logger.m98226i(f100819b, "onVisibilityChanged: " + i3);
        C13873of c13873of = this.f100820a;
        if (c13873of == null) {
            return;
        }
        try {
            c13873of.m97258c().m96945a(C13588if.f100689k, i3, isShown());
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i3) {
        Logger.m98226i(f100819b, "onWindowVisibilityChanged: " + i3);
        C13873of c13873of = this.f100820a;
        if (c13873of == null) {
            return;
        }
        try {
            c13873of.m97258c().m96945a(C13588if.f100690l, i3, isShown());
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }
}
