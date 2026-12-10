package ru.yoomoney.sdk.gui.widgetV2.card;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationCompat;
import androidx.core.widget.TextViewCompat;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.BankCardViewKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001?J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R.\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR.\u0010'\u001a\u0004\u0018\u00010 2\b\u0010\u0018\u001a\u0004\u0018\u00010 8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\"R.\u00100\u001a\u0004\u0018\u00010\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u00108\u001a\u0002012\u0006\u0010\u0018\u001a\u0002018\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u0010:\u001a\u0004\u0018\u0001092\b\u0010\u0018\u001a\u0004\u0018\u0001098\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006@"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/card/CardDetailsView;", "Landroidx/cardview/widget/CardView;", "Lru/yoomoney/sdk/gui/widgetV2/card/CardDetailsModel;", "model", "", "setCardViewModel", "(Lru/yoomoney/sdk/gui/widgetV2/card/CardDetailsModel;)V", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "l", "I", "cardViewWidth", "m", "cardViewHeight", C13832nb.f102296q, "bankLogoHeight", "Lru/yoomoney/sdk/gui/widgetV2/card/BackgroundType;", "o", "Lru/yoomoney/sdk/gui/widgetV2/card/BackgroundType;", "shade", "", "value", TtmlNode.TAG_P, "Ljava/lang/CharSequence;", "getCardNumber", "()Ljava/lang/CharSequence;", "setCardNumber", "(Ljava/lang/CharSequence;)V", BankCardViewKt.EXTRA_CARD_NUMBER, "", CampaignEx.JSON_KEY_AD_Q, "Ljava/lang/String;", "getCardExpiryDate", "()Ljava/lang/String;", "setCardExpiryDate", "(Ljava/lang/String;)V", "cardExpiryDate", "r", "fullExpiryDateString", "s", "Ljava/lang/Integer;", "getTextColor", "()Ljava/lang/Integer;", "setTextColor", "(Ljava/lang/Integer;)V", "textColor", "", "t", "Z", "getProgress", "()Z", "setProgress", "(Z)V", NotificationCompat.CATEGORY_PROGRESS, "Landroid/graphics/drawable/Drawable;", "bankLogoImage", "Landroid/graphics/drawable/Drawable;", "setBankLogoImage", "(Landroid/graphics/drawable/Drawable;)V", "u", "Companion", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CardDetailsView extends CardView {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final int cardViewWidth;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final int cardViewHeight;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final int bankLogoHeight;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private BackgroundType shade;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private CharSequence cardNumber;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private String cardExpiryDate;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private String fullExpiryDateString;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Integer textColor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private boolean progress;

    private final void setBankLogoImage(Drawable drawable) {
        if (drawable == null) {
            removeView(findViewWithTag("TAG.BANK_LOGO_ICON"));
            return;
        }
        ImageView imageView = (ImageView) findViewWithTag("TAG.BANK_LOGO_ICON");
        if (imageView == null) {
            imageView = new ImageView(getContext());
            imageView.setTag("TAG.BANK_LOGO_ICON");
            imageView.setScaleType(ImageView.ScaleType.FIT_START);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, this.bankLogoHeight, 8388659);
            int dimensionPixelOffset = imageView.getResources().getDimensionPixelOffset(R.dimen.f189838q);
            layoutParams.setMargins(dimensionPixelOffset, dimensionPixelOffset, 0, 0);
            Unit unit = Unit.f175455a;
            addView(imageView, layoutParams);
        }
        imageView.setImageDrawable(drawable);
    }

    @Nullable
    public final String getCardExpiryDate() {
        return this.cardExpiryDate;
    }

    @Nullable
    public final CharSequence getCardNumber() {
        return this.cardNumber;
    }

    public final boolean getProgress() {
        return this.progress;
    }

    @Nullable
    public final Integer getTextColor() {
        return this.textColor;
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.cardViewWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(this.cardViewHeight, 1073741824));
    }

    public final void setCardExpiryDate(@Nullable String str) {
        this.cardExpiryDate = str;
        if (str == null) {
            removeView(findViewWithTag("TAG.CARD_EXPIRY_DATE"));
            return;
        }
        TextBodyView textBodyView = (TextBodyView) findViewWithTag("TAG.CARD_EXPIRY_DATE");
        if (textBodyView == null) {
            Context context = getContext();
            Intrinsics.m151743i(context, "context");
            textBodyView = new TextBodyView(context, null, 0, 6, null);
            textBodyView.setTag("TAG.CARD_EXPIRY_DATE");
            if (this.shade == BackgroundType.LIGHT) {
                TextViewCompat.m28767o(textBodyView, R.style.f189957a);
            } else {
                TextViewCompat.m28767o(textBodyView, R.style.f189958b);
            }
            textBodyView.setTextSize(0, textBodyView.getResources().getDimensionPixelSize(R.dimen.f189841t));
            int iM166274d = ViewExtensions.m166274d(textBodyView, R.dimen.f189837p);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 80);
            layoutParams.setMargins(iM166274d, 0, 0, iM166274d);
            Unit unit = Unit.f175455a;
            addView(textBodyView, layoutParams);
        }
        textBodyView.setText(str);
        textBodyView.setContentDescription(textBodyView.getContext().getString(R.string.f189951a, this.fullExpiryDateString));
    }

    public final void setCardNumber(@Nullable CharSequence charSequence) {
        this.cardNumber = charSequence;
        if (charSequence == null) {
            removeView(findViewWithTag("TAG.CARD_NUMBER_TEXT"));
            return;
        }
        TextBodyView textBodyView = (TextBodyView) findViewWithTag("TAG.CARD_NUMBER_TEXT");
        if (textBodyView == null) {
            Context context = getContext();
            Intrinsics.m151743i(context, "context");
            textBodyView = new TextBodyView(context, null, 0, 6, null);
            textBodyView.setTag("TAG.CARD_NUMBER_TEXT");
            if (this.shade == BackgroundType.LIGHT) {
                TextViewCompat.m28767o(textBodyView, R.style.f189957a);
            } else {
                TextViewCompat.m28767o(textBodyView, R.style.f189958b);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388629;
            layoutParams.setMargins(0, 0, ViewExtensions.m166274d(textBodyView, R.dimen.f189837p), 0);
            Unit unit = Unit.f175455a;
            addView(textBodyView, layoutParams);
        }
        MoneySourceFormatter moneySourceFormatter = MoneySourceFormatter.f190644a;
        textBodyView.setText(moneySourceFormatter.m166553a(charSequence.toString()));
        textBodyView.setContentDescription(textBodyView.getContext().getString(R.string.f189952b, CollectionsKt.m151091E0(StringsKt.m158072H1(moneySourceFormatter.m166554b(charSequence.toString())), " ", null, null, 0, null, null, 62, null)));
    }

    public final void setCardViewModel(@NotNull CardDetailsModel model) {
        Intrinsics.m151744j(model, "model");
        this.shade = model.getShade();
        setCardNumber(model.getCardNumber());
        setCardExpiryDate(model.getCardExpiryDate());
        setBankLogoImage(model.getBankLogo());
        setBackground(model.getBackground());
        this.fullExpiryDateString = model.getFullExpiryDateString();
        ImageModel frontImage = model.getFrontImage();
        if (frontImage != null) {
            setTextColor(frontImage.getTextColor());
            Integer loadingPlaceholderColor = frontImage.getLoadingPlaceholderColor();
            if (loadingPlaceholderColor != null) {
                int iIntValue = loadingPlaceholderColor.intValue();
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iIntValue);
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(getResources().getDimension(R.dimen.f189831j));
                setBackground(gradientDrawable);
            }
        }
    }

    public final void setProgress(boolean z2) {
        ProgressBar progressBar = (ProgressBar) findViewWithTag("TAG.PROGRESS");
        if (progressBar == null) {
            progressBar = new ProgressBar(getContext());
            progressBar.setTag("TAG.PROGRESS");
            progressBar.setIndeterminate(true);
            addView(progressBar, new FrameLayout.LayoutParams(-2, -2, 17));
        }
        ViewExtensions.m166278h(progressBar, z2);
    }

    public final void setTextColor(@Nullable Integer num) {
        this.textColor = num;
        if (num != null) {
            int iIntValue = num.intValue();
            View viewFindViewWithTag = findViewWithTag("TAG.CARD_NUMBER_TEXT");
            TextBodyView textBodyView = viewFindViewWithTag instanceof TextBodyView ? (TextBodyView) viewFindViewWithTag : null;
            if (textBodyView != null) {
                textBodyView.setTextColor(iIntValue);
            }
            View viewFindViewWithTag2 = findViewWithTag("TAG.CARD_EXPIRY_DATE");
            TextBodyView textBodyView2 = viewFindViewWithTag2 instanceof TextBodyView ? (TextBodyView) viewFindViewWithTag2 : null;
            if (textBodyView2 != null) {
                textBodyView2.setTextColor(iIntValue);
            }
        }
    }
}
