package androidx.compose.material3.carousel;

import androidx.collection.FloatList;
import androidx.compose.animation.AbstractC0536a;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 82\u00020\u0001:\u00019BM\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rB1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000eJ)\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010%R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010%R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010%R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b)\u0010%R\u0014\u0010+\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010$R\u0014\u0010,\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010$R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0017\u00106\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b.\u00105R\u0011\u00107\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b&\u0010%¨\u0006:"}, m150671d2 = {"Landroidx/compose/material3/carousel/Strategy;", "", "Landroidx/compose/material3/carousel/KeylineList;", "defaultKeylines", "", "startKeylineSteps", "endKeylineSteps", "", "availableSpace", "itemSpacing", "beforeContentPadding", "afterContentPadding", "<init>", "(Landroidx/compose/material3/carousel/KeylineList;Ljava/util/List;Ljava/util/List;FFFF)V", "(Landroidx/compose/material3/carousel/KeylineList;FFFF)V", "scrollOffset", "maxScrollOffset", "", "roundToNearestStep", "g", "(FFZ)Landroidx/compose/material3/carousel/KeylineList;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroidx/compose/material3/carousel/KeylineList;", "c", "()Landroidx/compose/material3/carousel/KeylineList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "i", "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "F", "()F", "e", "f", "getBeforeContentPadding", "getAfterContentPadding", "h", "startShiftDistance", "endShiftDistance", "Landroidx/collection/FloatList;", "j", "Landroidx/collection/FloatList;", "startShiftPoints", CampaignEx.JSON_KEY_AD_K, "endShiftPoints", "l", "Z", "()Z", "isValid", "itemMainAxisSize", "m", "Companion", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Strategy {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n */
    public static final int f22109n = 8;

    /* JADX INFO: renamed from: o */
    private static final Strategy f22110o = new Strategy(KeylineListKt.m13566a(), CollectionsKt.m151042n(), CollectionsKt.m151042n(), 0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final KeylineList defaultKeylines;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List startKeylineSteps;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List endKeylineSteps;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float availableSpace;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final float itemSpacing;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float beforeContentPadding;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final float afterContentPadding;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final float startShiftDistance;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final float endShiftDistance;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final FloatList startShiftPoints;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final FloatList endShiftPoints;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final boolean isValid;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/material3/carousel/Strategy$Companion;", "", "<init>", "()V", "Landroidx/compose/material3/carousel/Strategy;", "Empty", "Landroidx/compose/material3/carousel/Strategy;", "a", "()Landroidx/compose/material3/carousel/Strategy;", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Strategy m13600a() {
            return Strategy.f22110o;
        }
    }

    public Strategy(KeylineList keylineList, float f3, float f4, float f5, float f6) {
        this(keylineList, StrategyKt.m13613m(keylineList, f3, f4, f5), StrategyKt.m13610j(keylineList, f3, f4, f6), f3, f4, f5, f6);
    }

    private Strategy(KeylineList keylineList, List list, List list2, float f3, float f4, float f5, float f6) {
        this.defaultKeylines = keylineList;
        this.startKeylineSteps = list;
        this.endKeylineSteps = list2;
        this.availableSpace = f3;
        this.itemSpacing = f4;
        this.beforeContentPadding = f5;
        this.afterContentPadding = f6;
        float fM13614n = StrategyKt.m13614n(list, f5);
        this.startShiftDistance = fM13614n;
        float fM13611k = StrategyKt.m13611k(list2, f6);
        this.endShiftDistance = fM13611k;
        this.startShiftPoints = StrategyKt.m13615o(fM13614n, list, true);
        this.endShiftPoints = StrategyKt.m13615o(fM13611k, list2, false);
        this.isValid = (keylineList.isEmpty() || f3 == 0.0f || m13595e() == 0.0f) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ KeylineList m13591h(Strategy strategy, float f3, float f4, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return strategy.m13597g(f3, f4, z2);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getAvailableSpace() {
        return this.availableSpace;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final KeylineList getDefaultKeylines() {
        return this.defaultKeylines;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getEndKeylineSteps() {
        return this.endKeylineSteps;
    }

    /* JADX INFO: renamed from: e */
    public final float m13595e() {
        return this.defaultKeylines.m13552h().getSize();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Strategy)) {
            return false;
        }
        boolean z2 = this.isValid;
        if (!z2 && !((Strategy) other).isValid) {
            return true;
        }
        Strategy strategy = (Strategy) other;
        return z2 == strategy.isValid && this.availableSpace == strategy.availableSpace && this.itemSpacing == strategy.itemSpacing && this.beforeContentPadding == strategy.beforeContentPadding && this.afterContentPadding == strategy.afterContentPadding && m13595e() == strategy.m13595e() && this.startShiftDistance == strategy.startShiftDistance && this.endShiftDistance == strategy.endShiftDistance && Intrinsics.m151739e(this.startShiftPoints, strategy.startShiftPoints) && Intrinsics.m151739e(this.endShiftPoints, strategy.endShiftPoints) && Intrinsics.m151739e(this.defaultKeylines, strategy.defaultKeylines);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final float getItemSpacing() {
        return this.itemSpacing;
    }

    /* JADX INFO: renamed from: g */
    public final KeylineList m13597g(float scrollOffset, float maxScrollOffset, boolean roundToNearestStep) {
        float fMax = Math.max(0.0f, scrollOffset);
        float f3 = this.startShiftDistance;
        float fMax2 = Math.max(0.0f, maxScrollOffset - this.endShiftDistance);
        if (f3 <= fMax && fMax <= fMax2) {
            return this.defaultKeylines;
        }
        float fM13616p = StrategyKt.m13616p(1.0f, 0.0f, 0.0f, f3, fMax);
        FloatList floatList = this.startShiftPoints;
        List list = this.startKeylineSteps;
        if (fMax > fMax2) {
            fM13616p = StrategyKt.m13616p(0.0f, 1.0f, fMax2, maxScrollOffset, fMax);
            floatList = this.endShiftPoints;
            list = this.endKeylineSteps;
        }
        ShiftPointRange shiftPointRangeM13612l = StrategyKt.m13612l(list.size(), floatList, fM13616p);
        if (roundToNearestStep) {
            return (KeylineList) list.get(MathKt.m151831d(shiftPointRangeM13612l.getSteppedInterpolation()) == 0 ? shiftPointRangeM13612l.getFromStepIndex() : shiftPointRangeM13612l.getToStepIndex());
        }
        return KeylineListKt.m13570e((KeylineList) list.get(shiftPointRangeM13612l.getFromStepIndex()), (KeylineList) list.get(shiftPointRangeM13612l.getToStepIndex()), shiftPointRangeM13612l.getSteppedInterpolation());
    }

    public int hashCode() {
        boolean z2 = this.isValid;
        return !z2 ? AbstractC0536a.m3176a(z2) : (((((((((((((((((((AbstractC0536a.m3176a(z2) * 31) + Float.floatToIntBits(this.availableSpace)) * 31) + Float.floatToIntBits(this.itemSpacing)) * 31) + Float.floatToIntBits(this.beforeContentPadding)) * 31) + Float.floatToIntBits(this.afterContentPadding)) * 31) + Float.floatToIntBits(m13595e())) * 31) + Float.floatToIntBits(this.startShiftDistance)) * 31) + Float.floatToIntBits(this.endShiftDistance)) * 31) + this.startShiftPoints.hashCode()) * 31) + this.endShiftPoints.hashCode()) * 31) + this.defaultKeylines.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final List getStartKeylineSteps() {
        return this.startKeylineSteps;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }
}
