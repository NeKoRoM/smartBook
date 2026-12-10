package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$1 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", "invoke"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
final class C1199x3ea9e005 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MutableState f17963g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ String f17964h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Function1 f17965i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ boolean f17966j;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168211invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168211invoke() {
        this.f17963g.setValue(MenuAnchorType.m12020d(this.f17964h));
        this.f17965i.invoke(Boolean.valueOf(!this.f17966j));
    }
}
