package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0005J\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\bJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014¨\u0006\u0018"}, m150671d2 = {"Landroidx/collection/CircularIntArray;", "", "", "minCapacity", "<init>", "(I)V", "", "c", "()V", "element", "a", "e", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "", "[I", "elements", "I", TtmlNode.TAG_HEAD, "tail", "capacityBitmask", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CircularIntArray {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int[] elements;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int head;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int tail;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int capacityBitmask;

    public CircularIntArray() {
        this(0, 1, null);
    }

    public CircularIntArray(int i3) {
        if (!(i3 >= 1)) {
            RuntimeHelpersKt.m2670a("capacity must be >= 1");
        }
        if (!(i3 <= 1073741824)) {
            RuntimeHelpersKt.m2670a("capacity must be <= 2^30");
        }
        i3 = Integer.bitCount(i3) != 1 ? Integer.highestOneBit(i3 - 1) << 1 : i3;
        this.capacityBitmask = i3 - 1;
        this.elements = new int[i3];
    }

    public /* synthetic */ CircularIntArray(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 8 : i3);
    }

    /* JADX INFO: renamed from: c */
    private final void m2201c() {
        int[] iArr = this.elements;
        int length = iArr.length;
        int i3 = this.head;
        int i4 = length - i3;
        int i5 = length << 1;
        if (i5 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        int[] iArr2 = new int[i5];
        ArraysKt.m150876m(iArr, iArr2, 0, i3, length);
        ArraysKt.m150876m(this.elements, iArr2, i4, 0, this.head);
        this.elements = iArr2;
        this.head = 0;
        this.tail = length;
        this.capacityBitmask = i5 - 1;
    }

    /* JADX INFO: renamed from: a */
    public final void m2202a(int element) {
        int[] iArr = this.elements;
        int i3 = this.tail;
        iArr[i3] = element;
        int i4 = this.capacityBitmask & (i3 + 1);
        this.tail = i4;
        if (i4 == this.head) {
            m2201c();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2203b() {
        this.tail = this.head;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2204d() {
        return this.head == this.tail;
    }

    /* JADX INFO: renamed from: e */
    public final int m2205e() {
        int i3 = this.head;
        if (i3 == this.tail) {
            CollectionPlatformUtils collectionPlatformUtils = CollectionPlatformUtils.f3906a;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i4 = this.elements[i3];
        this.head = (i3 + 1) & this.capacityBitmask;
        return i4;
    }
}
