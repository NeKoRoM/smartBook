package androidx.compose.material3;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorProducer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.compose.material3.TextFieldDefaults$sam$androidx_compose_ui_graphics_ColorProducer$0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
final class C1291x758e63df implements ColorProducer, FunctionAdapter {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ Function0 f21220a;

    C1291x758e63df(Function0 function0) {
        this.f21220a = function0;
    }

    @Override // androidx.compose.p005ui.graphics.ColorProducer
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long mo9527a() {
        return ((Color) this.f21220a.invoke()).getValue();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ColorProducer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.m151739e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return this.f21220a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
