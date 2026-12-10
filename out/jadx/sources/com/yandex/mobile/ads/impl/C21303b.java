package com.yandex.mobile.ads.impl;

import android.net.Uri;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.b */
/* JADX INFO: loaded from: classes10.dex */
public final class C21303b implements InterfaceC21233a {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final l12 f150164a;

    public C21303b(@NotNull l12 urlUtils) {
        Intrinsics.m151744j(urlUtils, "urlUtils");
        this.f150164a = urlUtils;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21233a
    /* JADX INFO: renamed from: a */
    public final boolean mo133660a(@Nullable String str) {
        Object objM150685b;
        this.f150164a.getClass();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(Uri.parse(str).getPathSegments());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        String str2 = null;
        if (Result.m150690g(objM150685b)) {
            objM150685b = null;
        }
        List list = (List) objM150685b;
        if (list != null && !list.isEmpty()) {
            str2 = (String) list.get(0);
        }
        return Intrinsics.m151739e("appcry", str2);
    }
}
