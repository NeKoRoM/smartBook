package androidx.constraintlayout.compose;

import androidx.compose.runtime.Immutable;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Landroidx/constraintlayout/compose/DslConstraintSet;", "Landroidx/constraintlayout/compose/DerivedConstraintSet;", "Landroidx/constraintlayout/compose/State;", "state", "", C13832nb.f102296q, "(Landroidx/constraintlayout/compose/State;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/constraintlayout/compose/ConstraintSetScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/constraintlayout/compose/ConstraintSetScope;", "getScope$constraintlayout_compose_release", "()Landroidx/constraintlayout/compose/ConstraintSetScope;", "scope", "Landroidx/constraintlayout/compose/ConstraintSet;", "c", "Landroidx/constraintlayout/compose/ConstraintSet;", "h", "()Landroidx/constraintlayout/compose/ConstraintSet;", "extendFrom", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DslConstraintSet implements DerivedConstraintSet {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ConstraintSetScope scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ConstraintSet extendFrom;

    public boolean equals(Object other) {
        if (other instanceof DslConstraintSet) {
            return Intrinsics.m151739e(this.scope, ((DslConstraintSet) other).scope);
        }
        return false;
    }

    @Override // androidx.constraintlayout.compose.ConstraintSet
    /* JADX INFO: renamed from: f */
    public /* synthetic */ boolean mo24035f(List list) {
        return AbstractC1880a.m24286b(this, list);
    }

    @Override // androidx.constraintlayout.compose.DerivedConstraintSet
    /* JADX INFO: renamed from: h, reason: from getter */
    public ConstraintSet getExtendFrom() {
        return this.extendFrom;
    }

    public int hashCode() {
        return this.scope.hashCode();
    }

    @Override // androidx.constraintlayout.compose.ConstraintSet
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void mo24036j(State state, List list) {
        AbstractC1882c.m24287a(this, state, list);
    }

    @Override // androidx.constraintlayout.compose.ConstraintSet
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void mo24037k(androidx.constraintlayout.core.state.Transition transition, int i3) {
        AbstractC1880a.m24285a(this, transition, i3);
    }

    @Override // androidx.constraintlayout.compose.DerivedConstraintSet
    /* JADX INFO: renamed from: n */
    public void mo24058n(State state) {
        this.scope.m23979a(state);
    }
}
