package androidx.compose.material3.carousel;

import androidx.compose.animation.AbstractC0536a;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0080\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJV\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b\"\u0010!R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b#\u0010!R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006$"}, m150671d2 = {"Landroidx/compose/material3/carousel/Keyline;", "", "", "size", "offset", "unadjustedOffset", "", "isFocal", "isAnchor", "isPivot", "cutoff", "<init>", "(FFFZZZF)V", "a", "(FFFZZZF)Landroidx/compose/material3/carousel/Keyline;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "F", "e", "()F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "f", "Z", "h", "()Z", "g", "i", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class Keyline {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final float size;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final float offset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final float unadjustedOffset;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final boolean isFocal;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final boolean isAnchor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final boolean isPivot;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final float cutoff;

    public Keyline(float f3, float f4, float f5, boolean z2, boolean z3, boolean z4, float f6) {
        this.size = f3;
        this.offset = f4;
        this.unadjustedOffset = f5;
        this.isFocal = z2;
        this.isAnchor = z3;
        this.isPivot = z4;
        this.cutoff = f6;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Keyline m13534b(Keyline keyline, float f3, float f4, float f5, boolean z2, boolean z3, boolean z4, float f6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = keyline.size;
        }
        if ((i3 & 2) != 0) {
            f4 = keyline.offset;
        }
        float f7 = f4;
        if ((i3 & 4) != 0) {
            f5 = keyline.unadjustedOffset;
        }
        float f8 = f5;
        if ((i3 & 8) != 0) {
            z2 = keyline.isFocal;
        }
        boolean z5 = z2;
        if ((i3 & 16) != 0) {
            z3 = keyline.isAnchor;
        }
        boolean z6 = z3;
        if ((i3 & 32) != 0) {
            z4 = keyline.isPivot;
        }
        boolean z7 = z4;
        if ((i3 & 64) != 0) {
            f6 = keyline.cutoff;
        }
        return keyline.m13535a(f3, f7, f8, z5, z6, z7, f6);
    }

    /* JADX INFO: renamed from: a */
    public final Keyline m13535a(float size, float offset, float unadjustedOffset, boolean isFocal, boolean isAnchor, boolean isPivot, float cutoff) {
        return new Keyline(size, offset, unadjustedOffset, isFocal, isAnchor, isPivot, cutoff);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getCutoff() {
        return this.cutoff;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getOffset() {
        return this.offset;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getSize() {
        return this.size;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Keyline)) {
            return false;
        }
        Keyline keyline = (Keyline) other;
        return Float.compare(this.size, keyline.size) == 0 && Float.compare(this.offset, keyline.offset) == 0 && Float.compare(this.unadjustedOffset, keyline.unadjustedOffset) == 0 && this.isFocal == keyline.isFocal && this.isAnchor == keyline.isAnchor && this.isPivot == keyline.isPivot && Float.compare(this.cutoff, keyline.cutoff) == 0;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final float getUnadjustedOffset() {
        return this.unadjustedOffset;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsAnchor() {
        return this.isAnchor;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsFocal() {
        return this.isFocal;
    }

    public int hashCode() {
        return (((((((((((Float.floatToIntBits(this.size) * 31) + Float.floatToIntBits(this.offset)) * 31) + Float.floatToIntBits(this.unadjustedOffset)) * 31) + AbstractC0536a.m3176a(this.isFocal)) * 31) + AbstractC0536a.m3176a(this.isAnchor)) * 31) + AbstractC0536a.m3176a(this.isPivot)) * 31) + Float.floatToIntBits(this.cutoff);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsPivot() {
        return this.isPivot;
    }

    public String toString() {
        return "Keyline(size=" + this.size + ", offset=" + this.offset + ", unadjustedOffset=" + this.unadjustedOffset + ", isFocal=" + this.isFocal + ", isAnchor=" + this.isAnchor + ", isPivot=" + this.isPivot + ", cutoff=" + this.cutoff + ')';
    }
}
