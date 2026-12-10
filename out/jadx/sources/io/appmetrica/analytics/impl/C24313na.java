package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.na */
/* JADX INFO: loaded from: classes3.dex */
public class C24313na extends AbstractC23552J2 {

    /* JADX INFO: renamed from: b */
    public final InterfaceC24391qa f165397b;

    public C24313na(int i3) {
        this(i3, null);
    }

    public C24313na(int i3, @Nullable InterfaceC24391qa interfaceC24391qa) {
        super(i3);
        this.f165397b = interfaceC24391qa;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23552J2, io.appmetrica.analytics.impl.InterfaceC24391qa
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23548Im mo144270a(@Nullable List<Object> list) {
        int iMo144436b;
        int i3 = 0;
        if (list == null || (list.size() <= this.f163426a && this.f165397b == null)) {
            iMo144436b = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            iMo144436b = 0;
            int i4 = 0;
            for (Object obj : list) {
                if (i4 < this.f163426a) {
                    InterfaceC24391qa interfaceC24391qa = this.f165397b;
                    if (interfaceC24391qa != null) {
                        C23548Im c23548ImMo144270a = interfaceC24391qa.mo144270a(obj);
                        Object obj2 = c23548ImMo144270a.f163420a;
                        iMo144436b += c23548ImMo144270a.f163421b.getBytesTruncated();
                        AbstractC24168hn.m145265a(obj, c23548ImMo144270a.f163420a);
                        obj = obj2;
                    }
                    arrayList.add(obj);
                } else {
                    i3++;
                    iMo144436b += mo144436b(obj);
                }
                i4++;
            }
            list = arrayList;
        }
        return new C23548Im(list, new C23359B4(i3, iMo144436b));
    }

    /* JADX INFO: renamed from: b */
    public int mo144436b(@Nullable Object obj) {
        return 0;
    }

    @Nullable
    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public final InterfaceC24391qa m145571b() {
        return this.f165397b;
    }
}
