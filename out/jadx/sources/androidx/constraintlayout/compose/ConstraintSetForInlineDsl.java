package androidx.constraintlayout.compose;

import android.os.Handler;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\"\u0010$\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, m150671d2 = {"Landroidx/constraintlayout/compose/ConstraintSetForInlineDsl;", "Landroidx/constraintlayout/compose/ConstraintSet;", "Landroidx/compose/runtime/RememberObserver;", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "scope", "<init>", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;)V", "Landroidx/constraintlayout/compose/State;", "state", "", "Landroidx/compose/ui/layout/Measurable;", "measurables", "", "j", "(Landroidx/constraintlayout/compose/State;Ljava/util/List;)V", "", "f", "(Ljava/util/List;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "i", "()Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "observer", "Z", "getKnownDirty", "()Z", "l", "(Z)V", "knownDirty", "Lkotlin/Function1;", "g", "Lkotlin/jvm/functions/Function1;", "onCommitAffectingConstrainLambdas", "", "Landroidx/constraintlayout/compose/ConstraintLayoutParentData;", "h", "Ljava/util/List;", "previousDatas", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@PublishedApi
@SourceDebugExtension
public final class ConstraintSetForInlineDsl implements ConstraintSet, RememberObserver {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ConstraintLayoutScope scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Handler handler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final SnapshotStateObserver observer = new SnapshotStateObserver(new ConstraintSetForInlineDsl$observer$1(this));

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean knownDirty = true;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Function1 onCommitAffectingConstrainLambdas = new Function1<Unit, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintSetForInlineDsl$onCommitAffectingConstrainLambdas$1
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m24046b(Unit unit) {
            this.f31162g.m24042l(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m24046b((Unit) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final List previousDatas = new ArrayList();

    public ConstraintSetForInlineDsl(ConstraintLayoutScope constraintLayoutScope) {
        this.scope = constraintLayoutScope;
    }

    @Override // androidx.compose.runtime.RememberObserver
    /* JADX INFO: renamed from: b */
    public void mo3050b() {
        this.observer.m16835s();
    }

    @Override // androidx.compose.runtime.RememberObserver
    /* JADX INFO: renamed from: c */
    public void mo3051c() {
    }

    @Override // androidx.compose.runtime.RememberObserver
    /* JADX INFO: renamed from: d */
    public void mo3052d() {
        this.observer.m16836t();
        this.observer.m16831j();
    }

    @Override // androidx.constraintlayout.compose.ConstraintSet
    /* JADX INFO: renamed from: f */
    public boolean mo24035f(List measurables) {
        if (this.knownDirty || measurables.size() != this.previousDatas.size()) {
            return true;
        }
        int size = measurables.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object objMo19638v = ((Measurable) measurables.get(i3)).mo19638v();
            if (!Intrinsics.m151739e(objMo19638v instanceof ConstraintLayoutParentData ? (ConstraintLayoutParentData) objMo19638v : null, this.previousDatas.get(i3))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final ConstraintLayoutScope getScope() {
        return this.scope;
    }

    @Override // androidx.constraintlayout.compose.ConstraintSet
    /* JADX INFO: renamed from: j */
    public void mo24036j(final State state, final List measurables) {
        this.previousDatas.clear();
        this.observer.m16834o(Unit.f175455a, this.onCommitAffectingConstrainLambdas, new Function0<Unit>() { // from class: androidx.constraintlayout.compose.ConstraintSetForInlineDsl$applyTo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168291invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168291invoke() {
                List list = measurables;
                ConstraintSetForInlineDsl constraintSetForInlineDsl = this;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Object objMo19638v = ((Measurable) list.get(i3)).mo19638v();
                    ConstraintLayoutParentData constraintLayoutParentData = objMo19638v instanceof ConstraintLayoutParentData ? (ConstraintLayoutParentData) objMo19638v : null;
                    if (constraintLayoutParentData != null) {
                        ConstrainedLayoutReference ref = constraintLayoutParentData.getRef();
                        constraintLayoutParentData.getConstrain().invoke(new ConstrainScope(ref.getId(), constraintSetForInlineDsl.getScope().m23980b(ref)));
                    }
                    constraintSetForInlineDsl.previousDatas.add(constraintLayoutParentData);
                }
                this.getScope().m23979a(state);
            }
        });
        this.knownDirty = false;
    }

    @Override // androidx.constraintlayout.compose.ConstraintSet
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void mo24037k(androidx.constraintlayout.core.state.Transition transition, int i3) {
        AbstractC1880a.m24285a(this, transition, i3);
    }

    /* JADX INFO: renamed from: l */
    public final void m24042l(boolean z2) {
        this.knownDirty = z2;
    }
}
