package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/foundation/text/selection/SelectionRegistrar;", "", "selectableId", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "layoutCoordinates", "Landroidx/compose/ui/Modifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/text/selection/SelectionRegistrar;JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SelectionControllerKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Modifier m8444b(final SelectionRegistrar selectionRegistrar, final long j3, final Function0 function0) {
        TextDragObserver textDragObserver = new TextDragObserver() { // from class: androidx.compose.foundation.text.modifiers.SelectionControllerKt$makeSelectionModifier$longPressDragObserver$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private long lastPosition;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private long dragTotalDistance;

            {
                Offset.Companion companion = Offset.INSTANCE;
                this.lastPosition = companion.m17474c();
                this.dragTotalDistance = companion.m17474c();
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: a */
            public void mo7248a(long point) {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: b */
            public void mo7249b(long delta) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) function0.invoke();
                if (layoutCoordinates != null) {
                    SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                    long j4 = j3;
                    if (layoutCoordinates.mo19647P() && SelectionRegistrarKt.m8921b(selectionRegistrar2, j4)) {
                        long jM17467r = Offset.m17467r(this.dragTotalDistance, delta);
                        this.dragTotalDistance = jM17467r;
                        long jM17467r2 = Offset.m17467r(this.lastPosition, jM17467r);
                        if (selectionRegistrar2.mo8894c(layoutCoordinates, jM17467r2, this.lastPosition, false, SelectionAdjustment.INSTANCE.m8678o(), true)) {
                            this.lastPosition = jM17467r2;
                            this.dragTotalDistance = Offset.INSTANCE.m17474c();
                        }
                    }
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: c */
            public void mo7250c(long startPoint) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) function0.invoke();
                if (layoutCoordinates != null) {
                    SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                    if (!layoutCoordinates.mo19647P()) {
                        return;
                    }
                    selectionRegistrar2.mo8900i(layoutCoordinates, startPoint, SelectionAdjustment.INSTANCE.m8678o(), true);
                    this.lastPosition = startPoint;
                }
                if (SelectionRegistrarKt.m8921b(selectionRegistrar, j3)) {
                    this.dragTotalDistance = Offset.INSTANCE.m17474c();
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: d */
            public void mo7251d() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onCancel() {
                if (SelectionRegistrarKt.m8921b(selectionRegistrar, j3)) {
                    selectionRegistrar.mo8895d();
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onStop() {
                if (SelectionRegistrarKt.m8921b(selectionRegistrar, j3)) {
                    selectionRegistrar.mo8895d();
                }
            }
        };
        return SelectionGesturesKt.m8725m(Modifier.INSTANCE, new MouseSelectionObserver() { // from class: androidx.compose.foundation.text.modifiers.SelectionControllerKt$makeSelectionModifier$mouseSelectionObserver$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private long lastPosition = Offset.INSTANCE.m17474c();

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: a */
            public boolean mo8296a(long dragPosition, SelectionAdjustment adjustment) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) function0.invoke();
                if (layoutCoordinates == null) {
                    return true;
                }
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                long j4 = j3;
                if (!layoutCoordinates.mo19647P() || !SelectionRegistrarKt.m8921b(selectionRegistrar2, j4)) {
                    return false;
                }
                if (!selectionRegistrar2.mo8894c(layoutCoordinates, dragPosition, this.lastPosition, false, adjustment, false)) {
                    return true;
                }
                this.lastPosition = dragPosition;
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: b */
            public void mo8297b() {
                selectionRegistrar.mo8895d();
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: c */
            public boolean mo8298c(long dragPosition) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) function0.invoke();
                if (layoutCoordinates == null) {
                    return true;
                }
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                long j4 = j3;
                if (!layoutCoordinates.mo19647P() || !SelectionRegistrarKt.m8921b(selectionRegistrar2, j4)) {
                    return false;
                }
                if (!selectionRegistrar2.mo8894c(layoutCoordinates, dragPosition, this.lastPosition, false, SelectionAdjustment.INSTANCE.m8676m(), false)) {
                    return true;
                }
                this.lastPosition = dragPosition;
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: d */
            public boolean mo8299d(long downPosition, SelectionAdjustment adjustment) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) function0.invoke();
                if (layoutCoordinates == null) {
                    return false;
                }
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                long j4 = j3;
                if (!layoutCoordinates.mo19647P()) {
                    return false;
                }
                selectionRegistrar2.mo8900i(layoutCoordinates, downPosition, adjustment, false);
                this.lastPosition = downPosition;
                return SelectionRegistrarKt.m8921b(selectionRegistrar2, j4);
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: e */
            public boolean mo8300e(long downPosition) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) function0.invoke();
                if (layoutCoordinates == null) {
                    return false;
                }
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                long j4 = j3;
                if (!layoutCoordinates.mo19647P()) {
                    return false;
                }
                if (selectionRegistrar2.mo8894c(layoutCoordinates, downPosition, this.lastPosition, false, SelectionAdjustment.INSTANCE.m8676m(), false)) {
                    this.lastPosition = downPosition;
                }
                return SelectionRegistrarKt.m8921b(selectionRegistrar2, j4);
            }
        }, textDragObserver);
    }
}
