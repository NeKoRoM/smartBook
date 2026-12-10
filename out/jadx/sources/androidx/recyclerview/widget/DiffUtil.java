package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DiffUtil {

    /* JADX INFO: renamed from: a */
    private static final Comparator f46546a = new Comparator<Diagonal>() { // from class: androidx.recyclerview.widget.DiffUtil.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Diagonal diagonal, Diagonal diagonal2) {
            return diagonal.f46549a - diagonal2.f46549a;
        }
    };

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class Callback {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo39594a(int i3, int i4);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo39595b(int i3, int i4);

        /* JADX INFO: renamed from: c */
        public Object mo39596c(int i3, int i4) {
            return null;
        }

        /* JADX INFO: renamed from: d */
        public abstract int mo39597d();

        /* JADX INFO: renamed from: e */
        public abstract int mo39598e();
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class CenteredArray {

        /* JADX INFO: renamed from: a */
        private final int[] f46547a;

        /* JADX INFO: renamed from: b */
        private final int f46548b;

        CenteredArray(int i3) {
            int[] iArr = new int[i3];
            this.f46547a = iArr;
            this.f46548b = iArr.length / 2;
        }

        /* JADX INFO: renamed from: a */
        int[] m39715a() {
            return this.f46547a;
        }

        /* JADX INFO: renamed from: b */
        int m39716b(int i3) {
            return this.f46547a[i3 + this.f46548b];
        }

        /* JADX INFO: renamed from: c */
        void m39717c(int i3, int i4) {
            this.f46547a[i3 + this.f46548b] = i4;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class Diagonal {

        /* JADX INFO: renamed from: a */
        public final int f46549a;

        /* JADX INFO: renamed from: b */
        public final int f46550b;

        /* JADX INFO: renamed from: c */
        public final int f46551c;

        Diagonal(int i3, int i4, int i5) {
            this.f46549a = i3;
            this.f46550b = i4;
            this.f46551c = i5;
        }

        /* JADX INFO: renamed from: a */
        int m39718a() {
            return this.f46549a + this.f46551c;
        }

        /* JADX INFO: renamed from: b */
        int m39719b() {
            return this.f46550b + this.f46551c;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class DiffResult {

        /* JADX INFO: renamed from: a */
        private final List f46552a;

        /* JADX INFO: renamed from: b */
        private final int[] f46553b;

        /* JADX INFO: renamed from: c */
        private final int[] f46554c;

        /* JADX INFO: renamed from: d */
        private final Callback f46555d;

        /* JADX INFO: renamed from: e */
        private final int f46556e;

        /* JADX INFO: renamed from: f */
        private final int f46557f;

        /* JADX INFO: renamed from: g */
        private final boolean f46558g;

        DiffResult(Callback callback, List list, int[] iArr, int[] iArr2, boolean z2) {
            this.f46552a = list;
            this.f46553b = iArr;
            this.f46554c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f46555d = callback;
            this.f46556e = callback.mo39598e();
            this.f46557f = callback.mo39597d();
            this.f46558g = z2;
            m39720a();
            m39722e();
        }

        /* JADX INFO: renamed from: a */
        private void m39720a() {
            Diagonal diagonal = this.f46552a.isEmpty() ? null : (Diagonal) this.f46552a.get(0);
            if (diagonal == null || diagonal.f46549a != 0 || diagonal.f46550b != 0) {
                this.f46552a.add(0, new Diagonal(0, 0, 0));
            }
            this.f46552a.add(new Diagonal(this.f46556e, this.f46557f, 0));
        }

        /* JADX INFO: renamed from: d */
        private void m39721d(int i3) {
            int size = this.f46552a.size();
            int iM39719b = 0;
            for (int i4 = 0; i4 < size; i4++) {
                Diagonal diagonal = (Diagonal) this.f46552a.get(i4);
                while (iM39719b < diagonal.f46550b) {
                    if (this.f46554c[iM39719b] == 0 && this.f46555d.mo39595b(i3, iM39719b)) {
                        int i5 = this.f46555d.mo39594a(i3, iM39719b) ? 8 : 4;
                        this.f46553b[i3] = (iM39719b << 4) | i5;
                        this.f46554c[iM39719b] = (i3 << 4) | i5;
                        return;
                    }
                    iM39719b++;
                }
                iM39719b = diagonal.m39719b();
            }
        }

        /* JADX INFO: renamed from: e */
        private void m39722e() {
            for (Diagonal diagonal : this.f46552a) {
                for (int i3 = 0; i3 < diagonal.f46551c; i3++) {
                    int i4 = diagonal.f46549a + i3;
                    int i5 = diagonal.f46550b + i3;
                    int i6 = this.f46555d.mo39594a(i4, i5) ? 1 : 2;
                    this.f46553b[i4] = (i5 << 4) | i6;
                    this.f46554c[i5] = (i4 << 4) | i6;
                }
            }
            if (this.f46558g) {
                m39723f();
            }
        }

        /* JADX INFO: renamed from: f */
        private void m39723f() {
            int iM39718a = 0;
            for (Diagonal diagonal : this.f46552a) {
                while (iM39718a < diagonal.f46549a) {
                    if (this.f46553b[iM39718a] == 0) {
                        m39721d(iM39718a);
                    }
                    iM39718a++;
                }
                iM39718a = diagonal.m39718a();
            }
        }

        /* JADX INFO: renamed from: g */
        private static PostponedUpdate m39724g(Collection collection, int i3, boolean z2) {
            PostponedUpdate postponedUpdate;
            Iterator it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    postponedUpdate = null;
                    break;
                }
                postponedUpdate = (PostponedUpdate) it.next();
                if (postponedUpdate.f46559a == i3 && postponedUpdate.f46561c == z2) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                PostponedUpdate postponedUpdate2 = (PostponedUpdate) it.next();
                if (z2) {
                    postponedUpdate2.f46560b--;
                } else {
                    postponedUpdate2.f46560b++;
                }
            }
            return postponedUpdate;
        }

        /* JADX INFO: renamed from: b */
        public void m39725b(ListUpdateCallback listUpdateCallback) {
            int i3;
            BatchingListUpdateCallback batchingListUpdateCallback = listUpdateCallback instanceof BatchingListUpdateCallback ? (BatchingListUpdateCallback) listUpdateCallback : new BatchingListUpdateCallback(listUpdateCallback);
            int i4 = this.f46556e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i5 = this.f46556e;
            int i6 = this.f46557f;
            for (int size = this.f46552a.size() - 1; size >= 0; size--) {
                Diagonal diagonal = (Diagonal) this.f46552a.get(size);
                int iM39718a = diagonal.m39718a();
                int iM39719b = diagonal.m39719b();
                while (true) {
                    if (i5 <= iM39718a) {
                        break;
                    }
                    i5--;
                    int i7 = this.f46553b[i5];
                    if ((i7 & 12) != 0) {
                        int i8 = i7 >> 4;
                        PostponedUpdate postponedUpdateM39724g = m39724g(arrayDeque, i8, false);
                        if (postponedUpdateM39724g != null) {
                            int i9 = (i4 - postponedUpdateM39724g.f46560b) - 1;
                            batchingListUpdateCallback.mo39583d(i5, i9);
                            if ((i7 & 4) != 0) {
                                batchingListUpdateCallback.mo39580a(i9, 1, this.f46555d.mo39596c(i5, i8));
                            }
                        } else {
                            arrayDeque.add(new PostponedUpdate(i5, (i4 - i5) - 1, true));
                        }
                    } else {
                        batchingListUpdateCallback.mo39582c(i5, 1);
                        i4--;
                    }
                }
                while (i6 > iM39719b) {
                    i6--;
                    int i10 = this.f46554c[i6];
                    if ((i10 & 12) != 0) {
                        int i11 = i10 >> 4;
                        PostponedUpdate postponedUpdateM39724g2 = m39724g(arrayDeque, i11, true);
                        if (postponedUpdateM39724g2 == null) {
                            arrayDeque.add(new PostponedUpdate(i6, i4 - i5, false));
                        } else {
                            batchingListUpdateCallback.mo39583d((i4 - postponedUpdateM39724g2.f46560b) - 1, i5);
                            if ((i10 & 4) != 0) {
                                batchingListUpdateCallback.mo39580a(i5, 1, this.f46555d.mo39596c(i11, i6));
                            }
                        }
                    } else {
                        batchingListUpdateCallback.mo39581b(i5, 1);
                        i4++;
                    }
                }
                int i12 = diagonal.f46549a;
                int i13 = diagonal.f46550b;
                for (i3 = 0; i3 < diagonal.f46551c; i3++) {
                    if ((this.f46553b[i12] & 15) == 2) {
                        batchingListUpdateCallback.mo39580a(i12, 1, this.f46555d.mo39596c(i12, i13));
                    }
                    i12++;
                    i13++;
                }
                i5 = diagonal.f46549a;
                i6 = diagonal.f46550b;
            }
            batchingListUpdateCallback.m39625e();
        }

        /* JADX INFO: renamed from: c */
        public void m39726c(RecyclerView.Adapter adapter) {
            m39725b(new AdapterListUpdateCallback(adapter));
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static abstract class ItemCallback<T> {
        public abstract boolean areContentsTheSame(Object obj, Object obj2);

        public abstract boolean areItemsTheSame(Object obj, Object obj2);

        @Nullable
        public Object getChangePayload(@NonNull T t2, @NonNull T t3) {
            return null;
        }
    }

    private static class PostponedUpdate {

        /* JADX INFO: renamed from: a */
        int f46559a;

        /* JADX INFO: renamed from: b */
        int f46560b;

        /* JADX INFO: renamed from: c */
        boolean f46561c;

        PostponedUpdate(int i3, int i4, boolean z2) {
            this.f46559a = i3;
            this.f46560b = i4;
            this.f46561c = z2;
        }
    }

    static class Range {

        /* JADX INFO: renamed from: a */
        int f46562a;

        /* JADX INFO: renamed from: b */
        int f46563b;

        /* JADX INFO: renamed from: c */
        int f46564c;

        /* JADX INFO: renamed from: d */
        int f46565d;

        public Range() {
        }

        public Range(int i3, int i4, int i5, int i6) {
            this.f46562a = i3;
            this.f46563b = i4;
            this.f46564c = i5;
            this.f46565d = i6;
        }

        /* JADX INFO: renamed from: a */
        int m39727a() {
            return this.f46565d - this.f46564c;
        }

        /* JADX INFO: renamed from: b */
        int m39728b() {
            return this.f46563b - this.f46562a;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class Snake {

        /* JADX INFO: renamed from: a */
        public int f46566a;

        /* JADX INFO: renamed from: b */
        public int f46567b;

        /* JADX INFO: renamed from: c */
        public int f46568c;

        /* JADX INFO: renamed from: d */
        public int f46569d;

        /* JADX INFO: renamed from: e */
        public boolean f46570e;

        Snake() {
        }

        /* JADX INFO: renamed from: a */
        int m39729a() {
            return Math.min(this.f46568c - this.f46566a, this.f46569d - this.f46567b);
        }

        /* JADX INFO: renamed from: b */
        boolean m39730b() {
            return this.f46569d - this.f46567b != this.f46568c - this.f46566a;
        }

        /* JADX INFO: renamed from: c */
        boolean m39731c() {
            return this.f46569d - this.f46567b > this.f46568c - this.f46566a;
        }

        /* JADX INFO: renamed from: d */
        Diagonal m39732d() {
            if (!m39730b()) {
                int i3 = this.f46566a;
                return new Diagonal(i3, this.f46567b, this.f46568c - i3);
            }
            if (this.f46570e) {
                return new Diagonal(this.f46566a, this.f46567b, m39729a());
            }
            return m39731c() ? new Diagonal(this.f46566a, this.f46567b + 1, m39729a()) : new Diagonal(this.f46566a + 1, this.f46567b, m39729a());
        }
    }

    /* JADX INFO: renamed from: a */
    private static Snake m39709a(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2, int i3) {
        int iM39716b;
        int i4;
        int i5;
        boolean z2 = (range.m39728b() - range.m39727a()) % 2 == 0;
        int iM39728b = range.m39728b() - range.m39727a();
        int i6 = -i3;
        for (int i7 = i6; i7 <= i3; i7 += 2) {
            if (i7 == i6 || (i7 != i3 && centeredArray2.m39716b(i7 + 1) < centeredArray2.m39716b(i7 - 1))) {
                iM39716b = centeredArray2.m39716b(i7 + 1);
                i4 = iM39716b;
            } else {
                iM39716b = centeredArray2.m39716b(i7 - 1);
                i4 = iM39716b - 1;
            }
            int i8 = range.f46565d - ((range.f46563b - i4) - i7);
            int i9 = (i3 == 0 || i4 != iM39716b) ? i8 : i8 + 1;
            while (i4 > range.f46562a && i8 > range.f46564c && callback.mo39595b(i4 - 1, i8 - 1)) {
                i4--;
                i8--;
            }
            centeredArray2.m39717c(i7, i4);
            if (z2 && (i5 = iM39728b - i7) >= i6 && i5 <= i3 && centeredArray.m39716b(i5) >= i4) {
                Snake snake = new Snake();
                snake.f46566a = i4;
                snake.f46567b = i8;
                snake.f46568c = iM39716b;
                snake.f46569d = i9;
                snake.f46570e = true;
                return snake;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static DiffResult m39710b(Callback callback) {
        return m39711c(callback, true);
    }

    /* JADX INFO: renamed from: c */
    public static DiffResult m39711c(Callback callback, boolean z2) {
        int iMo39598e = callback.mo39598e();
        int iMo39597d = callback.mo39597d();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new Range(0, iMo39598e, 0, iMo39597d));
        int i3 = ((((iMo39598e + iMo39597d) + 1) / 2) * 2) + 1;
        CenteredArray centeredArray = new CenteredArray(i3);
        CenteredArray centeredArray2 = new CenteredArray(i3);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            Range range = (Range) arrayList2.remove(arrayList2.size() - 1);
            Snake snakeM39713e = m39713e(range, callback, centeredArray, centeredArray2);
            if (snakeM39713e != null) {
                if (snakeM39713e.m39729a() > 0) {
                    arrayList.add(snakeM39713e.m39732d());
                }
                Range range2 = arrayList3.isEmpty() ? new Range() : (Range) arrayList3.remove(arrayList3.size() - 1);
                range2.f46562a = range.f46562a;
                range2.f46564c = range.f46564c;
                range2.f46563b = snakeM39713e.f46566a;
                range2.f46565d = snakeM39713e.f46567b;
                arrayList2.add(range2);
                range.f46563b = range.f46563b;
                range.f46565d = range.f46565d;
                range.f46562a = snakeM39713e.f46568c;
                range.f46564c = snakeM39713e.f46569d;
                arrayList2.add(range);
            } else {
                arrayList3.add(range);
            }
        }
        Collections.sort(arrayList, f46546a);
        return new DiffResult(callback, arrayList, centeredArray.m39715a(), centeredArray2.m39715a(), z2);
    }

    /* JADX INFO: renamed from: d */
    private static Snake m39712d(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2, int i3) {
        int iM39716b;
        int i4;
        int i5;
        boolean z2 = Math.abs(range.m39728b() - range.m39727a()) % 2 == 1;
        int iM39728b = range.m39728b() - range.m39727a();
        int i6 = -i3;
        for (int i7 = i6; i7 <= i3; i7 += 2) {
            if (i7 == i6 || (i7 != i3 && centeredArray.m39716b(i7 + 1) > centeredArray.m39716b(i7 - 1))) {
                iM39716b = centeredArray.m39716b(i7 + 1);
                i4 = iM39716b;
            } else {
                iM39716b = centeredArray.m39716b(i7 - 1);
                i4 = iM39716b + 1;
            }
            int i8 = (range.f46564c + (i4 - range.f46562a)) - i7;
            int i9 = (i3 == 0 || i4 != iM39716b) ? i8 : i8 - 1;
            while (i4 < range.f46563b && i8 < range.f46565d && callback.mo39595b(i4, i8)) {
                i4++;
                i8++;
            }
            centeredArray.m39717c(i7, i4);
            if (z2 && (i5 = iM39728b - i7) >= i6 + 1 && i5 <= i3 - 1 && centeredArray2.m39716b(i5) <= i4) {
                Snake snake = new Snake();
                snake.f46566a = iM39716b;
                snake.f46567b = i9;
                snake.f46568c = i4;
                snake.f46569d = i8;
                snake.f46570e = false;
                return snake;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static Snake m39713e(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2) {
        if (range.m39728b() >= 1 && range.m39727a() >= 1) {
            int iM39728b = ((range.m39728b() + range.m39727a()) + 1) / 2;
            centeredArray.m39717c(1, range.f46562a);
            centeredArray2.m39717c(1, range.f46563b);
            for (int i3 = 0; i3 < iM39728b; i3++) {
                Snake snakeM39712d = m39712d(range, callback, centeredArray, centeredArray2, i3);
                if (snakeM39712d != null) {
                    return snakeM39712d;
                }
                Snake snakeM39709a = m39709a(range, callback, centeredArray, centeredArray2, i3);
                if (snakeM39709a != null) {
                    return snakeM39709a;
                }
            }
        }
        return null;
    }
}
