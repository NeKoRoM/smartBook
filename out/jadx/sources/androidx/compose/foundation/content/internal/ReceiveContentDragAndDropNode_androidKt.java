package androidx.compose.foundation.content.internal;

import android.view.DragEvent;
import androidx.compose.foundation.content.TransferableContent;
import androidx.compose.p005ui.draganddrop.AbstractC1450a;
import androidx.compose.p005ui.draganddrop.DragAndDropEvent;
import androidx.compose.p005ui.draganddrop.DragAndDropModifierNode;
import androidx.compose.p005ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.p005ui.draganddrop.DragAndDropTarget;
import androidx.compose.p005ui.draganddrop.DragAndDrop_androidKt;
import androidx.compose.p005ui.platform.AndroidClipboardManager_androidKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0003H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "receiveContentConfiguration", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/DragAndDropEvent;", "", "dragAndDropRequestPermission", "Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "a", "(Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "Landroidx/compose/foundation/content/TransferableContent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/draganddrop/DragAndDropEvent;)Landroidx/compose/foundation/content/TransferableContent;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ReceiveContentDragAndDropNode_androidKt {
    /* JADX INFO: renamed from: a */
    public static final DragAndDropModifierNode m4300a(final ReceiveContentConfiguration receiveContentConfiguration, final Function1 function1) {
        return DragAndDropNodeKt.m17090b(new Function1<DragAndDropEvent, Boolean>() { // from class: androidx.compose.foundation.content.internal.ReceiveContentDragAndDropNode_androidKt$ReceiveContentDragAndDropNode$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(DragAndDropEvent dragAndDropEvent) {
                return Boolean.TRUE;
            }
        }, new DragAndDropTarget() { // from class: androidx.compose.foundation.content.internal.ReceiveContentDragAndDropNode_androidKt$ReceiveContentDragAndDropNode$2
            @Override // androidx.compose.p005ui.draganddrop.DragAndDropTarget
            /* JADX INFO: renamed from: K0 */
            public void mo4303K0(DragAndDropEvent event) {
                receiveContentConfiguration.getReceiveContentListener().mo4270d();
            }

            @Override // androidx.compose.p005ui.draganddrop.DragAndDropTarget
            /* JADX INFO: renamed from: L0 */
            public /* synthetic */ void mo4304L0(DragAndDropEvent dragAndDropEvent) {
                AbstractC1450a.m17105a(this, dragAndDropEvent);
            }

            @Override // androidx.compose.p005ui.draganddrop.DragAndDropTarget
            /* JADX INFO: renamed from: O */
            public void mo4305O(DragAndDropEvent event) {
                receiveContentConfiguration.getReceiveContentListener().mo4268b();
            }

            @Override // androidx.compose.p005ui.draganddrop.DragAndDropTarget
            /* JADX INFO: renamed from: T */
            public void mo4306T(DragAndDropEvent event) {
                receiveContentConfiguration.getReceiveContentListener().mo4271e();
            }

            @Override // androidx.compose.p005ui.draganddrop.DragAndDropTarget
            /* JADX INFO: renamed from: Z0 */
            public void mo4307Z0(DragAndDropEvent event) {
                receiveContentConfiguration.getReceiveContentListener().mo4267a();
            }

            @Override // androidx.compose.p005ui.draganddrop.DragAndDropTarget
            /* JADX INFO: renamed from: h0 */
            public boolean mo4308h0(DragAndDropEvent event) {
                function1.invoke(event);
                TransferableContent transferableContentM4301b = ReceiveContentDragAndDropNode_androidKt.m4301b(event);
                return !Intrinsics.m151739e(transferableContentM4301b, receiveContentConfiguration.getReceiveContentListener().mo4269c(transferableContentM4301b));
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static final TransferableContent m4301b(DragAndDropEvent dragAndDropEvent) {
        DragEvent dragEventM17104b = DragAndDrop_androidKt.m17104b(dragAndDropEvent);
        return new TransferableContent(AndroidClipboardManager_androidKt.m20817c(dragEventM17104b.getClipData()), AndroidClipboardManager_androidKt.m20818d(dragEventM17104b.getClipDescription()), TransferableContent.Source.INSTANCE.m4286b(), null, 8, null);
    }
}
