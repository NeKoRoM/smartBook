package androidx.media3.exoplayer.source;

import android.util.SparseArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;

/* JADX INFO: loaded from: classes13.dex */
final class SpannedData<V> {

    /* JADX INFO: renamed from: c */
    private final Consumer f42887c;

    /* JADX INFO: renamed from: b */
    private final SparseArray f42886b = new SparseArray();

    /* JADX INFO: renamed from: a */
    private int f42885a = -1;

    public SpannedData(Consumer consumer) {
        this.f42887c = consumer;
    }

    /* JADX INFO: renamed from: a */
    public void m36206a(int i3, Object obj) {
        if (this.f42885a == -1) {
            Assertions.m32646g(this.f42886b.size() == 0);
            this.f42885a = 0;
        }
        if (this.f42886b.size() > 0) {
            SparseArray sparseArray = this.f42886b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            Assertions.m32640a(i3 >= iKeyAt);
            if (iKeyAt == i3) {
                Consumer consumer = this.f42887c;
                SparseArray sparseArray2 = this.f42886b;
                consumer.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f42886b.append(i3, obj);
    }

    /* JADX INFO: renamed from: b */
    public void m36207b() {
        for (int i3 = 0; i3 < this.f42886b.size(); i3++) {
            this.f42887c.accept(this.f42886b.valueAt(i3));
        }
        this.f42885a = -1;
        this.f42886b.clear();
    }

    /* JADX INFO: renamed from: c */
    public void m36208c(int i3) {
        for (int size = this.f42886b.size() - 1; size >= 0 && i3 < this.f42886b.keyAt(size); size--) {
            this.f42887c.accept(this.f42886b.valueAt(size));
            this.f42886b.removeAt(size);
        }
        this.f42885a = this.f42886b.size() > 0 ? Math.min(this.f42885a, this.f42886b.size() - 1) : -1;
    }

    /* JADX INFO: renamed from: d */
    public void m36209d(int i3) {
        int i4 = 0;
        while (i4 < this.f42886b.size() - 1) {
            int i5 = i4 + 1;
            if (i3 < this.f42886b.keyAt(i5)) {
                return;
            }
            this.f42887c.accept(this.f42886b.valueAt(i4));
            this.f42886b.removeAt(i4);
            int i6 = this.f42885a;
            if (i6 > 0) {
                this.f42885a = i6 - 1;
            }
            i4 = i5;
        }
    }

    /* JADX INFO: renamed from: e */
    public Object m36210e(int i3) {
        if (this.f42885a == -1) {
            this.f42885a = 0;
        }
        while (true) {
            int i4 = this.f42885a;
            if (i4 <= 0 || i3 >= this.f42886b.keyAt(i4)) {
                break;
            }
            this.f42885a--;
        }
        while (this.f42885a < this.f42886b.size() - 1 && i3 >= this.f42886b.keyAt(this.f42885a + 1)) {
            this.f42885a++;
        }
        return this.f42886b.valueAt(this.f42885a);
    }

    /* JADX INFO: renamed from: f */
    public Object m36211f() {
        SparseArray sparseArray = this.f42886b;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    /* JADX INFO: renamed from: g */
    public boolean m36212g() {
        return this.f42886b.size() == 0;
    }
}
