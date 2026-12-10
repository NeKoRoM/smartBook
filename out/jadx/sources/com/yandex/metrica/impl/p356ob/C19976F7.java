package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.F7 */
/* JADX INFO: loaded from: classes14.dex */
public class C19976F7 implements InterfaceC20614ea<C20908p7, C20134Lf> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19951E7 f145134a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20962r7 f145135b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C21016t7 f145136c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C19876B7 f145137d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C21151y7 f145138e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C21178z7 f145139f;

    public C19976F7() {
        this(new C19951E7(), new C20962r7(new C19926D7()), new C21016t7(), new C19876B7(), new C21151y7(), new C21178z7());
    }

    @VisibleForTesting
    C19976F7(@NonNull C19951E7 c19951e7, @NonNull C20962r7 c20962r7, @NonNull C21016t7 c21016t7, @NonNull C19876B7 c19876b7, @NonNull C21151y7 c21151y7, @NonNull C21178z7 c21178z7) {
        this.f145135b = c20962r7;
        this.f145134a = c19951e7;
        this.f145136c = c21016t7;
        this.f145137d = c19876b7;
        this.f145138e = c21151y7;
        this.f145139f = c21178z7;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20134Lf mo130024b(@NonNull C20908p7 c20908p7) {
        C20134Lf c20134Lf = new C20134Lf();
        C20854n7 c20854n7 = c20908p7.f148385a;
        if (c20854n7 != null) {
            c20134Lf.f145603b = this.f145134a.mo130024b(c20854n7);
        }
        C20611e7 c20611e7 = c20908p7.f148386b;
        if (c20611e7 != null) {
            c20134Lf.f145604c = this.f145135b.mo130024b(c20611e7);
        }
        List<C20800l7> list = c20908p7.f148387c;
        if (list != null) {
            c20134Lf.f145607f = this.f145137d.mo130024b(list);
        }
        String str = c20908p7.f148391g;
        if (str != null) {
            c20134Lf.f145605d = str;
        }
        c20134Lf.f145606e = this.f145136c.m131697a(c20908p7.f148392h);
        if (!TextUtils.isEmpty(c20908p7.f148388d)) {
            c20134Lf.f145610i = this.f145138e.mo130024b(c20908p7.f148388d);
        }
        if (!TextUtils.isEmpty(c20908p7.f148389e)) {
            c20134Lf.f145611j = c20908p7.f148389e.getBytes();
        }
        if (!C20345U2.m131424b(c20908p7.f148390f)) {
            c20134Lf.f145612k = this.f145139f.m133525a(c20908p7.f148390f);
        }
        return c20134Lf;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20908p7 mo130023a(@NonNull C20134Lf c20134Lf) {
        throw new UnsupportedOperationException();
    }
}
