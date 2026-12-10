package sberid.sdk.auth.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextPaint;
import android.transition.TransitionManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.Observer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import sberid.sdk.auth.R;
import sberid.sdk.auth.analytics.SberIDAnalyticsPlugin;
import sberid.sdk.auth.model.ButtonText;
import sberid.sdk.auth.model.ButtonType;
import sberid.sdk.auth.model.SberIDButtonModel;
import sberid.sdk.auth.p478di.ComponentHolder;
import sberid.sdk.auth.repo.DataSaver;
import sberid.sdk.auth.service.CustomTabsServiceConnector;
import sberid.sdk.auth.service.ServiceConnectionWrapper;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0001mJ\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u0010J\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\u0010J\u0019\u0010\"\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010\u0010J\u000f\u0010%\u001a\u00020\tH\u0003¢\u0006\u0004\b%\u0010\u0010J'\u0010(\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u0002H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010\u0010J\u000f\u0010.\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010\u0010J\u000f\u0010/\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u0010\u0010J\u0017\u00101\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0002H\u0002¢\u0006\u0004\b1\u0010\u0005J\u001f\u00104\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00022\u0006\u00103\u001a\u00020\u0002H\u0014¢\u0006\u0004\b4\u00105J\u0019\u00108\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u000106H\u0014¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u0002H\u0016¢\u0006\u0004\b;\u0010\u000eJ\u000f\u0010<\u001a\u00020\tH\u0014¢\u0006\u0004\b<\u0010\u0010J\u0015\u0010>\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u0017¢\u0006\u0004\b>\u0010?J\u0015\u0010B\u001a\u00020\t2\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u00020\t2\b\u0010E\u001a\u0004\u0018\u00010DH\u0000¢\u0006\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010\\\u001a\u00020Z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010[R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010]R\u0018\u0010`\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010_R\u0014\u0010a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010TR\u0014\u0010d\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010cR\u0016\u0010=\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010IR\u0016\u0010e\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010IR\u0018\u0010g\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010fR\u0018\u0010i\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010hR\u0014\u0010l\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010k¨\u0006n"}, m150671d2 = {"Lsberid/sdk/auth/view/SberIDButton;", "Landroid/widget/FrameLayout;", "", "heightSpecSize", "m", "(I)I", "logoWidth", "textWidth", "buttonWidth", "", "h", "(III)V", "minButtonWidth", "i", "(I)V", "t", "()V", "x", "Landroid/content/res/TypedArray;", "styleAttributes", "", "o", "(Landroid/content/res/TypedArray;)Ljava/lang/CharSequence;", "", "r", "()Z", "height", "width", TtmlNode.TAG_P, "(Landroid/content/res/TypedArray;II)V", "y", "w", "Landroid/graphics/drawable/Drawable;", "sberLogo", "z", "(Landroid/graphics/drawable/Drawable;)V", "s", "u", "heightButton", "widthButton", CampaignEx.JSON_KEY_AD_K, "(Landroid/content/res/TypedArray;II)Landroid/graphics/drawable/Drawable;", "drawable", "v", "(Landroid/graphics/drawable/Drawable;I)V", "j", "A", "l", "size", C13832nb.f102296q, "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "visibility", "setVisibility", "onDetachedFromWindow", "isLoading", "setLoaderState", "(Z)V", "Ljava/util/Observer;", "observer", "setHideObserver", "(Ljava/util/Observer;)V", "", "name", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "isSberIDButtonShown", "Lsberid/sdk/auth/service/ServiceConnectionWrapper;", "c", "Lsberid/sdk/auth/service/ServiceConnectionWrapper;", "personalDataServiceConnector", "Lsberid/sdk/auth/service/CustomTabsServiceConnector;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lsberid/sdk/auth/service/CustomTabsServiceConnector;", "customTabsServiceConnection", "f", "I", "sberIDLoginButtonWidth", "Landroid/util/DisplayMetrics;", "g", "Landroid/util/DisplayMetrics;", "displayMetrics", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "sberIDLoginTextView", "Landroid/content/res/TypedArray;", "Lsberid/sdk/auth/model/SberIDButtonModel;", "Lsberid/sdk/auth/model/SberIDButtonModel;", "buttonModel", "logoPadding", "Lsberid/sdk/auth/view/SaveStateObservable;", "Lsberid/sdk/auth/view/SaveStateObservable;", "hideObservable", "isPersonalizationComplete", "Ljava/lang/String;", "maskName", "Ljava/lang/CharSequence;", "sberIDLoginButtonText", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "reStartAnimRun", "Companion", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class SberIDButton extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isSberIDButtonShown;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ServiceConnectionWrapper personalDataServiceConnector;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private CustomTabsServiceConnector customTabsServiceConnection;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int sberIDLoginButtonWidth;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private DisplayMetrics displayMetrics;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private TextView sberIDLoginTextView;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private TypedArray styleAttributes;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private SberIDButtonModel buttonModel;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final int logoPadding;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final SaveStateObservable hideObservable;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean isLoading;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean isPersonalizationComplete;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private String maskName;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private CharSequence sberIDLoginButtonText;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final Runnable reStartAnimRun;

    /* JADX INFO: renamed from: A */
    private final void m167423A() {
        post(new Runnable() { // from class: sberid.sdk.auth.view.SberIDButton$stopLoadingMaskData$1
            @Override // java.lang.Runnable
            public final void run() {
                if (this.f194680b.personalDataServiceConnector.getIsBound()) {
                    this.f194680b.personalDataServiceConnector.m167410b(false);
                    Context context = this.f194680b.getContext();
                    Intrinsics.m151743i(context, "context");
                    context.getApplicationContext().unbindService(this.f194680b.personalDataServiceConnector);
                }
            }
        });
    }

    /* JADX INFO: renamed from: h */
    private final void m167431h(int logoWidth, int textWidth, int buttonWidth) {
        Integer width;
        int i3 = textWidth + (logoWidth * 3) + this.logoPadding;
        m167432i(i3);
        SberIDButtonModel sberIDButtonModel = this.buttonModel;
        if (sberIDButtonModel != null && (width = sberIDButtonModel.getWidth()) != null) {
            buttonWidth = m167437n(width.intValue());
        } else if (getLayoutParams().width == -2) {
            buttonWidth = i3;
        }
        this.sberIDLoginButtonWidth = Math.max(buttonWidth, i3);
    }

    /* JADX INFO: renamed from: i */
    private final void m167432i(int minButtonWidth) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int i3 = layoutParams.width;
        if (i3 == -1 || i3 == 0) {
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            int iM27761b = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? MarginLayoutParamsCompat.m27761b((ViewGroup.MarginLayoutParams) layoutParams2) : 0;
            ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            int iMax = Math.max(iM27761b, marginLayoutParams == null ? 0 : marginLayoutParams.leftMargin);
            ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
            int iM27760a = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? MarginLayoutParamsCompat.m27760a((ViewGroup.MarginLayoutParams) layoutParams4) : 0;
            ViewGroup.LayoutParams layoutParams5 = getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
            if (iMax + Math.max(iM27760a, marginLayoutParams2 != null ? marginLayoutParams2.rightMargin : 0) > this.displayMetrics.widthPixels - minButtonWidth) {
                layoutParams.width = minButtonWidth;
                setLayoutParams(layoutParams);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m167433j() {
        m167423A();
        this.isLoading = false;
        this.isSberIDButtonShown = false;
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.reStartAnimRun);
        }
        m167435l();
    }

    /* JADX INFO: renamed from: k */
    private final Drawable m167434k(TypedArray styleAttributes, int heightButton, int widthButton) {
        int i3;
        ButtonType type;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f194393c);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.f194391a);
        Context context = getContext();
        float f3 = 14.0f;
        if (heightButton < dimensionPixelSize) {
            i3 = R.drawable.f194395a;
        } else if (dimensionPixelSize <= heightButton && dimensionPixelSize2 > heightButton) {
            i3 = R.drawable.f194396b;
        } else {
            i3 = R.drawable.f194397c;
            f3 = 16.0f;
        }
        Drawable drawableM875b = AppCompatResources.m875b(context, i3);
        SberIDButtonModel sberIDButtonModel = this.buttonModel;
        if (((sberIDButtonModel == null || (type = sberIDButtonModel.getType()) == null) ? styleAttributes.getInt(R.styleable.f194490p0, ButtonType.DEFAULT_TYPE.getButtonType()) : type.getButtonType()) == ButtonType.WHITE_TYPE.getButtonType()) {
            Intrinsics.m151741g(drawableM875b);
            DrawableCompat.m27195n(drawableM875b.mutate(), ContextCompat.getColor(getContext(), R.color.f194389a));
        } else {
            Intrinsics.m151741g(drawableM875b);
            DrawableCompat.m27195n(drawableM875b.mutate(), ContextCompat.getColor(getContext(), R.color.f194390b));
        }
        TextView textView = this.sberIDLoginTextView;
        if (textView == null) {
            Intrinsics.m151734B("sberIDLoginTextView");
        }
        textView.setTextSize(f3);
        m167444v(drawableM875b, widthButton);
        return drawableM875b;
    }

    /* JADX INFO: renamed from: l */
    private final void m167435l() {
        final CustomTabsServiceConnector customTabsServiceConnector = this.customTabsServiceConnection;
        if (customTabsServiceConnector != null) {
            new Function0<Unit>() { // from class: sberid.sdk.auth.view.SberIDButton$disconnectCustomTabsService$$inlined$let$lambda$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168850invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168850invoke() {
                    if (customTabsServiceConnector.getIsBound()) {
                        customTabsServiceConnector.m167408b(false);
                        Context context = this.getContext();
                        Intrinsics.m151743i(context, "context");
                        context.getApplicationContext().unbindService(customTabsServiceConnector);
                    }
                }
            };
        }
    }

    /* JADX INFO: renamed from: m */
    private final int m167436m(int heightSpecSize) {
        Integer height;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f194394d);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.f194392b);
        SberIDButtonModel sberIDButtonModel = this.buttonModel;
        if (sberIDButtonModel != null && (height = sberIDButtonModel.getHeight()) != null) {
            heightSpecSize = m167437n(height.intValue());
        } else if (getLayoutParams().height == -2) {
            heightSpecSize = dimensionPixelSize;
        }
        return Math.min(Math.max(heightSpecSize, dimensionPixelSize), dimensionPixelSize2);
    }

    /* JADX INFO: renamed from: n */
    private final int m167437n(int size) {
        Resources resources = getResources();
        Intrinsics.m151743i(resources, "resources");
        return (int) TypedValue.applyDimension(1, size, resources.getDisplayMetrics());
    }

    /* JADX INFO: renamed from: o */
    private final CharSequence m167438o(TypedArray styleAttributes) {
        ButtonText text;
        SberIDButtonModel sberIDButtonModel = this.buttonModel;
        int i3 = (sberIDButtonModel == null || (text = sberIDButtonModel.getText()) == null) ? styleAttributes.getInt(R.styleable.f194488o0, ButtonText.LOGIN.getTextType()) : text.getTextType();
        ButtonText buttonText = ButtonText.LOGIN_SHORT;
        if (i3 == buttonText.getTextType()) {
            return getResources().getString(buttonText.getResID());
        }
        ButtonText buttonText2 = ButtonText.CONTINUE;
        if (i3 == buttonText2.getTextType()) {
            return getResources().getString(buttonText2.getResID());
        }
        ButtonText buttonText3 = ButtonText.FILL;
        return i3 == buttonText3.getTextType() ? getResources().getString(buttonText3.getResID()) : getResources().getString(ButtonText.LOGIN.getResID());
    }

    /* JADX INFO: renamed from: p */
    private final void m167439p(TypedArray styleAttributes, int height, int width) {
        Drawable drawableM167434k = m167434k(styleAttributes, height, width);
        TextView textView = this.sberIDLoginTextView;
        if (textView == null) {
            Intrinsics.m151734B("sberIDLoginTextView");
        }
        if (textView.getCompoundDrawables()[0] == null) {
            TextView textView2 = this.sberIDLoginTextView;
            if (textView2 == null) {
                Intrinsics.m151734B("sberIDLoginTextView");
            }
            textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableM167434k, (Drawable) null, (Drawable) null, (Drawable) null);
            if (m167440r()) {
                return;
            }
            m167447y();
            m167445w();
        }
    }

    /* JADX INFO: renamed from: r */
    private final boolean m167440r() {
        int textType;
        ButtonText text;
        SberIDButtonModel sberIDButtonModel = this.buttonModel;
        if (sberIDButtonModel == null || (text = sberIDButtonModel.getText()) == null) {
            TypedArray typedArray = this.styleAttributes;
            if (typedArray == null) {
                Intrinsics.m151734B("styleAttributes");
            }
            textType = typedArray.getInt(R.styleable.f194488o0, ButtonText.LOGIN.getTextType());
        } else {
            textType = text.getTextType();
        }
        return textType != ButtonText.LOGIN_SHORT.getTextType();
    }

    /* JADX INFO: renamed from: s */
    private final void m167441s() {
        SberIDAnalyticsPlugin sberIDAnalyticsPluginM167323c;
        if (this.isSberIDButtonShown || this.personalDataServiceConnector.getIsBound()) {
            return;
        }
        this.isSberIDButtonShown = true;
        ComponentHolder componentHolderM167326a = ComponentHolder.INSTANCE.m167326a();
        if (componentHolderM167326a == null || (sberIDAnalyticsPluginM167323c = componentHolderM167326a.get_analyticsPlugin()) == null) {
            return;
        }
        sberIDAnalyticsPluginM167323c.m167317p();
    }

    /* JADX INFO: renamed from: t */
    private final void m167442t() {
        setEnabled(!this.isLoading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final void m167443u() {
        String str;
        if (this.maskName != null) {
            int length = String.valueOf(this.sberIDLoginButtonText).length();
            String str2 = this.maskName;
            Integer numValueOf = str2 != null ? Integer.valueOf(str2.length()) : null;
            Intrinsics.m151741g(numValueOf);
            if (numValueOf.intValue() > length) {
                str = this.maskName;
            } else {
                str = getResources().getString(R.string.f194417d) + this.maskName;
            }
            this.sberIDLoginButtonText = str;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
            String string = getResources().getString(R.string.f194420g);
            Intrinsics.m151743i(string, "resources.getString(R.string.talkback_click_text)");
            String str3 = String.format(string, Arrays.copyOf(new Object[]{getResources().getString(R.string.f194417d) + this.maskName}, 1));
            Intrinsics.m151743i(str3, "java.lang.String.format(format, *args)");
            setContentDescription(str3);
        }
        this.isPersonalizationComplete = true;
        m167446x();
    }

    /* JADX INFO: renamed from: v */
    private final void m167444v(Drawable drawable, int buttonWidth) {
        int iMeasureText;
        TextView textView = this.sberIDLoginTextView;
        if (textView == null) {
            Intrinsics.m151734B("sberIDLoginTextView");
        }
        TextPaint paint = textView.getPaint();
        if (paint != null) {
            TypedArray typedArray = this.styleAttributes;
            if (typedArray == null) {
                Intrinsics.m151734B("styleAttributes");
            }
            iMeasureText = (int) paint.measureText(String.valueOf(m167438o(typedArray)));
        } else {
            iMeasureText = 0;
        }
        m167431h(drawable.getIntrinsicWidth(), iMeasureText, buttonWidth);
        TextView textView2 = this.sberIDLoginTextView;
        if (textView2 == null) {
            Intrinsics.m151734B("sberIDLoginTextView");
        }
        textView2.setMaxWidth(Math.max(getWidth(), this.sberIDLoginButtonWidth) - (drawable.getIntrinsicWidth() * 2));
    }

    /* JADX INFO: renamed from: w */
    private final void m167445w() {
        TextView textView = this.sberIDLoginTextView;
        if (textView == null) {
            Intrinsics.m151734B("sberIDLoginTextView");
        }
        textView.setText(this.sberIDLoginButtonText);
        TextView textView2 = this.sberIDLoginTextView;
        if (textView2 == null) {
            Intrinsics.m151734B("sberIDLoginTextView");
        }
        textView2.setCompoundDrawablePadding(this.logoPadding);
    }

    /* JADX INFO: renamed from: x */
    private final void m167446x() {
        if (this.isLoading || this.personalDataServiceConnector.getIsBound()) {
            return;
        }
        TransitionManager.beginDelayedTransition(this);
        m167445w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final void m167447y() {
        TextView textView = this.sberIDLoginTextView;
        if (textView == null) {
            Intrinsics.m151734B("sberIDLoginTextView");
        }
        Object obj = textView.getCompoundDrawables()[0];
        if (!(obj instanceof Animatable)) {
            obj = null;
        }
        Animatable animatable = (Animatable) obj;
        if (animatable != null) {
            animatable.start();
        }
    }

    /* JADX INFO: renamed from: z */
    private final void m167448z(Drawable sberLogo) {
        AnimatedVectorDrawableCompat.m41139c(sberLogo, new Animatable2Compat.AnimationCallback() { // from class: sberid.sdk.auth.view.SberIDButton$startLoaderAnimationLogo$1
            @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
            /* JADX INFO: renamed from: b */
            public void mo41135b(Drawable drawablew) {
                if (!this.f194679b.isLoading && !this.f194679b.personalDataServiceConnector.getIsBound()) {
                    this.f194679b.m167443u();
                    return;
                }
                Handler handler = this.f194679b.getHandler();
                if (handler != null) {
                    handler.post(this.f194679b.reStartAnimRun);
                }
            }
        });
        Handler handler = getHandler();
        if (handler != null) {
            handler.post(this.reStartAnimRun);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ComponentHolder.INSTANCE.m167327b();
        m167433j();
        this.hideObservable.deleteObservers();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        TextView textView;
        super.onDraw(canvas);
        if (this.isLoading || this.personalDataServiceConnector.getIsBound()) {
            textView = this.sberIDLoginTextView;
            if (textView == null) {
                Intrinsics.m151734B("sberIDLoginTextView");
            }
            m167448z(textView.getCompoundDrawables()[0]);
        } else {
            TextView textView2 = this.sberIDLoginTextView;
            if (textView2 == null) {
                Intrinsics.m151734B("sberIDLoginTextView");
            }
            CharSequence text = textView2.getText();
            Intrinsics.m151743i(text, "sberIDLoginTextView.text");
            if (text.length() == 0) {
                textView = this.sberIDLoginTextView;
                if (textView == null) {
                    Intrinsics.m151734B("sberIDLoginTextView");
                }
                m167448z(textView.getCompoundDrawables()[0]);
            }
        }
        m167441s();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Integer height;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        SberIDButtonModel sberIDButtonModel = this.buttonModel;
        if (sberIDButtonModel != null && (height = sberIDButtonModel.getHeight()) != null) {
            size2 = m167437n(height.intValue());
        }
        int iM167436m = m167436m(size2);
        TypedArray typedArray = this.styleAttributes;
        if (typedArray == null) {
            Intrinsics.m151734B("styleAttributes");
        }
        m167439p(typedArray, iM167436m, size);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.sberIDLoginButtonWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(iM167436m, 1073741824));
    }

    /* JADX INFO: renamed from: q */
    public final void m167449q(String name) {
        DataSaver dataSaverM167325e;
        m167423A();
        if (name == null || StringsKt.m158041n0(name)) {
            return;
        }
        if (name == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        if (Intrinsics.m151739e(StringsKt.m158044o1(name).toString(), "null")) {
            return;
        }
        this.maskName = name;
        ComponentHolder componentHolderM167326a = ComponentHolder.INSTANCE.m167326a();
        if (componentHolderM167326a == null || (dataSaverM167325e = componentHolderM167326a.get_dataSaver()) == null) {
            return;
        }
        dataSaverM167325e.m167395d(true);
    }

    public final void setHideObserver(@NotNull Observer observer) {
        Intrinsics.m151744j(observer, "observer");
        this.hideObservable.addObserver(observer);
        Log.d("SberIDButton", "Set observer with observable state " + this.hideObservable.hasChanged());
        if (this.hideObservable.hasChanged()) {
            Log.d("SberIDButton", "Start hide from set observer");
            this.hideObservable.notifyObservers();
        }
    }

    public final void setLoaderState(boolean isLoading) {
        this.isLoading = isLoading;
        m167442t();
        TextView textView = this.sberIDLoginTextView;
        if (textView == null) {
            Intrinsics.m151734B("sberIDLoginTextView");
        }
        Drawable drawable = textView.getCompoundDrawables()[0];
        if (this.isLoading) {
            TransitionManager.beginDelayedTransition(this);
            m167448z(drawable);
            TextView textView2 = this.sberIDLoginTextView;
            if (textView2 == null) {
                Intrinsics.m151734B("sberIDLoginTextView");
            }
            textView2.setText((CharSequence) null);
            TextView textView3 = this.sberIDLoginTextView;
            if (textView3 == null) {
                Intrinsics.m151734B("sberIDLoginTextView");
            }
            textView3.setCompoundDrawablePadding(0);
        }
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        if (visibility == 0 && this.hideObservable.hasChanged()) {
            return;
        }
        super.setVisibility(visibility);
    }
}
