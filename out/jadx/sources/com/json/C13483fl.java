package com.json;

import android.text.TextUtils;
import com.json.mediationsdk.C13784p;
import com.json.mediationsdk.utils.IronSourceUtils;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.fl */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ&\u0010\b\u001a\u00020\u00072\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u000b"}, m150671d2 = {"Lcom/ironsource/fl;", "", "", "", "mediationTypes", "", "isDemandOnlyInit", "", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13483fl {
    /* JADX INFO: renamed from: a */
    public final void m94706a(@Nullable Map<String, String> mediationTypes, boolean isDemandOnlyInit) {
        if (isDemandOnlyInit && TextUtils.isEmpty(C13784p.m96581m().m96659q()) && mediationTypes != null && !mediationTypes.isEmpty()) {
            for (String str : mediationTypes.keySet()) {
                if (IronSourceUtils.doesClassExist(str)) {
                    String str2 = mediationTypes.get(str);
                    if (!TextUtils.isEmpty(str2)) {
                        str = str2;
                    }
                    C13784p.m96581m().mo96652h(str);
                    return;
                }
            }
        }
    }
}
