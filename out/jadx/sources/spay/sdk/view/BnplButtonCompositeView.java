package spay.sdk.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.domain.model.response.bnpl.ButtonBnpl;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¨\u0006\u0012"}, m150671d2 = {"Lspay/sdk/view/BnplButtonCompositeView;", "Landroid/widget/FrameLayout;", "", "pxMargin", "", "setTopMargin", "", "bnplNewTitle", "setBnplTitle", "bnplNewSubTitle", "setBnplNewSubTitle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class BnplButtonCompositeView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    @NotNull
    public final BnplLogoCompositeView f194722a;

    /* JADX INFO: renamed from: b */
    @NotNull
    public final AppCompatTextView f194723b;

    /* JADX INFO: renamed from: c */
    @NotNull
    public final AppCompatTextView f194724c;

    /* JADX INFO: renamed from: d */
    public boolean f194725d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BnplButtonCompositeView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BnplButtonCompositeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BnplButtonCompositeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        LayoutInflater.from(context).inflate(R.layout.f191432n, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.f191236B0);
        Intrinsics.m151743i(viewFindViewById, "findViewById<BnplLogoCom…R.id.spay_aciv_bnpl_icon)");
        this.f194722a = (BnplLogoCompositeView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f191257I0);
        Intrinsics.m151743i(viewFindViewById2, "findViewById<AppCompatTe….id.spay_actv_bnpl_title)");
        this.f194723b = (AppCompatTextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f191254H0);
        Intrinsics.m151743i(viewFindViewById3, "findViewById<AppCompatTe….spay_actv_bnpl_subtitle)");
        this.f194724c = (AppCompatTextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f191296V0);
        Intrinsics.m151743i(viewFindViewById4, "findViewById<CardView>(R.id.spay_cv_bnpl_root)");
        ((CardView) viewFindViewById4).setOnClickListener(new View.OnClickListener() { // from class: spay.sdk.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BnplButtonCompositeView.m167475a(this.f194754b, view);
            }
        });
    }

    public /* synthetic */ BnplButtonCompositeView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    /* JADX INFO: renamed from: a */
    public static final void m167475a(BnplButtonCompositeView this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.performClick();
    }

    private final void setTopMargin(int pxMargin) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, pxMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        setLayoutParams(marginLayoutParams);
    }

    /* JADX INFO: renamed from: a */
    public final void m167476a() {
        setVisibility(8);
        this.f194725d = true;
        setTopMargin(0);
    }

    /* JADX INFO: renamed from: a */
    public final void m167477a(@NotNull ButtonBnpl bnpl) {
        Intrinsics.m151744j(bnpl, "bnpl");
        setVisibility(0);
        Intrinsics.m151744j(bnpl, "bnpl");
        setBnplTitle(bnpl.getHeader());
        setBnplNewSubTitle(bnpl.getContent());
        BnplLogoCompositeView bnplLogoCompositeView = this.f194722a;
        InterfaceC27909b.a.m167481a(bnplLogoCompositeView, bnpl.getInactiveButtonLogo(), bnplLogoCompositeView.f194727b, bnplLogoCompositeView.f194728c, bnplLogoCompositeView.f194730e);
        if (this.f194725d) {
            setTopMargin((int) getResources().getDimension(R.dimen.f191143b));
            this.f194725d = false;
        }
    }

    public final void setBnplNewSubTitle(@NotNull String bnplNewSubTitle) {
        Intrinsics.m151744j(bnplNewSubTitle, "bnplNewSubTitle");
        this.f194724c.setText(bnplNewSubTitle);
    }

    public final void setBnplTitle(@NotNull String bnplNewTitle) {
        Intrinsics.m151744j(bnplNewTitle, "bnplNewTitle");
        this.f194723b.setText(bnplNewTitle);
    }
}
