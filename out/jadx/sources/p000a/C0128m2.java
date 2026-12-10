package p000a;

import android.net.Uri;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentManager;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import spay.sdk.RedirectActivity;
import timber.log.Timber;

/* JADX INFO: renamed from: a.m2 */
/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class C0128m2 extends Lambda implements Function1<Object, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ RedirectActivity f677g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0128m2(RedirectActivity redirectActivity) {
        super(1);
        this.f677g = redirectActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC0227w1 c0027c3;
        FragmentManager supportFragmentManager;
        String str;
        AbstractC0238x2 abstractC0238x2 = (AbstractC0238x2) obj;
        if (abstractC0238x2 instanceof AbstractC0238x2.g) {
            C0108k2 c0108k2 = new C0108k2();
            AbstractC0238x2.g gVar = (AbstractC0238x2.g) abstractC0238x2;
            c0108k2.setArguments(BundleKt.m27422b(TuplesKt.m150704a("LoadingText", C0253y7.m157b(gVar.f1273a.f678a, this.f677g))));
            FragmentManager supportFragmentManager2 = this.f677g.getSupportFragmentManager();
            Intrinsics.m151743i(supportFragmentManager2, "supportFragmentManager");
            C0148o2.m127a(c0108k2, supportFragmentManager2, gVar.f1273a.f679b);
        } else if (!(abstractC0238x2 instanceof AbstractC0238x2.a)) {
            if (abstractC0238x2 instanceof AbstractC0238x2.f) {
                RedirectActivity redirectActivity = this.f677g;
                Uri uri = ((AbstractC0238x2.f) abstractC0238x2).f1272a;
                int i3 = RedirectActivity.f194697d;
                List listM30943B0 = redirectActivity.getSupportFragmentManager().m30943B0();
                Intrinsics.m151743i(listM30943B0, "supportFragmentManager.fragments");
                if (!listM30943B0.isEmpty()) {
                    List listM30943B1 = redirectActivity.getSupportFragmentManager().m30943B0();
                    Intrinsics.m151743i(listM30943B1, "supportFragmentManager.fragments");
                    Object objG0 = CollectionsKt.m151093G0(listM30943B1);
                    AbstractC0227w1 abstractC0227w1 = objG0 instanceof AbstractC0227w1 ? (AbstractC0227w1) objG0 : null;
                    if (abstractC0227w1 != null) {
                        abstractC0227w1.dismiss();
                    }
                }
                Timber.INSTANCE.mo168040g("LOGIN TO THE BANK : " + uri, new Object[0]);
                if (C0092i6.f507a == 6) {
                    c0027c3 = new C0247y1();
                    supportFragmentManager = redirectActivity.getSupportFragmentManager();
                    Intrinsics.m151743i(supportFragmentManager, "supportFragmentManager");
                    str = "CardSelectionBottomSheetFragment";
                    C0148o2.m127a(c0027c3, supportFragmentManager, str);
                } else {
                    redirectActivity.f194700c.m167335f(redirectActivity, uri);
                }
            } else if (abstractC0238x2 instanceof AbstractC0238x2.d) {
                RedirectActivity redirectActivity2 = this.f677g;
                boolean z2 = ((AbstractC0238x2.d) abstractC0238x2).f1270a;
                int i4 = RedirectActivity.f194697d;
                redirectActivity2.getClass();
                if (z2) {
                    c0027c3 = new C0254y8();
                    supportFragmentManager = redirectActivity2.getSupportFragmentManager();
                    Intrinsics.m151743i(supportFragmentManager, "supportFragmentManager");
                    str = "NoCardsBottomSheetFragment";
                } else {
                    c0027c3 = new C0027c3();
                    supportFragmentManager = redirectActivity2.getSupportFragmentManager();
                    Intrinsics.m151743i(supportFragmentManager, "supportFragmentManager");
                    str = "OrderBottomSheetFragment";
                }
                C0148o2.m127a(c0027c3, supportFragmentManager, str);
            } else if (abstractC0238x2 instanceof AbstractC0238x2.e) {
                RedirectActivity redirectActivity3 = this.f677g;
                AbstractC0064f8 abstractC0064f8 = ((AbstractC0238x2.e) abstractC0238x2).f1271a;
                int i5 = RedirectActivity.f194697d;
                redirectActivity3.m167458a(abstractC0064f8);
            } else if (abstractC0238x2 instanceof AbstractC0238x2.c) {
                RedirectActivity redirectActivity4 = this.f677g;
                Function1 function1 = ((AbstractC0238x2.c) abstractC0238x2).f1269a;
                int i6 = RedirectActivity.f194697d;
                redirectActivity4.getClass();
                C0024c0 c0024c0 = new C0024c0();
                c0024c0.setArguments(BundleKt.m27422b(TuplesKt.m150704a("TryAgainActionKey", new C0066g0(function1))));
                FragmentManager supportFragmentManager3 = redirectActivity4.getSupportFragmentManager();
                Intrinsics.m151743i(supportFragmentManager3, "supportFragmentManager");
                C0148o2.m127a(c0024c0, supportFragmentManager3, "NoInternetConnectionBottomSheetFragment");
            } else if (abstractC0238x2 instanceof AbstractC0238x2.h) {
                RedirectActivity redirectActivity5 = this.f677g;
                int i7 = RedirectActivity.f194697d;
                redirectActivity5.getClass();
                C0046e0 c0046e0 = new C0046e0();
                FragmentManager supportFragmentManager4 = redirectActivity5.getSupportFragmentManager();
                Intrinsics.m151743i(supportFragmentManager4, "supportFragmentManager");
                C0148o2.m127a(c0046e0, supportFragmentManager4, "RETRY_WITHOUT_BNPL_BOTTOM_SHEET_FRAGMENT");
            } else {
                boolean z3 = abstractC0238x2 instanceof AbstractC0238x2.b;
            }
        }
        return Unit.f175455a;
    }
}
