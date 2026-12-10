package p000a;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okhttp3.OkHttpClient;

/* JADX INFO: renamed from: a.q7 */
/* JADX INFO: loaded from: classes9.dex */
public final class C0173q7 extends Lambda implements Function0<OkHttpClient> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ OkHttpClient f959g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0173q7(OkHttpClient okHttpClient) {
        super(0);
        this.f959g = okHttpClient;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f959g;
    }
}
