package androidx.compose.p005ui.platform;

import androidx.compose.p005ui.draganddrop.DragAndDropTransferData;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
/* synthetic */ class AndroidComposeView$dragAndDropModifierOnDragListener$1 extends FunctionReferenceImpl implements Function3<DragAndDropTransferData, Size, Function1<? super DrawScope, ? extends Unit>, Boolean> {
    AndroidComposeView$dragAndDropModifierOnDragListener$1(Object obj) {
        super(3, obj, AndroidComposeView.class, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", 0);
    }

    /* JADX INFO: renamed from: M */
    public final Boolean m20899M(DragAndDropTransferData dragAndDropTransferData, long j3, Function1 function1) {
        return Boolean.valueOf(((AndroidComposeView) this.receiver).m20856W0(dragAndDropTransferData, j3, function1));
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m20899M((DragAndDropTransferData) obj, ((Size) obj2).getPackedValue(), (Function1) obj3);
    }
}
