package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nd */
/* JADX INFO: loaded from: classes4.dex */
public class C20182Nd {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19877B8 f145732a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C19852A8 f145733b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20107Kd f145734c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20057Id f145735d;

    public C20182Nd(@NonNull Context context) {
        this(C20254Qa.m130989a(context).m131004f(), C20254Qa.m130989a(context).m131003e(), new C19906Cc(context), new C20082Jd(), new C20032Hd());
    }

    @VisibleForTesting
    C20182Nd(@NonNull C19877B8 c19877b8, @NonNull C19852A8 c19852a8, @NonNull C19906Cc c19906Cc, @NonNull C20082Jd c20082Jd, @NonNull C20032Hd c20032Hd) {
        this(c19877b8, c19852a8, new C20107Kd(c19906Cc, c20082Jd), new C20057Id(c19906Cc, c20032Hd));
    }

    @VisibleForTesting
    C20182Nd(@NonNull C19877B8 c19877b8, @NonNull C19852A8 c19852a8, @NonNull C20107Kd c20107Kd, @NonNull C20057Id c20057Id) {
        this.f145732a = c19877b8;
        this.f145733b = c19852a8;
        this.f145734c = c20107Kd;
        this.f145735d = c20057Id;
    }

    /* JADX INFO: renamed from: a */
    public C20157Md m130819a(int i3) {
        Map<Long, String> mapM132870a = this.f145732a.m132870a(i3);
        Map<Long, String> mapM132870a2 = this.f145733b.m132870a(i3);
        C20358Uf c20358Uf = new C20358Uf();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = (LinkedHashMap) mapM132870a;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            C20358Uf.b bVarM130650a = this.f145734c.m130650a(((Long) entry.getKey()).longValue(), (String) entry.getValue());
            if (bVarM130650a != null) {
                arrayList.add(bVarM130650a);
            }
        }
        c20358Uf.f146414b = (C20358Uf.b[]) arrayList.toArray(new C20358Uf.b[arrayList.size()]);
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) mapM132870a2;
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            C20358Uf.a aVarM130515a = this.f145735d.m130515a(((Long) entry2.getKey()).longValue(), (String) entry2.getValue());
            if (aVarM130515a != null) {
                arrayList2.add(aVarM130515a);
            }
        }
        c20358Uf.f146415c = (C20358Uf.a[]) arrayList2.toArray(new C20358Uf.a[arrayList2.size()]);
        return new C20157Md(mapM132870a.isEmpty() ? -1L : ((Long) Collections.max(linkedHashMap.keySet())).longValue(), mapM132870a2.isEmpty() ? -1L : ((Long) Collections.max(linkedHashMap2.keySet())).longValue(), c20358Uf);
    }

    /* JADX INFO: renamed from: a */
    public void m130820a(C20157Md c20157Md) {
        long j3 = c20157Md.f145691a;
        if (j3 >= 0) {
            this.f145732a.m132874c(j3);
        }
        long j4 = c20157Md.f145692b;
        if (j4 >= 0) {
            this.f145733b.m132874c(j4);
        }
    }
}
