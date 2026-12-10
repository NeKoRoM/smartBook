package spay.sdk.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.res.ResourcesCompat;
import com.facebook.shimmer.ShimmerFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0025c1;
import p000a.C0073g7;
import p000a.InterfaceC0192s6;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.SPaySdkApp;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m150671d2 = {"Lspay/sdk/view/MerchantLogoCompositeView;", "Landroid/widget/FrameLayout;", "Lspay/sdk/view/b;", "La/g7;", "a", "La/g7;", "getCoilImpl", "()La/g7;", "coilImpl", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class MerchantLogoCompositeView extends FrameLayout implements InterfaceC27909b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final C0073g7 coilImpl;

    /* JADX INFO: renamed from: b */
    @NotNull
    public final ImageView f194736b;

    /* JADX INFO: renamed from: c */
    @NotNull
    public final ShimmerFrameLayout f194737c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Drawable f194738d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MerchantLogoCompositeView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MerchantLogoCompositeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MerchantLogoCompositeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        InterfaceC0192s6 sdkComponent = SPaySdkApp.INSTANCE.getInstance().getSdkComponent();
        this.coilImpl = sdkComponent != null ? ((C0025c1) sdkComponent).m21a() : null;
        LayoutInflater.from(context).inflate(R.layout.f191435q, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.f191356l1);
        Intrinsics.m151743i(viewFindViewById, "findViewById<ImageView>(…id.spay_iv_merchant_logo)");
        this.f194736b = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f191237B1);
        Intrinsics.m151743i(viewFindViewById2, "findViewById<ShimmerFram…l_merchant_logo\n        )");
        this.f194737c = (ShimmerFrameLayout) viewFindViewById2;
        this.f194738d = ResourcesCompat.m27013f(getResources(), R.drawable.f191191d, null);
    }

    public /* synthetic */ MerchantLogoCompositeView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    @Override // spay.sdk.view.InterfaceC27909b
    @Nullable
    public C0073g7 getCoilImpl() {
        return this.coilImpl;
    }
}
