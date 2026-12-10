package androidx.compose.foundation.text.input.internal;

import android.content.ClipDescription;
import android.view.DragEvent;
import androidx.compose.foundation.content.MediaType;
import androidx.compose.p005ui.draganddrop.DragAndDropEvent;
import androidx.compose.p005ui.draganddrop.DragAndDropModifierNode;
import androidx.compose.p005ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.p005ui.draganddrop.DragAndDropTarget;
import androidx.compose.p005ui.draganddrop.DragAndDrop_androidKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.platform.AndroidClipboardManager_androidKt;
import androidx.core.app.NotificationCompat;
import com.json.C14170v8;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aÙ\u0002\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u000026\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00042\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2%\b\u0002\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2%\b\u0002\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2%\b\u0002\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2%\b\u0002\u0010\u0019\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m150671d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/foundation/content/MediaType;", "hintMediaTypes", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/ClipEntry;", "Lkotlin/ParameterName;", "name", "clipEntry", "Landroidx/compose/ui/platform/ClipMetadata;", "clipMetadata", "", "onDrop", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/DragAndDropEvent;", "", "dragAndDropRequestPermission", NotificationCompat.CATEGORY_EVENT, "onStarted", "onEntered", "Landroidx/compose/ui/geometry/Offset;", C14170v8.h.f104147L, "onMoved", "onChanged", "onExited", "onEnded", "Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "a", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextFieldDragAndDropNode_androidKt {
    /* JADX INFO: renamed from: a */
    public static final DragAndDropModifierNode m7952a(final Function0 function0, final Function2 function2, final Function1 function1, final Function1 function3, final Function1 function4, final Function1 function5, final Function1 function6, final Function1 function7, final Function1 function8) {
        return DragAndDropNodeKt.m17090b(new Function1<DragAndDropEvent, Boolean>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDragAndDropNode_androidKt$textFieldDragAndDropNode$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(DragAndDropEvent dragAndDropEvent) {
                ClipDescription clipDescription = DragAndDrop_androidKt.m17104b(dragAndDropEvent).getClipDescription();
                Iterable<MediaType> iterable = (Iterable) function0.invoke();
                boolean z2 = false;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    for (MediaType mediaType : iterable) {
                        if (Intrinsics.m151739e(mediaType, MediaType.INSTANCE.m4263a()) || clipDescription.hasMimeType(mediaType.getRepresentation())) {
                            z2 = true;
                            break;
                        }
                    }
                }
                return Boolean.valueOf(z2);
            }
        }, new DragAndDropTarget() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDragAndDropNode_androidKt$textFieldDragAndDropNode$2
            @Override // androidx.compose.p005ui.draganddrop.DragAndDropTarget
            /* JADX INFO: renamed from: K0 */
            public void mo4303K0(DragAndDropEvent event) {
                Function1 function9 = function8;
                if (function9 != null) {
                    function9.invoke(event);
                    Unit unit = Unit.f175455a;
                }
            }

            @Override // androidx.compose.p005ui.draganddrop.DragAndDropTarget
            /* JADX INFO: renamed from: L0 */
            public void mo4304L0(DragAndDropEvent event) {
                DragEvent dragEventM17104b = DragAndDrop_androidKt.m17104b(event);
                Function1 function9 = function5;
                if (function9 != null) {
                    function9.invoke(Offset.m17453d(OffsetKt.m17475a(dragEventM17104b.getX(), dragEventM17104b.getY())));
                    Unit unit = Unit.f175455a;
                }
            }

            @Override // androidx.compose.p005ui.draganddrop.DragAndDropTarget
            /* JADX INFO: renamed from: O */
            public void mo4305O(DragAndDropEvent event) {
                Function1 function9 = function3;
                if (function9 != null) {
                    function9.invoke(event);
                    Unit unit = Unit.f175455a;
                }
            }

            @Override // androidx.compose.p005ui.draganddrop.DragAndDropTarget
            /* JADX INFO: renamed from: T */
            public void mo4306T(DragAndDropEvent event) {
                Function1 function9 = function7;
                if (function9 != null) {
                    function9.invoke(event);
                    Unit unit = Unit.f175455a;
                }
            }

            @Override // androidx.compose.p005ui.draganddrop.DragAndDropTarget
            /* JADX INFO: renamed from: Z0 */
            public void mo4307Z0(DragAndDropEvent event) {
                Function1 function9 = function4;
                if (function9 != null) {
                    function9.invoke(event);
                    Unit unit = Unit.f175455a;
                }
            }

            @Override // androidx.compose.p005ui.draganddrop.DragAndDropTarget
            /* JADX INFO: renamed from: h0 */
            public boolean mo4308h0(DragAndDropEvent event) {
                function1.invoke(event);
                return ((Boolean) function2.invoke(AndroidClipboardManager_androidKt.m20817c(DragAndDrop_androidKt.m17104b(event).getClipData()), AndroidClipboardManager_androidKt.m20818d(DragAndDrop_androidKt.m17104b(event).getClipDescription()))).booleanValue();
            }
        });
    }
}
