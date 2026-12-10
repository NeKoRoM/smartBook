package androidx.compose.p005ui.platform;

import android.view.DragEvent;
import android.view.View;
import androidx.collection.ArraySet;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draganddrop.DragAndDropEvent;
import androidx.compose.p005ui.draganddrop.DragAndDropManager;
import androidx.compose.p005ui.draganddrop.DragAndDropModifierNode;
import androidx.compose.p005ui.draganddrop.DragAndDropNode;
import androidx.compose.p005ui.draganddrop.DragAndDropTarget;
import androidx.compose.p005ui.node.ModifierNodeElement;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002Be\u0012\\\u0010\u0010\u001aX\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012$\u0012\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eRj\u0010\u0010\u001aX\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012$\u0012\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010+\u001a\u00020'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006,"}, m150671d2 = {"Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener;", "Landroid/view/View$OnDragListener;", "Landroidx/compose/ui/draganddrop/DragAndDropManager;", "Lkotlin/Function3;", "Landroidx/compose/ui/draganddrop/DragAndDropTransferData;", "Lkotlin/ParameterName;", "name", "transferData", "Landroidx/compose/ui/geometry/Size;", "decorationSize", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "drawDragDecoration", "", "startDrag", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/view/DragEvent;", NotificationCompat.CATEGORY_EVENT, "onDrag", "(Landroid/view/View;Landroid/view/DragEvent;)Z", "Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "node", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;)V", "a", "(Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;)Z", "Lkotlin/jvm/functions/Function3;", "Landroidx/compose/ui/draganddrop/DragAndDropNode;", "Landroidx/compose/ui/draganddrop/DragAndDropNode;", "rootDragAndDropNode", "Landroidx/collection/ArraySet;", "c", "Landroidx/collection/ArraySet;", "interestedNodes", "Landroidx/compose/ui/Modifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "modifier", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class DragAndDropModifierOnDragListener implements View.OnDragListener, DragAndDropManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function3 startDrag;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DragAndDropNode rootDragAndDropNode = new DragAndDropNode(new Function1<DragAndDropEvent, DragAndDropTarget>() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$rootDragAndDropNode$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DragAndDropTarget invoke(DragAndDropEvent dragAndDropEvent) {
            return null;
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ArraySet interestedNodes = new ArraySet(0, 1, null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Modifier modifier = new ModifierNodeElement<DragAndDropNode>() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        @Override // androidx.compose.p005ui.node.ModifierNodeElement
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public DragAndDropNode mo2836a() {
            return this.f29111b.rootDragAndDropNode;
        }

        @Override // androidx.compose.p005ui.node.ModifierNodeElement
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo2837b(DragAndDropNode node) {
        }

        public boolean equals(Object other) {
            return other == this;
        }

        public int hashCode() {
            return this.f29111b.rootDragAndDropNode.hashCode();
        }
    };

    public DragAndDropModifierOnDragListener(Function3 function3) {
        this.startDrag = function3;
    }

    @Override // androidx.compose.p005ui.draganddrop.DragAndDropManager
    /* JADX INFO: renamed from: a */
    public boolean mo17079a(DragAndDropModifierNode node) {
        return this.interestedNodes.contains(node);
    }

    @Override // androidx.compose.p005ui.draganddrop.DragAndDropManager
    /* JADX INFO: renamed from: b */
    public void mo17080b(DragAndDropModifierNode node) {
        this.interestedNodes.add(node);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public Modifier getModifier() {
        return this.modifier;
    }

    @Override // android.view.View.OnDragListener
    public boolean onDrag(View view, DragEvent event) {
        DragAndDropEvent dragAndDropEvent = new DragAndDropEvent(event);
        switch (event.getAction()) {
            case 1:
                boolean zM17085r2 = this.rootDragAndDropNode.m17085r2(dragAndDropEvent);
                Iterator<E> it = this.interestedNodes.iterator();
                while (it.hasNext()) {
                    ((DragAndDropModifierNode) it.next()).mo4305O(dragAndDropEvent);
                }
                return zM17085r2;
            case 2:
                this.rootDragAndDropNode.mo4304L0(dragAndDropEvent);
                return false;
            case 3:
                return this.rootDragAndDropNode.mo4308h0(dragAndDropEvent);
            case 4:
                this.rootDragAndDropNode.mo4303K0(dragAndDropEvent);
                return false;
            case 5:
                this.rootDragAndDropNode.mo4307Z0(dragAndDropEvent);
                return false;
            case 6:
                this.rootDragAndDropNode.mo4306T(dragAndDropEvent);
                return false;
            default:
                return false;
        }
    }
}
