package ru.yoomoney.sdk.gui.widgetV2.sticker;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.os.ConfigurationCompat;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/sticker/StickerView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "stickerType", "l", "(I)I", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class StickerView extends AppCompatImageView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StickerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        setImageResource(m166894l(context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.f190033N3, i3, 0).getInt(R.styleable.f190038O3, 0)));
    }

    public /* synthetic */ StickerView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    /* JADX INFO: renamed from: l */
    private final int m166894l(int stickerType) {
        String language = ConfigurationCompat.m27427a(getResources().getConfiguration()).m27442d(0).getLanguage();
        if (stickerType == StickerViewType.CASHBACK.ordinal()) {
            if (!Intrinsics.m151739e(language, "en") && Intrinsics.m151739e(language, "ru")) {
                return R.drawable.f189852k;
            }
            return R.drawable.f189851j;
        }
        if (stickerType != StickerViewType.OFFER.ordinal()) {
            if (stickerType == StickerViewType.CREDIT.ordinal()) {
                return R.drawable.f189853l;
            }
            return stickerType == StickerViewType.PERCENT.ordinal() ? R.drawable.f189856o : R.drawable.f189851j;
        }
        if (!Intrinsics.m151739e(language, "en") && Intrinsics.m151739e(language, "ru")) {
            return R.drawable.f189855n;
        }
        return R.drawable.f189854m;
    }
}
