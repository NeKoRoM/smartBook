package spay.sdk.view;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.MainThread;
import coil.request.AbstractC3820a;
import coil.request.CachePolicy;
import coil.request.ErrorResult;
import coil.request.ImageRequest;
import coil.request.SuccessResult;
import com.facebook.shimmer.ShimmerFrameLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0057f1;
import p000a.C0073g7;

/* JADX INFO: renamed from: spay.sdk.view.b */
/* JADX INFO: loaded from: classes11.dex */
public interface InterfaceC27909b {

    /* JADX INFO: renamed from: spay.sdk.view.b$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a {

        /* JADX INFO: renamed from: spay.sdk.view.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes11.dex */
        public static final class C28409a implements ImageRequest.Listener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ShimmerFrameLayout f194751a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ImageView f194752b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Drawable f194753c;

            public C28409a(ShimmerFrameLayout shimmerFrameLayout, ImageView imageView, Drawable drawable) {
                this.f194751a = shimmerFrameLayout;
                this.f194752b = imageView;
                this.f194753c = drawable;
            }

            @Override // coil.request.ImageRequest.Listener
            @MainThread
            public /* bridge */ /* synthetic */ void onCancel(@NotNull ImageRequest imageRequest) {
                AbstractC3820a.m43275a(this, imageRequest);
            }

            @Override // coil.request.ImageRequest.Listener
            public final void onError(@NotNull ImageRequest request, @NotNull ErrorResult result) {
                Intrinsics.m151744j(request, "request");
                Intrinsics.m151744j(result, "result");
                ShimmerFrameLayout shimmerFrameLayout = this.f194751a;
                shimmerFrameLayout.m61740d();
                shimmerFrameLayout.setVisibility(8);
                this.f194752b.setImageDrawable(this.f194753c);
                this.f194752b.setVisibility(0);
                AbstractC3820a.m43276b(this, request, result);
            }

            @Override // coil.request.ImageRequest.Listener
            public final void onStart(@NotNull ImageRequest request) {
                Intrinsics.m151744j(request, "request");
                ShimmerFrameLayout shimmerFrameLayout = this.f194751a;
                shimmerFrameLayout.m61739c();
                shimmerFrameLayout.setVisibility(0);
                AbstractC3820a.m43277c(this, request);
            }

            @Override // coil.request.ImageRequest.Listener
            public final void onSuccess(@NotNull ImageRequest request, @NotNull SuccessResult result) {
                Intrinsics.m151744j(request, "request");
                Intrinsics.m151744j(result, "result");
                ShimmerFrameLayout shimmerFrameLayout = this.f194751a;
                shimmerFrameLayout.m61740d();
                shimmerFrameLayout.setVisibility(8);
                this.f194752b.setVisibility(0);
                AbstractC3820a.m43278d(this, request, result);
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m167481a(@NotNull InterfaceC27909b interfaceC27909b, @Nullable String str, @NotNull ImageView targetView, @NotNull ShimmerFrameLayout shimmerFrame, @Nullable Drawable drawable) {
            Intrinsics.m151744j(targetView, "shimmerImageView");
            Intrinsics.m151744j(shimmerFrame, "shimmerFrame");
            C28409a imageRequestListener = new C28409a(shimmerFrame, targetView, drawable);
            C0073g7 coilImpl = interfaceC27909b.getCoilImpl();
            Intrinsics.m151744j(targetView, "<this>");
            Intrinsics.m151744j(imageRequestListener, "imageRequestListener");
            if (coilImpl != null) {
                C0057f1 imageRequestBuilder = new C0057f1(imageRequestListener);
                Intrinsics.m151744j(targetView, "targetView");
                Intrinsics.m151744j(imageRequestBuilder, "imageRequestBuilder");
                ImageRequest.Builder builderM43218e = new ImageRequest.Builder(coilImpl.f450a).m43215b(str).m43219k(targetView).m43218e(CachePolicy.DISABLED);
                imageRequestBuilder.invoke(builderM43218e);
                coilImpl.f451b.mo42823a(builderM43218e.m43214a());
            }
        }
    }

    @Nullable
    C0073g7 getCoilImpl();
}
