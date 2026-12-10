package androidx.compose.foundation.text.selection;

import androidx.compose.p005ui.geometry.Offset;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionContainerKt$sam$androidx_compose_foundation_text_selection_OffsetProvider$0 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
final class C0967xf8ffea21 implements OffsetProvider, FunctionAdapter {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ Function0 f11636a;

    C0967xf8ffea21(Function0 function0) {
        this.f11636a = function0;
    }

    @Override // androidx.compose.foundation.text.selection.OffsetProvider
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long mo6951a() {
        return ((Offset) this.f11636a.invoke()).getPackedValue();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof OffsetProvider) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.m151739e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return this.f11636a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
