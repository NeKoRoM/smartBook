package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.util.SparseArray;
import com.yandex.metrica.YandexMetrica;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Q1 */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC20245Q1 {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Q1$a */
    /* JADX INFO: loaded from: classes2.dex */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo130330a(Context context);
    }

    /* JADX INFO: renamed from: a */
    protected abstract int mo130327a(C21050ue c21050ue);

    /* JADX INFO: renamed from: a */
    abstract SparseArray<a> mo130328a();

    /* JADX INFO: renamed from: a */
    public synchronized void m130981a(Context context) {
        try {
            C21050ue c21050ue = new C21050ue(context);
            int iMo130327a = mo130327a(c21050ue);
            int libraryApiLevel = YandexMetrica.getLibraryApiLevel();
            if (iMo130327a != libraryApiLevel) {
                if (iMo130327a > 0 && iMo130327a < libraryApiLevel) {
                    SparseArray<a> sparseArrayMo130328a = mo130328a();
                    while (true) {
                        iMo130327a++;
                        if (iMo130327a > libraryApiLevel) {
                            break;
                        }
                        a aVar = sparseArrayMo130328a.get(iMo130327a);
                        if (aVar != null) {
                            aVar.mo130330a(context);
                        }
                    }
                }
                mo130329a(c21050ue, libraryApiLevel);
                c21050ue.m132884b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo130329a(C21050ue c21050ue, int i3);
}
