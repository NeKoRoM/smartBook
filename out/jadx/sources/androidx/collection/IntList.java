package androidx.collection;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\bJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u001a\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010#\u001a\u00020\u001f8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u0007\u0010 \u0012\u0004\b!\u0010\"R\u001c\u0010'\u001a\u00020\u00028\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b$\u0010%\u0012\u0004\b&\u0010\"R\u0011\u0010(\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b$\u0010\u000f\u0082\u0001\u0001)¨\u0006*"}, m150671d2 = {"Landroidx/collection/IntList;", "", "", "initialCapacity", "<init>", "(I)V", "index", "a", "(I)I", "element", "c", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "g", "()I", "", "separator", "prefix", "postfix", "limit", "truncated", "", "e", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;)Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "", "[I", "getContent$annotations", "()V", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "get_size$annotations", "_size", "size", "Landroidx/collection/MutableIntList;", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class IntList {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int[] content;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int _size;

    private IntList(int i3) {
        this.content = i3 == 0 ? IntSetKt.m2293a() : new int[i3];
    }

    public /* synthetic */ IntList(int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ String m2262f(IntList intList, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i3, CharSequence charSequence4, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i4 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i4 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i4 & 4) == 0 ? charSequence3 : "";
        int i5 = (i4 & 8) != 0 ? -1 : i3;
        if ((i4 & 16) != 0) {
            charSequence4 = "...";
        }
        return intList.m2267e(charSequence, charSequence5, charSequence6, i5, charSequence4);
    }

    /* JADX INFO: renamed from: a */
    public final int m2263a(int index) {
        if (index >= 0 && index < this._size) {
            return this.content[index];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Index ");
        sb.append(index);
        sb.append(" must be in 0..");
        sb.append(this._size - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int get_size() {
        return this._size;
    }

    /* JADX INFO: renamed from: c */
    public final int m2265c(int element) {
        int[] iArr = this.content;
        int i3 = this._size;
        for (int i4 = 0; i4 < i3; i4++) {
            if (element == iArr[i4]) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2266d() {
        return this._size == 0;
    }

    /* JADX INFO: renamed from: e */
    public final String m2267e(CharSequence separator, CharSequence prefix, CharSequence postfix, int limit, CharSequence truncated) {
        Intrinsics.m151744j(separator, "separator");
        Intrinsics.m151744j(prefix, "prefix");
        Intrinsics.m151744j(postfix, "postfix");
        Intrinsics.m151744j(truncated, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append(prefix);
        int[] iArr = this.content;
        int i3 = this._size;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = iArr[i4];
            if (i4 == limit) {
                sb.append(truncated);
                String string = sb.toString();
                Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i4 != 0) {
                sb.append(separator);
            }
            sb.append(i5);
        }
        sb.append(postfix);
        String string2 = sb.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public boolean equals(Object other) {
        if (other instanceof IntList) {
            IntList intList = (IntList) other;
            int i3 = intList._size;
            int i4 = this._size;
            if (i3 == i4) {
                int[] iArr = this.content;
                int[] iArr2 = intList.content;
                IntRange intRangeU = RangesKt.m151920u(0, i4);
                int first = intRangeU.getFirst();
                int last = intRangeU.getLast();
                if (first > last) {
                    return true;
                }
                while (iArr[first] == iArr2[first]) {
                    if (first == last) {
                        return true;
                    }
                    first++;
                }
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final int m2268g() {
        if (m2266d()) {
            throw new NoSuchElementException("IntList is empty.");
        }
        return this.content[this._size - 1];
    }

    public int hashCode() {
        int[] iArr = this.content;
        int i3 = this._size;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            i4 += iArr[i5] * 31;
        }
        return i4;
    }

    public String toString() {
        return m2262f(this, null, C14170v8.i.f104246d, C14170v8.i.f104248e, 0, null, 25, null);
    }
}
