package ru.yoomoney.sdk.gui.widget.button;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.widget.avatar.AvatarView;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\bR.\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001d\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001e"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/button/ToastLoginView;", "Landroid/widget/LinearLayout;", "Lru/yoomoney/sdk/gui/widget/avatar/AvatarView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lru/yoomoney/sdk/gui/widget/avatar/AvatarView;", "avatarView", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "accountNameView", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "actionButton", "Landroid/graphics/drawable/Drawable;", "value", "f", "Landroid/graphics/drawable/Drawable;", "getAvatarDrawable", "()Landroid/graphics/drawable/Drawable;", "setAvatarDrawable", "(Landroid/graphics/drawable/Drawable;)V", "avatarDrawable", "", "getAccountName", "()Ljava/lang/String;", "setAccountName", "(Ljava/lang/String;)V", "accountName", "getActionText", "setActionText", "actionText", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ToastLoginView extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AvatarView avatarView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TextView accountNameView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final TextView actionButton;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Drawable avatarDrawable;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.gui.widget.button.ToastLoginView$1 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"", "color", "Landroid/graphics/drawable/Drawable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Landroid/graphics/drawable/Drawable;"}, m150672k = 3, m150673mv = {1, 7, 1})
    final class C269551 extends Lambda implements Function1<Integer, Drawable> {

        /* JADX INFO: renamed from: g */
        final /* synthetic */ Context f190428g;

        /* JADX INFO: renamed from: b */
        public final Drawable m166419b(int i3) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            Context context = this.f190428g;
            gradientDrawable.setColor(i3);
            gradientDrawable.setCornerRadius(context.getResources().getDimension(R.dimen.f189832k));
            return gradientDrawable;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m166419b(((Number) obj).intValue());
        }
    }

    @NotNull
    public final String getAccountName() {
        return this.accountNameView.getText().toString();
    }

    @NotNull
    public final String getActionText() {
        return this.actionButton.getText().toString();
    }

    @Nullable
    public final Drawable getAvatarDrawable() {
        return this.avatarDrawable;
    }

    public final void setAccountName(@NotNull String value) {
        Intrinsics.m151744j(value, "value");
        this.accountNameView.setText(value);
    }

    public final void setActionText(@NotNull String value) {
        Intrinsics.m151744j(value, "value");
        this.actionButton.setText(value);
    }

    public final void setAvatarDrawable(@Nullable Drawable drawable) {
        this.avatarDrawable = drawable;
        this.avatarView.setDrawable(drawable);
    }
}
