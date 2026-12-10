package com.bytedance.sdk.component.YFl;

import android.net.Uri;
import com.bytedance.component.sdk.annotation.MainThread;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
class aIu {
    private final wXo AlY;

    /* JADX INFO: renamed from: Sg */
    private final Set<String> f64044Sg;
    private final Set<String> YFl;

    /* JADX INFO: renamed from: tN */
    private final C5962Ne f64045tN = C5968lG.YFl;

    /* JADX INFO: renamed from: wN */
    private InterfaceC5967eT.YFl f64046wN;

    aIu(wXo wxo, Set<String> set, Set<String> set2) {
        this.AlY = wxo;
        if (set == null || set.isEmpty()) {
            this.YFl = new LinkedHashSet();
        } else {
            this.YFl = new LinkedHashSet(set);
        }
        if (set2 == null || set2.isEmpty()) {
            this.f64044Sg = new LinkedHashSet();
        } else {
            this.f64044Sg = new LinkedHashSet(set2);
        }
    }

    private VOe YFl(String str, AbstractC5963Sg abstractC5963Sg, boolean z2) {
        if (!z2 || this.AlY == null) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: Sg */
    final synchronized VOe m56875Sg(String str, AbstractC5963Sg abstractC5963Sg) {
        return YFl(str, abstractC5963Sg, false);
    }

    /* JADX INFO: renamed from: Sg */
    void m56876Sg(C5962Ne.YFl yFl) {
        if (this.f64045tN != null) {
            throw null;
        }
    }

    @MainThread
    final synchronized VOe YFl(String str, AbstractC5963Sg abstractC5963Sg) throws wXo.YFl {
        return YFl(str, abstractC5963Sg, true);
    }

    @MainThread
    final synchronized VOe YFl(boolean z2, String str, AbstractC5963Sg abstractC5963Sg) throws wXo.YFl {
        InterfaceC5967eT.YFl yFl;
        try {
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            if (host == null) {
                return null;
            }
            VOe vOe = this.f64044Sg.contains(abstractC5963Sg.YFl()) ? VOe.PUBLIC : null;
            for (String str2 : this.YFl) {
                if (uri.getHost().equals(str2) || host.endsWith(".".concat(String.valueOf(str2)))) {
                    vOe = VOe.PRIVATE;
                    break;
                }
            }
            if (vOe == null && (yFl = this.f64046wN) != null && yFl.YFl(str)) {
                if (this.f64046wN.YFl(str, abstractC5963Sg.YFl())) {
                    return null;
                }
                vOe = VOe.PRIVATE;
            }
            VOe vOeYFl = z2 ? YFl(str, abstractC5963Sg) : m56875Sg(str, abstractC5963Sg);
            return vOeYFl != null ? vOeYFl : vOe;
        } catch (Throwable th) {
            throw th;
        }
    }

    void YFl(C5962Ne.YFl yFl) {
        if (this.f64045tN != null) {
            throw null;
        }
    }

    void YFl(InterfaceC5967eT.YFl yFl) {
        this.f64046wN = yFl;
    }
}
