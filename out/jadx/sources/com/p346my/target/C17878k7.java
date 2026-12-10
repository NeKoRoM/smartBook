package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.p346my.target.common.menu.MenuFactory;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.nativeads.views.IconAdView;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.k7 */
/* JADX INFO: loaded from: classes9.dex */
public class C17878k7 implements C17751d.a {

    /* JADX INFO: renamed from: a */
    public final C17843i6 f128392a;

    /* JADX INFO: renamed from: b */
    public final C17727bb f128393b;

    /* JADX INFO: renamed from: c */
    public final C18126ya f128394c;

    /* JADX INFO: renamed from: d */
    public final b f128395d;

    /* JADX INFO: renamed from: e */
    public final C17727bb.a f128396e = new a();

    /* JADX INFO: renamed from: f */
    public final C17894l6 f128397f;

    /* JADX INFO: renamed from: g */
    public C17912m7 f128398g;

    /* JADX INFO: renamed from: h */
    public boolean f128399h;

    /* JADX INFO: renamed from: com.my.target.k7$a */
    /* JADX INFO: loaded from: classes11.dex */
    public class a extends C17727bb.a {
        public a() {
        }

        @Override // com.p346my.target.C17727bb.a
        /* JADX INFO: renamed from: a */
        public void mo116421a() {
            C17878k7.this.m117133a();
        }
    }

    /* JADX INFO: renamed from: com.my.target.k7$b */
    /* JADX INFO: loaded from: classes11.dex */
    public interface b extends InterfaceC18026s7, C17954o2.b {
        /* JADX INFO: renamed from: a */
        void mo116937a();

        /* JADX INFO: renamed from: a */
        void mo116938a(View view);

        /* JADX INFO: renamed from: b */
        void mo116939b(Context context);
    }

    public C17878k7(C17843i6 c17843i6, b bVar, MenuFactory menuFactory) {
        this.f128395d = bVar;
        this.f128392a = c17843i6;
        this.f128397f = C17894l6.m117249b(c17843i6.getAdChoices(), menuFactory, bVar);
        this.f128393b = C17727bb.m116525a(c17843i6.getViewability(), c17843i6.getStatHolder(), true);
        this.f128394c = C18126ya.m118371a(c17843i6.getStatHolder());
    }

    /* JADX INFO: renamed from: a */
    public static C17878k7 m117130a(C17843i6 c17843i6, b bVar, MenuFactory menuFactory) {
        return new C17878k7(c17843i6, bVar, menuFactory);
    }

    /* JADX INFO: renamed from: a */
    private void m117131a(IconAdView iconAdView) {
        ImageView imageView = iconAdView.getImageView();
        if (imageView instanceof C17995q9) {
            ImageData icon = this.f128392a.getIcon();
            if (icon == null) {
                imageView.setImageBitmap(null);
                ((C17995q9) imageView).setPlaceholderDimensions(0, 0);
                return;
            }
            Bitmap bitmap = icon.getBitmap();
            int width = icon.getWidth();
            int height = icon.getHeight();
            if (width <= 0 || height <= 0) {
                width = 100;
                height = 100;
            }
            ((C17995q9) imageView).setPlaceholderDimensions(width, height);
            if (bitmap == null) {
                C17954o2.m117511a(icon, imageView, new C17954o2.b() { // from class: com.my.target.nc
                    @Override // com.p346my.target.C17954o2.b
                    /* JADX INFO: renamed from: a */
                    public final void mo116472a(boolean z2) {
                        this.f128677a.m117135a(z2);
                    }
                });
            } else {
                imageView.setImageBitmap(bitmap);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m117132b(IconAdView iconAdView) {
        iconAdView.setOnClickListener(null);
        ImageView imageView = iconAdView.getImageView();
        imageView.setImageBitmap(null);
        if (imageView instanceof C17995q9) {
            ((C17995q9) imageView).setPlaceholderDimensions(0, 0);
        }
        ImageData icon = this.f128392a.getIcon();
        if (icon != null) {
            C17954o2.m117510a(icon, imageView);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117133a() {
        C17912m7 c17912m7 = this.f128398g;
        ViewGroup viewGroupM117342g = c17912m7 != null ? c17912m7.m117342g() : null;
        if (viewGroupM117342g != null) {
            this.f128395d.mo116938a(viewGroupM117342g);
        }
    }

    @Override // com.p346my.target.C17751d.a
    /* JADX INFO: renamed from: a */
    public void mo116641a(Context context) {
        this.f128395d.mo116939b(context);
    }

    /* JADX INFO: renamed from: a */
    public void m117134a(View view, List list, int i3) {
        if (this.f128399h) {
            AbstractC17864ja.m117088b("Registering ad was disabled by user");
            view.setVisibility(4);
            return;
        }
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            AbstractC17864ja.m117088b("unable to register view for displaying NativeBannerAd " + view + ", should be instance of ViewGroup");
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        C17912m7 c17912m7M117323a = C17912m7.m117323a(viewGroup, list, this.f128395d);
        this.f128398g = c17912m7M117323a;
        IconAdView iconAdViewM117338d = c17912m7M117323a.m117338d();
        if (iconAdViewM117338d == null) {
            AbstractC17864ja.m117088b("IconAdView component not found in ad view  " + viewGroup + ". It's required");
            return;
        }
        AbstractC17795f9.m116797c();
        m117131a(iconAdViewM117338d);
        this.f128393b.m116529a(this.f128396e);
        this.f128397f.m117250a(viewGroup, this.f128398g.m117333b(), this, i3);
        AbstractC17795f9.m116794b(viewGroup.getContext());
        this.f128393b.m116535b(viewGroup);
        this.f128394c.m118375a(viewGroup);
        this.f128394c.m118376b();
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m117135a(boolean z2) {
        if (z2) {
            this.f128395d.mo116937a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m117136b() {
        this.f128393b.m116537d();
        this.f128393b.m116529a((C17727bb.a) null);
        this.f128394c.m118375a((View) null);
        C17912m7 c17912m7 = this.f128398g;
        if (c17912m7 == null) {
            return;
        }
        IconAdView iconAdViewM117338d = c17912m7.m117338d();
        if (iconAdViewM117338d != null) {
            m117132b(iconAdViewM117338d);
        }
        ViewGroup viewGroupM117342g = this.f128398g.m117342g();
        if (viewGroupM117342g != null) {
            this.f128397f.m117251b(viewGroupM117342g);
            viewGroupM117342g.setVisibility(0);
        }
        this.f128398g.m117328a();
        this.f128398g = null;
    }

    /* JADX INFO: renamed from: b */
    public void m117137b(Context context) {
        C17779ea.m116730a(this.f128392a.getStatHolder().m116690b("closedByUser"), context);
        C17912m7 c17912m7 = this.f128398g;
        ViewGroup viewGroupM117342g = c17912m7 != null ? c17912m7.m117342g() : null;
        this.f128393b.m116537d();
        this.f128393b.m116529a((C17727bb.a) null);
        this.f128394c.m118377c();
        this.f128399h = true;
        if (viewGroupM117342g != null) {
            viewGroupM117342g.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m117138c(Context context) {
        this.f128397f.m116637a(context);
    }
}
