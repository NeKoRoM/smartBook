package p000a;

import android.content.Context;
import android.media.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.R;

/* JADX INFO: renamed from: a.o8 */
/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class C0154o8 extends Lambda implements Function1<Object, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0254y8 f849g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0154o8(C0254y8 c0254y8) {
        super(1);
        this.f849g = c0254y8;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Context context = this.f849g.requireContext();
            Intrinsics.m151743i(context, "requireContext()");
            Intrinsics.m151744j(context, "context");
            MediaPlayer.create(context, R.raw.f191449d).start();
        }
        return Unit.f175455a;
    }
}
