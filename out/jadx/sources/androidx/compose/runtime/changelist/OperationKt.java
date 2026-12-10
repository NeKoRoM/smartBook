package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.ControlledComposition;
import androidx.compose.runtime.InvalidationResult;
import androidx.compose.runtime.MovableContentState;
import androidx.compose.runtime.MovableContentStateReference;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeOwner;
import androidx.compose.runtime.SlotTable;
import androidx.compose.runtime.SlotWriter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/runtime/SlotWriter;", "slots", "Landroidx/compose/runtime/Applier;", "", "applier", "", "index", "", "f", "(Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/Applier;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/SlotWriter;)I", "Landroidx/compose/runtime/Anchor;", "anchor", "e", "(Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/Anchor;Landroidx/compose/runtime/Applier;)I", "Landroidx/compose/runtime/ControlledComposition;", "composition", "Landroidx/compose/runtime/CompositionContext;", "parentContext", "Landroidx/compose/runtime/MovableContentStateReference;", "reference", "g", "(Landroidx/compose/runtime/ControlledComposition;Landroidx/compose/runtime/CompositionContext;Landroidx/compose/runtime/MovableContentStateReference;Landroidx/compose/runtime/SlotWriter;)V", "runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OperationKt {
    /* JADX INFO: renamed from: d */
    private static final int m16008d(SlotWriter slotWriter) {
        int currentGroup = slotWriter.getCurrentGroup();
        int parent = slotWriter.getParent();
        while (parent >= 0 && !slotWriter.m15784t0(parent)) {
            parent = slotWriter.m15738H0(parent);
        }
        int iM15774m0 = parent + 1;
        int iM15736F0 = 0;
        while (iM15774m0 < currentGroup) {
            if (slotWriter.m15778o0(currentGroup, iM15774m0)) {
                if (slotWriter.m15784t0(iM15774m0)) {
                    iM15736F0 = 0;
                }
                iM15774m0++;
            } else {
                iM15736F0 += slotWriter.m15784t0(iM15774m0) ? 1 : slotWriter.m15736F0(iM15774m0);
                iM15774m0 += slotWriter.m15774m0(iM15774m0);
            }
        }
        return iM15736F0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final int m16009e(SlotWriter slotWriter, Anchor anchor, Applier applier) {
        int iM15735F = slotWriter.m15735F(anchor);
        ComposerKt.m15076Q(slotWriter.getCurrentGroup() < iM15735F);
        m16010f(slotWriter, applier, iM15735F);
        int iM16008d = m16008d(slotWriter);
        while (slotWriter.getCurrentGroup() < iM15735F) {
            if (slotWriter.m15776n0(iM15735F)) {
                if (slotWriter.m15783s0()) {
                    applier.mo14839h(slotWriter.m15732D0(slotWriter.getCurrentGroup()));
                    iM16008d = 0;
                }
                slotWriter.m15770j1();
            } else {
                iM16008d += slotWriter.m15751Y0();
            }
        }
        ComposerKt.m15076Q(slotWriter.getCurrentGroup() == iM15735F);
        return iM16008d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m16010f(SlotWriter slotWriter, Applier applier, int i3) {
        while (!slotWriter.m15780p0(i3)) {
            slotWriter.m15753Z0();
            if (slotWriter.m15784t0(slotWriter.getParent())) {
                applier.mo14840i();
            }
            slotWriter.m15743T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m16011g(final ControlledComposition controlledComposition, CompositionContext compositionContext, final MovableContentStateReference movableContentStateReference, SlotWriter slotWriter) {
        SlotTable slotTable = new SlotTable();
        if (slotWriter.m15756b0()) {
            slotTable.m15594h();
        }
        if (slotWriter.m15754a0()) {
            slotTable.m15593g();
        }
        SlotWriter slotWriterM15584A = slotTable.m15584A();
        try {
            slotWriterM15584A.m15739I();
            slotWriterM15584A.m15772k1(126665345, movableContentStateReference.getContent());
            SlotWriter.m15721v0(slotWriterM15584A, 0, 1, null);
            slotWriterM15584A.m15781p1(movableContentStateReference.getParameter());
            List listM15730C0 = slotWriter.m15730C0(movableContentStateReference.getAnchor(), 1, slotWriterM15584A);
            slotWriterM15584A.m15751Y0();
            slotWriterM15584A.m15743T();
            slotWriterM15584A.m15744U();
            slotWriterM15584A.m15740L(true);
            MovableContentState movableContentState = new MovableContentState(slotTable);
            RecomposeScopeImpl.Companion companion = RecomposeScopeImpl.INSTANCE;
            if (companion.m15431b(slotTable, listM15730C0)) {
                RecomposeScopeOwner recomposeScopeOwner = new RecomposeScopeOwner() { // from class: androidx.compose.runtime.changelist.OperationKt$releaseMovableGroupAtCurrent$movableContentRecomposeScopeOwner$1
                    @Override // androidx.compose.runtime.RecomposeScopeOwner
                    /* JADX INFO: renamed from: a */
                    public void mo15128a(Object value) {
                    }

                    @Override // androidx.compose.runtime.RecomposeScopeOwner
                    /* JADX INFO: renamed from: b */
                    public void mo15129b(RecomposeScopeImpl scope) {
                    }

                    @Override // androidx.compose.runtime.RecomposeScopeOwner
                    /* JADX INFO: renamed from: g */
                    public InvalidationResult mo15132g(RecomposeScopeImpl scope, Object instance) {
                        InvalidationResult invalidationResultMo15132g;
                        ControlledComposition controlledComposition2 = controlledComposition;
                        RecomposeScopeOwner recomposeScopeOwner2 = controlledComposition2 instanceof RecomposeScopeOwner ? (RecomposeScopeOwner) controlledComposition2 : null;
                        if (recomposeScopeOwner2 == null || (invalidationResultMo15132g = recomposeScopeOwner2.mo15132g(scope, instance)) == null) {
                            invalidationResultMo15132g = InvalidationResult.IGNORED;
                        }
                        if (invalidationResultMo15132g != InvalidationResult.IGNORED) {
                            return invalidationResultMo15132g;
                        }
                        MovableContentStateReference movableContentStateReference2 = movableContentStateReference;
                        movableContentStateReference2.m15321h(CollectionsKt.m151107U0(movableContentStateReference2.getInvalidations(), TuplesKt.m150704a(scope, instance)));
                        return InvalidationResult.SCHEDULED;
                    }
                };
                SlotWriter slotWriterM15584A2 = slotTable.m15584A();
                try {
                    companion.m15430a(slotWriterM15584A2, listM15730C0, recomposeScopeOwner);
                    Unit unit = Unit.f175455a;
                    slotWriterM15584A2.m15740L(true);
                } catch (Throwable th) {
                    slotWriterM15584A2.m15740L(false);
                    throw th;
                }
            }
            compositionContext.mo15046n(movableContentStateReference, movableContentState);
        } catch (Throwable th2) {
            slotWriterM15584A.m15740L(false);
            throw th2;
        }
    }
}
