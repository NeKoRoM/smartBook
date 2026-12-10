package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.A7 */
/* JADX INFO: loaded from: classes14.dex */
public class C19851A7 implements InterfaceC20614ea<C20746j7, C20159Mf> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19951E7 f144793a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20962r7 f144794b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C21016t7 f144795c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C19876B7 f144796d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C21151y7 f144797e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C21178z7 f144798f;

    public C19851A7() {
        this(new C19951E7(), new C20962r7(new C19926D7()), new C21016t7(), new C19876B7(), new C21151y7(), new C21178z7());
    }

    @VisibleForTesting
    C19851A7(@NonNull C19951E7 c19951e7, @NonNull C20962r7 c20962r7, @NonNull C21016t7 c21016t7, @NonNull C19876B7 c19876b7, @NonNull C21151y7 c21151y7, @NonNull C21178z7 c21178z7) {
        this.f144793a = c19951e7;
        this.f144794b = c20962r7;
        this.f144795c = c21016t7;
        this.f144796d = c19876b7;
        this.f144797e = c21151y7;
        this.f144798f = c21178z7;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20159Mf mo130024b(@NonNull C20746j7 c20746j7) {
        C20159Mf c20159Mf = new C20159Mf();
        String str = c20746j7.f147663a;
        String str2 = c20159Mf.f145702g;
        if (str == null) {
            str = str2;
        }
        c20159Mf.f145702g = str;
        C20908p7 c20908p7 = c20746j7.f147664b;
        if (c20908p7 != null) {
            C20854n7 c20854n7 = c20908p7.f148385a;
            if (c20854n7 != null) {
                c20159Mf.f145697b = this.f144793a.mo130024b(c20854n7);
            }
            C20611e7 c20611e7 = c20908p7.f148386b;
            if (c20611e7 != null) {
                c20159Mf.f145698c = this.f144794b.mo130024b(c20611e7);
            }
            List<C20800l7> list = c20908p7.f148387c;
            if (list != null) {
                c20159Mf.f145701f = this.f144796d.mo130024b(list);
            }
            String str3 = c20908p7.f148391g;
            String str4 = c20159Mf.f145699d;
            if (str3 == null) {
                str3 = str4;
            }
            c20159Mf.f145699d = str3;
            c20159Mf.f145700e = this.f144795c.m131697a(c20908p7.f148392h);
            if (!TextUtils.isEmpty(c20908p7.f148388d)) {
                c20159Mf.f145705j = this.f144797e.mo130024b(c20908p7.f148388d);
            }
            if (!TextUtils.isEmpty(c20908p7.f148389e)) {
                c20159Mf.f145706k = c20908p7.f148389e.getBytes();
            }
            if (!C20345U2.m131424b(c20908p7.f148390f)) {
                c20159Mf.f145707l = this.f144798f.m133525a(c20908p7.f148390f);
            }
        }
        return c20159Mf;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20746j7 mo130023a(@NonNull C20159Mf c20159Mf) {
        throw new UnsupportedOperationException();
    }
}
