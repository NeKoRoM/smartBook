package p000a;

import android.content.Context;
import coil.ComponentRegistry;
import coil.ImageLoader;
import coil.decode.SvgDecoder;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: renamed from: a.k8 */
/* JADX INFO: loaded from: classes2.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0114k8 implements Factory<ImageLoader> {

    /* JADX INFO: renamed from: a */
    public final C0010a8 f644a;

    /* JADX INFO: renamed from: b */
    public final Provider f645b;

    /* JADX INFO: renamed from: c */
    public final C0162p6 f646c;

    public C0114k8(C0010a8 c0010a8, Factory factory, C0162p6 c0162p6) {
        this.f644a = c0010a8;
        this.f645b = factory;
        this.f646c = c0162p6;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0010a8 c0010a8 = this.f644a;
        Context context = (Context) this.f645b.get();
        OkHttpClient okHttpClient = (OkHttpClient) this.f646c.get();
        c0010a8.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(okHttpClient, "okHttpClient");
        ImageLoader.Builder builderM42830e = new ImageLoader.Builder(context).m42830e(new C0173q7(okHttpClient));
        ComponentRegistry.Builder builder = new ComponentRegistry.Builder();
        builder.m42801a(new SvgDecoder.Factory(false, 1, null));
        return (ImageLoader) Preconditions.m143820e(builderM42830e.m42829d(builder.m42805e()).m42827b());
    }
}
