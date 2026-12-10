package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.C3944i;

/* JADX INFO: renamed from: com.apm.insight.runtime.t */
/* JADX INFO: loaded from: classes12.dex */
public final class C4030t {

    /* JADX INFO: renamed from: a */
    private String f52438a = null;

    /* JADX INFO: renamed from: b */
    private int f52439b = -1;

    public C4030t(Context context) {
    }

    /* JADX INFO: renamed from: a */
    public String m45455a() {
        if (!TextUtils.isEmpty(this.f52438a) && !"0".equals(this.f52438a)) {
            return this.f52438a;
        }
        String strM45320d = C3944i.m44736a().m45320d();
        this.f52438a = strM45320d;
        if (!TextUtils.isEmpty(strM45320d) && !"0".equals(this.f52438a)) {
            return this.f52438a;
        }
        String strM45439b = C4029s.m45427a().m45439b();
        this.f52438a = strM45439b;
        return strM45439b;
    }

    /* JADX INFO: renamed from: a */
    public void m45456a(String str) {
        this.f52438a = str;
        C4029s.m45427a().m45441b(str);
    }

    /* JADX INFO: renamed from: b */
    public boolean m45457b() {
        return this.f52438a != null;
    }
}
