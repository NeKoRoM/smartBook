package ru.yoomoney.sdk.gui.widgetV2.card;

import android.graphics.drawable.Drawable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.impl.C23480G2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.BankCardViewKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\"\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010&\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b \u0010$\u001a\u0004\b\u001b\u0010%R\u0019\u0010)\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010%R\u0019\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u0017\u001a\u0004\b\u001e\u0010\u0004¨\u0006,"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/card/CardDetailsModel;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/graphics/drawable/Drawable;", "a", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", C23480G2.f163257g, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "getShowContactlessIcon", "()Z", "showContactlessIcon", "c", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, BankCardViewKt.EXTRA_CARD_NUMBER, "cardExpiryDate", "e", "bankLogo", "Lru/yoomoney/sdk/gui/widgetV2/card/BackgroundType;", "f", "Lru/yoomoney/sdk/gui/widgetV2/card/BackgroundType;", "g", "()Lru/yoomoney/sdk/gui/widgetV2/card/BackgroundType;", "shade", "Lru/yoomoney/sdk/gui/widgetV2/card/ImageModel;", "Lru/yoomoney/sdk/gui/widgetV2/card/ImageModel;", "()Lru/yoomoney/sdk/gui/widgetV2/card/ImageModel;", "frontImage", "h", "getBackImage", "backImage", "i", "fullExpiryDateString", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class CardDetailsModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Drawable background;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean showContactlessIcon;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String cardNumber;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String cardExpiryDate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final Drawable bankLogo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final BackgroundType shade;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final ImageModel frontImage;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final ImageModel backImage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final String fullExpiryDateString;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Drawable getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Drawable getBankLogo() {
        return this.bankLogo;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCardExpiryDate() {
        return this.cardExpiryDate;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCardNumber() {
        return this.cardNumber;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ImageModel getFrontImage() {
        return this.frontImage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardDetailsModel)) {
            return false;
        }
        CardDetailsModel cardDetailsModel = (CardDetailsModel) other;
        return Intrinsics.m151739e(this.background, cardDetailsModel.background) && this.showContactlessIcon == cardDetailsModel.showContactlessIcon && Intrinsics.m151739e(this.cardNumber, cardDetailsModel.cardNumber) && Intrinsics.m151739e(this.cardExpiryDate, cardDetailsModel.cardExpiryDate) && Intrinsics.m151739e(this.bankLogo, cardDetailsModel.bankLogo) && this.shade == cardDetailsModel.shade && Intrinsics.m151739e(this.frontImage, cardDetailsModel.frontImage) && Intrinsics.m151739e(this.backImage, cardDetailsModel.backImage) && Intrinsics.m151739e(this.fullExpiryDateString, cardDetailsModel.fullExpiryDateString);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getFullExpiryDateString() {
        return this.fullExpiryDateString;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final BackgroundType getShade() {
        return this.shade;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    public int hashCode() {
        int iHashCode = this.background.hashCode() * 31;
        boolean z2 = this.showContactlessIcon;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = (iHashCode + r2) * 31;
        String str = this.cardNumber;
        int iHashCode2 = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cardExpiryDate;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Drawable drawable = this.bankLogo;
        int iHashCode4 = (((iHashCode3 + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.shade.hashCode()) * 31;
        ImageModel imageModel = this.frontImage;
        int iHashCode5 = (iHashCode4 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        ImageModel imageModel2 = this.backImage;
        int iHashCode6 = (iHashCode5 + (imageModel2 == null ? 0 : imageModel2.hashCode())) * 31;
        String str3 = this.fullExpiryDateString;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "CardDetailsModel(background=" + this.background + ", showContactlessIcon=" + this.showContactlessIcon + ", cardNumber=" + this.cardNumber + ", cardExpiryDate=" + this.cardExpiryDate + ", bankLogo=" + this.bankLogo + ", shade=" + this.shade + ", frontImage=" + this.frontImage + ", backImage=" + this.backImage + ", fullExpiryDateString=" + this.fullExpiryDateString + ')';
    }
}
