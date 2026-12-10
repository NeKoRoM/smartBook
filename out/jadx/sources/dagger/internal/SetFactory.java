package dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class SetFactory<T> implements Factory<Set<T>> {

    /* JADX INFO: renamed from: c */
    private static final Factory f162399c = InstanceFactory.m143800a(Collections.emptySet());

    /* JADX INFO: renamed from: a */
    private final List f162400a;

    /* JADX INFO: renamed from: b */
    private final List f162401b;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Builder<T> {
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Set get() {
        int size = this.f162400a.size();
        ArrayList arrayList = new ArrayList(this.f162401b.size());
        int size2 = this.f162401b.size();
        for (int i3 = 0; i3 < size2; i3++) {
            Collection collection = (Collection) ((Provider) this.f162401b.get(i3)).get();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSetM143793b = DaggerCollections.m143793b(size);
        int size3 = this.f162400a.size();
        for (int i4 = 0; i4 < size3; i4++) {
            hashSetM143793b.add(Preconditions.m143817b(((Provider) this.f162400a.get(i4)).get()));
        }
        int size4 = arrayList.size();
        for (int i5 = 0; i5 < size4; i5++) {
            Iterator it = ((Collection) arrayList.get(i5)).iterator();
            while (it.hasNext()) {
                hashSetM143793b.add(Preconditions.m143817b(it.next()));
            }
        }
        return Collections.unmodifiableSet(hashSetM143793b);
    }
}
