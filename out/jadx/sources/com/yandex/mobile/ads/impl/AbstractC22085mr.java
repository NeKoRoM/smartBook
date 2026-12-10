package com.yandex.mobile.ads.impl;

import android.R;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import com.monetization.ads.nativeads.CustomizableMediaView;
import java.util.Arrays;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mr */
/* JADX INFO: loaded from: classes10.dex */
@MainThread
@SourceDebugExtension
public abstract class AbstractC22085mr extends FrameLayout {

    /* JADX INFO: renamed from: A */
    private ImageView f155625A;

    /* JADX INFO: renamed from: B */
    private LinearLayout f155626B;

    /* JADX INFO: renamed from: C */
    private CustomizableMediaView f155627C;

    /* JADX INFO: renamed from: D */
    private LinearLayout f155628D;

    /* JADX INFO: renamed from: E */
    @Nullable
    private C21563er f155629E;

    /* JADX INFO: renamed from: F */
    @Nullable
    private b41 f155630F;

    /* JADX INFO: renamed from: G */
    @Nullable
    private v31 f155631G;

    /* JADX INFO: renamed from: H */
    private w01 f155632H;

    /* JADX INFO: renamed from: I */
    @Nullable
    private k11 f155633I;

    /* JADX INFO: renamed from: J */
    @NotNull
    private final b f155634J;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22663vy f155635a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22142nr f155636b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final hj1 f155637c;

    /* JADX INFO: renamed from: d */
    private final int f155638d;

    /* JADX INFO: renamed from: e */
    private final int f155639e;

    /* JADX INFO: renamed from: f */
    private final int f155640f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private InterfaceC22459sr f155641g;

    /* JADX INFO: renamed from: h */
    private TextView f155642h;

    /* JADX INFO: renamed from: i */
    private TextView f155643i;

    /* JADX INFO: renamed from: j */
    private Button f155644j;

    /* JADX INFO: renamed from: k */
    private TextView f155645k;

    /* JADX INFO: renamed from: l */
    private ImageView f155646l;

    /* JADX INFO: renamed from: m */
    @NotNull
    private final ImageView f155647m;

    /* JADX INFO: renamed from: n */
    private dv1 f155648n;

    /* JADX INFO: renamed from: o */
    private TextView f155649o;

    /* JADX INFO: renamed from: p */
    private TextView f155650p;

    /* JADX INFO: renamed from: q */
    private ImageView f155651q;

    /* JADX INFO: renamed from: r */
    private eh1 f155652r;

    /* JADX INFO: renamed from: s */
    private TextView f155653s;

    /* JADX INFO: renamed from: t */
    private ImageView f155654t;

    /* JADX INFO: renamed from: u */
    private ImageView f155655u;

    /* JADX INFO: renamed from: v */
    private LinearLayout f155656v;

    /* JADX INFO: renamed from: w */
    private FrameLayout f155657w;

    /* JADX INFO: renamed from: x */
    private LinearLayout f155658x;

    /* JADX INFO: renamed from: y */
    private LinearLayout f155659y;

    /* JADX INFO: renamed from: z */
    private LinearLayout f155660z;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mr$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f155661a;

