package androidx.compose.p005ui.node;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B0\u0012'\u0010\b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0011J/\u0010\u0013\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0013\u0010\u0011J%\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u001a\u001a\u00020\u0004\"\b\b\u0000\u0010\u0017*\u00020\u00162\u0006\u0010\u0018\u001a\u00028\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0000¢\u0006\u0004\b \u0010\u001dJ\u000f\u0010!\u001a\u00020\u0004H\u0000¢\u0006\u0004\b!\u0010\u001dR\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010#R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010%R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010%R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010%R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010%R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010%¨\u00060"}, m150671d2 = {"Landroidx/compose/ui/node/OwnerSnapshotObserver;", "", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "Lkotlin/ParameterName;", "name", "callback", "onChangedExecutor", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/node/LayoutNode;", "node", "", "affectsLookahead", "block", "e", "(Landroidx/compose/ui/node/LayoutNode;ZLkotlin/jvm/functions/Function0;)V", "c", "g", "j", "(Landroidx/compose/ui/node/LayoutNode;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/node/OwnerScope;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "target", "onChanged", "i", "(Landroidx/compose/ui/node/OwnerScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "a", "(Ljava/lang/Object;)V", CampaignEx.JSON_KEY_AD_K, "l", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "observer", "Lkotlin/jvm/functions/Function1;", "onCommitAffectingLookaheadMeasure", "onCommitAffectingMeasure", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "onCommitAffectingSemantics", "onCommitAffectingLayout", "f", "onCommitAffectingLayoutModifier", "onCommitAffectingLayoutModifierInLookahead", "h", "onCommitAffectingLookahead", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class OwnerSnapshotObserver {

    /* JADX INFO: renamed from: i */
    public static final int f28640i = SnapshotStateObserver.f25817k;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SnapshotStateObserver observer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 onCommitAffectingLookaheadMeasure = new Function1<LayoutNode, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLookaheadMeasure$1
        /* JADX INFO: renamed from: b */
        public final void m20716b(LayoutNode layoutNode) {
            if (layoutNode.mo19938l0()) {
                LayoutNode.m20132t1(layoutNode, false, false, false, 7, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20716b((LayoutNode) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function1 onCommitAffectingMeasure = new Function1<LayoutNode, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingMeasure$1
        /* JADX INFO: renamed from: b */
        public final void m20717b(LayoutNode layoutNode) {
            if (layoutNode.mo19938l0()) {
                LayoutNode.m20137x1(layoutNode, false, false, false, 7, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20717b((LayoutNode) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function1 onCommitAffectingSemantics = new Function1<LayoutNode, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingSemantics$1
        /* JADX INFO: renamed from: b */
        public final void m20718b(LayoutNode layoutNode) {
            if (layoutNode.mo19938l0()) {
                layoutNode.m20166J0();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20718b((LayoutNode) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Function1 onCommitAffectingLayout = new Function1<LayoutNode, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1
        /* JADX INFO: renamed from: b */
        public final void m20712b(LayoutNode layoutNode) {
            if (layoutNode.mo19938l0()) {
                LayoutNode.m20134v1(layoutNode, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20712b((LayoutNode) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Function1 onCommitAffectingLayoutModifier = new Function1<LayoutNode, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayoutModifier$1
        /* JADX INFO: renamed from: b */
        public final void m20713b(LayoutNode layoutNode) {
            if (layoutNode.mo19938l0()) {
                LayoutNode.m20134v1(layoutNode, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20713b((LayoutNode) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Function1 onCommitAffectingLayoutModifierInLookahead = new Function1<LayoutNode, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayoutModifierInLookahead$1
        /* JADX INFO: renamed from: b */
        public final void m20714b(LayoutNode layoutNode) {
            if (layoutNode.mo19938l0()) {
                LayoutNode.m20129r1(layoutNode, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20714b((LayoutNode) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Function1 onCommitAffectingLookahead = new Function1<LayoutNode, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLookahead$1
        /* JADX INFO: renamed from: b */
        public final void m20715b(LayoutNode layoutNode) {
            if (layoutNode.mo19938l0()) {
                LayoutNode.m20129r1(layoutNode, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20715b((LayoutNode) obj);
            return Unit.f175455a;
        }
    };

    public OwnerSnapshotObserver(Function1 function1) {
        this.observer = new SnapshotStateObserver(function1);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m20699d(OwnerSnapshotObserver ownerSnapshotObserver, LayoutNode layoutNode, boolean z2, Function0 function0, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        ownerSnapshotObserver.m20704c(layoutNode, z2, function0);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m20700f(OwnerSnapshotObserver ownerSnapshotObserver, LayoutNode layoutNode, boolean z2, Function0 function0, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        ownerSnapshotObserver.m20705e(layoutNode, z2, function0);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m20701h(OwnerSnapshotObserver ownerSnapshotObserver, LayoutNode layoutNode, boolean z2, Function0 function0, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        ownerSnapshotObserver.m20706g(layoutNode, z2, function0);
    }

    /* JADX INFO: renamed from: a */
    public final void m20702a(Object target) {
        this.observer.m16832k(target);
    }

    /* JADX INFO: renamed from: b */
    public final void m20703b() {
        this.observer.m16833l(new Function1<Object, Boolean>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$clearInvalidObservations$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object obj) {
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
                return Boolean.valueOf(!((OwnerScope) obj).mo19938l0());
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final void m20704c(LayoutNode node, boolean affectsLookahead, Function0 block) {
        if (!affectsLookahead || node.getLookaheadRoot() == null) {
            m20707i(node, this.onCommitAffectingLayoutModifier, block);
        } else {
            m20707i(node, this.onCommitAffectingLayoutModifierInLookahead, block);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m20705e(LayoutNode node, boolean affectsLookahead, Function0 block) {
        if (!affectsLookahead || node.getLookaheadRoot() == null) {
            m20707i(node, this.onCommitAffectingLayout, block);
        } else {
            m20707i(node, this.onCommitAffectingLookahead, block);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m20706g(LayoutNode node, boolean affectsLookahead, Function0 block) {
        if (!affectsLookahead || node.getLookaheadRoot() == null) {
            m20707i(node, this.onCommitAffectingMeasure, block);
        } else {
            m20707i(node, this.onCommitAffectingLookaheadMeasure, block);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m20707i(OwnerScope target, Function1 onChanged, Function0 block) {
        this.observer.m16834o(target, onChanged, block);
    }

    /* JADX INFO: renamed from: j */
    public final void m20708j(LayoutNode node, Function0 block) {
        m20707i(node, this.onCommitAffectingSemantics, block);
    }

    /* JADX INFO: renamed from: k */
    public final void m20709k() {
        this.observer.m16835s();
    }

    /* JADX INFO: renamed from: l */
    public final void m20710l() {
        this.observer.m16836t();
        this.observer.m16831j();
    }
}
