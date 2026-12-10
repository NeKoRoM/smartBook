package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Sn */
/* JADX INFO: loaded from: classes11.dex */
public class C20316Sn extends AbstractC20291Rn {

    /* JADX INFO: renamed from: b */
    @Nullable
    private final AbstractC20291Rn f146294b;

    public C20316Sn(int i3) {
        this(i3, null);
    }

    public C20316Sn(int i3, @Nullable AbstractC20291Rn abstractC20291Rn) {
        super(i3);
        this.f146294b = abstractC20291Rn;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20291Rn
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20267Qn<List<Object>, C20042Hn> mo131264a(@Nullable List<Object> list) {
        int iMo130699b;
        int i3 = 0;
        if (list == null || (list.size() <= m131263a() && this.f146294b == null)) {
            iMo130699b = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            iMo130699b = 0;
            int i4 = 0;
            for (Object obj : list) {
                if (i4 < m131263a()) {
                    AbstractC20291Rn abstractC20291Rn = this.f146294b;
                    if (abstractC20291Rn != null) {
                        C20267Qn<Object, InterfaceC19992Fn> c20267QnMo131264a = abstractC20291Rn.mo131264a(obj);
                        Object obj2 = c20267QnMo131264a.f146042a;
                        iMo130699b += c20267QnMo131264a.f146043b.mo130226a();
                        obj = obj2;
                    }
                    arrayList.add(obj);
                } else {
                    i3++;
                    iMo130699b += mo130699b(obj);
                }
                i4++;
            }
            list = arrayList;
        }
        return new C20267Qn<>(list, new C20042Hn(i3, iMo130699b));
    }

    /* JADX INFO: renamed from: b */
    protected int mo130699b(@Nullable Object obj) {
        throw null;
    }
}
