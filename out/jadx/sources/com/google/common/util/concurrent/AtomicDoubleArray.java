package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongArray;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes13.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public class AtomicDoubleArray implements Serializable {

    /* JADX INFO: renamed from: b */
    private transient AtomicLongArray f88347b;

    /* JADX INFO: renamed from: a */
    public final int m82013a() {
        return this.f88347b.length();
    }

    public String toString() {
        int iM82013a = m82013a();
        int i3 = iM82013a - 1;
        if (i3 == -1) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(iM82013a * 19);
        sb.append('[');
        int i4 = 0;
        while (true) {
            sb.append(Double.longBitsToDouble(this.f88347b.get(i4)));
            if (i4 == i3) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(',');
            sb.append(' ');
            i4++;
        }
    }
}
