package io.ktor.utils.p391io.internal;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0001\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u0015\u0010\u001a\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\r\u0010\u001d\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\b\u001a\u00020\u0013¢\u0006\u0004\b\b\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010\u0011J\r\u0010 \u001a\u00020\u0013¢\u0006\u0004\b \u0010\u001eJ\r\u0010!\u001a\u00020\u0013¢\u0006\u0004\b!\u0010\u001eJ\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u0010-\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010)¨\u0006."}, m150671d2 = {"Lio/ktor/utils/io/internal/RingBufferCapacity;", "", "", "totalCapacity", "<init>", "(I)V", "remaining", "update", C13832nb.f102296q, "", "e", "(III)Ljava/lang/Void;", "pending", "g", "(II)Ljava/lang/Void;", "", "m", "()V", "l", "", TtmlNode.TAG_P, "(I)Z", "o", "(I)I", CampaignEx.JSON_KEY_AD_Q, "s", "r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "h", "()Z", "i", "j", CampaignEx.JSON_KEY_AD_K, "", "toString", "()Ljava/lang/String;", "a", "I", "Lkotlinx/atomicfu/AtomicInt;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/atomicfu/AtomicInt;", "_availableForRead", "c", "_availableForWrite", "_pendingToFlush", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class RingBufferCapacity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int totalCapacity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AtomicInt _availableForWrite;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AtomicInt _availableForRead = AtomicFU.m158219c(0);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AtomicInt _pendingToFlush = AtomicFU.m158219c(0);

    public RingBufferCapacity(int i3) {
        this.totalCapacity = i3;
        this._availableForWrite = AtomicFU.m158219c(i3);
    }

    /* JADX INFO: renamed from: e */
    private final Void m149097e(int remaining, int update, int n2) {
        throw new IllegalArgumentException("Completed read overflow: " + remaining + " + " + n2 + " = " + update + " > " + this.totalCapacity);
    }

    /* JADX INFO: renamed from: g */
    private final Void m149098g(int pending, int n2) {
        throw new IllegalArgumentException("Complete write overflow: " + pending + " + " + n2 + " > " + this.totalCapacity);
    }

    /* JADX INFO: renamed from: d */
    public final void m149099d(int n2) {
        int value;
        int i3;
        AtomicInt atomicInt = this._availableForWrite;
        do {
            value = atomicInt.getValue();
            i3 = value + n2;
            if (i3 > this.totalCapacity) {
                m149097e(value, i3, n2);
                throw new KotlinNothingValueException();
            }
        } while (!atomicInt.m158226b(value, i3));
    }

    /* JADX INFO: renamed from: f */
    public final void m149100f(int n2) {
        int value;
        int i3;
        AtomicInt atomicInt = this._pendingToFlush;
        do {
            value = atomicInt.getValue();
            i3 = value + n2;
            if (i3 > this.totalCapacity) {
                m149098g(value, n2);
                throw new KotlinNothingValueException();
            }
        } while (!atomicInt.m158226b(value, i3));
    }

    /* JADX INFO: renamed from: h */
    public final boolean m149101h() {
        int iM158229e = this._pendingToFlush.m158229e(0);
        if (iM158229e == 0) {
            return this._availableForRead.getValue() > 0;
        }
        return this._availableForRead.m158225a(iM158229e) > 0;
    }

    /* JADX INFO: renamed from: i */
    public final void m149102i() {
        this._availableForWrite.m158229e(0);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m149103j() {
        return this._availableForWrite.getValue() == this.totalCapacity;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m149104k() {
        return this._availableForWrite.getValue() == 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m149105l() {
        this._availableForRead.m158232h(this.totalCapacity);
        this._availableForWrite.m158232h(0);
        this._pendingToFlush.m158232h(0);
    }

    /* JADX INFO: renamed from: m */
    public final void m149106m() {
        this._availableForRead.m158232h(0);
        this._pendingToFlush.m158232h(0);
        this._availableForWrite.m158232h(this.totalCapacity);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m149107n() {
        int value;
        AtomicInt atomicInt = this._availableForWrite;
        do {
            value = atomicInt.getValue();
            if (this._pendingToFlush.getValue() > 0 || this._availableForRead.getValue() > 0 || value != this.totalCapacity) {
                return false;
            }
        } while (!atomicInt.m158226b(value, 0));
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final int m149108o(int n2) {
        int value;
        int iMin;
        AtomicInt atomicInt = this._availableForRead;
        do {
            value = atomicInt.getValue();
            iMin = Math.min(n2, value);
            if (iMin == 0) {
                return 0;
            }
        } while (!atomicInt.m158226b(value, value - iMin));
        return Math.min(n2, value);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m149109p(int n2) {
        int value;
        AtomicInt atomicInt = this._availableForRead;
        do {
            value = atomicInt.getValue();
            if (value < n2) {
                return false;
            }
        } while (!atomicInt.m158226b(value, value - n2));
        return true;
    }

    /* JADX INFO: renamed from: q */
    public final int m149110q(int n2) {
        int value;
        AtomicInt atomicInt = this._availableForWrite;
        do {
            value = atomicInt.getValue();
            if (value < n2) {
                return 0;
            }
        } while (!atomicInt.m158226b(value, 0));
        return value;
    }

    /* JADX INFO: renamed from: r */
    public final int m149111r(int n2) {
        int value;
        int iMin;
        AtomicInt atomicInt = this._availableForWrite;
        do {
            value = atomicInt.getValue();
            iMin = Math.min(n2, value);
            if (iMin == 0) {
                return 0;
            }
        } while (!atomicInt.m158226b(value, value - iMin));
        return Math.min(n2, value);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m149112s(int n2) {
        int value;
        AtomicInt atomicInt = this._availableForWrite;
        do {
            value = atomicInt.getValue();
            if (value < n2) {
                return false;
            }
        } while (!atomicInt.m158226b(value, value - n2));
        return true;
    }

    public String toString() {
        return "RingBufferCapacity[read: " + this._availableForRead.getValue() + ", write: " + this._availableForWrite.getValue() + ", flush: " + this._pendingToFlush.getValue() + ", capacity: " + this.totalCapacity + ']';
    }
}
