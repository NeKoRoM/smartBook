package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes8.dex */
public class SharedValues {

    /* JADX INFO: renamed from: a */
    private SparseIntArray f34859a = new SparseIntArray();

    /* JADX INFO: renamed from: b */
    private HashMap f34860b = new HashMap();

    /* JADX INFO: loaded from: classes3.dex */
    public interface SharedValuesListener {
    }

    /* JADX INFO: renamed from: a */
    public void m26213a(int i3, SharedValuesListener sharedValuesListener) {
        HashSet hashSet = (HashSet) this.f34860b.get(Integer.valueOf(i3));
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f34860b.put(Integer.valueOf(i3), hashSet);
        }
        hashSet.add(new WeakReference(sharedValuesListener));
    }

    /* JADX INFO: renamed from: b */
    public void m26214b(int i3, SharedValuesListener sharedValuesListener) {
        HashSet<WeakReference> hashSet = (HashSet) this.f34860b.get(Integer.valueOf(i3));
        if (hashSet == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (WeakReference weakReference : hashSet) {
            SharedValuesListener sharedValuesListener2 = (SharedValuesListener) weakReference.get();
            if (sharedValuesListener2 == null || sharedValuesListener2 == sharedValuesListener) {
                arrayList.add(weakReference);
            }
        }
        hashSet.removeAll(arrayList);
    }
}
