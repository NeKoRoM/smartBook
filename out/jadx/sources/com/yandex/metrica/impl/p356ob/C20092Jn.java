package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Jn */
/* JADX INFO: loaded from: classes9.dex */
public class C20092Jn {

    /* JADX INFO: renamed from: a */
    private final String f145517a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20066Im f145518b;

    public C20092Jn(int i3, @NonNull String str, @NonNull C20066Im c20066Im) {
        this.f145517a = str;
        this.f145518b = c20066Im;
    }

    /* JADX INFO: renamed from: a */
    public void m130623a(@NonNull String str) {
        if (this.f145518b.m133570c()) {
            this.f145518b.m133569c("The %s has reached the total size limit that equals %d symbols. Item with key %s will be ignored", this.f145517a, Integer.valueOf(IronSourceConstants.NT_AUCTION_REQUEST), str);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m130624a(@NonNull C20016Gm c20016Gm, @NonNull String str, @Nullable String str2) {
        int iM130385a = c20016Gm.m130385a();
        if (str2 != null) {
            iM130385a += str2.length();
        }
        if (c20016Gm.containsKey(str)) {
            String str3 = c20016Gm.get(str);
            if (str3 != null) {
                iM130385a -= str3.length();
            }
        } else {
            iM130385a += str.length();
        }
        return iM130385a > 4500;
    }
}
