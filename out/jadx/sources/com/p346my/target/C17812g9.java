package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.json.C13832nb;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.my.target.g9 */
/* JADX INFO: loaded from: classes8.dex */
public final class C17812g9 implements C17931n9.a {

    /* JADX INFO: renamed from: a */
    public final C17863j9 f128147a;

    /* JADX INFO: renamed from: b */
    public final WeakReference f128148b;

    /* JADX INFO: renamed from: c */
    public final C17727bb f128149c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC18123y7 f128150d;

    /* JADX INFO: renamed from: e */
    public WeakReference f128151e;

    /* JADX INFO: renamed from: f */
    public a f128152f;

    /* JADX INFO: renamed from: com.my.target.g9$a */
    /* JADX INFO: loaded from: classes10.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo116864a(String str);

        /* JADX INFO: renamed from: b */
        void mo116865b(String str);
    }

    public C17812g9(C17863j9 c17863j9, InterfaceC18123y7 interfaceC18123y7, Context context) {
        AbstractC17864ja.m117087a("ShoppableAdPresenter: create presenter");
        this.f128147a = c17863j9;
        this.f128148b = new WeakReference(context);
        this.f128150d = interfaceC18123y7;
        this.f128149c = C17727bb.m116526b(c17863j9.getViewability(), c17863j9.getStatHolder());
    }

    /* JADX INFO: renamed from: a */
    public void m116858a() {
        C17931n9 c17931n9;
        AbstractC17864ja.m117087a("ShoppableAdPresenter: destroy presenter");
        this.f128149c.m116529a((C17727bb.a) null);
        this.f128149c.m116537d();
        WeakReference weakReference = this.f128151e;
        if (weakReference != null && (c17931n9 = (C17931n9) weakReference.get()) != null) {
            c17931n9.setListener(null);
        }
        this.f128151e = null;
    }

    @Override // com.p346my.target.C17931n9.a
    /* JADX INFO: renamed from: a */
    public void mo116859a(int i3, String str, String str2) {
        a aVar = this.f128152f;
        if (aVar == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("WebView error - ");
        sb.append(i3);
        if (!TextUtils.isEmpty(str)) {
            sb.append(", ");
            sb.append(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(", ");
            sb.append(str2);
        }
        aVar.mo116864a(sb.toString());
    }

    /* JADX INFO: renamed from: a */
    public void m116860a(a aVar) {
        this.f128152f = aVar;
    }

    @Override // com.p346my.target.C17931n9.a
    /* JADX INFO: renamed from: a */
    public void mo116861a(String str) {
        AbstractC17864ja.m117087a("ShoppableAdPresenter: on shoppable view click, url - " + str);
        a aVar = this.f128152f;
        if (aVar != null) {
            aVar.mo116865b(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public long m116862b() {
        C17931n9 c17931n9;
        WeakReference weakReference = this.f128151e;
        if (weakReference == null || (c17931n9 = (C17931n9) weakReference.get()) == null) {
            return 0L;
        }
        return c17931n9.getAndResetInteractionEnd();
    }

    /* JADX INFO: renamed from: c */
    public View m116863c() {
        C17931n9 c17931n9;
        WeakReference weakReference = this.f128151e;
        if (weakReference != null && (c17931n9 = (C17931n9) weakReference.get()) != null) {
            return c17931n9;
        }
        Context context = (Context) this.f128148b.get();
        if (context == null) {
            AbstractC17864ja.m117087a("ShoppableAdPresenter: context is null");
            return null;
        }
        C17931n9 c17931n10 = new C17931n9(context);
        c17931n10.setListener(this);
        c17931n10.m116896a(this.f128150d);
        this.f128149c.m116535b(c17931n10);
        c17931n10.m116898a(null, this.f128147a.getSource(), "text/html", C13832nb.f102272N, null);
        this.f128151e = new WeakReference(c17931n10);
        return c17931n10;
    }
}
