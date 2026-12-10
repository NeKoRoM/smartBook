package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0006J!\u0010\u0013\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u000bJ\u0017\u0010\u001e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\b%\u0010\u0015J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b#\u0010)R\u0016\u0010-\u001a\u00020+8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u001e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0.8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b!\u00100R\u0016\u00103\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\r\u00102R\u0011\u00105\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\b4\u0010\u001a¨\u00066"}, m150671d2 = {"Landroidx/collection/SparseArrayCompat;", "E", "", "", "initialCapacity", "<init>", "(I)V", "c", "()Landroidx/collection/SparseArrayCompat;", C14170v8.h.f104159W, "e", "(I)Ljava/lang/Object;", "defaultValue", "f", "(ILjava/lang/Object;)Ljava/lang/Object;", "index", "", TtmlNode.TAG_P, "value", CampaignEx.JSON_KEY_AD_Q, "o", "(ILjava/lang/Object;)V", "r", "()I", "", "m", "()Z", C13832nb.f102296q, "(I)I", "s", "i", "l", "(Ljava/lang/Object;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "a", "", "toString", "()Ljava/lang/String;", "Z", "garbage", "", "[I", "keys", "", "", "[Ljava/lang/Object;", "values", "I", "size", "h", "isEmpty", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public class SparseArrayCompat<E> implements Cloneable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public /* synthetic */ boolean garbage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public /* synthetic */ int[] keys;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public /* synthetic */ Object[] values;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public /* synthetic */ int size;

    public SparseArrayCompat() {
        this(0, 1, null);
    }

    public SparseArrayCompat(int i3) {
        if (i3 == 0) {
            this.keys = ContainerHelpersKt.f4211a;
            this.values = ContainerHelpersKt.f4213c;
        } else {
            int iM2663e = ContainerHelpersKt.m2663e(i3);
            this.keys = new int[iM2663e];
            this.values = new Object[iM2663e];
        }
    }

    public /* synthetic */ SparseArrayCompat(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 10 : i3);
    }

    /* JADX INFO: renamed from: a */
    public void m2634a(int key, Object value) {
        int i3 = this.size;
        if (i3 != 0 && key <= this.keys[i3 - 1]) {
            m2645o(key, value);
            return;
        }
        if (this.garbage && i3 >= this.keys.length) {
            SparseArrayCompatKt.m2654e(this);
        }
        int i4 = this.size;
        if (i4 >= this.keys.length) {
            int iM2663e = ContainerHelpersKt.m2663e(i4 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iM2663e);
            Intrinsics.m151743i(iArrCopyOf, "copyOf(this, newSize)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iM2663e);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        this.keys[i4] = key;
        this.values[i4] = value;
        this.size = i4 + 1;
    }

    /* JADX INFO: renamed from: b */
    public void m2635b() {
        int i3 = this.size;
        Object[] objArr = this.values;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        this.size = 0;
        this.garbage = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SparseArrayCompat clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.m151742h(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        SparseArrayCompat sparseArrayCompat = (SparseArrayCompat) objClone;
        sparseArrayCompat.keys = (int[]) this.keys.clone();
        sparseArrayCompat.values = (Object[]) this.values.clone();
        return sparseArrayCompat;
    }

    /* JADX INFO: renamed from: d */
    public boolean m2637d(int key) {
        return m2641i(key) >= 0;
    }

    /* JADX INFO: renamed from: e */
    public Object m2638e(int key) {
        return SparseArrayCompatKt.m2652c(this, key);
    }

    /* JADX INFO: renamed from: f */
    public Object m2639f(int key, Object defaultValue) {
        return SparseArrayCompatKt.m2653d(this, key, defaultValue);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m2640h() {
        return m2643m();
    }

    /* JADX INFO: renamed from: i */
    public int m2641i(int key) {
        if (this.garbage) {
            SparseArrayCompatKt.m2654e(this);
        }
        return ContainerHelpersKt.m2659a(this.keys, this.size, key);
    }

    /* JADX INFO: renamed from: l */
    public int m2642l(Object value) {
        if (this.garbage) {
            SparseArrayCompatKt.m2654e(this);
        }
        int i3 = this.size;
        for (int i4 = 0; i4 < i3; i4++) {
            if (this.values[i4] == value) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public boolean m2643m() {
        return m2648r() == 0;
    }

    /* JADX INFO: renamed from: n */
    public int m2644n(int index) {
        if (this.garbage) {
            SparseArrayCompatKt.m2654e(this);
        }
        return this.keys[index];
    }

    /* JADX INFO: renamed from: o */
    public void m2645o(int key, Object value) {
        int iM2659a = ContainerHelpersKt.m2659a(this.keys, this.size, key);
        if (iM2659a >= 0) {
            this.values[iM2659a] = value;
            return;
        }
        int i3 = ~iM2659a;
        if (i3 < this.size && this.values[i3] == SparseArrayCompatKt.f4206a) {
            this.keys[i3] = key;
            this.values[i3] = value;
            return;
        }
        if (this.garbage && this.size >= this.keys.length) {
            SparseArrayCompatKt.m2654e(this);
            i3 = ~ContainerHelpersKt.m2659a(this.keys, this.size, key);
        }
        int i4 = this.size;
        if (i4 >= this.keys.length) {
            int iM2663e = ContainerHelpersKt.m2663e(i4 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iM2663e);
            Intrinsics.m151743i(iArrCopyOf, "copyOf(this, newSize)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iM2663e);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        int i5 = this.size;
        if (i5 - i3 != 0) {
            int[] iArr = this.keys;
            int i6 = i3 + 1;
            ArraysKt.m150876m(iArr, iArr, i6, i3, i5);
            Object[] objArr = this.values;
            ArraysKt.m150878o(objArr, objArr, i6, i3, this.size);
        }
        this.keys[i3] = key;
        this.values[i3] = value;
        this.size++;
    }

    /* JADX INFO: renamed from: p */
    public void m2646p(int index) {
        if (this.values[index] != SparseArrayCompatKt.f4206a) {
            this.values[index] = SparseArrayCompatKt.f4206a;
            this.garbage = true;
        }
    }

    /* JADX INFO: renamed from: q */
    public Object m2647q(int key, Object value) {
        int iM2641i = m2641i(key);
        if (iM2641i < 0) {
            return null;
        }
        Object[] objArr = this.values;
        Object obj = objArr[iM2641i];
        objArr[iM2641i] = value;
        return obj;
    }

    /* JADX INFO: renamed from: r */
    public int m2648r() {
        if (this.garbage) {
            SparseArrayCompatKt.m2654e(this);
        }
        return this.size;
    }

    /* JADX INFO: renamed from: s */
    public Object m2649s(int index) {
        if (this.garbage) {
            SparseArrayCompatKt.m2654e(this);
        }
        return this.values[index];
    }

    public String toString() {
        if (m2648r() <= 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.size * 28);
        sb.append('{');
        int i3 = this.size;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            sb.append(m2644n(i4));
            sb.append(C13832nb.f102278T);
            Object objM2649s = m2649s(i4);
            if (objM2649s != this) {
                sb.append(objM2649s);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.m151743i(string, "buffer.toString()");
        return string;
    }
}
