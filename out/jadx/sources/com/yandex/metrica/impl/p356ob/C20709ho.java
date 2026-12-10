package com.yandex.metrica.impl.p356ob;

import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ho */
/* JADX INFO: loaded from: classes6.dex */
public class C20709ho<T> implements Comparator<Collection<T>> {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20628eo<T> f147570a;

    /* JADX INFO: renamed from: b */
    private final Comparator<T> f147571b;

    public C20709ho(InterfaceC20628eo<T> interfaceC20628eo, Comparator<T> comparator) {
        this.f147570a = interfaceC20628eo;
        this.f147571b = comparator;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Collection collection = (Collection) obj;
        Collection collection2 = (Collection) obj2;
        if (!((collection2 == null) ^ (collection == null))) {
            if (collection == collection2) {
                return 0;
            }
            if (collection.size() == collection2.size()) {
                HashMap map = new HashMap();
                for (Object obj3 : collection) {
                    map.put(this.f147570a.mo131695a((T) obj3), obj3);
                }
                for (Object obj4 : collection2) {
                    Object obj5 = map.get(this.f147570a.mo131695a((T) obj4));
                    if (obj5 == null || this.f147571b.compare((T) obj5, (T) obj4) != 0) {
                    }
                }
                return 0;
            }
        }
        return 10;
    }
}
