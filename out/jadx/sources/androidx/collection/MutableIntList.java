package androidx.collection;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u0015\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\tJ\u0017\u0010\u0017\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m150671d2 = {"Landroidx/collection/MutableIntList;", "Landroidx/collection/IntList;", "", "initialCapacity", "<init>", "(I)V", "element", "", "i", "(I)Z", "index", "", "h", "(II)V", "", "elements", "j", "(I[I)Z", "l", "([I)V", "capacity", CampaignEx.JSON_KEY_AD_K, "m", C13832nb.f102296q, "(I)I", "o", "(II)I", TtmlNode.TAG_P, "()V", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MutableIntList extends IntList {
    public MutableIntList(int i3) {
        super(i3, null);
    }

    public /* synthetic */ MutableIntList(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 16 : i3);
    }

    /* JADX INFO: renamed from: h */
    public final void m2377h(int index, int element) {
        int i3;
        if (index < 0 || index > (i3 = this._size)) {
            throw new IndexOutOfBoundsException("Index " + index + " must be in 0.." + this._size);
        }
        m2380k(i3 + 1);
        int[] iArr = this.content;
        int i4 = this._size;
        if (index != i4) {
            ArraysKt.m150876m(iArr, iArr, index + 1, index, i4);
        }
        iArr[index] = element;
        this._size++;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m2378i(int element) {
        m2380k(this._size + 1);
        int[] iArr = this.content;
        int i3 = this._size;
        iArr[i3] = element;
        this._size = i3 + 1;
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m2379j(int index, int[] elements) {
        int i3;
        Intrinsics.m151744j(elements, "elements");
        if (index < 0 || index > (i3 = this._size)) {
            throw new IndexOutOfBoundsException("Index " + index + " must be in 0.." + this._size);
        }
        if (elements.length == 0) {
            return false;
        }
        m2380k(i3 + elements.length);
        int[] iArr = this.content;
        int i4 = this._size;
        if (index != i4) {
            ArraysKt.m150876m(iArr, iArr, elements.length + index, index, i4);
        }
        ArraysKt.m150881r(elements, iArr, index, 0, 0, 12, null);
        this._size += elements.length;
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final void m2380k(int capacity) {
        int[] iArr = this.content;
        if (iArr.length < capacity) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(capacity, (iArr.length * 3) / 2));
            Intrinsics.m151743i(iArrCopyOf, "copyOf(this, newSize)");
            this.content = iArrCopyOf;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m2381l(int[] elements) {
        Intrinsics.m151744j(elements, "elements");
        m2379j(this._size, elements);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m2382m(int element) {
        int iM2265c = m2265c(element);
        if (iM2265c < 0) {
            return false;
        }
        m2383n(iM2265c);
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final int m2383n(int index) {
        int i3;
        if (index < 0 || index >= (i3 = this._size)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Index ");
            sb.append(index);
            sb.append(" must be in 0..");
            sb.append(this._size - 1);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        int[] iArr = this.content;
        int i4 = iArr[index];
        if (index != i3 - 1) {
            ArraysKt.m150876m(iArr, iArr, index, index + 1, i3);
        }
        this._size--;
        return i4;
    }

    /* JADX INFO: renamed from: o */
    public final int m2384o(int index, int element) {
        if (index >= 0 && index < this._size) {
            int[] iArr = this.content;
            int i3 = iArr[index];
            iArr[index] = element;
            return i3;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("set index ");
        sb.append(index);
        sb.append(" must be between 0 .. ");
        sb.append(this._size - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    /* JADX INFO: renamed from: p */
    public final void m2385p() {
        int i3 = this._size;
        if (i3 == 0) {
            return;
        }
        ArraysKt.m150859N(this.content, 0, i3);
    }
}
