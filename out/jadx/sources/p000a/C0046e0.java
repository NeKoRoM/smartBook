package p000a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000a.C0046e0;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.RedirectActivity;
import spay.sdk.view.SPayButton;

/* JADX INFO: renamed from: a.e0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"La/e0;", "La/w1;", "La/h;", "La/b4;", "<init>", "()V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C0046e0 extends AbstractC0227w1<C0075h, C0017b4> {
    /* JADX INFO: renamed from: e0 */
    public static final void m39e0(C0046e0 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        C0075h c0075h = (C0075h) this$0.m148Z();
        Intrinsics.m151744j(this$0, "<this>");
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type spay.sdk.RedirectActivity");
        RedirectActivity listener = (RedirectActivity) fragmentActivityRequireActivity;
        c0075h.getClass();
        Intrinsics.m151744j(listener, "listener");
        listener.mo140a();
    }

    /* JADX INFO: renamed from: f0 */
    public static final void m40f0(C0046e0 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        C0027c3 c0027c3 = new C0027c3();
        FragmentManager parentFragmentManager = this$0.getParentFragmentManager();
        Intrinsics.m151743i(parentFragmentManager, "parentFragmentManager");
        C0148o2.m127a(c0027c3, parentFragmentManager, "OrderBottomSheetFragment");
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: Y */
    public final ViewBinding mo7Y() {
        View viewInflate = getLayoutInflater().inflate(R.layout.f191429k, (ViewGroup) null, false);
        int i3 = R.id.f191322d;
        if (((AppCompatImageView) ViewBindings.m41259a(viewInflate, i3)) != null) {
            i3 = R.id.f191366o;
            if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                i3 = R.id.f191312a1;
                CardView cardView = (CardView) ViewBindings.m41259a(viewInflate, i3);
                if (cardView != null) {
                    i3 = R.id.f191316b1;
                    CardView cardView2 = (CardView) ViewBindings.m41259a(viewInflate, i3);
                    if (cardView2 != null) {
                        i3 = R.id.f191276O1;
                        if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                            i3 = R.id.f191288S1;
                            if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                                return new C0017b4((FrameLayout) viewInflate, cardView, cardView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: a0 */
    public final Class mo8a0() {
        return C0075h.class;
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: b0 */
    public final void mo9b0() {
        InterfaceC0035d0 paymentSubComponent$SPaySDK_release = SPayButton.INSTANCE.getPaymentSubComponent$SPaySDK_release();
        if (paymentSubComponent$SPaySDK_release != null) {
            this.f1218b = (C0107k1) ((C0206u0) paymentSubComponent$SPaySDK_release).f1075D.get();
        }
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: d0 */
    public final void mo11d0() {
        m41g0();
    }

    /* JADX INFO: renamed from: g0 */
    public final void m41g0() {
        ((C0017b4) m147W()).f97b.setOnClickListener(new View.OnClickListener() { // from class: b.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0046e0.m39e0(this.f49640b, view);
            }
        });
        ((C0017b4) m147W()).f98c.setOnClickListener(new View.OnClickListener() { // from class: b.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0046e0.m40f0(this.f49641b, view);
            }
        });
    }
}
