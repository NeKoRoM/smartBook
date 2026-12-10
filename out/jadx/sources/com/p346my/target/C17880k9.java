package com.p346my.target;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: renamed from: com.my.target.k9 */
/* JADX INFO: loaded from: classes.dex */
public final class C17880k9 implements InterfaceC18123y7 {

    /* JADX INFO: renamed from: a */
    public final C17863j9 f128406a;

    /* JADX INFO: renamed from: b */
    public final C18116y0 f128407b;

    /* JADX INFO: renamed from: c */
    public final WeakReference f128408c;

    /* JADX INFO: renamed from: d */
    public final C17829h9 f128409d;

    public C17880k9(C17863j9 c17863j9, C18116y0 c18116y0, C17829h9 c17829h9, Context context) {
        this.f128406a = c17863j9;
        this.f128407b = c18116y0;
        this.f128409d = c17829h9;
        this.f128408c = new WeakReference(context.getApplicationContext());
    }

    @Override // com.p346my.target.InterfaceC18123y7
    /* JADX INFO: renamed from: a */
    public void mo117152a(C18107x7 c18107x7) {
        C17955o3 c17955o3;
        if (this.f128409d == null) {
            AbstractC17864ja.m117087a("ShoppablePostMessageHandler hasn't shoppableAdsData");
            return;
        }
        if (!c18107x7.f129542a.equals("shoppable")) {
            AbstractC17864ja.m117087a("ShoppablePostMessageHandler has wrong postMessage type");
            return;
        }
        if (!c18107x7.f129543b.equals("click")) {
            AbstractC17864ja.m117087a("ShoppablePostMessageHandler has wrong postMessage action");
            return;
        }
        C17897l9 c17897l9M117347a = new C17914m9().m117347a(c18107x7.f129544c);
        if (c17897l9M117347a == null) {
            AbstractC17864ja.m117087a("ShoppablePostMessageHandler has wrong parse post message params");
            return;
        }
        String str = c17897l9M117347a.f128482a;
        Context context = (Context) this.f128408c.get();
        if (context == null) {
            AbstractC17864ja.m117087a("ShoppablePostMessageHandler hasn't context");
            return;
        }
        Iterator it = this.f128409d.m116944a().iterator();
        do {
            if (!it.hasNext()) {
                c17955o3 = null;
                break;
            }
            c17955o3 = (C17955o3) it.next();
        } while (!str.equals(c17955o3.f127975id));
        if (c17955o3 == null) {
            AbstractC17864ja.m117087a("ShoppablePostMessageHandler cannot find internalShoppableAdsData by id");
        } else {
            C17779ea.m116730a(c17955o3.f128740a.m116690b("click"), context);
            this.f128407b.m118271a(this.f128406a, c17955o3.deeplink, c17955o3.deeplinkFallbackUrl, c17955o3.url, context);
        }
    }
}