        static {
            int[] iArr = new int[y41.EnumC22810a.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                y41.EnumC22810a enumC22810a = y41.EnumC22810a.f161280b;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                y41.EnumC22810a enumC22810a2 = y41.EnumC22810a.f161280b;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f155661a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mr$b */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class b implements InterfaceC21748hr {
        b() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21748hr
        public final void onFinishLoadingImages() {
            k11 k11Var = AbstractC22085mr.this.f155633I;
            if (k11Var != null) {
                k11Var.mo135212a(this);
            }
            w01 w01Var = AbstractC22085mr.this.f155632H;
            if (w01Var == null) {
                Intrinsics.m151734B("nativeAdImagesAnimator");
                w01Var = null;
            }
            w01Var.m142273a();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbstractC22085mr(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3, @NotNull InterfaceC22459sr defaultTemplateAppearance, @NotNull g22 varioqubAdapterProvider, @NotNull InterfaceC22122nc appAdAnalyticsActivator) {
        this(context, attributeSet, i3, defaultTemplateAppearance, varioqubAdapterProvider, appAdAnalyticsActivator, null, null, null, 448, null);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(defaultTemplateAppearance, "defaultTemplateAppearance");
        Intrinsics.m151744j(varioqubAdapterProvider, "varioqubAdapterProvider");
        Intrinsics.m151744j(appAdAnalyticsActivator, "appAdAnalyticsActivator");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbstractC22085mr(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3, @NotNull InterfaceC22459sr defaultTemplateAppearance, @NotNull g22 varioqubAdapterProvider, @NotNull InterfaceC22122nc appAdAnalyticsActivator, @NotNull C22663vy dimensionConverter) {
        this(context, attributeSet, i3, defaultTemplateAppearance, varioqubAdapterProvider, appAdAnalyticsActivator, dimensionConverter, null, null, 384, null);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(defaultTemplateAppearance, "defaultTemplateAppearance");
        Intrinsics.m151744j(varioqubAdapterProvider, "varioqubAdapterProvider");
        Intrinsics.m151744j(appAdAnalyticsActivator, "appAdAnalyticsActivator");
        Intrinsics.m151744j(dimensionConverter, "dimensionConverter");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbstractC22085mr(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3, @NotNull InterfaceC22459sr defaultTemplateAppearance, @NotNull g22 varioqubAdapterProvider, @NotNull InterfaceC22122nc appAdAnalyticsActivator, @NotNull C22663vy dimensionConverter, @NotNull C22142nr coreNativeBannerViewAdapter) {
        this(context, attributeSet, i3, defaultTemplateAppearance, varioqubAdapterProvider, appAdAnalyticsActivator, dimensionConverter, coreNativeBannerViewAdapter, null, 256, null);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(defaultTemplateAppearance, "defaultTemplateAppearance");
        Intrinsics.m151744j(varioqubAdapterProvider, "varioqubAdapterProvider");
        Intrinsics.m151744j(appAdAnalyticsActivator, "appAdAnalyticsActivator");
        Intrinsics.m151744j(dimensionConverter, "dimensionConverter");
        Intrinsics.m151744j(coreNativeBannerViewAdapter, "coreNativeBannerViewAdapter");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbstractC22085mr(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3, @NotNull InterfaceC22459sr defaultTemplateAppearance, @NotNull g22 varioqubAdapterProvider, @NotNull InterfaceC22122nc appAdAnalyticsActivator, @NotNull C22663vy dimensionConverter, @NotNull C22142nr coreNativeBannerViewAdapter, @NotNull hj1 reporter) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(defaultTemplateAppearance, "defaultTemplateAppearance");
        Intrinsics.m151744j(varioqubAdapterProvider, "varioqubAdapterProvider");
        Intrinsics.m151744j(appAdAnalyticsActivator, "appAdAnalyticsActivator");
        Intrinsics.m151744j(dimensionConverter, "dimensionConverter");
        Intrinsics.m151744j(coreNativeBannerViewAdapter, "coreNativeBannerViewAdapter");
        Intrinsics.m151744j(reporter, "reporter");
        this.f155635a = dimensionConverter;
        this.f155636b = coreNativeBannerViewAdapter;
        this.f155637c = reporter;
        Context context2 = getContext();
        Intrinsics.m151743i(context2, "getContext(...)");
        dimensionConverter.getClass();
        this.f155638d = C22663vy.m142267a(context2, 4.0f);
        Context context3 = getContext();
        Intrinsics.m151743i(context3, "getContext(...)");
        this.f155639e = C22663vy.m142267a(context3, 8.0f);
        Context context4 = getContext();
        Intrinsics.m151743i(context4, "getContext(...)");
        this.f155640f = C22663vy.m142267a(context4, 12.0f);
        this.f155641g = defaultTemplateAppearance;
        this.f155647m = m138941c();
        this.f155634J = new b();
        m138940b();
    }

    public /* synthetic */ AbstractC22085mr(Context context, AttributeSet attributeSet, int i3, InterfaceC22459sr interfaceC22459sr, g22 g22Var, InterfaceC22122nc interfaceC22122nc, C22663vy c22663vy, C22142nr c22142nr, hj1 hj1Var, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, i3, interfaceC22459sr, g22Var, interfaceC22122nc, (i4 & 64) != 0 ? new C22663vy() : c22663vy, (i4 & 128) != 0 ? new C22142nr() : c22142nr, (i4 & 256) != 0 ? C22622vb.m141970a(context, g22Var, interfaceC22122nc) : hj1Var);
    }

    /* JADX INFO: renamed from: a */
    private static af0 m138938a(y41 y41Var) {
        y41.EnumC22810a f162170b = y41Var.getSizeConstraintType().getF162170b();
        int i3 = f162170b == null ? -1 : a.f155661a[f162170b.ordinal()];
        if (i3 == 1) {
            return new af0.C21269a(y41Var.getValue());
        }
        if (i3 != 2) {
            return i3 != 3 ? new af0.C21271c(y41Var.getValue()) : new af0.C21271c(y41Var.getValue());
        }
        return new af0.C21270b(y41Var.getValue());
    }

    /* JADX INFO: renamed from: a */
    private final void m138939a() {
        float borderWidth = this.f155641g.getBannerAppearance().getBorderWidth();
        C22663vy c22663vy = this.f155635a;
        Context context = getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        c22663vy.getClass();
        int iM142267a = C22663vy.m142267a(context, borderWidth);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RectShape());
        Paint paint = shapeDrawable.getPaint();
        paint.setColor(this.f155641g.getBannerAppearance().getBackgroundColor());
        paint.setStyle(Paint.Style.FILL);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable();
        shapeDrawable2.setShape(new RectShape());
        Paint paint2 = shapeDrawable2.getPaint();
        paint2.setColor(this.f155641g.getBannerAppearance().getBorderColor());
        paint2.setStrokeWidth(iM142267a * 2.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        setBackground(new LayerDrawable(new Drawable[]{shapeDrawable, shapeDrawable2}));
        setPadding(iM142267a, iM142267a, iM142267a, iM142267a);
        v41 contentPadding = this.f155641g.getBannerAppearance().getContentPadding();
        dv1 dv1Var = null;
        if (contentPadding != null) {
            C22663vy c22663vy2 = this.f155635a;
            Context context2 = getContext();
            Intrinsics.m151743i(context2, "getContext(...)");
            float left = contentPadding.getLeft();
            c22663vy2.getClass();
            int iM142267a2 = C22663vy.m142267a(context2, left);
            C22663vy c22663vy3 = this.f155635a;
            Context context3 = getContext();
            Intrinsics.m151743i(context3, "getContext(...)");
            float f3 = contentPadding.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String();
            c22663vy3.getClass();
            int iM142267a3 = C22663vy.m142267a(context3, f3);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(iM142267a2, this.f155639e, iM142267a3, this.f155638d);
            LinearLayout linearLayout = this.f155658x;
            if (linearLayout == null) {
                Intrinsics.m151734B("topContainer");
                linearLayout = null;
            }
            linearLayout.setLayoutParams(layoutParams);
            LinearLayout linearLayout2 = this.f155658x;
            if (linearLayout2 == null) {
                Intrinsics.m151734B("topContainer");
                linearLayout2 = null;
            }
            linearLayout2.invalidate();
        }
        v41 contentPadding2 = this.f155641g.getBannerAppearance().getContentPadding();
        if (contentPadding2 != null) {
            C22663vy c22663vy4 = this.f155635a;
            Context context4 = getContext();
            Intrinsics.m151743i(context4, "getContext(...)");
            float left2 = contentPadding2.getLeft();
            c22663vy4.getClass();
            int iM142267a4 = C22663vy.m142267a(context4, left2);
            C22663vy c22663vy5 = this.f155635a;
            Context context5 = getContext();
            Intrinsics.m151743i(context5, "getContext(...)");
            float f4 = contentPadding2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String();
            c22663vy5.getClass();
            int iM142267a5 = C22663vy.m142267a(context5, f4);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.leftMargin = iM142267a4;
            layoutParams2.rightMargin = iM142267a5;
            layoutParams2.bottomMargin = this.f155638d;
            LinearLayout linearLayout3 = this.f155659y;
            if (linearLayout3 == null) {
                Intrinsics.m151734B("centerContainer");
                linearLayout3 = null;
            }
            linearLayout3.setLayoutParams(layoutParams2);
            LinearLayout linearLayout4 = this.f155659y;
            if (linearLayout4 == null) {
                Intrinsics.m151734B("centerContainer");
                linearLayout4 = null;
            }
            linearLayout4.invalidate();
        }
        v41 contentPadding3 = this.f155641g.getBannerAppearance().getContentPadding();
        if (contentPadding3 != null) {
            C22663vy c22663vy6 = this.f155635a;
            Context context6 = getContext();
            Intrinsics.m151743i(context6, "getContext(...)");
            float left3 = contentPadding3.getLeft();
            c22663vy6.getClass();
            int iM142267a6 = C22663vy.m142267a(context6, left3);
            C22663vy c22663vy7 = this.f155635a;
            Context context7 = getContext();
            Intrinsics.m151743i(context7, "getContext(...)");
            float f5 = contentPadding3.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String();
            c22663vy7.getClass();
            int iM142267a7 = C22663vy.m142267a(context7, f5);
            TextView warningView = getWarningView();
            int i3 = this.f155638d;
            warningView.setPadding(iM142267a6, i3, iM142267a7, i3);
            getWarningView().invalidate();
        }
        z41 textAppearance = this.f155641g.getCallToActionAppearance().getTextAppearance();
        if (textAppearance != null) {
            getCallToActionView().setTextColor(textAppearance.getTextColor());
        }
        z41 textAppearance2 = this.f155641g.getCallToActionAppearance().getTextAppearance();
        if (textAppearance2 != null) {
            getCallToActionView().setTextSize(textAppearance2.getTextSize());
            Button callToActionView = getCallToActionView();
            z41 textAppearance3 = this.f155641g.getCallToActionAppearance().getTextAppearance();
            callToActionView.setTypeface(Typeface.create(textAppearance3 != null ? textAppearance3.getFontFamilyName() : null, textAppearance2.getFontStyle()));
        }
        C22663vy c22663vy8 = this.f155635a;
        Context context8 = getContext();
        Intrinsics.m151743i(context8, "getContext(...)");
        c22663vy8.getClass();
        float fM142267a = C22663vy.m142267a(context8, 5.0f);
        float[] fArr = new float[8];
        Arrays.fill(fArr, fM142267a);
        RoundRectShape roundRectShape = new RoundRectShape(fArr, null, fArr);
        ShapeDrawable shapeDrawable3 = new ShapeDrawable(roundRectShape);
        shapeDrawable3.getPaint().setColor(this.f155641g.getCallToActionAppearance().getPressedColor());
        ShapeDrawable shapeDrawable4 = new ShapeDrawable(roundRectShape);
        shapeDrawable4.getPaint().setColor(this.f155641g.getCallToActionAppearance().getNormalColor());
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, shapeDrawable3);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, shapeDrawable3);
        stateListDrawable.addState(new int[0], shapeDrawable4);
        C22663vy c22663vy9 = this.f155635a;
        Context context9 = getContext();
        Intrinsics.m151743i(context9, "getContext(...)");
        float borderWidth2 = this.f155641g.getCallToActionAppearance().getBorderWidth();
        c22663vy9.getClass();
        int iM142267a8 = C22663vy.m142267a(context9, borderWidth2);
        ShapeDrawable shapeDrawable5 = new ShapeDrawable();
        shapeDrawable5.setShape(roundRectShape);
        Paint paint3 = shapeDrawable5.getPaint();
        paint3.setColor(this.f155641g.getCallToActionAppearance().getBorderColor());
        paint3.setStrokeWidth(iM142267a8);
        paint3.setStyle(style);
        getCallToActionView().setBackground(new LayerDrawable(new Drawable[]{stateListDrawable, shapeDrawable5}));
        eh1 eh1Var = this.f155652r;
        if (eh1Var == null) {
            Intrinsics.m151734B("_ratingView");
            eh1Var = null;
        }
        Drawable progressDrawable = eh1Var.getProgressDrawable();
        Intrinsics.m151742h(progressDrawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
        Drawable drawable = layerDrawable.getDrawable(2);
        int progressStarColor = this.f155641g.getRatingAppearance().getProgressStarColor();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        drawable.setColorFilter(progressStarColor, mode);
        layerDrawable.getDrawable(1).setColorFilter(this.f155641g.getRatingAppearance().getBackgroundStarColor(), mode);
        layerDrawable.getDrawable(0).setColorFilter(this.f155641g.getRatingAppearance().getBackgroundStarColor(), mode);
        getAgeView().setTypeface(Typeface.create(this.f155641g.getAgeAppearance().getFontFamilyName(), this.f155641g.getAgeAppearance().getFontStyle()));
        getAgeView().setTextColor(this.f155641g.getAgeAppearance().getTextColor());
        getAgeView().setTextSize(2, this.f155641g.getAgeAppearance().getTextSize());
        getBodyView().setTypeface(Typeface.create(this.f155641g.getBodyAppearance().getFontFamilyName(), this.f155641g.getBodyAppearance().getFontStyle()));
        getBodyView().setTextColor(this.f155641g.getBodyAppearance().getTextColor());
        getBodyView().setTextSize(2, this.f155641g.getBodyAppearance().getTextSize());
        getDomainView().setTypeface(Typeface.create(this.f155641g.getDomainAppearance().getFontFamilyName(), this.f155641g.getDomainAppearance().getFontStyle()));
        getDomainView().setTextColor(this.f155641g.getDomainAppearance().getTextColor());
        getDomainView().setTextSize(2, this.f155641g.getDomainAppearance().getTextSize());
        getReviewCountView().setTypeface(Typeface.create(this.f155641g.getReviewCountAppearance().getFontFamilyName(), this.f155641g.getReviewCountAppearance().getFontStyle()));
        getReviewCountView().setTextColor(this.f155641g.getReviewCountAppearance().getTextColor());
        getReviewCountView().setTextSize(2, this.f155641g.getReviewCountAppearance().getTextSize());
        dv1 dv1Var2 = this.f155648n;
        if (dv1Var2 == null) {
            Intrinsics.m151734B("_sponsoredView");
            dv1Var2 = null;
        }
        dv1Var2.setTypeface(Typeface.create(this.f155641g.getSponsoredAppearance().getFontFamilyName(), this.f155641g.getSponsoredAppearance().getFontStyle()));
        dv1 dv1Var3 = this.f155648n;
        if (dv1Var3 == null) {
            Intrinsics.m151734B("_sponsoredView");
            dv1Var3 = null;
        }
        dv1Var3.setTextColor(this.f155641g.getSponsoredAppearance().getTextColor());
        dv1 dv1Var4 = this.f155648n;
        if (dv1Var4 == null) {
            Intrinsics.m151734B("_sponsoredView");
        } else {
            dv1Var = dv1Var4;
        }
        dv1Var.setTextSize(2, this.f155641g.getSponsoredAppearance().getTextSize());
        getTitleView().setTypeface(Typeface.create(this.f155641g.getTitleAppearance().getFontFamilyName(), this.f155641g.getTitleAppearance().getFontStyle()));
        getTitleView().setTextColor(this.f155641g.getTitleAppearance().getTextColor());
        getTitleView().setTextSize(2, this.f155641g.getTitleAppearance().getTextSize());
        getWarningView().setTypeface(Typeface.create(this.f155641g.getWarningAppearance().getFontFamilyName(), this.f155641g.getWarningAppearance().getFontStyle()));
        getWarningView().setTextColor(this.f155641g.getWarningAppearance().getTextColor());
        getWarningView().setTextSize(2, this.f155641g.getWarningAppearance().getTextSize());
        invalidate();
        requestLayout();
    }

    /* JADX INFO: renamed from: b */
    private final void m138940b() {
        ImageView imageView;
        this.f155655u = m138941c();
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.f155658x = linearLayout2;
        linearLayout2.setOrientation(0);
        LinearLayout linearLayout3 = this.f155658x;
        if (linearLayout3 == null) {
            Intrinsics.m151734B("topContainer");
            linearLayout3 = null;
        }
        linearLayout3.setGravity(17);
        LinearLayout linearLayout4 = this.f155658x;
        if (linearLayout4 == null) {
            Intrinsics.m151734B("topContainer");
            linearLayout4 = null;
        }
        linearLayout4.setWeightSum(4.0f);
        View view = new View(getContext());
        view.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
        LinearLayout linearLayout5 = new LinearLayout(getContext());
        linearLayout5.setGravity(17);
        linearLayout5.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 2.0f));
        Context context = getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        dv1 dv1Var = new dv1(context);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        dv1Var.setEllipsize(truncateAt);
        dv1Var.setMaxLines(1);
        dv1Var.setGravity(17);
        C22663vy c22663vy = this.f155635a;
        Context context2 = getContext();
        Intrinsics.m151743i(context2, "getContext(...)");
        c22663vy.getClass();
        dv1Var.setPadding(0, 0, 0, C22663vy.m142267a(context2, 4.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        dv1Var.setLayoutParams(layoutParams);
        this.f155648n = dv1Var;
        linearLayout5.addView(dv1Var);
        LinearLayout linearLayout6 = new LinearLayout(getContext());
        linearLayout6.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView = new TextView(getContext());
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setGravity(8388611);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.rightMargin = this.f155638d;
        textView.setLayoutParams(layoutParams2);
        this.f155642h = textView;
        linearLayout6.addView(getAgeView());
        LinearLayout linearLayout7 = this.f155658x;
        if (linearLayout7 == null) {
            Intrinsics.m151734B("topContainer");
            linearLayout7 = null;
        }
        linearLayout7.addView(linearLayout6);
        ViewGroup viewGroup = this.f155658x;
        ViewGroup viewGroup2 = viewGroup;
        if (viewGroup == null) {
            Intrinsics.m151734B("topContainer");
            viewGroup2 = null;
        }
        viewGroup2.addView(linearLayout5);
        LinearLayout linearLayout8 = this.f155658x;
        if (linearLayout8 == null) {
            Intrinsics.m151734B("topContainer");
            linearLayout8 = null;
        }
        linearLayout8.addView(view);
        LinearLayout linearLayout9 = this.f155658x;
        if (linearLayout9 == null) {
            Intrinsics.m151734B("topContainer");
            linearLayout9 = null;
        }
        LinearLayout linearLayout10 = new LinearLayout(getContext());
        this.f155659y = linearLayout10;
        linearLayout10.setOrientation(0);
        LinearLayout linearLayout11 = this.f155659y;
        if (linearLayout11 == null) {
            Intrinsics.m151734B("centerContainer");
            linearLayout11 = null;
        }
        linearLayout11.setBaselineAligned(false);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = this.f155638d;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(layoutParams3);
        this.f155651q = m138941c();
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setAdjustViewBounds(true);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        imageView2.setScaleType(scaleType);
        this.f155654t = imageView2;
        frameLayout.addView(getIconView());
        frameLayout.addView(this.f155647m);
        frameLayout.addView(getFaviconView());
        LinearLayout linearLayout12 = new LinearLayout(getContext());
        linearLayout12.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout12.setOrientation(1);
        TextView textView2 = new TextView(getContext());
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(2);
        textView2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.f155649o = textView2;
        TextView textView3 = new TextView(getContext());
        textView3.setEllipsize(truncateAt);
        textView3.setMaxLines(3);
        textView3.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.f155643i = textView3;
        TextView textView4 = new TextView(getContext());
        textView4.setEllipsize(truncateAt);
        textView4.setMaxLines(1);
        textView4.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.f155645k = textView4;
        linearLayout12.addView(getTitleView());
        linearLayout12.addView(getBodyView());
        linearLayout12.addView(getDomainView());
        LinearLayout linearLayout13 = new LinearLayout(getContext());
        this.f155660z = linearLayout13;
        linearLayout13.setOrientation(0);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = this.f155639e;
        LinearLayout linearLayout14 = this.f155660z;
        if (linearLayout14 == null) {
            Intrinsics.m151734B("callToActionContainer");
            linearLayout14 = null;
        }
        linearLayout14.setLayoutParams(layoutParams4);
        LinearLayout linearLayout15 = new LinearLayout(getContext());
        linearLayout15.setOrientation(1);
        linearLayout15.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        Context context3 = getContext();
        Intrinsics.m151743i(context3, "getContext(...)");
        eh1 eh1Var = new eh1(context3, null, R.attr.ratingBarStyleSmall);
        eh1Var.setNumStars(5);
        eh1Var.setStepSize(0.5f);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.rightMargin = this.f155639e;
        eh1Var.setLayoutParams(layoutParams5);
        this.f155652r = eh1Var;
        TextView textView5 = new TextView(getContext());
        textView5.setEllipsize(truncateAt);
        textView5.setMaxLines(1);
        textView5.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.f155653s = textView5;
        eh1 eh1Var2 = this.f155652r;
        if (eh1Var2 == null) {
            Intrinsics.m151734B("_ratingView");
            eh1Var2 = null;
        }
        linearLayout15.addView(eh1Var2);
        linearLayout15.addView(getReviewCountView());
        LinearLayout linearLayout16 = new LinearLayout(getContext());
        linearLayout16.setOrientation(0);
        linearLayout16.setGravity(5);
        linearLayout16.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        Button button = new Button(getContext(), null, R.attr.borderlessButtonStyle);
        button.setEllipsize(truncateAt);
        button.setMaxLines(1);
        button.setTransformationMethod(null);
        C22663vy c22663vy2 = this.f155635a;
        Context context4 = getContext();
        Intrinsics.m151743i(context4, "getContext(...)");
        c22663vy2.getClass();
        int iM142267a = C22663vy.m142267a(context4, 26.0f);
        button.setMinimumHeight(iM142267a);
        button.setMinHeight(iM142267a);
        button.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f155644j = button;
        linearLayout16.addView(getCallToActionView());
        LinearLayout linearLayout17 = this.f155660z;
        if (linearLayout17 == null) {
            Intrinsics.m151734B("callToActionContainer");
            linearLayout17 = null;
        }
        linearLayout17.addView(linearLayout15);
        LinearLayout linearLayout18 = this.f155660z;
        if (linearLayout18 == null) {
            Intrinsics.m151734B("callToActionContainer");
            linearLayout18 = null;
        }
        linearLayout18.addView(linearLayout16);
        LinearLayout linearLayout19 = this.f155660z;
        if (linearLayout19 == null) {
            Intrinsics.m151734B("callToActionContainer");
            linearLayout19 = null;
        }
        linearLayout12.addView(linearLayout19);
        LinearLayout linearLayout20 = this.f155659y;
        if (linearLayout20 == null) {
            Intrinsics.m151734B("centerContainer");
            linearLayout20 = null;
        }
        linearLayout20.addView(frameLayout);
        LinearLayout linearLayout21 = this.f155659y;
        if (linearLayout21 == null) {
            Intrinsics.m151734B("centerContainer");
            linearLayout21 = null;
        }
        linearLayout21.addView(linearLayout12);
        LinearLayout linearLayout22 = this.f155659y;
        if (linearLayout22 == null) {
            Intrinsics.m151734B("centerContainer");
            linearLayout22 = null;
        }
        LinearLayout linearLayout23 = new LinearLayout(getContext());
        linearLayout23.setOrientation(0);
        linearLayout23.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f155626B = linearLayout23;
        ImageView imageView3 = new ImageView(getContext());
        imageView3.setAdjustViewBounds(true);
        imageView3.setScaleType(scaleType);
        imageView3.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.f155625A = imageView3;
        LinearLayout linearLayout24 = this.f155626B;
        if (linearLayout24 == null) {
            Intrinsics.m151734B("largeImageContainer");
            linearLayout24 = null;
        }
        ImageView imageView4 = this.f155625A;
        if (imageView4 == null) {
            Intrinsics.m151734B("largeImageView");
            imageView4 = null;
        }
        linearLayout24.addView(imageView4);
        LinearLayout linearLayout25 = this.f155626B;
        if (linearLayout25 == null) {
            Intrinsics.m151734B("largeImageContainer");
            linearLayout25 = null;
        }
        LinearLayout linearLayout26 = new LinearLayout(getContext());
        linearLayout26.setOrientation(0);
        linearLayout26.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f155628D = linearLayout26;
        Context context5 = getContext();
        Intrinsics.m151743i(context5, "getContext(...)");
        CustomizableMediaView customizableMediaView = new CustomizableMediaView(context5);
        customizableMediaView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.f155627C = customizableMediaView;
        LinearLayout linearLayout27 = this.f155628D;
        if (linearLayout27 == null) {
            Intrinsics.m151734B("mediaContainer");
            linearLayout27 = null;
        }
        linearLayout27.addView(getMediaView());
        LinearLayout linearLayout28 = this.f155628D;
        if (linearLayout28 == null) {
            Intrinsics.m151734B("mediaContainer");
            linearLayout28 = null;
        }
        TextView textView6 = new TextView(getContext());
        textView6.setEllipsize(truncateAt);
        this.f155650p = textView6;
        TextView warningView = getWarningView();
        linearLayout.addView(linearLayout9);
        linearLayout.addView(linearLayout22);
        linearLayout.addView(linearLayout25);
        linearLayout.addView(linearLayout28);
        linearLayout.addView(warningView);
        this.f155656v = linearLayout;
        v41 contentPadding = this.f155641g.getBannerAppearance().getContentPadding();
        if (contentPadding != null) {
            C22663vy c22663vy3 = this.f155635a;
            Context context6 = getContext();
            Intrinsics.m151743i(context6, "getContext(...)");
            float f3 = contentPadding.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String();
            c22663vy3.getClass();
            int iM142267a2 = C22663vy.m142267a(context6, f3) - this.f155639e;
            Context context7 = getContext();
            Intrinsics.m151743i(context7, "getContext(...)");
            h70 h70Var = new h70(context7);
            Context context8 = getContext();
            Intrinsics.m151743i(context8, "getContext(...)");
            this.f155657w = new a70(context8).m133852a();
            this.f155646l = h70Var.m136909a(iM142267a2, this.f155638d);
            FrameLayout frameLayout2 = this.f155657w;
            if (frameLayout2 == null) {
                Intrinsics.m151734B("feedbackContainer");
                frameLayout2 = null;
            }
            frameLayout2.addView(getFeedbackView());
            FrameLayout frameLayout3 = this.f155657w;
            if (frameLayout3 == null) {
                Intrinsics.m151734B("feedbackContainer");
                frameLayout3 = null;
            }
            frameLayout3.setVisibility(8);
        }
        ImageView imageView5 = this.f155655u;
        if (imageView5 == null) {
            Intrinsics.m151734B("adFoxView");
            imageView5 = null;
        }
        addView(imageView5, new ViewGroup.LayoutParams(-1, -2));
        LinearLayout linearLayout29 = this.f155656v;
        if (linearLayout29 == null) {
            Intrinsics.m151734B("mainContainer");
            linearLayout29 = null;
        }
        addView(linearLayout29, new ViewGroup.LayoutParams(-1, -1));
        FrameLayout frameLayout4 = this.f155657w;
        if (frameLayout4 == null) {
            Intrinsics.m151734B("feedbackContainer");
            frameLayout4 = null;
        }
        addView(frameLayout4);
        hideContent();
        ImageView faviconView = getFaviconView();
        ImageView iconView = getIconView();
        ImageView imageView6 = this.f155647m;
        ImageView imageView7 = this.f155625A;
        if (imageView7 == null) {
            Intrinsics.m151734B("largeImageView");
            imageView7 = null;
        }
        ImageView imageView8 = this.f155655u;
        if (imageView8 == null) {
            Intrinsics.m151734B("adFoxView");
            imageView = null;
        } else {
            imageView = imageView8;
        }
        this.f155632H = new w01(faviconView, iconView, imageView6, imageView7, imageView);
        m138939a();
    }

    /* JADX INFO: renamed from: c */
    private final ImageView m138941c() {
        ImageView imageView = new ImageView(getContext());
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return imageView;
    }

    public final void applyAppearance(@NotNull InterfaceC22459sr templateAppearance) {
        Intrinsics.m151744j(templateAppearance, "templateAppearance");
        if (Intrinsics.m151739e(templateAppearance, this.f155641g)) {
            return;
        }
        this.f155641g = templateAppearance;
        m138939a();
    }

    @NotNull
    public final TextView getAgeView() {
        TextView textView = this.f155642h;
        if (textView != null) {
            return textView;
        }
        Intrinsics.m151734B("ageView");
        return null;
    }

    @NotNull
    public final TextView getBodyView() {
        TextView textView = this.f155643i;
        if (textView != null) {
            return textView;
        }
        Intrinsics.m151734B("bodyView");
        return null;
    }

    @NotNull
    public final Button getCallToActionView() {
        Button button = this.f155644j;
        if (button != null) {
            return button;
        }
        Intrinsics.m151734B("callToActionView");
        return null;
    }

    @NotNull
    public final TextView getDomainView() {
        TextView textView = this.f155645k;
        if (textView != null) {
            return textView;
        }
        Intrinsics.m151734B("domainView");
        return null;
    }

    @NotNull
    public final ImageView getFaviconView() {
        ImageView imageView = this.f155654t;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.m151734B("faviconView");
        return null;
    }

    @NotNull
    public final ImageView getFeedbackView() {
        ImageView imageView = this.f155646l;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.m151734B("feedbackView");
        return null;
    }

    @NotNull
    public final ImageView getIconView() {
        ImageView imageView = this.f155651q;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.m151734B("iconView");
        return null;
    }

    @NotNull
    public final ImageView getImageView() {
        C21563er c21563er;
        C21685gr image;
        ImageView imageView = this.f155647m;
        if (this.f155631G == null || (c21563er = this.f155629E) == null || (image = c21563er.m135895h()) == null) {
            return imageView;
        }
        Intrinsics.m151744j(image, "image");
        if (Intrinsics.m151739e("fill", image.m136791c())) {
            ImageView imageView2 = this.f155655u;
            if (imageView2 != null) {
                return imageView2;
            }
            Intrinsics.m151734B("adFoxView");
        } else {
            if (!v31.m141869a(image)) {
                return imageView;
            }
            ImageView imageView3 = this.f155625A;
            if (imageView3 != null) {
                return imageView3;
            }
            Intrinsics.m151734B("largeImageView");
        }
        return null;
    }

    @NotNull
    public final CustomizableMediaView getMediaView() {
        CustomizableMediaView customizableMediaView = this.f155627C;
        if (customizableMediaView != null) {
            return customizableMediaView;
        }
        Intrinsics.m151734B("mediaView");
        return null;
    }

    @NotNull
    public final View getRatingView() {
        eh1 eh1Var = this.f155652r;
        if (eh1Var != null) {
            return eh1Var;
        }
        Intrinsics.m151734B("_ratingView");
        return null;
    }

    @NotNull
    public final TextView getReviewCountView() {
        TextView textView = this.f155653s;
        if (textView != null) {
            return textView;
        }
        Intrinsics.m151734B("reviewCountView");
        return null;
    }

    @NotNull
    public final TextView getSponsoredView() {
        dv1 dv1Var = this.f155648n;
        if (dv1Var != null) {
            return dv1Var;
        }
        Intrinsics.m151734B("_sponsoredView");
        return null;
    }

    @NotNull
    public final TextView getTitleView() {
        TextView textView = this.f155649o;
        if (textView != null) {
            return textView;
        }
        Intrinsics.m151734B("titleView");
        return null;
    }

    @NotNull
    public final TextView getWarningView() {
        TextView textView = this.f155650p;
        if (textView != null) {
            return textView;
        }
        Intrinsics.m151734B("warningView");
        return null;
    }

    @VisibleForTesting
    public final void hideContent() {
        ImageView imageView = this.f155655u;
        LinearLayout linearLayout = null;
        if (imageView == null) {
            Intrinsics.m151734B("adFoxView");
            imageView = null;
        }
        imageView.setVisibility(8);
        LinearLayout linearLayout2 = this.f155656v;
        if (linearLayout2 == null) {
            Intrinsics.m151734B("mainContainer");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k11 k11Var = this.f155633I;
        if (k11Var != null) {
            k11Var.mo135217b(this.f155634J);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        k11 k11Var = this.f155633I;
        if (k11Var != null) {
            k11Var.mo135212a(this.f155634J);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected final void onMeasure(int i3, int i4) {
        LinearLayout linearLayout;
        C21685gr image;
        int iD;
        int iD2;
        b41 b41Var;
        C21563er c21563er;
        C21685gr c21685grM135895h;
        C21563er c21563er2;
        C21685gr c21685grM135894g;
        C21563er c21563er3;
        C21685gr c21685grM135892e;
        int size = View.MeasureSpec.getSize(i3);
        float borderWidth = this.f155641g.getBannerAppearance().getBorderWidth();
        C22663vy c22663vy = this.f155635a;
        Context context = getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        c22663vy.getClass();
        int iM142267a = size - (C22663vy.m142267a(context, borderWidth) * 2);
        if (iM142267a < 0) {
            iM142267a = 0;
        }
        v31 v31Var = this.f155631G;
        if (v31Var != null) {
            v41 contentPadding = this.f155641g.getBannerAppearance().getContentPadding();
            if (contentPadding != null) {
                Context context2 = getContext();
                C22663vy c22663vy2 = this.f155635a;
                Intrinsics.m151741g(context2);
                float left = contentPadding.getLeft();
                c22663vy2.getClass();
                int iM142267a2 = C22663vy.m142267a(context2, left);
                C22663vy c22663vy3 = this.f155635a;
                float f3 = contentPadding.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String();
                c22663vy3.getClass();
                Intrinsics.m151744j(context2, "context");
                int iD3 = MathKt.m151831d(TypedValue.applyDimension(1, f3, context2.getResources().getDisplayMetrics()));
                v41 imageMargins = this.f155641g.getBannerAppearance().getImageMargins();
                if (imageMargins != null) {
                    if (v31Var.m141870a() || v31Var.m141871b() || v31Var.m141874e()) {
                        int iD4 = MathKt.m151831d((iM142267a - iM142267a2) - iD3);
                        float left2 = imageMargins.getLeft();
                        C22663vy c22663vy4 = this.f155635a;
                        Context context3 = getContext();
                        Intrinsics.m151743i(context3, "getContext(...)");
                        c22663vy4.getClass();
                        int iM142267a3 = C22663vy.m142267a(context3, left2);
                        this.f155635a.getClass();
                        Intrinsics.m151744j(context2, "context");
                        int iD5 = MathKt.m151831d(TypedValue.applyDimension(1, iM142267a2, context2.getResources().getDisplayMetrics())) + iM142267a3;
                        float f4 = imageMargins.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String();
                        C22663vy c22663vy5 = this.f155635a;
                        Context context4 = getContext();
                        Intrinsics.m151743i(context4, "getContext(...)");
                        c22663vy5.getClass();
                        int iM142267a4 = C22663vy.m142267a(context4, f4);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
                        if (v31Var.m141870a() && (c21563er3 = this.f155629E) != null && (c21685grM135892e = c21563er3.m135892e()) != null) {
                            int iM136792d = c21685grM135892e.m136792d();
                            int iM136790b = c21685grM135892e.m136790b();
                            y41 widthConstraint = this.f155641g.getFaviconAppearance().getWidthConstraint();
                            if (widthConstraint != null) {
                                af0 af0VarM138938a = m138938a(widthConstraint);
                                Context context5 = getContext();
                                Intrinsics.m151743i(context5, "getContext(...)");
                                af0.C21272d c21272dMo133937a = af0VarM138938a.mo133937a(context5, iD4, iM136792d, iM136790b);
                                C22663vy c22663vy6 = this.f155635a;
                                Context context6 = getContext();
                                Intrinsics.m151743i(context6, "getContext(...)");
                                c22663vy6.getClass();
                                int iM142267a5 = C22663vy.m142267a(context6, 5.0f);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(c21272dMo133937a.m133939b(), c21272dMo133937a.m133938a());
                                layoutParams2.leftMargin = iD5;
                                layoutParams2.rightMargin = iM142267a5;
                                layoutParams = layoutParams2;
                            }
                        }
                        getFaviconView().setLayoutParams(layoutParams);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(0, 0);
                        if (v31Var.m141871b() && (c21563er2 = this.f155629E) != null && (c21685grM135894g = c21563er2.m135894g()) != null) {
                            layoutParams3 = new FrameLayout.LayoutParams(0, 0);
                            y41 widthConstraint2 = this.f155641g.getImageAppearance().getWidthConstraint();
                            if (widthConstraint2 != null) {
                                int iM136792d2 = c21685grM135894g.m136792d();
                                int iM136790b2 = c21685grM135894g.m136790b();
                                af0 af0VarM138938a2 = m138938a(widthConstraint2);
                                Context context7 = getContext();
                                Intrinsics.m151743i(context7, "getContext(...)");
                                af0.C21272d c21272dMo133937a2 = af0VarM138938a2.mo133937a(context7, iD4, iM136792d2, iM136790b2);
                                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(c21272dMo133937a2.m133939b(), c21272dMo133937a2.m133938a());
                                layoutParams4.leftMargin = iD5;
                                layoutParams4.rightMargin = iM142267a4;
                                layoutParams3 = layoutParams4;
                            }
                        }
                        getIconView().setLayoutParams(layoutParams3);
                        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(0, 0);
                        if (v31Var.m141874e() && (c21563er = this.f155629E) != null && (c21685grM135895h = c21563er.m135895h()) != null) {
                            layoutParams5 = new FrameLayout.LayoutParams(0, 0);
                            y41 widthConstraint3 = this.f155641g.getImageAppearance().getWidthConstraint();
                            if (widthConstraint3 != null) {
                                int iM136792d3 = c21685grM135895h.m136792d();
                                int iM136790b3 = c21685grM135895h.m136790b();
                                af0 af0VarM138938a3 = m138938a(widthConstraint3);
                                Context context8 = getContext();
                                Intrinsics.m151743i(context8, "getContext(...)");
                                af0.C21272d c21272dMo133937a3 = af0VarM138938a3.mo133937a(context8, iD4, iM136792d3, iM136790b3);
                                layoutParams5 = new FrameLayout.LayoutParams(c21272dMo133937a3.m133939b(), c21272dMo133937a3.m133938a());
                                layoutParams5.leftMargin = iD5;
                                layoutParams5.rightMargin = iM142267a4;
                            }
                        }
                        this.f155647m.setLayoutParams(layoutParams5);
                        LinearLayout linearLayout2 = this.f155659y;
                        if (linearLayout2 == null) {
                            Intrinsics.m151734B("centerContainer");
                            linearLayout2 = null;
                        }
                        ViewGroup.LayoutParams layoutParams6 = linearLayout2.getLayoutParams();
                        Intrinsics.m151742h(layoutParams6, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams6;
                        layoutParams7.leftMargin = 0;
                        LinearLayout linearLayout3 = this.f155659y;
                        if (linearLayout3 == null) {
                            Intrinsics.m151734B("centerContainer");
                            linearLayout3 = null;
                        }
                        linearLayout3.setLayoutParams(layoutParams7);
                    } else {
                        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(0, 0);
                        getFaviconView().setLayoutParams(layoutParams8);
                        getIconView().setLayoutParams(layoutParams8);
                        this.f155647m.setLayoutParams(layoutParams8);
                        LinearLayout linearLayout4 = this.f155659y;
                        if (linearLayout4 == null) {
                            Intrinsics.m151734B("centerContainer");
                            linearLayout4 = null;
                        }
                        ViewGroup.LayoutParams layoutParams9 = linearLayout4.getLayoutParams();
                        Intrinsics.m151742h(layoutParams9, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        LinearLayout.LayoutParams layoutParams10 = (LinearLayout.LayoutParams) layoutParams9;
                        layoutParams10.leftMargin = iM142267a2;
                        LinearLayout linearLayout5 = this.f155659y;
                        if (linearLayout5 == null) {
                            Intrinsics.m151734B("centerContainer");
                            linearLayout5 = null;
                        }
                        linearLayout5.setLayoutParams(layoutParams10);
                    }
                }
            }
            LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(0, 0);
            if (v31Var.m141872c()) {
                layoutParams11 = new LinearLayout.LayoutParams(0, 0);
                C21563er c21563er4 = this.f155629E;
                if (c21563er4 != null && (image = c21563er4.m135895h()) != null) {
                    int iM136792d4 = image.m136792d();
                    int iM136790b4 = image.m136790b();
                    Intrinsics.m151744j(image, "image");
                    float fM136792d = image.m136792d();
                    float fM136790b = image.m136790b();
                    if (fM136790b != 0.0f && fM136792d / fM136790b < 1.0f) {
                        iD2 = MathKt.m151831d(iM142267a * 0.75f);
                        iD = MathKt.m151831d((iD2 / iM136790b4) * iM136792d4);
                    } else {
                        if (iM136792d4 != 0) {
                            iM136790b4 = MathKt.m151831d(iM136790b4 * (iM142267a / iM136792d4));
                        }
                        iD = iM142267a;
                        iD2 = iM136790b4;
                    }
                    Intrinsics.m151744j(image, "image");
                    float fM136792d2 = image.m136792d();
                    float fM136790b2 = image.m136790b();
                    if (fM136790b2 == 0.0f || fM136792d2 / fM136790b2 <= 1.5f) {
                        iD2 = MathKt.m151831d(iD2 * 0.8f);
                    }
                    LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(iD, iD2);
                    b41 b41Var2 = this.f155630F;
                    layoutParams12.topMargin = ((b41Var2 == null || !b41Var2.m134199a()) && ((b41Var = this.f155630F) == null || !b41Var.m134201e())) ? 0 : this.f155638d;
                    layoutParams12.gravity = 1;
                    layoutParams11 = layoutParams12;
                }
            }
            LinearLayout linearLayout6 = this.f155626B;
            if (linearLayout6 == null) {
                Intrinsics.m151734B("largeImageContainer");
                linearLayout6 = null;
            }
            linearLayout6.setLayoutParams(layoutParams11);
        }
        v31 v31Var2 = this.f155631G;
        if (v31Var2 != null) {
            LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(0, 0);
            C21563er c21563er5 = this.f155629E;
            C21951kr c21951krM135896i = c21563er5 != null ? c21563er5.m135896i() : null;
            if (c21951krM135896i != null && v31Var2.m141873d()) {
                layoutParams13 = new LinearLayout.LayoutParams(iM142267a, new C21925ke(c21951krM135896i.m138305a()).m138174a(iM142267a));
            }
            LinearLayout linearLayout7 = this.f155628D;
            if (linearLayout7 == null) {
                Intrinsics.m151734B("mediaContainer");
                linearLayout7 = null;
            }
            linearLayout7.setLayoutParams(layoutParams13);
        }
        b41 b41Var3 = this.f155630F;
        if (b41Var3 == null || !b41Var3.m134202f()) {
            LinearLayout linearLayout8 = this.f155660z;
            if (linearLayout8 == null) {
                Intrinsics.m151734B("callToActionContainer");
                linearLayout8 = null;
            }
            linearLayout8.setLayoutParams(new LinearLayout.LayoutParams(0, 0));
        } else {
            b41 b41Var4 = this.f155630F;
            if (b41Var4 == null || !b41Var4.m134204h()) {
                LinearLayout linearLayout9 = this.f155660z;
                if (linearLayout9 == null) {
                    Intrinsics.m151734B("callToActionContainer");
                    linearLayout9 = null;
                }
                ViewParent parent = linearLayout9.getParent();
                Intrinsics.m151742h(parent, "null cannot be cast to non-null type android.view.ViewManager");
                ViewManager viewManager = (ViewManager) parent;
                LinearLayout linearLayout10 = this.f155660z;
                if (linearLayout10 == null) {
                    Intrinsics.m151734B("callToActionContainer");
                    linearLayout10 = null;
                }
                viewManager.removeView(linearLayout10);
                LinearLayout linearLayout11 = this.f155660z;
                if (linearLayout11 == null) {
                    Intrinsics.m151734B("callToActionContainer");
                    linearLayout11 = null;
                }
                linearLayout11.setPadding(0, 0, 0, 0);
                LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(-1, -2);
                int i5 = this.f155639e;
                layoutParams14.topMargin = i5;
                layoutParams14.bottomMargin = i5;
                ViewParent parent2 = getDomainView().getParent();
                Intrinsics.m151742h(parent2, "null cannot be cast to non-null type android.view.ViewManager");
                ViewManager viewManager2 = (ViewManager) parent2;
                LinearLayout linearLayout12 = this.f155660z;
                if (linearLayout12 == null) {
                    Intrinsics.m151734B("callToActionContainer");
                    linearLayout12 = null;
                }
                viewManager2.addView(linearLayout12, layoutParams14);
            } else {
                LinearLayout linearLayout13 = this.f155660z;
                if (linearLayout13 == null) {
                    Intrinsics.m151734B("callToActionContainer");
                    linearLayout13 = null;
                }
                ViewParent parent3 = linearLayout13.getParent();
                Intrinsics.m151742h(parent3, "null cannot be cast to non-null type android.view.ViewManager");
                ViewManager viewManager3 = (ViewManager) parent3;
                LinearLayout linearLayout14 = this.f155660z;
                if (linearLayout14 == null) {
                    Intrinsics.m151734B("callToActionContainer");
                    linearLayout14 = null;
                }
                viewManager3.removeView(linearLayout14);
                LinearLayout.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(-1, -2);
                b41 b41Var5 = this.f155630F;
                if (b41Var5 == null || !b41Var5.m134200c()) {
                    layoutParams15.topMargin = this.f155638d;
                } else {
                    layoutParams15.topMargin = this.f155640f;
                }
                layoutParams15.bottomMargin = this.f155639e;
                LinearLayout linearLayout15 = this.f155660z;
                if (linearLayout15 == null) {
                    Intrinsics.m151734B("callToActionContainer");
                    linearLayout15 = null;
                }
                linearLayout15.setLayoutParams(layoutParams15);
                v41 contentPadding2 = this.f155641g.getBannerAppearance().getContentPadding();
                if (contentPadding2 != null) {
                    C22663vy c22663vy7 = this.f155635a;
                    Context context9 = getContext();
                    Intrinsics.m151743i(context9, "getContext(...)");
                    float left3 = contentPadding2.getLeft();
                    c22663vy7.getClass();
                    int iM142267a6 = C22663vy.m142267a(context9, left3);
                    C22663vy c22663vy8 = this.f155635a;
                    Context context10 = getContext();
                    Intrinsics.m151743i(context10, "getContext(...)");
                    float f5 = contentPadding2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String();
                    c22663vy8.getClass();
                    int iM142267a7 = C22663vy.m142267a(context10, f5);
                    LinearLayout linearLayout16 = this.f155660z;
                    if (linearLayout16 == null) {
                        Intrinsics.m151734B("callToActionContainer");
                        linearLayout16 = null;
                    }
                    linearLayout16.setPadding(iM142267a6, 0, iM142267a7, 0);
                    LinearLayout linearLayout17 = this.f155656v;
                    if (linearLayout17 == null) {
                        Intrinsics.m151734B("mainContainer");
                        linearLayout17 = null;
                    }
                    LinearLayout linearLayout18 = this.f155660z;
                    if (linearLayout18 == null) {
                        Intrinsics.m151734B("callToActionContainer");
                        linearLayout18 = null;
                    }
                    LinearLayout linearLayout19 = this.f155656v;
                    if (linearLayout19 == null) {
                        Intrinsics.m151734B("mainContainer");
                        linearLayout = null;
                    } else {
                        linearLayout = linearLayout19;
                    }
                    linearLayout17.addView(linearLayout18, linearLayout.getChildCount() - 1);
                }
            }
            b41 b41Var6 = this.f155630F;
            getCallToActionView().setLayoutParams((b41Var6 == null || !b41Var6.m134203g()) ? new LinearLayout.LayoutParams(-2, -2) : new LinearLayout.LayoutParams(-1, -2));
        }
        int iD6 = MathKt.m151831d(iM142267a * 0.4f);
        getCallToActionView().setMinWidth(iD6);
        getCallToActionView().setMinimumWidth(iD6);
        b41 b41Var7 = this.f155630F;
        if (b41Var7 != null && b41Var7.m134205i()) {
            TextView warningView = getWarningView();
            b41 b41Var8 = this.f155630F;
            if (b41Var8 == null || !b41Var8.m134206j()) {
                warningView.setBackgroundColor(w92.m142362a(warningView.getCurrentTextColor(), 92.0f));
            } else {
                warningView.setBackgroundColor(0);
            }
            getWarningView().setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        }
        super.onMeasure(i3, i4);
    }

    public final void setAd(@NotNull k11 nativeAd) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        k11 k11Var = this.f155633I;
        if (k11Var != nativeAd) {
            if (k11Var != null) {
                try {
                    k11Var.mo135212a(this.f155634J);
                } catch (y01 e3) {
                    dl0.m135497b(new Object[0]);
                    this.f155637c.reportError("Failed to set Native Ad", e3);
                    return;
                }
            }
            nativeAd.mo135217b(this.f155634J);
            tk1 adType = nativeAd.getAdType();
            C21563er adAssets = nativeAd.getAdAssets();
            this.f155630F = new b41(adAssets, adType);
            this.f155631G = new v31(adAssets, adType);
            this.f155629E = adAssets;
            Context context = getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            w60 w60Var = new w60(context, adAssets, new x60(adAssets, new C22185og()));
            ImageView feedbackView = getFeedbackView();
            FrameLayout frameLayout = this.f155657w;
            if (frameLayout == null) {
                Intrinsics.m151734B("feedbackContainer");
                frameLayout = null;
            }
            w60Var.m142306a(feedbackView, frameLayout, this.f155640f);
            this.f155636b.getClass();
            nativeAd.mo135215b(C22142nr.m139215a(this));
            showContent();
            this.f155633I = nativeAd;
        }
    }

    @VisibleForTesting
    public final void showContent() {
        C21685gr image;
        C21563er c21563er = this.f155629E;
        LinearLayout linearLayout = null;
        int i3 = 0;
        if (c21563er != null && (image = c21563er.m135895h()) != null) {
            if (this.f155631G != null) {
                Intrinsics.m151744j(image, "image");
                if (Intrinsics.m151739e("fill", image.m136791c())) {
                    ImageView imageView = this.f155655u;
                    if (imageView == null) {
                        Intrinsics.m151734B("adFoxView");
                        imageView = null;
                    }
                    imageView.setVisibility(0);
                    i3 = 8;
                }
            }
            if (this.f155631G != null && v31.m141869a(image)) {
                b41 b41Var = this.f155630F;
                if (b41Var != null && !b41Var.m134199a()) {
                    LinearLayout linearLayout2 = this.f155659y;
                    if (linearLayout2 == null) {
                        Intrinsics.m151734B("centerContainer");
                        linearLayout2 = null;
                    }
                    linearLayout2.setVisibility(8);
                }
                b41 b41Var2 = this.f155630F;
                if (b41Var2 != null && !b41Var2.m134201e()) {
                    LinearLayout linearLayout3 = this.f155658x;
                    if (linearLayout3 == null) {
                        Intrinsics.m151734B("topContainer");
                        linearLayout3 = null;
                    }
                    linearLayout3.setVisibility(8);
                }
            }
        }
        LinearLayout linearLayout4 = this.f155656v;
        if (linearLayout4 == null) {
            Intrinsics.m151734B("mainContainer");
        } else {
            linearLayout = linearLayout4;
        }
        linearLayout.setVisibility(i3);
    }
}
