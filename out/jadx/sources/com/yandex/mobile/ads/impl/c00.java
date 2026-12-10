package com.yandex.mobile.ads.impl;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.yandex.div.core.DivConfiguration;
import com.yandex.div.core.view2.Div2View;
import com.yandex.mobile.ads.C21220R;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class c00 implements InterfaceC22509tn {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final k11 f150701a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22140np f150702b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21442cz f150703c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final hj1 f150704d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final j00 f150705e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final p00 f150706f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private Dialog f150707g;

    @JvmOverloads
    public c00(@NotNull k11 nativeAdPrivate, @NotNull InterfaceC22140np contentCloseListener, @NotNull C21442cz divConfigurationProvider, @NotNull hj1 reporter, @NotNull j00 divKitDesignProvider, @NotNull p00 divViewCreator) {
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(divConfigurationProvider, "divConfigurationProvider");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(divKitDesignProvider, "divKitDesignProvider");
        Intrinsics.m151744j(divViewCreator, "divViewCreator");
        this.f150701a = nativeAdPrivate;
        this.f150702b = contentCloseListener;
        this.f150703c = divConfigurationProvider;
        this.f150704d = reporter;
        this.f150705e = divKitDesignProvider;
        this.f150706f = divViewCreator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m134661a(c00 this$0, DialogInterface dialogInterface) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.f150707g = null;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22509tn
    /* JADX INFO: renamed from: a */
    public final void mo134663a() {
        Dialog dialog = this.f150707g;
        if (dialog != null) {
            C22592uy.m141798a(dialog);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22509tn
    /* JADX INFO: renamed from: a */
    public final void mo134664a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        try {
            j00 j00Var = this.f150705e;
            k11 nativeAdPrivate = this.f150701a;
            j00Var.getClass();
            Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
            List<d00> listMo135218c = nativeAdPrivate.mo135218c();
            d00 d00Var = null;
            Object obj = null;
            if (listMo135218c != null) {
                for (Object obj2 : listMo135218c) {
                    if (Intrinsics.m151739e(((d00) obj2).m135177e(), EnumC22216oy.f156526e.m139718a())) {
                        obj = obj2;
                        break;
                    }
                }
                d00Var = (d00) obj;
            }
            if (d00Var == null) {
                this.f150702b.mo135197f();
                return;
            }
            p00 p00Var = this.f150706f;
            DivConfiguration divConfigurationM135164a = this.f150703c.m135164a(context);
            p00Var.getClass();
            Div2View div2ViewM139724a = p00.m139724a(context, divConfigurationM135164a);
            Dialog dialog = new Dialog(context, C21220R.style.MonetizationAdsInternal_FullscreenDialog);
            dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.yandex.mobile.ads.impl.vi2
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    c00.m134661a(this.f159888b, dialogInterface);
                }
            });
            div2ViewM139724a.setActionHandler(new C22454sn(new C22382rn(dialog, this.f150702b)));
            div2ViewM139724a.m121000j0(d00Var.m135174b(), d00Var.m135175c());
            dialog.setContentView(div2ViewM139724a);
            this.f150707g = dialog;
            dialog.show();
        } catch (Throwable th) {
            this.f150704d.reportError("Failed to show DivKit close dialog", th);
        }
    }
}
