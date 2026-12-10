package androidx.compose.material3.carousel;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010*\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b \b\u0000\u0018\u0000 M2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001NB\u0017\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0003¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\f\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0096\u0001¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0096\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0096\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u0013J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001dJ&\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010\u0015J\u0015\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020#¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020#¢\u0006\u0004\b*\u0010)J\u0015\u0010,\u001a\u00020\u00022\u0006\u0010+\u001a\u00020#¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\u00022\u0006\u0010+\u001a\u00020#¢\u0006\u0004\b.\u0010-J\u001a\u00101\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010/H\u0096\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000eH\u0016¢\u0006\u0004\b3\u00104R\u0017\u00108\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00104R\u0017\u0010:\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b9\u00104R\u0017\u0010<\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b(\u00106\u001a\u0004\b;\u00104R\u0017\u0010>\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u00106\u001a\u0004\b=\u00104R\u0017\u0010A\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b?\u00106\u001a\u0004\b@\u00104R\u0014\u0010'\u001a\u00020\u000e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bB\u00104R\u0011\u0010E\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0011\u0010G\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bF\u0010DR\u0011\u0010I\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bH\u0010DR\u0011\u0010J\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b?\u0010DR\u0011\u0010L\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bK\u0010D¨\u0006O"}, m150671d2 = {"Landroidx/compose/material3/carousel/KeylineList;", "", "Landroidx/compose/material3/carousel/Keyline;", "keylines", "<init>", "(Ljava/util/List;)V", "element", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/material3/carousel/Keyline;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "", "index", "g", "(I)Landroidx/compose/material3/carousel/Keyline;", "A", "(Landroidx/compose/material3/carousel/Keyline;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "E", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "B", "", "carouselMainAxisSize", "C", "(F)Z", "size", "f", "(F)I", "D", "unadjustedOffset", C13832nb.f102296q, "(F)Landroidx/compose/material3/carousel/Keyline;", "m", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "c", "I", "y", "pivotIndex", "l", "firstNonAnchorIndex", "w", "lastNonAnchorIndex", "j", "firstFocalIndex", "h", TtmlNode.TAG_P, "lastFocalIndex", "z", "x", "()Landroidx/compose/material3/carousel/Keyline;", "pivot", CampaignEx.JSON_KEY_AD_K, "firstNonAnchor", "u", "lastNonAnchor", "firstFocal", "o", "lastFocal", "i", "Companion", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class KeylineList implements List<Keyline>, KMappedMarker {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j */
    public static final int f22086j = 8;

    /* JADX INFO: renamed from: k */
    private static final KeylineList f22087k = new KeylineList(CollectionsKt.m151042n());

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ List f22088b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int pivotIndex;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int firstNonAnchorIndex;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int lastNonAnchorIndex;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int firstFocalIndex;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int lastFocalIndex;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/material3/carousel/KeylineList$Companion;", "", "<init>", "()V", "Landroidx/compose/material3/carousel/KeylineList;", "Empty", "Landroidx/compose/material3/carousel/KeylineList;", "a", "()Landroidx/compose/material3/carousel/KeylineList;", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final KeylineList m13565a() {
            return KeylineList.f22087k;
        }
    }

    public KeylineList(List list) {
        int iNextIndex;
        int iNextIndex2;
        this.f22088b = list;
        Iterator<Keyline> it = iterator();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            iNextIndex = -1;
            if (!it.hasNext()) {
                i4 = -1;
                break;
            } else if (it.next().getIsPivot()) {
                break;
            } else {
                i4++;
            }
        }
        this.pivotIndex = i4;
        Iterator<Keyline> it2 = iterator();
        int i5 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i5 = -1;
                break;
            } else if (!it2.next().getIsAnchor()) {
                break;
            } else {
                i5++;
            }
        }
        this.firstNonAnchorIndex = i5;
        ListIterator<Keyline> listIterator = listIterator(size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex2 = -1;
                break;
            } else if (!listIterator.previous().getIsAnchor()) {
                iNextIndex2 = listIterator.nextIndex();
                break;
            }
        }
        this.lastNonAnchorIndex = iNextIndex2;
        Iterator<Keyline> it3 = iterator();
        while (true) {
            if (!it3.hasNext()) {
                i3 = -1;
                break;
            } else if (it3.next().getIsFocal()) {
                break;
            } else {
                i3++;
            }
        }
        this.firstFocalIndex = i3;
        ListIterator<Keyline> listIterator2 = listIterator(size());
        while (listIterator2.hasPrevious()) {
            if (listIterator2.previous().getIsFocal()) {
                iNextIndex = listIterator2.nextIndex();
                break;
            }
        }
        this.lastFocalIndex = iNextIndex;
    }

    /* JADX INFO: renamed from: A */
    public int m13544A(Keyline element) {
        return this.f22088b.indexOf(element);
    }

    /* JADX INFO: renamed from: B */
    public final boolean m13545B() {
        return m13552h().getOffset() - (m13552h().getSize() / ((float) 2)) >= 0.0f && Intrinsics.m151739e(m13552h(), m13554k());
    }

    /* JADX INFO: renamed from: C */
    public final boolean m13546C(float carouselMainAxisSize) {
        return m13558o().getOffset() + (m13558o().getSize() / ((float) 2)) <= carouselMainAxisSize && Intrinsics.m151739e(m13558o(), m13560u());
    }

    /* JADX INFO: renamed from: D */
    public final int m13547D(float size) {
        Integer next;
        Iterator<Integer> it = RangesKt.m151917r(this.firstFocalIndex - 1, 0).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (get(next.intValue()).getSize() != size);
        Integer num = next;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: E */
    public int m13548E(Keyline element) {
        return this.f22088b.lastIndexOf(element);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i3, Keyline keyline) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i3, Collection<? extends Keyline> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Keyline) {
            return m13549d((Keyline) obj);
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection elements) {
        return this.f22088b.containsAll(elements);
    }

    /* JADX INFO: renamed from: d */
    public boolean m13549d(Keyline element) {
        return this.f22088b.contains(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeylineList)) {
            return false;
        }
        KeylineList keylineList = (KeylineList) other;
        if (size() != keylineList.size()) {
            return false;
        }
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!Intrinsics.m151739e(get(i3), keylineList.get(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final int m13550f(float size) {
        Integer next;
        Iterator<Integer> it = new IntRange(this.lastFocalIndex, CollectionsKt.m151044p(this)).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (get(next.intValue()).getSize() != size);
        Integer num = next;
        return num != null ? num.intValue() : CollectionsKt.m151044p(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Keyline get(int index) {
        return (Keyline) this.f22088b.get(index);
    }

    /* JADX INFO: renamed from: h */
    public final Keyline m13552h() {
        Keyline keyline = (Keyline) CollectionsKt.m151154x0(this, this.firstFocalIndex);
        if (keyline != null) {
            return keyline;
        }
        throw new NoSuchElementException("All KeylineLists must have at least one focal keyline");
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        int size = size();
        int iHashCode = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iHashCode += get(i3).hashCode() * 31;
        }
        return iHashCode;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Keyline) {
            return m13544A((Keyline) obj);
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f22088b.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f22088b.iterator();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getFirstFocalIndex() {
        return this.firstFocalIndex;
    }

    /* JADX INFO: renamed from: k */
    public final Keyline m13554k() {
        return get(this.firstNonAnchorIndex);
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getFirstNonAnchorIndex() {
        return this.firstNonAnchorIndex;
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Keyline) {
            return m13548E((Keyline) obj);
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<Keyline> listIterator() {
        return this.f22088b.listIterator();
    }

    @Override // java.util.List
    public ListIterator<Keyline> listIterator(int index) {
        return this.f22088b.listIterator(index);
    }

    /* JADX INFO: renamed from: m */
    public final Keyline m13556m(float unadjustedOffset) {
        Keyline keyline;
        int size = size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                keyline = null;
                break;
            }
            keyline = get(i3);
            if (keyline.getUnadjustedOffset() >= unadjustedOffset) {
                break;
            }
            i3++;
        }
        Keyline keyline2 = keyline;
        return keyline2 == null ? (Keyline) CollectionsKt.m151093G0(this) : keyline2;
    }

    /* JADX INFO: renamed from: n */
    public final Keyline m13557n(float unadjustedOffset) {
        int size = size() - 1;
        if (size >= 0) {
            while (true) {
                int i3 = size - 1;
                Keyline keyline = get(size);
                if (keyline.getUnadjustedOffset() < unadjustedOffset) {
                    return keyline;
                }
                if (i3 >= 0) {
                    size = i3;
                }
            }
        }
        return (Keyline) CollectionsKt.m151148u0(this);
    }

    /* JADX INFO: renamed from: o */
    public final Keyline m13558o() {
        Keyline keyline = (Keyline) CollectionsKt.m151154x0(this, this.lastFocalIndex);
        if (keyline != null) {
            return keyline;
        }
        throw new NoSuchElementException("All KeylineLists must have at least one focal keyline");
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getLastFocalIndex() {
        return this.lastFocalIndex;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Keyline remove(int i3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<Keyline> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Keyline set(int i3, Keyline keyline) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return m13564z();
    }

    @Override // java.util.List
    public void sort(Comparator<? super Keyline> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List<Keyline> subList(int fromIndex, int toIndex) {
        return this.f22088b.subList(fromIndex, toIndex);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.m151725a(this);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return CollectionToArray.m151726b(this, objArr);
    }

    /* JADX INFO: renamed from: u */
    public final Keyline m13560u() {
        return get(this.lastNonAnchorIndex);
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final int getLastNonAnchorIndex() {
        return this.lastNonAnchorIndex;
    }

    /* JADX INFO: renamed from: x */
    public final Keyline m13562x() {
        return get(this.pivotIndex);
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final int getPivotIndex() {
        return this.pivotIndex;
    }

    /* JADX INFO: renamed from: z */
    public int m13564z() {
        return this.f22088b.size();
    }
}
