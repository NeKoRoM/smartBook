package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.p346my.target.common.menu.MenuFactory;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.models.VideoData;
import com.p346my.target.nativeads.views.IconAdView;
import com.p346my.target.nativeads.views.MediaAdView;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.y6 */
/* JADX INFO: loaded from: classes9.dex */
public final class C18122y6 implements C17751d.a {

    /* JADX INFO: renamed from: a */
    public final boolean f129597a;

    /* JADX INFO: renamed from: b */
    public final C17895l7 f129598b;

    /* JADX INFO: renamed from: c */
    public final C17843i6 f129599c;

    /* JADX INFO: renamed from: d */
    public final C17727bb f129600d;

    /* JADX INFO: renamed from: e */
    public final C18126ya f129601e;

    /* JADX INFO: renamed from: f */
    public final c f129602f;

    /* JADX INFO: renamed from: g */
    public final C17727bb.a f129603g;

    /* JADX INFO: renamed from: h */
    public final C17894l6 f129604h;

    /* JADX INFO: renamed from: j */
    public boolean f129606j;

    /* JADX INFO: renamed from: k */
    public boolean f129607k;

    /* JADX INFO: renamed from: m */
    public boolean f129609m;

    /* JADX INFO: renamed from: n */
    public C18106x6 f129610n;

    /* JADX INFO: renamed from: o */
    public Parcelable f129611o;

    /* JADX INFO: renamed from: p */
    public C17912m7 f129612p;

    /* JADX INFO: renamed from: q */
    public b f129613q;

    /* JADX INFO: renamed from: i */
    public int f129605i = 0;

    /* JADX INFO: renamed from: l */
    public boolean f129608l = true;

    /* JADX INFO: renamed from: com.my.target.y6$a */
    /* JADX INFO: loaded from: classes2.dex */
    public class a extends C17727bb.a {
        public a() {
        }

        @Override // com.p346my.target.C17727bb.a
        /* JADX INFO: renamed from: a */
        public void mo116421a() {
            C18122y6.this.m118354d();
        }

        @Override // com.p346my.target.C17727bb.a
        /* JADX INFO: renamed from: a */
        public void mo116538a(boolean z2) {
            C18122y6.this.m118357d(z2);
        }
    }

    /* JADX INFO: renamed from: com.my.target.y6$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final C17911m6 f129615a;

        /* JADX INFO: renamed from: b */
        public final c f129616b;

        /* JADX INFO: renamed from: c */
        public C17928n6 f129617c;

