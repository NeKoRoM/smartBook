package p000a;

import coil.request.ImageRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import spay.sdk.view.InterfaceC27909b;

/* JADX INFO: renamed from: a.f1 */
/* JADX INFO: loaded from: classes9.dex */
public final class C0057f1 extends Lambda implements Function1<ImageRequest.Builder, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC27909b.a.C28409a f381g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0057f1(InterfaceC27909b.a.C28409a c28409a) {
        super(1);
        this.f381g = c28409a;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ImageRequest.Builder loadImage = (ImageRequest.Builder) obj;
        Intrinsics.m151744j(loadImage, "$this$loadImage");
        loadImage.m43217d(this.f381g);
        return Unit.f175455a;
    }
}
