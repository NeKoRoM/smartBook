package com.yandex.mobile.ads.impl;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes6.dex */
public final class ul0 {
    @CanIgnoreReturnValue
    /* JADX INFO: renamed from: a */
    public static void m141475a(Collection collection, vd1 vd1Var) {
        if (!(collection instanceof RandomAccess) || !(collection instanceof List)) {
            Iterator it = collection.iterator();
            vd1Var.getClass();
            while (it.hasNext()) {
                if (vd1Var.apply(it.next())) {
                    it.remove();
                }
            }
            return;
        }
        List list = (List) collection;
        vd1Var.getClass();
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            Object obj = list.get(i4);
            if (!vd1Var.apply(obj)) {
                if (i4 > i3) {
                    try {
                        list.set(i3, obj);
                    } catch (IllegalArgumentException unused) {
                        for (int size = list.size() - 1; size > i4; size--) {
                            if (vd1Var.apply(list.get(size))) {
                                list.remove(size);
                            }
                        }
                        for (int i5 = i4 - 1; i5 >= i3; i5--) {
                            list.remove(i5);
                        }
                        return;
                    } catch (UnsupportedOperationException unused2) {
                        for (int size2 = list.size() - 1; size2 > i4; size2--) {
                            if (vd1Var.apply(list.get(size2))) {
                                list.remove(size2);
                            }
                        }
                        for (int i6 = i4 - 1; i6 >= i3; i6--) {
                            list.remove(i6);
                        }
                        return;
                    }
                }
                i3++;
            }
        }
        list.subList(i3, list.size()).clear();
    }
}
