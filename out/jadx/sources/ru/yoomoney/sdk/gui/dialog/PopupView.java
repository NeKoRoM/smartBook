package ru.yoomoney.sdk.gui.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.GuiContextExtensions;
import ru.yoomoney.sdk.gui.widget.ContentScrollView;
import ru.yoomoney.sdk.gui.widget.button.FlatButtonDisableView;
import ru.yoomoney.sdk.gui.widget.button.PrimaryButtonView;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 H2\u00020\u0001:\u0001IB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010,\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010/\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b.\u0010%R\u0017\u00105\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u00108\u001a\u0002008\u0006¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b7\u00104R\u0017\u0010>\u001a\u0002098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010E\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010D¨\u0006J"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/PopupView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "", "", "items", "setListContentItems", "(Ljava/util/List;)V", "Lru/yoomoney/sdk/gui/dialog/PopupContent$TitleListItem;", "setTitleListContentItems", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "I", "adjustedWidth", "c", "adjustedHeight", "Lru/yoomoney/sdk/gui/widget/button/PrimaryButtonView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lru/yoomoney/sdk/gui/widget/button/PrimaryButtonView;", "getActionView", "()Lru/yoomoney/sdk/gui/widget/button/PrimaryButtonView;", "actionView", "Landroid/widget/ImageView;", "f", "Landroid/widget/ImageView;", "getCloseView", "()Landroid/widget/ImageView;", "closeView", "Lru/yoomoney/sdk/gui/widget/button/FlatButtonDisableView;", "g", "Lru/yoomoney/sdk/gui/widget/button/FlatButtonDisableView;", "getHideView", "()Lru/yoomoney/sdk/gui/widget/button/FlatButtonDisableView;", "hideView", "h", "getImageView", "imageView", "Landroid/widget/TextView;", "i", "Landroid/widget/TextView;", "getTitleView", "()Landroid/widget/TextView;", "titleView", "j", "getTextContentView", "textContentView", "Landroid/widget/LinearLayout;", CampaignEx.JSON_KEY_AD_K, "Landroid/widget/LinearLayout;", "getListContentView", "()Landroid/widget/LinearLayout;", "listContentView", "Lru/yoomoney/sdk/gui/widget/ContentScrollView;", "l", "Lru/yoomoney/sdk/gui/widget/ContentScrollView;", "scrollView", "m", "Landroid/widget/FrameLayout;", "topContainer", C13832nb.f102296q, "bottomContainer", "o", "Companion", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PopupView extends FrameLayout {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int adjustedWidth;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int adjustedHeight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final PrimaryButtonView actionView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ImageView closeView;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final FlatButtonDisableView hideView;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ImageView imageView;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final TextView titleView;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final TextView textContentView;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final LinearLayout listContentView;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ContentScrollView scrollView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final FrameLayout topContainer;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final FrameLayout bottomContainer;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/PopupView$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/Pair;", "", "a", "(Landroid/content/Context;)Lkotlin/Pair;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Pair m166154a(Context context) {
            int dimensionPixelSize;
            int dimensionPixelSize2;
            Intrinsics.m151744j(context, "context");
            Resources resources = context.getResources();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            int i3 = displayMetrics.widthPixels;
            int i4 = displayMetrics.heightPixels;
            float f3 = i3 / displayMetrics.density;
            TypedValue typedValue = new TypedValue();
            TypedValue typedValue2 = new TypedValue();
            if (360.0f <= f3 && f3 <= 600.0f) {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.f189824c);
                dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.f189822a);
            } else if (f3 > 600.0f) {
                resources.getValue(R.dimen.f189825d, typedValue, true);
                dimensionPixelSize = (int) (i3 * typedValue.getFloat());
                dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.f189822a);
            } else {
                resources.getValue(R.dimen.f189825d, typedValue, true);
                resources.getValue(R.dimen.f189823b, typedValue2, true);
                dimensionPixelSize = (int) (i3 * typedValue.getFloat());
                dimensionPixelSize2 = (int) (i4 * typedValue2.getFloat());
            }
            return new Pair(Integer.valueOf(dimensionPixelSize), Integer.valueOf(dimensionPixelSize2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m151744j(context, "context");
        View.inflate(context, R.layout.f189935h, this);
        View viewFindViewById = findViewById(R.id.f189885a);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.action)");
        this.actionView = (PrimaryButtonView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f189920s);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(R.id.close)");
        this.closeView = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f189860B);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(R.id.hide)");
        this.hideView = (FlatButtonDisableView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f189863E);
        Intrinsics.m151743i(viewFindViewById4, "findViewById(R.id.image)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.imageView = imageView;
        View viewFindViewById5 = findViewById(R.id.f189904j0);
        Intrinsics.m151743i(viewFindViewById5, "findViewById(R.id.title)");
        this.titleView = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.f189902i0);
        Intrinsics.m151743i(viewFindViewById6, "findViewById(R.id.text_content)");
        TextView textView = (TextView) viewFindViewById6;
        this.textContentView = textView;
        View viewFindViewById7 = findViewById(R.id.f189871M);
        Intrinsics.m151743i(viewFindViewById7, "findViewById(R.id.list_content)");
        this.listContentView = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.f189888b0);
        Intrinsics.m151743i(viewFindViewById8, "findViewById(R.id.scroll_view)");
        this.scrollView = (ContentScrollView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.f189910m0);
        Intrinsics.m151743i(viewFindViewById9, "findViewById(R.id.top_container)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById9;
        this.topContainer = frameLayout;
        View viewFindViewById10 = findViewById(R.id.f189909m);
        Intrinsics.m151743i(viewFindViewById10, "findViewById(R.id.bottom_container)");
        this.bottomContainer = (FrameLayout) viewFindViewById10;
        setBackground(AppCompatResources.m875b(context, R.drawable.f189842a));
        m166152b();
        setClipToOutline(true);
        Pair pairM166154a = INSTANCE.m166154a(context);
        this.adjustedWidth = ((Number) pairM166154a.m150681e()).intValue();
        int iIntValue = ((Number) pairM166154a.m150682f()).intValue();
        this.adjustedHeight = iIntValue;
        imageView.setMaxHeight((iIntValue / 2) - frameLayout.getLayoutParams().height);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public /* synthetic */ PopupView(Context context, AttributeSet attributeSet, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: renamed from: b */
    private final void m166152b() {
        final float dimension = getContext().getResources().getDimension(R.dimen.f189830i);
        this.scrollView.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: ru.yoomoney.sdk.gui.dialog.d
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                PopupView.m166153c(this.f189732b, dimension);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m166153c(PopupView this$0, float f3) {
        Intrinsics.m151744j(this$0, "this$0");
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this$0.topContainer.animate();
        if (this$0.scrollView.getScrollY() <= 0) {
            f3 = 0.0f;
        }
        viewPropertyAnimatorAnimate.translationZ(f3).start();
    }

    @NotNull
    public final PrimaryButtonView getActionView() {
        return this.actionView;
    }

    @NotNull
    public final ImageView getCloseView() {
        return this.closeView;
    }

    @NotNull
    public final FlatButtonDisableView getHideView() {
        return this.hideView;
    }

    @NotNull
    public final ImageView getImageView() {
        return this.imageView;
    }

    @NotNull
    public final LinearLayout getListContentView() {
        return this.listContentView;
    }

    @NotNull
    public final TextView getTextContentView() {
        return this.textContentView;
    }

    @NotNull
    public final TextView getTitleView() {
        return this.titleView;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.adjustedWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(this.adjustedHeight, 1073741824));
        this.scrollView.setPadding(0, this.topContainer.getMeasuredHeight(), 0, this.bottomContainer.getMeasuredHeight());
    }

    public final void setListContentItems(@Nullable List<? extends CharSequence> items) {
        this.listContentView.removeAllViews();
        List<? extends CharSequence> list = items;
        if (list == null || list.isEmpty()) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f189836o);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.f189838q);
        Drawable drawableM875b = AppCompatResources.m875b(getContext(), R.drawable.f189850i);
        Drawable drawableM166259a = drawableM875b != null ? DrawableExtensions.m166259a(drawableM875b, ContextCompat.getColor(getContext(), R.color.f189820l)) : null;
        for (CharSequence charSequence : items) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(0, dimensionPixelSize2, 0, dimensionPixelSize2);
            ImageView imageView = new ImageView(linearLayout.getContext());
            imageView.setImageDrawable(drawableM166259a);
            linearLayout.addView(imageView);
            Context context = linearLayout.getContext();
            Intrinsics.m151743i(context, "context");
            TextBodyView textBodyView = new TextBodyView(context, null, 0, 6, null);
            textBodyView.setMovementMethod(LinkMovementMethod.getInstance());
            textBodyView.setText(charSequence);
            TextViewCompat.m28767o(textBodyView, R.style.f189961e);
            textBodyView.setPadding(dimensionPixelSize, 0, 0, 0);
            linearLayout.addView(textBodyView);
            this.listContentView.addView(linearLayout);
        }
    }

    public final void setTitleListContentItems(@Nullable List<PopupContent.TitleListItem> items) {
        Drawable drawableM166259a;
        this.listContentView.removeAllViews();
        List<PopupContent.TitleListItem> list = items;
        if (list == null || list.isEmpty()) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f189836o);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.f189838q);
        for (PopupContent.TitleListItem titleListItem : items) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setPadding(0, dimensionPixelSize2, 0, dimensionPixelSize2);
            ImageView imageView = new ImageView(linearLayout.getContext());
            Drawable drawableM875b = AppCompatResources.m875b(imageView.getContext(), titleListItem.getImage());
            if (drawableM875b != null) {
                Context context = imageView.getContext();
                Intrinsics.m151743i(context, "context");
                drawableM166259a = DrawableExtensions.m166259a(drawableM875b, GuiContextExtensions.m166265e(context, R.attr.f189788f));
            } else {
                drawableM166259a = null;
            }
            imageView.setImageDrawable(drawableM166259a);
            linearLayout.addView(imageView);
            LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
            linearLayout2.setOrientation(1);
            Context context2 = linearLayout2.getContext();
            Intrinsics.m151743i(context2, "context");
            TextBodyView textBodyView = new TextBodyView(context2, null, 0, 6, null);
            textBodyView.setMovementMethod(LinkMovementMethod.getInstance());
            textBodyView.setText(titleListItem.getTitle());
            TextViewCompat.m28767o(textBodyView, R.style.f189959c);
            textBodyView.setPadding(dimensionPixelSize, 0, 0, 0);
            linearLayout2.addView(textBodyView);
            CharSequence subtitle = titleListItem.getSubtitle();
            if (subtitle != null) {
                Context context3 = linearLayout2.getContext();
                Intrinsics.m151743i(context3, "context");
                TextBodyView textBodyView2 = new TextBodyView(context3, null, 0, 6, null);
                textBodyView2.setMovementMethod(LinkMovementMethod.getInstance());
                textBodyView2.setText(subtitle);
                TextViewCompat.m28767o(textBodyView2, R.style.f189961e);
                textBodyView2.setPadding(dimensionPixelSize, dimensionPixelSize2, 0, 0);
                linearLayout2.addView(textBodyView2);
            }
            linearLayout.addView(linearLayout2);
            this.listContentView.addView(linearLayout);
        }
    }
}
