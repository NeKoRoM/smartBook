package kotlin.p400io;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m150671d2 = {"<anonymous>", "", "it", "", "invoke"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
final class TextStreamsKt$readLines$1 extends Lambda implements Function1<String, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ArrayList f175795g;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.f175455a;
    }

    public final void invoke(String it) {
        Intrinsics.m151744j(it, "it");
        this.f175795g.add(it);
    }
}
