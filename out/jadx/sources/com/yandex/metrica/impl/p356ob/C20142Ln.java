package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ln */
/* JADX INFO: loaded from: classes11.dex */
public class C20142Ln {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20117Kn f145626a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20092Jn f145627b;

    public C20142Ln(@NonNull C20066Im c20066Im, @NonNull String str) {
        this(new C20117Kn(30, 50, 4000, str, c20066Im), new C20092Jn(IronSourceConstants.NT_AUCTION_REQUEST, str, c20066Im));
    }

    @VisibleForTesting
    C20142Ln(@NonNull C20117Kn c20117Kn, @NonNull C20092Jn c20092Jn) {
        this.f145626a = c20117Kn;
        this.f145627b = c20092Jn;
    }

    /* JADX INFO: renamed from: a */
    synchronized boolean m130731a(@NonNull C20016Gm c20016Gm, @NonNull String str, @Nullable String str2) {
        try {
            if (c20016Gm.size() >= this.f145626a.m130670a().m130388a() && (this.f145626a.m130670a().m130388a() != c20016Gm.size() || !c20016Gm.containsKey(str))) {
                this.f145626a.m130671a(str);
            } else {
                if (!this.f145627b.m130624a(c20016Gm, str, str2)) {
                    c20016Gm.put(str, str2);
                    return true;
                }
                this.f145627b.m130623a(str);
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m130732b(@Nullable C20016Gm c20016Gm, @NonNull String str, @Nullable String str2) {
        if (c20016Gm == null) {
            return false;
        }
        String strMo130191a = this.f145626a.m130672b().mo130191a(str);
        String strMo130191a2 = this.f145626a.m130673c().mo130191a(str2);
        if (!c20016Gm.containsKey(strMo130191a)) {
            if (strMo130191a2 != null) {
                return m130731a(c20016Gm, strMo130191a, strMo130191a2);
            }
            return false;
        }
        String str3 = c20016Gm.get(strMo130191a);
        if (strMo130191a2 == null || !strMo130191a2.equals(str3)) {
            return m130731a(c20016Gm, strMo130191a, strMo130191a2);
        }
        return false;
    }
}
