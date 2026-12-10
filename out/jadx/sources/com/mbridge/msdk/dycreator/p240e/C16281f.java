package com.mbridge.msdk.dycreator.p240e;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.dycreator.p235a.C16210b;
import java.io.File;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.e.f */
/* JADX INFO: loaded from: classes4.dex */
public class C16281f {

    /* JADX INFO: renamed from: a */
    private static volatile C16281f f122582a;

    /* JADX INFO: renamed from: b */
    private C16210b f122583b;

    private C16281f(Context context) {
        this.f122583b = null;
        C16210b c16210bM111720a = C16210b.m111720a();
        this.f122583b = c16210bM111720a;
        c16210bM111720a.m111725a(context, "");
    }

    /* JADX INFO: renamed from: a */
    public static C16281f m111838a(Context context) {
        if (f122582a == null) {
            synchronized (C16281f.class) {
                try {
                    if (f122582a == null) {
                        f122582a = new C16281f(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122582a;
    }

    /* JADX INFO: renamed from: a */
    public final View m111839a(ViewGroup viewGroup, String str) {
        if (viewGroup != null && !TextUtils.isEmpty(str)) {
            if (viewGroup.getId() == str.hashCode()) {
                return viewGroup;
            }
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt.getId() == str.hashCode()) {
                    return childAt;
                }
                if (childAt instanceof ViewGroup) {
                    m111839a((ViewGroup) childAt, str);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final View m111840a(String str) {
        if (new File(str).exists()) {
            return this.f122583b.m111733f(str);
        }
        return null;
    }
}
