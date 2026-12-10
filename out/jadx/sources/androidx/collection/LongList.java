package androidx.collection;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001b\u001a\u00020\u00178\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\r\u0010\u0018\u0012\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001f\u001a\u00020\u00028\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001e\u0010\u001a\u0082\u0001\u0001 ¨\u0006!"}, m150671d2 = {"Landroidx/collection/LongList;", "", "", "initialCapacity", "<init>", "(I)V", "", "separator", "prefix", "postfix", "limit", "truncated", "", "a", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "", "[J", "getContent$annotations", "()V", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "get_size$annotations", "_size", "Landroidx/collection/MutableLongList;", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class LongList {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public long[] content;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int _size;

    private LongList(int i3) {
        this.content = i3 == 0 ? LongSetKt.m2326a() : new long[i3];
    }

    public /* synthetic */ LongList(int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m2306b(LongList longList, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i3, CharSequence charSequence4, int i4, Object obj) {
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
        return longList.m2307a(charSequence, charSequence5, charSequence6, i5, charSequence4);
    }

    /* JADX INFO: renamed from: a */
    public final String m2307a(CharSequence separator, CharSequence prefix, CharSequence postfix, int limit, CharSequence truncated) {
        Intrinsics.m151744j(separator, "separator");
        Intrinsics.m151744j(prefix, "prefix");
        Intrinsics.m151744j(postfix, "postfix");
        Intrinsics.m151744j(truncated, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append(prefix);
        long[] jArr = this.content;
        int i3 = this._size;
        for (int i4 = 0; i4 < i3; i4++) {
            long j3 = jArr[i4];
            if (i4 == limit) {
                sb.append(truncated);
                String string = sb.toString();
                Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i4 != 0) {
                sb.append(separator);
            }
            sb.append(j3);
        }
        sb.append(postfix);
        String string2 = sb.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public boolean equals(Object other) {
        if (other instanceof LongList) {
            LongList longList = (LongList) other;
            int i3 = longList._size;
            int i4 = this._size;
            if (i3 == i4) {
                long[] jArr = this.content;
                long[] jArr2 = longList.content;
                IntRange intRangeU = RangesKt.m151920u(0, i4);
                int first = intRangeU.getFirst();
                int last = intRangeU.getLast();
                if (first > last) {
                    return true;
                }
                while (jArr[first] == jArr2[first]) {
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

    public int hashCode() {
        long[] jArr = this.content;
        int i3 = this._size;
        int iM42684a = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            iM42684a += AbstractC3742q.m42684a(jArr[i4]) * 31;
        }
        return iM42684a;
    }

    public String toString() {
        return m2306b(this, null, C14170v8.i.f104246d, C14170v8.i.f104248e, 0, null, 25, null);
    }
}
