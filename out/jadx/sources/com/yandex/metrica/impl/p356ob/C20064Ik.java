package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ik */
/* JADX INFO: loaded from: classes9.dex */
class C20064Ik {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19964Ek f145404a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C19914Ck f145405b;

    C20064Ik(@NonNull Context context) {
        this(new C19964Ek(context), new C19914Ck());
    }

    @VisibleForTesting
    C20064Ik(@NonNull C19964Ek c19964Ek, @NonNull C19914Ck c19914Ck) {
        this.f145404a = c19964Ek;
        this.f145405b = c19914Ck;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    EnumC21165yl m130542a(@NonNull Activity activity, @Nullable C20065Il c20065Il) {
        if (c20065Il == null) {
            return EnumC21165yl.NULL_UI_ACCESS_CONFIG;
        }
        if (!c20065Il.f145406a) {
            return EnumC21165yl.UI_PARING_FEATURE_DISABLED;
        }
        C20543bm c20543bm = c20065Il.f145410e;
        if (c20543bm == null) {
            return EnumC21165yl.NULL_UI_PARSING_CONFIG;
        }
        if (this.f145404a.m133393a(activity, c20543bm)) {
            return EnumC21165yl.FORBIDDEN_FOR_APP;
        }
        return this.f145405b.m133393a(activity, c20065Il.f145410e) ? EnumC21165yl.FORBIDDEN_FOR_ACTIVITY : EnumC21165yl.OK;
    }
}
