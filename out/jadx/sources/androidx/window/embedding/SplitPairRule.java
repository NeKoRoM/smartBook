package androidx.window.embedding;

import androidx.compose.animation.AbstractC0536a;
import androidx.window.core.ExperimentalWindowApi;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@ExperimentalWindowApi
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\rR\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Landroidx/window/embedding/SplitPairRule;", "Landroidx/window/embedding/SplitRule;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "e", "Z", "getFinishPrimaryWithSecondary", "()Z", "finishPrimaryWithSecondary", "f", "getFinishSecondaryWithPrimary", "finishSecondaryWithPrimary", "g", "getClearTop", "clearTop", "", "Landroidx/window/embedding/SplitPairFilter;", "h", "Ljava/util/Set;", "getFilters", "()Ljava/util/Set;", "filters", "window_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public final class SplitPairRule extends SplitRule {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean finishPrimaryWithSecondary;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean finishSecondaryWithPrimary;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean clearTop;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Set filters;

    @Override // androidx.window.embedding.SplitRule
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SplitPairRule) || !super.equals(other)) {
            return false;
        }
        SplitPairRule splitPairRule = (SplitPairRule) other;
        return Intrinsics.m151739e(this.filters, splitPairRule.filters) && this.finishPrimaryWithSecondary == splitPairRule.finishPrimaryWithSecondary && this.finishSecondaryWithPrimary == splitPairRule.finishSecondaryWithPrimary && this.clearTop == splitPairRule.clearTop;
    }

    @Override // androidx.window.embedding.SplitRule
    public int hashCode() {
        return (((((((super.hashCode() * 31) + this.filters.hashCode()) * 31) + AbstractC0536a.m3176a(this.finishPrimaryWithSecondary)) * 31) + AbstractC0536a.m3176a(this.finishSecondaryWithPrimary)) * 31) + AbstractC0536a.m3176a(this.clearTop);
    }
}
