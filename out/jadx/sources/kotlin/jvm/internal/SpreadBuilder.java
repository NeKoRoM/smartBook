package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class SpreadBuilder {

    /* JADX INFO: renamed from: a */
    private final ArrayList f175974a;

    public SpreadBuilder(int i3) {
        this.f175974a = new ArrayList(i3);
    }

    /* JADX INFO: renamed from: a */
    public void m151793a(Object obj) {
        this.f175974a.add(obj);
    }

    /* JADX INFO: renamed from: b */
    public void m151794b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList arrayList = this.f175974a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f175974a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f175974a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f175974a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.f175974a.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    /* JADX INFO: renamed from: c */
    public int m151795c() {
        return this.f175974a.size();
    }

    /* JADX INFO: renamed from: d */
    public Object[] m151796d(Object[] objArr) {
        return this.f175974a.toArray(objArr);
    }
}
