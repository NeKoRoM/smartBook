package p000a;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.ViewModelKt;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.RedirectActivity;
import spay.sdk.view.SPayButton;

/* JADX INFO: renamed from: a.c0 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"La/c0;", "La/w2;", "La/m0;", "La/v2;", "<init>", "()V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C0024c0 extends AbstractC0228w2<C0126m0, C0218v2> {

    /* JADX INFO: renamed from: a.c0$a */
    /* JADX INFO: loaded from: classes14.dex */
    @SourceDebugExtension
    public static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Ref.LongRef f120b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C0024c0 f121c;

        public a(Ref.LongRef longRef, C0024c0 c0024c0) {
            this.f120b = longRef;
            this.f121c = c0024c0;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Ref.LongRef longRef = this.f120b;
            if (jElapsedRealtime - longRef.f175968b < 400) {
                return;
            }
            longRef.f175968b = SystemClock.elapsedRealtime();
            Intrinsics.m151743i(it, "it");
            C0024c0 c0024c0 = this.f121c;
            Intrinsics.m151744j(c0024c0, "<this>");
            FragmentActivity fragmentActivityRequireActivity = c0024c0.requireActivity();
            Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type spay.sdk.RedirectActivity");
            ((RedirectActivity) fragmentActivityRequireActivity).m167460b();
            ((C0126m0) this.f121c.m148Z()).mo55j();
        }
    }

    /* JADX INFO: renamed from: a.c0$b */
    /* JADX INFO: loaded from: classes7.dex */
    @SourceDebugExtension
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Ref.LongRef f122b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C0024c0 f123c;

        public b(Ref.LongRef longRef, C0024c0 c0024c0) {
            this.f122b = longRef;
            this.f123c = c0024c0;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Ref.LongRef longRef = this.f122b;
            if (jElapsedRealtime - longRef.f175968b < 400) {
                return;
            }
            longRef.f175968b = SystemClock.elapsedRealtime();
            Intrinsics.m151743i(it, "it");
            C0126m0 c0126m0 = (C0126m0) this.f123c.m148Z();
            AbstractC0227w1.a aVar = c0126m0.f384f;
            if (aVar != null) {
                aVar.invoke();
            }
            BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(c0126m0), null, null, new C0246y0(c0126m0, null), 3, null);
        }
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: V */
    public final AbstractC0058f2.a mo20V(Bundle bundle) {
        Intrinsics.m151744j(bundle, "<this>");
        return new C0126m0.a((C0066g0) bundle.getParcelable("TryAgainActionKey"));
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: Y */
    public final ViewBinding mo7Y() {
        View viewInflate = getLayoutInflater().inflate(R.layout.f191426h, (ViewGroup) null, false);
        int i3 = R.id.f191322d;
        if (((AppCompatImageView) ViewBindings.m41259a(viewInflate, i3)) != null) {
            i3 = R.id.f191366o;
            if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                i3 = R.id.f191308Z0;
                CardView cardView = (CardView) ViewBindings.m41259a(viewInflate, i3);
                if (cardView != null) {
                    i3 = R.id.f191320c1;
                    CardView cardView2 = (CardView) ViewBindings.m41259a(viewInflate, i3);
                    if (cardView2 != null) {
                        FrameLayout frameLayout = (FrameLayout) viewInflate;
                        int i4 = R.id.f191276O1;
                        if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i4)) != null) {
                            i4 = R.id.f191288S1;
                            if (((AppCompatTextView) ViewBindings.m41259a(viewInflate, i4)) != null) {
                                C0218v2 c0218v2 = new C0218v2(frameLayout, cardView, cardView2);
                                Intrinsics.m151743i(c0218v2, "inflate(layoutInflater)");
                                return c0218v2;
                            }
                        }
                        i3 = i4;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: a0 */
    public final Class mo8a0() {
        return C0126m0.class;
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: b0 */
    public final void mo9b0() {
        InterfaceC0035d0 paymentSubComponent$SPaySDK_release = SPayButton.INSTANCE.getPaymentSubComponent$SPaySDK_release();
        if (paymentSubComponent$SPaySDK_release != null) {
            this.f1218b = (C0107k1) ((C0206u0) paymentSubComponent$SPaySDK_release).f1073B.get();
        }
    }

    @Override // p000a.AbstractC0227w1
    /* JADX INFO: renamed from: d0 */
    public final void mo11d0() {
        CardView cardView = ((C0218v2) m147W()).f1168b;
        Intrinsics.m151743i(cardView, "binding.spayCvNoInternetCancelButton");
        cardView.setOnClickListener(new a(new Ref.LongRef(), this));
        CardView cardView2 = ((C0218v2) m147W()).f1169c;
        Intrinsics.m151743i(cardView2, "binding.spayCvTryAgainButton");
        cardView2.setOnClickListener(new b(new Ref.LongRef(), this));
    }

    @Override // p000a.AbstractC0227w1, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialog) {
        Intrinsics.m151744j(dialog, "dialog");
        super.onCancel(dialog);
        AbstractC0227w1.a aVar = ((C0126m0) m148Z()).f384f;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
