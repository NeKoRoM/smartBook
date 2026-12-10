package com.applovin.impl;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.y5 */
/* JADX INFO: loaded from: classes13.dex */
public final class C5305y5 implements InterfaceC4204b7 {

    /* JADX INFO: renamed from: a */
    private final Object f60620a = new Object();

    /* JADX INFO: renamed from: b */
    private C4946sd.e f60621b;

    /* JADX INFO: renamed from: c */
    private InterfaceC4126a7 f60622c;

    /* JADX INFO: renamed from: d */
    private InterfaceC4826pa.b f60623d;

    /* JADX INFO: renamed from: e */
    private String f60624e;

    /* JADX INFO: renamed from: a */
    private InterfaceC4126a7 m54119a(C4946sd.e eVar) {
        InterfaceC4826pa.b bVarM46790a = this.f60623d;
        if (bVarM46790a == null) {
            bVarM46790a = new C4239c6.b().m46790a(this.f60624e);
        }
        Uri uri = eVar.f58027b;
        C4869qa c4869qa = new C4869qa(uri == null ? null : uri.toString(), eVar.f58031f, bVarM46790a);
        AbstractC4841pp it = eVar.f58028c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c4869qa.m50832a((String) entry.getKey(), (String) entry.getValue());
        }
        C5268x5 c5268x5M53741a = new C5268x5.b().m53738a(eVar.f58026a, C4576l9.f56048d).m53739a(eVar.f58029d).m53742b(eVar.f58030e).m53740a(AbstractC5126tb.m52618a(eVar.f58032g)).m53741a(c4869qa);
        c5268x5M53741a.m53737a(0, eVar.m51515b());
        return c5268x5M53741a;
    }

    @Override // com.applovin.impl.InterfaceC4204b7
    /* JADX INFO: renamed from: a */
    public InterfaceC4126a7 mo46400a(C4946sd c4946sd) {
        InterfaceC4126a7 interfaceC4126a7;
        AbstractC4198b1.m46363a(c4946sd.f58001b);
        C4946sd.e eVar = c4946sd.f58001b.f58056c;
        if (eVar == null || AbstractC5288xp.f60487a < 18) {
            return InterfaceC4126a7.f52870a;
        }
        synchronized (this.f60620a) {
            try {
                if (!AbstractC5288xp.m53949a(eVar, this.f60621b)) {
                    this.f60621b = eVar;
                    this.f60622c = m54119a(eVar);
                }
                interfaceC4126a7 = (InterfaceC4126a7) AbstractC4198b1.m46363a(this.f60622c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC4126a7;
    }
}
