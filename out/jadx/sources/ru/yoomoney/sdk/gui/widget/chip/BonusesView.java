package ru.yoomoney.sdk.gui.widget.chip;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005R.\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR.\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u0014\u0010\u001c\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/chip/BonusesView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "bonusValue", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/graphics/drawable/Drawable;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "icon", "c", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getEmptyValue", "setEmptyValue", "emptyValue", "Landroid/widget/ImageView;", "getBonusesIconView", "()Landroid/widget/ImageView;", "bonusesIconView", "Landroidx/appcompat/widget/AppCompatTextView;", "getBonusesCountText", "()Landroidx/appcompat/widget/AppCompatTextView;", "bonusesCountText", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BonusesView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Drawable icon;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String value;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String emptyValue;

    private final AppCompatTextView getBonusesCountText() {
        View viewFindViewById = findViewById(R.id.f189918q0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.ym_bonuses_value)");
        return (AppCompatTextView) viewFindViewById;
    }

    private final ImageView getBonusesIconView() {
        View viewFindViewById = findViewById(R.id.f189916p0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.ym_bonuses_icon)");
        return (ImageView) viewFindViewById;
    }

    /* JADX INFO: renamed from: k */
    private final String m166423k(String bonusValue) {
        if (bonusValue == null || StringsKt.m158041n0(bonusValue) || Intrinsics.m151739e(bonusValue, BigDecimal.ZERO.toString())) {
            return this.emptyValue;
        }
        return bonusValue.length() > 3 ? StringsKt.m158067C1(CollectionsKt.m151091E0(StringsKt.m158076u1(StringsKt.m158067C1(bonusValue).toString(), 3), " ", null, null, 0, null, null, 62, null)).toString() : bonusValue;
    }

    @Nullable
    public final String getEmptyValue() {
        return this.emptyValue;
    }

    @Nullable
    public final Drawable getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getValue() {
        return this.value;
    }

    public final void setEmptyValue(@Nullable String str) {
        this.emptyValue = str;
    }

    public final void setIcon(@Nullable Drawable drawable) {
        Unit unit;
        this.icon = drawable;
        if (drawable != null) {
            getBonusesIconView().setImageDrawable(drawable);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            ViewExtensions.m166275e(this);
        }
    }

    public final void setValue(@Nullable String str) {
        this.value = str;
        if (!Intrinsics.m151739e(str, this.emptyValue)) {
            str = m166423k(str);
        }
        if (Intrinsics.m151739e(str, this.emptyValue)) {
            ViewExtensions.m166275e(getBonusesIconView());
        } else {
            ViewExtensions.m166279i(getBonusesIconView());
        }
        if (str != null) {
            getBonusesCountText().setText(str);
        }
    }
}
