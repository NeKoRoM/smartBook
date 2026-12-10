package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rc */
/* JADX INFO: loaded from: classes11.dex */
public class C20280Rc {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19852A8 f146082a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C19906Cc f146083b;

    public C20280Rc(@NonNull Context context) {
        this(C20254Qa.m130989a(context).m131003e(), new C19906Cc(context));
    }

    @VisibleForTesting
    C20280Rc(@NonNull C19852A8 c19852a8, @NonNull C19906Cc c19906Cc) {
        this.f146082a = c19852a8;
        this.f146083b = c19906Cc;
    }

    /* JADX INFO: renamed from: a */
    public void m131170a(@NonNull C20330Tc c20330Tc) {
        String strM130138a = this.f146083b.m130138a(c20330Tc);
        if (TextUtils.isEmpty(strM130138a)) {
            return;
        }
        this.f146082a.m132871a(c20330Tc.m131361d(), strM130138a);
    }
}
