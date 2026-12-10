package androidx.compose.p005ui.focus;

import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.compose.ui.focus.FocusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0 */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
final class C1452xfe8f9d59 implements FocusPropertiesScope, FunctionAdapter {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ Function1 f26306a;

    C1452xfe8f9d59(Function1 function1) {
        this.f26306a = function1;
    }

    @Override // androidx.compose.p005ui.focus.FocusPropertiesScope
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void mo17241a(FocusProperties focusProperties) {
        this.f26306a.invoke(focusProperties);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof FocusPropertiesScope) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.m151739e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return this.f26306a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
