package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zk */
/* JADX INFO: loaded from: classes4.dex */
abstract class AbstractC20488Zk<T> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private List<Object> f146961a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20413Wk f146962b;

    AbstractC20488Zk(@Nullable T t2, @NonNull C20413Wk c20413Wk) {
        this.f146961a = m131732c(t2);
        this.f146962b = c20413Wk;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    private List<Object> m131732c(@Nullable T t2) {
        InterfaceC20707hm c20363Uk;
        Pattern patternCompile;
        Pattern patternCompile2;
        ArrayList arrayList = new ArrayList();
        if (t2 == null) {
            return arrayList;
        }
        int iMo130725b = mo130725b(t2);
        List<C20626em> listMo130724a = mo130724a(t2);
        arrayList.add(new C19915Cl(iMo130725b));
        for (C20626em c20626em : listMo130724a) {
            int iOrdinal = c20626em.f147332a.ordinal();
            if (iOrdinal == 0) {
                c20363Uk = new C20363Uk(c20626em.f147333b);
            } else if (iOrdinal != 1) {
                c20363Uk = null;
                if (iOrdinal == 2) {
                    try {
                        patternCompile = Pattern.compile(c20626em.f147333b);
                    } catch (Throwable unused) {
                        patternCompile = null;
                    }
                    if (patternCompile != null) {
                        c20363Uk = new C20922pl(patternCompile);
                    }
                } else if (iOrdinal == 3) {
                    try {
                        patternCompile2 = Pattern.compile(c20626em.f147333b);
                    } catch (Throwable unused2) {
                        patternCompile2 = null;
                    }
                    if (patternCompile2 != null) {
                        c20363Uk = new C20239Pk(patternCompile2);
                    }
                }
            } else {
                c20363Uk = new C20114Kk(c20626em.f147333b);
            }
            if (c20363Uk != null) {
                arrayList.add(c20363Uk);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20413Wk m131733a() {
        return this.f146962b;
    }

    /* JADX INFO: renamed from: a */
    abstract List<C20626em> mo130724a(@NonNull T t2);

    /* JADX INFO: renamed from: b */
    abstract int mo130725b(@NonNull T t2);

    @NonNull
    /* JADX INFO: renamed from: b */
    List<Object> m131734b() {
        return this.f146961a;
    }

    /* JADX INFO: renamed from: d */
    void m131735d(@Nullable T t2) {
        this.f146962b.m131571a();
        this.f146961a = m131732c(t2);
    }
}
