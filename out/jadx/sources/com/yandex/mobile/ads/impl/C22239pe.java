package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.monetization.ads.nativeads.CustomizableMediaView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pe */
/* JADX INFO: loaded from: classes3.dex */
public final class C22239pe {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final k21 f156685a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22182oe f156686b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<C22061me<?>> f156687c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22239pe(@NotNull k21 nativeAdWeakViewProvider, @NotNull hf0 imageProvider, @NotNull qs0 mediaViewAdapterCreator, @NotNull c41 nativeMediaContent, @NotNull n31 nativeForcePauseObserver, @NotNull q61 nativeVisualBlock, @NotNull hj1 reporter) {
        this(nativeAdWeakViewProvider, new C22182oe(imageProvider, mediaViewAdapterCreator, nativeMediaContent, nativeForcePauseObserver, reporter), nativeVisualBlock.m139975b());
        Intrinsics.m151744j(nativeAdWeakViewProvider, "nativeAdWeakViewProvider");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(mediaViewAdapterCreator, "mediaViewAdapterCreator");
        Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
        Intrinsics.m151744j(nativeForcePauseObserver, "nativeForcePauseObserver");
        Intrinsics.m151744j(nativeVisualBlock, "nativeVisualBlock");
        Intrinsics.m151744j(reporter, "reporter");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C22239pe(@NotNull k21 nativeAdWeakViewProvider, @NotNull C22182oe assetAdapterCreator, @NotNull List<? extends C22061me<?>> assets) {
        Intrinsics.m151744j(nativeAdWeakViewProvider, "nativeAdWeakViewProvider");
        Intrinsics.m151744j(assetAdapterCreator, "assetAdapterCreator");
        Intrinsics.m151744j(assets, "assets");
        this.f156685a = nativeAdWeakViewProvider;
        this.f156686b = assetAdapterCreator;
        this.f156687c = assets;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final HashMap m139777a() {
        HashMap map = new HashMap();
        C22182oe c22182oe = this.f156686b;
        View viewM137898a = this.f156685a.m137898a("close_button");
        TextView textView = viewM137898a instanceof TextView ? (TextView) viewM137898a : null;
        c22182oe.getClass();
        C22012ln c22012ln = textView != null ? new C22012ln(textView) : null;
        map.put("close_button", c22012ln != null ? new C22276pw(c22012ln) : null);
        C22182oe c22182oe2 = this.f156686b;
        View viewM137898a2 = this.f156685a.m137898a("feedback");
        map.put("feedback", c22182oe2.m139412a(viewM137898a2 instanceof ImageView ? (ImageView) viewM137898a2 : null));
        C22182oe c22182oe3 = this.f156686b;
        ImageView imageViewM137900b = this.f156685a.m137900b();
        View viewM137898a3 = this.f156685a.m137898a(C14170v8.h.f104142I0);
        map.put(C14170v8.h.f104142I0, c22182oe3.m139409a(imageViewM137900b, viewM137898a3 instanceof CustomizableMediaView ? (CustomizableMediaView) viewM137898a3 : null));
        map.put(CampaignEx.JSON_KEY_STAR, this.f156686b.m139411a(this.f156685a.m137898a(CampaignEx.JSON_KEY_STAR)));
        for (C22061me<?> c22061me : this.f156687c) {
            View view = this.f156685a.m137898a(c22061me.m138845b());
            if (view != null && !map.containsKey(c22061me.m138845b())) {
                InterfaceC22126ne<?> interfaceC22126neM139410a = this.f156686b.m139410a(view, c22061me.m138846c());
                if (interfaceC22126neM139410a == null) {
                    this.f156686b.getClass();
                    Intrinsics.m151744j(view, "view");
                    interfaceC22126neM139410a = new C22276pw<>(new C21506dy(view));
                }
                map.put(c22061me.m138845b(), interfaceC22126neM139410a);
            }
        }
        for (Map.Entry entry : this.f156685a.m137899a().entrySet()) {
            String str = (String) entry.getKey();
            View view2 = (View) ((WeakReference) entry.getValue()).get();
            if (view2 != null && !map.containsKey(str)) {
                this.f156686b.getClass();
                Intrinsics.m151744j(view2, "view");
                map.put(str, new C22276pw(new C21506dy(view2)));
            }
        }
        return map;
    }
}