        public b(C17911m6 c17911m6, c cVar) {
            this.f129615a = c17911m6;
            this.f129616b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C17928n6 c17928n6M117406a = C17928n6.m117406a(this.f129615a);
            this.f129617c = c17928n6M117406a;
            c17928n6M117406a.m117411a(this.f129616b);
            this.f129617c.m117407a(view.getContext());
        }
    }

    /* JADX INFO: renamed from: com.my.target.y6$c */
    /* JADX INFO: loaded from: classes12.dex */
    public interface c extends C18106x6.b, InterfaceC17828h8.a, InterfaceC18026s7, C17928n6.a, C17954o2.b {
        /* JADX INFO: renamed from: a */
        void mo117544a();

        /* JADX INFO: renamed from: a */
        void mo117545a(Context context);

        /* JADX INFO: renamed from: a */
        void mo117546a(View view);

        /* JADX INFO: renamed from: f */
        void mo117551f();
    }

    public C18122y6(C17843i6 c17843i6, c cVar, C17895l7 c17895l7, MenuFactory menuFactory) {
        this.f129602f = cVar;
        this.f129599c = c17843i6;
        this.f129597a = c17843i6.getNativeAdCards().size() > 0;
        this.f129598b = c17895l7;
        this.f129604h = C17894l6.m117249b(c17843i6.getAdChoices(), menuFactory, cVar);
        C17757d5 videoBanner = c17843i6.getVideoBanner();
        this.f129606j = (videoBanner == null || videoBanner.getMediaData() == null) ? false : true;
        this.f129600d = C17727bb.m116525a(c17843i6.getViewability(), c17843i6.getStatHolder(), videoBanner == null);
        this.f129601e = C18126ya.m118371a(c17843i6.getStatHolder());
        this.f129603g = new a();
    }

    /* JADX INFO: renamed from: a */
    public static C18122y6 m118331a(C17843i6 c17843i6, c cVar, C17895l7 c17895l7, MenuFactory menuFactory) {
        return new C18122y6(c17843i6, cVar, c17895l7, menuFactory);
    }

    /* JADX INFO: renamed from: a */
    public final C17693a m118332a(MediaAdView mediaAdView) {
        int childCount = mediaAdView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = mediaAdView.getChildAt(i3);
            if (childAt instanceof C17693a) {
                return (C17693a) childAt;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public void m118333a() {
        MediaAdView mediaAdViewM117339e;
        this.f129606j = false;
        this.f129605i = 0;
        C18106x6 c18106x6 = this.f129610n;
        if (c18106x6 != null) {
            c18106x6.m118249y();
        }
        C17912m7 c17912m7 = this.f129612p;
        if (c17912m7 == null || (mediaAdViewM117339e = c17912m7.m117339e()) == null) {
            return;
        }
        mediaAdViewM117339e.setBackgroundColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        InterfaceC17777e8 interfaceC17777e8M118342b = m118342b(mediaAdViewM117339e);
        if (interfaceC17777e8M118342b != 0) {
            this.f129611o = interfaceC17777e8M118342b.getState();
            interfaceC17777e8M118342b.dispose();
            ((View) interfaceC17777e8M118342b).setVisibility(8);
        }
        m118338a(mediaAdViewM117339e, this.f129599c.getImage());
        mediaAdViewM117339e.getImageView().setVisibility(0);
        mediaAdViewM117339e.getProgressBarView().setVisibility(8);
        mediaAdViewM117339e.getPlayButtonView().setVisibility(8);
        if (this.f129608l) {
            mediaAdViewM117339e.setOnClickListener(new View.OnClickListener() { // from class: com.my.target.mf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f128558b.m118334a(view);
                }
            });
        }
    }

    @Override // com.p346my.target.C17751d.a
    /* JADX INFO: renamed from: a */
    public void mo116641a(Context context) {
        this.f129602f.mo117545a(context);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m118334a(View view) {
        this.f129602f.onBannerClick(view, 1);
    }

    /* JADX INFO: renamed from: a */
    public void m118335a(View view, List list, int i3, MediaAdView mediaAdView) {
        if (!(view instanceof ViewGroup)) {
            AbstractC17864ja.m117088b("NativeAdViewController: Unable to register view for displaying NativeAd " + view + ", should be instance of ViewGroup");
            return;
        }
        if (this.f129609m) {
            AbstractC17864ja.m117088b("NativeAdViewController: Registering ad was disabled by user");
            view.setVisibility(4);
            return;
        }
        view.setVisibility(0);
        ViewGroup viewGroup = (ViewGroup) view;
        C17912m7 c17912m7M117322a = C17912m7.m117322a(viewGroup, list, mediaAdView, this.f129602f);
        this.f129612p = c17912m7M117322a;
        InterfaceC17828h8 interfaceC17828h8M117340f = c17912m7M117322a.m117340f();
        this.f129608l = this.f129612p.m117343h();
        C17911m6 content = this.f129599c.getContent();
        if (content != null) {
            this.f129613q = new b(content, this.f129602f);
        }
        IconAdView iconAdViewM117338d = this.f129612p.m117338d();
        if (iconAdViewM117338d == null) {
            AbstractC17864ja.m117088b("NativeAdViewController: IconAdView component not found in ad view " + viewGroup.getClass().getName() + ". It will be required in future versions of sdk.");
        } else {
            AbstractC17795f9.m116797c();
        }
        MediaAdView mediaAdViewM117339e = this.f129612p.m117339e();
        if (mediaAdViewM117339e == null) {
            AbstractC17864ja.m117088b("NativeAdViewController: MediaAdView component not found in ad view " + viewGroup.getClass().getName() + ". It will be required in future versions of sdk.");
        } else {
            AbstractC17795f9.m116798d();
        }
        this.f129600d.m116529a(this.f129603g);
        this.f129604h.m117250a(viewGroup, this.f129612p.m117333b(), this, i3);
        if (this.f129597a && interfaceC17828h8M117340f != null) {
            m118336a(interfaceC17828h8M117340f);
        } else if (mediaAdViewM117339e != null) {
            m118355d(mediaAdViewM117339e);
        }
        if (iconAdViewM117338d != null) {
            m118337a(iconAdViewM117338d);
        }
        AbstractC17795f9.m116794b(viewGroup.getContext());
        this.f129600d.m116535b(viewGroup);
        this.f129601e.m118375a(viewGroup);
        this.f129601e.m118376b();
    }

    /* JADX INFO: renamed from: a */
    public final void m118336a(InterfaceC17828h8 interfaceC17828h8) {
        this.f129605i = 2;
        interfaceC17828h8.setPromoCardSliderListener(this.f129602f);
        Parcelable parcelable = this.f129611o;
        if (parcelable != null) {
            interfaceC17828h8.restoreState(parcelable);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m118337a(IconAdView iconAdView) {
        ImageView imageView = iconAdView.getImageView();
        if (imageView instanceof C17995q9) {
            C17995q9 c17995q9 = (C17995q9) imageView;
            ImageData icon = this.f129599c.getIcon();
            if (icon == null) {
                imageView.setImageBitmap(null);
                c17995q9.setPlaceholderDimensions(0, 0);
                return;
            }
            int width = icon.getWidth();
            int height = icon.getHeight();
            if (width <= 0 || height <= 0) {
                width = 100;
                height = 100;
            }
            c17995q9.setPlaceholderDimensions(width, height);
            Bitmap bitmap = icon.getBitmap();
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
            } else {
                C17954o2.m117511a(icon, imageView, new C17954o2.b() { // from class: com.my.target.lf
                    @Override // com.p346my.target.C17954o2.b
                    /* JADX INFO: renamed from: a */
                    public final void mo116472a(boolean z2) {
                        this.f128491a.m118353c(z2);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m118338a(MediaAdView mediaAdView, ImageData imageData) {
        if (imageData == null) {
            mediaAdView.setPlaceHolderDimension(0, 0);
            return;
        }
        int width = imageData.getWidth();
        int height = imageData.getHeight();
        if (!this.f129607k && width > 0 && height > 0) {
            mediaAdView.setPlaceHolderDimension(width, height);
        } else {
            mediaAdView.setPlaceHolderDimension(16, 9);
            this.f129607k = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m118339a(MediaAdView mediaAdView, C18106x6 c18106x6) {
        c18106x6.m118234a((InterfaceC18026s7) this.f129602f);
        C17912m7 c17912m7 = this.f129612p;
        if (c17912m7 == null) {
            return;
        }
        c18106x6.m118233a(mediaAdView, c17912m7.m117337c());
    }

    /* JADX INFO: renamed from: a */
    public final void m118340a(MediaAdView mediaAdView, boolean z2, C18106x6.b bVar) {
        VideoData videoData;
        this.f129605i = 1;
        C17757d5 videoBanner = this.f129599c.getVideoBanner();
        if (videoBanner != null) {
            mediaAdView.setPlaceHolderDimension(videoBanner.getWidth(), videoBanner.getHeight());
            videoData = (VideoData) videoBanner.getMediaData();
        } else {
            videoData = null;
        }
        if (videoData == null) {
            return;
        }
        if (this.f129610n == null) {
            this.f129610n = new C18106x6(this.f129599c, videoBanner, videoData, this.f129598b);
        }
        View.OnClickListener onClickListener = this.f129613q;
        if (onClickListener == null) {
            onClickListener = new View.OnClickListener() { // from class: com.my.target.if
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f128292b.m118351c(view);
                }
            };
        }
        mediaAdView.setOnClickListener(onClickListener);
        this.f129610n.m118235a(bVar);
        this.f129610n.m118240c(z2);
        this.f129610n.m118237a(z2);
        m118339a(mediaAdView, this.f129610n);
    }

    /* JADX INFO: renamed from: a */
    public void m118341a(boolean z2) {
        C18106x6 c18106x6 = this.f129610n;
        if (c18106x6 == null) {
            return;
        }
        if (z2) {
            c18106x6.m118246v();
        } else {
            c18106x6.m118245u();
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC17777e8 m118342b(MediaAdView mediaAdView) {
        if (!this.f129597a) {
            return null;
        }
        for (int i3 = 0; i3 < mediaAdView.getChildCount(); i3++) {
            KeyEvent.Callback childAt = mediaAdView.getChildAt(i3);
            if (childAt instanceof InterfaceC17828h8) {
                return (InterfaceC17777e8) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m118343b(Context context) {
        C17779ea.m116730a(this.f129599c.getStatHolder().m116690b("closedByUser"), context);
        this.f129600d.m116537d();
        this.f129600d.m116529a((C17727bb.a) null);
        this.f129601e.m118377c();
        m118341a(false);
        this.f129609m = true;
        C17912m7 c17912m7 = this.f129612p;
        ViewGroup viewGroupM117342g = c17912m7 != null ? c17912m7.m117342g() : null;
        if (viewGroupM117342g != null) {
            viewGroupM117342g.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m118344b(View view) {
        this.f129602f.onBannerClick(view, 1);
    }

    /* JADX INFO: renamed from: b */
    public final void m118345b(IconAdView iconAdView) {
        iconAdView.setOnClickListener(null);
        ImageView imageView = iconAdView.getImageView();
        imageView.setImageBitmap(null);
        if (imageView instanceof C17995q9) {
            ((C17995q9) imageView).setPlaceholderDimensions(0, 0);
        }
        ImageData icon = this.f129599c.getIcon();
        if (icon != null) {
            C17954o2.m117510a(icon, imageView);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m118346b(MediaAdView mediaAdView, ImageData imageData) {
        C17995q9 c17995q9 = (C17995q9) mediaAdView.getImageView();
        if (imageData == null) {
            c17995q9.setImageBitmap(null);
            return;
        }
        Bitmap bitmap = imageData.getBitmap();
        if (bitmap != null) {
            c17995q9.setImageBitmap(bitmap);
        } else {
            c17995q9.setImageBitmap(null);
            C17954o2.m117511a(imageData, c17995q9, new C17954o2.b() { // from class: com.my.target.kf
                @Override // com.p346my.target.C17954o2.b
                /* JADX INFO: renamed from: a */
                public final void mo116472a(boolean z2) {
                    this.f128421a.m118347b(z2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m118347b(boolean z2) {
        if (z2) {
            this.f129602f.mo117551f();
        }
    }

    /* JADX INFO: renamed from: b */
    public int[] m118348b() {
        InterfaceC17828h8 interfaceC17828h8M118342b;
        C17912m7 c17912m7 = this.f129612p;
        if (c17912m7 == null) {
            return null;
        }
        int i3 = this.f129605i;
        if (i3 == 2) {
            interfaceC17828h8M118342b = c17912m7.m117340f();
        } else if (i3 == 3) {
            MediaAdView mediaAdViewM117339e = c17912m7.m117339e();
            if (mediaAdViewM117339e == null) {
                return null;
            }
            interfaceC17828h8M118342b = m118342b(mediaAdViewM117339e);
        } else {
            interfaceC17828h8M118342b = null;
        }
        if (interfaceC17828h8M118342b == null) {
            return null;
        }
        return interfaceC17828h8M118342b.getVisibleCardNumbers();
    }

    /* JADX INFO: renamed from: c */
    public final C17693a m118349c(MediaAdView mediaAdView) {
        C17693a c17693aM118332a = m118332a(mediaAdView);
        if (c17693aM118332a == null) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
            C17693a c17693a = new C17693a(mediaAdView.getContext());
            mediaAdView.addView(c17693a, layoutParams);
            c17693aM118332a = c17693a;
        }
        c17693aM118332a.m116394a(this.f129599c.getCtcText(), this.f129599c.getCtcIcon());
        c17693aM118332a.setOnClickListener(this.f129613q);
        return c17693aM118332a;
    }

    /* JADX INFO: renamed from: c */
    public void m118350c(Context context) {
        this.f129604h.m116637a(context);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m118351c(View view) {
        this.f129610n.m118239b(view);
    }

    /* JADX INFO: renamed from: c */
    public final void m118352c(MediaAdView mediaAdView, ImageData imageData) {
        m118338a(mediaAdView, imageData);
        if (this.f129605i == 2) {
            return;
        }
        this.f129605i = 3;
        Context context = mediaAdView.getContext();
        InterfaceC17777e8 interfaceC17777e8M118342b = m118342b(mediaAdView);
        if (interfaceC17777e8M118342b == null) {
            interfaceC17777e8M118342b = new C17760d8(context);
            mediaAdView.addView(interfaceC17777e8M118342b.getView(), new ViewGroup.LayoutParams(-1, -1));
        }
        Parcelable parcelable = this.f129611o;
        if (parcelable != null) {
            interfaceC17777e8M118342b.restoreState(parcelable);
        }
        interfaceC17777e8M118342b.getView().setClickable(this.f129608l);
        interfaceC17777e8M118342b.setupCards(this.f129599c.getNativeAdCards());
        interfaceC17777e8M118342b.setPromoCardSliderListener(this.f129602f);
        interfaceC17777e8M118342b.setVisibility(0);
        mediaAdView.setBackgroundColor(0);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m118353c(boolean z2) {
        if (z2) {
            this.f129602f.mo117544a();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m118354d() {
        C17912m7 c17912m7 = this.f129612p;
        ViewGroup viewGroupM117342g = c17912m7 != null ? c17912m7.m117342g() : null;
        if (viewGroupM117342g != null) {
            this.f129602f.mo117546a(viewGroupM117342g);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m118355d(MediaAdView mediaAdView) {
        ImageData image = this.f129599c.getImage();
        if (this.f129597a) {
            m118352c(mediaAdView, image);
            return;
        }
        m118346b(mediaAdView, image);
        C17693a c17693aM118349c = this.f129613q != null ? m118349c(mediaAdView) : null;
        if (this.f129606j) {
            m118340a(mediaAdView, c17693aM118349c != null, this.f129602f);
        } else {
            m118356d(mediaAdView, image);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m118356d(MediaAdView mediaAdView, ImageData imageData) {
        m118338a(mediaAdView, imageData);
        this.f129605i = 0;
        mediaAdView.getImageView().setVisibility(0);
        mediaAdView.getPlayButtonView().setVisibility(8);
        mediaAdView.getProgressBarView().setVisibility(8);
        if (this.f129608l) {
            View.OnClickListener onClickListener = this.f129613q;
            if (onClickListener == null) {
                onClickListener = new View.OnClickListener() { // from class: com.my.target.jf
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f128341b.m118344b(view);
                    }
                };
            }
            mediaAdView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m118357d(boolean z2) {
        C17912m7 c17912m7 = this.f129612p;
        if (c17912m7 == null || c17912m7.m117342g() == null) {
            m118360f();
        } else if (this.f129605i == 1) {
            m118341a(z2);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m118358e() {
        C18106x6 c18106x6 = this.f129610n;
        if (c18106x6 == null) {
            return;
        }
        c18106x6.m118249y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final void m118359e(MediaAdView mediaAdView) {
        ImageData image = this.f129599c.getImage();
        C17995q9 c17995q9 = (C17995q9) mediaAdView.getImageView();
        if (image != null) {
            C17954o2.m117510a(image, c17995q9);
        }
        c17995q9.setImageData(null);
        mediaAdView.getProgressBarView().setVisibility(8);
        mediaAdView.getPlayButtonView().setVisibility(8);
        mediaAdView.setPlaceHolderDimension(0, 0);
        mediaAdView.setOnClickListener(null);
        mediaAdView.setBackgroundColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        InterfaceC17777e8 interfaceC17777e8M118342b = m118342b(mediaAdView);
        if (interfaceC17777e8M118342b != 0) {
            this.f129611o = interfaceC17777e8M118342b.getState();
            interfaceC17777e8M118342b.dispose();
            ((View) interfaceC17777e8M118342b).setVisibility(8);
        }
        C17693a c17693aM118332a = m118332a(mediaAdView);
        if (c17693aM118332a != null) {
            mediaAdView.removeView(c17693aM118332a);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m118360f() {
        this.f129600d.m116537d();
        this.f129600d.m116529a((C17727bb.a) null);
        this.f129601e.m118375a((View) null);
        m118358e();
        C17912m7 c17912m7 = this.f129612p;
        if (c17912m7 == null) {
            return;
        }
        IconAdView iconAdViewM117338d = c17912m7.m117338d();
        if (iconAdViewM117338d != null) {
            m118345b(iconAdViewM117338d);
        }
        MediaAdView mediaAdViewM117339e = this.f129612p.m117339e();
        if (mediaAdViewM117339e != null) {
            m118359e(mediaAdViewM117339e);
        }
        InterfaceC17828h8 interfaceC17828h8M117340f = this.f129612p.m117340f();
        if (interfaceC17828h8M117340f != null) {
            interfaceC17828h8M117340f.setPromoCardSliderListener(null);
            this.f129611o = interfaceC17828h8M117340f.getState();
            interfaceC17828h8M117340f.dispose();
        }
        ViewGroup viewGroupM117342g = this.f129612p.m117342g();
        if (viewGroupM117342g != null) {
            this.f129604h.m117251b(viewGroupM117342g);
            viewGroupM117342g.setVisibility(0);
        }
        this.f129612p.m117328a();
        this.f129612p = null;
        this.f129613q = null;
    }
}
