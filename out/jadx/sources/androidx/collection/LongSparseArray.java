package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import androidx.collection.internal.RuntimeHelpersKt;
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
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0006J\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b'\u0010\u0017J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020\u001a8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b%\u0010+R\u0016\u0010/\u001a\u00020-8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u001e\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u000101008\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b#\u00102R\u0016\u00105\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u000e\u00104¨\u00066"}, m150671d2 = {"Landroidx/collection/LongSparseArray;", "E", "", "", "initialCapacity", "<init>", "(I)V", "c", "()Landroidx/collection/LongSparseArray;", "", C14170v8.h.f104159W, "e", "(J)Ljava/lang/Object;", "defaultValue", "f", "(JLjava/lang/Object;)Ljava/lang/Object;", "", C13832nb.f102296q, "(J)V", "index", "o", "value", "m", "(JLjava/lang/Object;)V", TtmlNode.TAG_P, "()I", "", "i", "()Z", "l", "(I)J", CampaignEx.JSON_KEY_AD_Q, "(I)Ljava/lang/Object;", "h", "(J)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "a", "", "toString", "()Ljava/lang/String;", "Z", "garbage", "", "[J", "keys", "", "", "[Ljava/lang/Object;", "values", "I", "size", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public class LongSparseArray<E> implements Cloneable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public /* synthetic */ boolean garbage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public /* synthetic */ long[] keys;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public /* synthetic */ Object[] values;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public /* synthetic */ int size;

    public LongSparseArray() {
        this(0, 1, null);
    }

    public LongSparseArray(int i3) {
        if (i3 == 0) {
            this.keys = ContainerHelpersKt.f4212b;
            this.values = ContainerHelpersKt.f4213c;
        } else {
            int iM2664f = ContainerHelpersKt.m2664f(i3);
            this.keys = new long[iM2664f];
            this.values = new Object[iM2664f];
        }
    }

    public /* synthetic */ LongSparseArray(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 10 : i3);
    }

    /* JADX INFO: renamed from: a */
    public void m2327a(long key, Object value) {
        int i3 = this.size;
        if (i3 != 0 && key <= this.keys[i3 - 1]) {
            m2336m(key, value);
            return;
        }
        if (this.garbage) {
            long[] jArr = this.keys;
            if (i3 >= jArr.length) {
                Object[] objArr = this.values;
                int i4 = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    Object obj = objArr[i5];
                    if (obj != LongSparseArrayKt.f4017a) {
                        if (i5 != i4) {
                            jArr[i4] = jArr[i5];
                            objArr[i4] = obj;
                            objArr[i5] = null;
                        }
                        i4++;
                    }
                }
                this.garbage = false;
                this.size = i4;
            }
        }
        int i6 = this.size;
        if (i6 >= this.keys.length) {
            int iM2664f = ContainerHelpersKt.m2664f(i6 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.keys, iM2664f);
            Intrinsics.m151743i(jArrCopyOf, "copyOf(this, newSize)");
            this.keys = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iM2664f);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        this.keys[i6] = key;
        this.values[i6] = value;
        this.size = i6 + 1;
    }

    /* JADX INFO: renamed from: b */
    public void m2328b() {
        int i3 = this.size;
        Object[] objArr = this.values;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        this.size = 0;
        this.garbage = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public LongSparseArray clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.m151742h(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        LongSparseArray longSparseArray = (LongSparseArray) objClone;
        longSparseArray.keys = (long[]) this.keys.clone();
        longSparseArray.values = (Object[]) this.values.clone();
        return longSparseArray;
    }

    /* JADX INFO: renamed from: d */
    public boolean m2330d(long key) {
        return m2333h(key) >= 0;
    }

    /* JADX INFO: renamed from: e */
    public Object m2331e(long key) {
        int iM2660b = ContainerHelpersKt.m2660b(this.keys, this.size, key);
        if (iM2660b < 0 || this.values[iM2660b] == LongSparseArrayKt.f4017a) {
            return null;
        }
        return this.values[iM2660b];
    }

    /* JADX INFO: renamed from: f */
    public Object m2332f(long key, Object defaultValue) {
        int iM2660b = ContainerHelpersKt.m2660b(this.keys, this.size, key);
        return (iM2660b < 0 || this.values[iM2660b] == LongSparseArrayKt.f4017a) ? defaultValue : this.values[iM2660b];
    }

    /* JADX INFO: renamed from: h */
    public int m2333h(long key) {
        if (this.garbage) {
            int i3 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != LongSparseArrayKt.f4017a) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.garbage = false;
            this.size = i4;
        }
        return ContainerHelpersKt.m2660b(this.keys, this.size, key);
    }

    /* JADX INFO: renamed from: i */
    public boolean m2334i() {
        return m2339p() == 0;
    }

    /* JADX INFO: renamed from: l */
    public long m2335l(int index) {
        if (!(index >= 0 && index < this.size)) {
            RuntimeHelpersKt.m2670a("Expected index to be within 0..size()-1, but was " + index);
        }
        if (this.garbage) {
            int i3 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != LongSparseArrayKt.f4017a) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.garbage = false;
            this.size = i4;
        }
        return this.keys[index];
    }

    /* JADX INFO: renamed from: m */
    public void m2336m(long key, Object value) {
        int iM2660b = ContainerHelpersKt.m2660b(this.keys, this.size, key);
        if (iM2660b >= 0) {
            this.values[iM2660b] = value;
            return;
        }
        int i3 = ~iM2660b;
        if (i3 < this.size && this.values[i3] == LongSparseArrayKt.f4017a) {
            this.keys[i3] = key;
            this.values[i3] = value;
            return;
        }
        if (this.garbage) {
            int i4 = this.size;
            long[] jArr = this.keys;
            if (i4 >= jArr.length) {
                Object[] objArr = this.values;
                int i5 = 0;
                for (int i6 = 0; i6 < i4; i6++) {
                    Object obj = objArr[i6];
                    if (obj != LongSparseArrayKt.f4017a) {
                        if (i6 != i5) {
                            jArr[i5] = jArr[i6];
                            objArr[i5] = obj;
                            objArr[i6] = null;
                        }
                        i5++;
                    }
                }
                this.garbage = false;
                this.size = i5;
                i3 = ~ContainerHelpersKt.m2660b(this.keys, i5, key);
            }
        }
        int i7 = this.size;
        if (i7 >= this.keys.length) {
            int iM2664f = ContainerHelpersKt.m2664f(i7 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.keys, iM2664f);
            Intrinsics.m151743i(jArrCopyOf, "copyOf(this, newSize)");
            this.keys = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iM2664f);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        int i8 = this.size;
        if (i8 - i3 != 0) {
            long[] jArr2 = this.keys;
            int i9 = i3 + 1;
            ArraysKt.m150877n(jArr2, jArr2, i9, i3, i8);
            Object[] objArr2 = this.values;
            ArraysKt.m150878o(objArr2, objArr2, i9, i3, this.size);
        }
        this.keys[i3] = key;
        this.values[i3] = value;
        this.size++;
    }

    /* JADX INFO: renamed from: n */
    public void m2337n(long key) {
        int iM2660b = ContainerHelpersKt.m2660b(this.keys, this.size, key);
        if (iM2660b < 0 || this.values[iM2660b] == LongSparseArrayKt.f4017a) {
            return;
        }
        this.values[iM2660b] = LongSparseArrayKt.f4017a;
        this.garbage = true;
    }

    /* JADX INFO: renamed from: o */
    public void m2338o(int index) {
        if (this.values[index] != LongSparseArrayKt.f4017a) {
            this.values[index] = LongSparseArrayKt.f4017a;
            this.garbage = true;
        }
    }

    /* JADX INFO: renamed from: p */
    public int m2339p() {
        if (this.garbage) {
            int i3 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != LongSparseArrayKt.f4017a) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.garbage = false;
            this.size = i4;
        }
        return this.size;
    }

    /* JADX INFO: renamed from: q */
    public Object m2340q(int index) {
        if (!(index >= 0 && index < this.size)) {
            RuntimeHelpersKt.m2670a("Expected index to be within 0..size()-1, but was " + index);
        }
        if (this.garbage) {
            int i3 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != LongSparseArrayKt.f4017a) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.garbage = false;
            this.size = i4;
        }
        return this.values[index];
    }

    public String toString() {
        if (m2339p() <= 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.size * 28);
        sb.append('{');
        int i3 = this.size;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            sb.append(m2335l(i4));
            sb.append(C13832nb.f102278T);
            Object objM2340q = m2340q(i4);
            if (objM2340q != sb) {
                sb.append(objM2340q);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
