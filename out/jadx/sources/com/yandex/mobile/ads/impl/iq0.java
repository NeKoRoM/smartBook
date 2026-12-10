package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.ImageView;
import com.monetization.ads.nativeads.CustomizableMediaView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class iq0 implements InterfaceC22126ne<ms0>, InterfaceC21631fy<ms0> {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final uf0 f153888a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final ps0 f153889b;

    public iq0(@Nullable uf0 uf0Var, @Nullable ps0 ps0Var) {
        this.f153888a = uf0Var;
        this.f153889b = ps0Var;
    }

    /* JADX INFO: renamed from: a */
    private static View m137568a(w82 w82Var) {
        if (w82Var != null) {
            return w82Var.m142356b();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static mf0 m137569a(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (mf0) list.get(0);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    /* JADX INFO: renamed from: a */
    public final void mo137570a() {
        ps0 ps0Var;
        uf0 uf0Var;
        ImageView imageView = (ImageView) m137568a((w82) this.f153888a);
        if (imageView != null && (uf0Var = this.f153888a) != null) {
            uf0Var.m141408a(imageView);
        }
        CustomizableMediaView customizableMediaView = (CustomizableMediaView) m137568a((w82) this.f153889b);
        if (customizableMediaView == null || (ps0Var = this.f153889b) == null) {
            return;
        }
        ps0Var.mo133954a(customizableMediaView);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    /* JADX INFO: renamed from: a */
    public final void mo137571a(@NotNull C22061me<ms0> asset, @NotNull z82 viewConfigurator) {
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(viewConfigurator, "viewConfigurator");
        ms0 ms0VarM138847d = asset.m138847d();
        uf0 uf0Var = this.f153888a;
        if (uf0Var != null) {
            uf0Var.mo136782a(asset, viewConfigurator, m137569a((List) ms0VarM138847d.m138961a()));
        }
        ps0 ps0Var = this.f153889b;
        if (ps0Var != null) {
            ps0Var.mo136782a(asset, viewConfigurator, ms0VarM138847d);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    /* JADX INFO: renamed from: a */
    public final boolean mo137572a(ms0 ms0Var) {
        ms0 mediaValue = ms0Var;
        Intrinsics.m151744j(mediaValue, "mediaValue");
        uf0 uf0Var = this.f153888a;
        mf0 mf0VarM137569a = m137569a((List) mediaValue.m138961a());
        View viewM137568a = m137568a((w82) uf0Var);
        boolean z2 = (viewM137568a == null || mf0VarM137569a == null || uf0Var == null || !uf0Var.mo133955a(viewM137568a, mf0VarM137569a)) ? false : true;
        ps0 ps0Var = this.f153889b;
        View viewM137568a2 = m137568a((w82) ps0Var);
        return z2 || (viewM137568a2 != null && ps0Var != null && ps0Var.mo133955a(viewM137568a2, mediaValue));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21631fy
    /* JADX INFO: renamed from: b */
    public final void mo136485b(ms0 ms0Var) {
        ms0 mediaValue = ms0Var;
        Intrinsics.m151744j(mediaValue, "mediaValue");
        mf0 mf0VarM137569a = m137569a((List) mediaValue.m138961a());
        ImageView imageView = (ImageView) m137568a((w82) this.f153888a);
        if (imageView != null && mf0VarM137569a != null) {
            uf0 uf0Var = this.f153888a;
            if (uf0Var != null) {
                uf0Var.mo133956b(imageView, mf0VarM137569a);
            }
            imageView.setVisibility(0);
        }
        CustomizableMediaView customizableMediaView = (CustomizableMediaView) m137568a((w82) this.f153889b);
        if (customizableMediaView == null) {
            return;
        }
        ps0 ps0Var = this.f153889b;
        if (ps0Var != null) {
            ps0Var.mo136783a(mediaValue);
        }
        customizableMediaView.setVisibility(0);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    /* JADX INFO: renamed from: b */
    public final boolean mo137573b() {
        uf0 uf0Var;
        ps0 ps0Var = this.f153889b;
        return ((ps0Var == null || ps0Var.m142356b() == null) && ((uf0Var = this.f153888a) == null || uf0Var.m142356b() == null)) ? false : true;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    @Nullable
    /* JADX INFO: renamed from: c */
    public final l92 mo137574c() {
        CustomizableMediaView view = (CustomizableMediaView) m137568a((w82) this.f153889b);
        ImageView view2 = (ImageView) m137568a((w82) this.f153888a);
        if (view != null) {
            Intrinsics.m151744j(view, "view");
            return new l92(view.getWidth(), view.getHeight());
        }
        if (view2 == null) {
            return null;
        }
        Intrinsics.m151744j(view2, "view");
        return new l92(view2.getWidth(), view2.getHeight());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    /* JADX INFO: renamed from: c */
    public final void mo137575c(ms0 ms0Var) {
        ms0 mediaValue = ms0Var;
        Intrinsics.m151744j(mediaValue, "mediaValue");
        mf0 mf0VarM137569a = m137569a((List) mediaValue.m138961a());
        ImageView imageView = (ImageView) m137568a((w82) this.f153888a);
        if (imageView != null && mf0VarM137569a != null) {
            uf0 uf0Var = this.f153888a;
            if (uf0Var != null) {
                uf0Var.mo133956b(imageView, mf0VarM137569a);
            }
            imageView.setVisibility(0);
        }
        CustomizableMediaView customizableMediaView = (CustomizableMediaView) m137568a((w82) this.f153889b);
        if (customizableMediaView != null) {
            ps0 ps0Var = this.f153889b;
            if (ps0Var != null) {
                ps0Var.mo133956b(customizableMediaView, mediaValue);
            }
            customizableMediaView.setVisibility(0);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    /* JADX INFO: renamed from: d */
    public final boolean mo137576d() {
        ps0 ps0Var = this.f153889b;
        boolean z2 = ps0Var != null && w92.m142370a(ps0Var.m142356b(), 100);
        uf0 uf0Var = this.f153888a;
        return z2 || (uf0Var != null && w92.m142370a(uf0Var.m142356b(), 100));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    public final void destroy() {
        ps0 ps0Var = this.f153889b;
        if (ps0Var != null) {
            ps0Var.mo137816a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    /* JADX INFO: renamed from: e */
    public final boolean mo137577e() {
        ps0 ps0Var = this.f153889b;
        if (ps0Var != null && ps0Var.m142357c()) {
            return true;
        }
        uf0 uf0Var = this.f153888a;
        return uf0Var != null && uf0Var.m142357c();
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final ps0.EnumC22268a m137578f() {
        ps0.EnumC22268a enumC22268aMo136784d;
        ps0 ps0Var = this.f153889b;
        if (ps0Var != null && (enumC22268aMo136784d = ps0Var.mo136784d()) != null) {
            return enumC22268aMo136784d;
        }
        if (this.f153888a != null) {
            return ps0.EnumC22268a.f156862f;
        }
        return null;
    }
}
