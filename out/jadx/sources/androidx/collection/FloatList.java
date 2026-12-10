package androidx.collection;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0006\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\b\u0010\tJA\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001f\u001a\u00020\u001b8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\b\u0010\u001c\u0012\u0004\b\u001d\u0010\u001eR\u001c\u0010\"\u001a\u00020\u00028\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u0011\u0010 \u0012\u0004\b!\u0010\u001e\u0082\u0001\u0001#¨\u0006$"}, m150671d2 = {"Landroidx/collection/FloatList;", "", "", "initialCapacity", "<init>", "(I)V", "index", "", "a", "(I)F", "", "separator", "prefix", "postfix", "limit", "truncated", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "", "[F", "getContent$annotations", "()V", "content", "I", "get_size$annotations", "_size", "Landroidx/collection/MutableFloatList;", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class FloatList {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public float[] content;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int _size;

    private FloatList(int i3) {
        this.content = i3 == 0 ? FloatSetKt.m2240a() : new float[i3];
    }

    public /* synthetic */ FloatList(int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m2222c(FloatList floatList, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i3, CharSequence charSequence4, int i4, Object obj) {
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
        return floatList.m2224b(charSequence, charSequence5, charSequence6, i5, charSequence4);
    }

    /* JADX INFO: renamed from: a */
    public final float m2223a(int index) {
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

    /* JADX INFO: renamed from: b */
    public final String m2224b(CharSequence separator, CharSequence prefix, CharSequence postfix, int limit, CharSequence truncated) {
        Intrinsics.m151744j(separator, "separator");
        Intrinsics.m151744j(prefix, "prefix");
        Intrinsics.m151744j(postfix, "postfix");
        Intrinsics.m151744j(truncated, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append(prefix);
        float[] fArr = this.content;
        int i3 = this._size;
        for (int i4 = 0; i4 < i3; i4++) {
            float f3 = fArr[i4];
            if (i4 == limit) {
                sb.append(truncated);
                String string = sb.toString();
                Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i4 != 0) {
                sb.append(separator);
            }
            sb.append(f3);
        }
        sb.append(postfix);
        String string2 = sb.toString();
        Intrinsics.m151743i(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public boolean equals(Object other) {
        if (other instanceof FloatList) {
            FloatList floatList = (FloatList) other;
            int i3 = floatList._size;
            int i4 = this._size;
            if (i3 == i4) {
                float[] fArr = this.content;
                float[] fArr2 = floatList.content;
                IntRange intRangeU = RangesKt.m151920u(0, i4);
                int first = intRangeU.getFirst();
                int last = intRangeU.getLast();
                if (first > last) {
                    return true;
                }
                while (fArr[first] == fArr2[first]) {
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
        float[] fArr = this.content;
        int i3 = this._size;
        int iFloatToIntBits = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            iFloatToIntBits += Float.floatToIntBits(fArr[i4]) * 31;
        }
        return iFloatToIntBits;
    }

    public String toString() {
        return m2222c(this, null, C14170v8.i.f104246d, C14170v8.i.f104248e, 0, null, 25, null);
    }
}
