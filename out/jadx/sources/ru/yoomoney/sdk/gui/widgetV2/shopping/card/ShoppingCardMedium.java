package ru.yoomoney.sdk.gui.widgetV2.shopping.card;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.GuiContextExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.text.TextCaption1View;
import ru.yoomoney.sdk.gui.widget.text.TextCaption2View;
import ru.yoomoney.sdk.gui.widgetV2.sticker.StickerView;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R.\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR.\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\b\u001a\u0004\u0018\u00010\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R*\u0010\u001d\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\u0006R*\u0010!\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010\u0006R*\u0010$\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001e\"\u0004\b%\u0010\u0006R*\u0010'\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010\u0006Rd\u00103\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0004\u0018\u00010)2#\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0004\u0018\u00010)8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R.\u00107\u001a\u0004\u0018\u00010\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0012\u001a\u0004\b5\u0010\u0014\"\u0004\b6\u0010\u0016R:\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001082\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001088\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010E\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010BR\u0014\u0010G\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010BR\u0014\u0010K\u001a\u00020H8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020H8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010JR\u0014\u0010O\u001a\u00020H8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010JR\u0014\u0010S\u001a\u00020P8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0014\u0010U\u001a\u00020P8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010RR\u0014\u0010Y\u001a\u00020V8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR$\u0010\\\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bZ\u0010\u001e\"\u0004\b[\u0010\u0006¨\u0006]"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/shopping/card/ShoppingCardMedium;", "Lru/yoomoney/sdk/gui/widgetV2/shopping/card/ShoppingCardBaseMedium;", "", "enabled", "", "setEnabled", "(Z)V", "Landroid/graphics/drawable/Drawable;", "value", "o", "Landroid/graphics/drawable/Drawable;", "getImage", "()Landroid/graphics/drawable/Drawable;", "setImage", "(Landroid/graphics/drawable/Drawable;)V", "image", "", TtmlNode.TAG_P, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "title", CampaignEx.JSON_KEY_AD_Q, "getValue", "setValue", "r", "Z", "isOfferVisible", "()Z", "setOfferVisible", "s", "isCreditVisible", "setCreditVisible", "t", "isPercentVisible", "setPercentVisible", "u", "isLink", "setLink", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "isEnabled", "v", "Lkotlin/jvm/functions/Function1;", "getBookmarkListener", "()Lkotlin/jvm/functions/Function1;", "setBookmarkListener", "(Lkotlin/jvm/functions/Function1;)V", "bookmarkListener", "w", "getAdvertisingText", "setAdvertisingText", "advertisingText", "Lkotlin/Function0;", "x", "Lkotlin/jvm/functions/Function0;", "getAdvertisingListener", "()Lkotlin/jvm/functions/Function0;", "setAdvertisingListener", "(Lkotlin/jvm/functions/Function0;)V", "advertisingListener", "Landroidx/appcompat/widget/AppCompatImageView;", "getPhotoImageView", "()Landroidx/appcompat/widget/AppCompatImageView;", "photoImageView", "getPhotoPlaceholderImageView", "photoPlaceholderImageView", "getBookmarkImageView", "bookmarkImageView", "Lru/yoomoney/sdk/gui/widgetV2/sticker/StickerView;", "getOfferStickerView", "()Lru/yoomoney/sdk/gui/widgetV2/sticker/StickerView;", "offerStickerView", "getCreditStickerView", "creditStickerView", "getPercentStickerView", "percentStickerView", "Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "getTitleTextView", "()Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "titleTextView", "getValueTextView", "valueTextView", "Lru/yoomoney/sdk/gui/widget/text/TextCaption2View;", "getAdvertisingTextView", "()Lru/yoomoney/sdk/gui/widget/text/TextCaption2View;", "advertisingTextView", "m", "setBookmarkEnabled", "isBookmarkEnabled", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ShoppingCardMedium extends ShoppingCardBaseMedium {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Drawable image;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private String value;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean isOfferVisible;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private boolean isCreditVisible;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private boolean isPercentVisible;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private boolean isLink;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private Function1 bookmarkListener;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private String advertisingText;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private Function0 advertisingListener;

    private final TextCaption2View getAdvertisingTextView() {
        View viewFindViewById = findViewById(R.id.f189889c);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.advertisingTextView)");
        return (TextCaption2View) viewFindViewById;
    }

    private final AppCompatImageView getBookmarkImageView() {
        View viewFindViewById = findViewById(R.id.f189901i);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.bookmarkImageView)");
        return (AppCompatImageView) viewFindViewById;
    }

    private final StickerView getCreditStickerView() {
        View viewFindViewById = findViewById(R.id.f189923v);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.creditStickerView)");
        return (StickerView) viewFindViewById;
    }

    private final StickerView getOfferStickerView() {
        View viewFindViewById = findViewById(R.id.f189874P);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.offerStickerView)");
        return (StickerView) viewFindViewById;
    }

    private final StickerView getPercentStickerView() {
        View viewFindViewById = findViewById(R.id.f189876R);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.percentStickerView)");
        return (StickerView) viewFindViewById;
    }

    private final AppCompatImageView getPhotoImageView() {
        View viewFindViewById = findViewById(R.id.f189877S);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.photoImageView)");
        return (AppCompatImageView) viewFindViewById;
    }

    private final AppCompatImageView getPhotoPlaceholderImageView() {
        View viewFindViewById = findViewById(R.id.f189878T);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.photoPlaceholderImageView)");
        return (AppCompatImageView) viewFindViewById;
    }

    private final TextCaption1View getTitleTextView() {
        View viewFindViewById = findViewById(R.id.f189906k0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.titleTextView)");
        return (TextCaption1View) viewFindViewById;
    }

    private final TextCaption1View getValueTextView() {
        View viewFindViewById = findViewById(R.id.f189914o0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.valueTextView)");
        return (TextCaption1View) viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m166888k(Function0 function0, ShoppingCardMedium this$0, View view) {
        Function0 function1;
        Intrinsics.m151744j(this$0, "this$0");
        if (function0 == null || (function1 = this$0.advertisingListener) == null) {
            return;
        }
        function1.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m166889l(Function1 function1, ShoppingCardMedium this$0, View view) {
        Function1 function2;
        Intrinsics.m151744j(this$0, "this$0");
        if (function1 == null || (function2 = this$0.bookmarkListener) == null) {
            return;
        }
        function2.invoke(Boolean.valueOf(this$0.m166890m()));
    }

    @Nullable
    public final Function0<Unit> getAdvertisingListener() {
        return this.advertisingListener;
    }

    @Nullable
    public final String getAdvertisingText() {
        return this.advertisingText;
    }

    @Nullable
    public final Function1<Boolean, Unit> getBookmarkListener() {
        return this.bookmarkListener;
    }

    @Nullable
    public final Drawable getImage() {
        return this.image;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m166890m() {
        return getBookmarkImageView().isEnabled();
    }

    public final void setAdvertisingListener(@Nullable final Function0<Unit> function0) {
        TextCaption2View advertisingTextView = getAdvertisingTextView();
        advertisingTextView.setClickable(true);
        advertisingTextView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widgetV2.shopping.card.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShoppingCardMedium.m166888k(function0, this, view);
            }
        });
        this.advertisingListener = function0;
    }

    public final void setAdvertisingText(@Nullable String str) {
        this.advertisingText = str;
        getAdvertisingTextView().setText(str);
    }

    public final void setBookmarkEnabled(boolean z2) {
        if (z2) {
            getBookmarkImageView().setContentDescription(getContext().getString(R.string.f189954d));
        } else {
            getBookmarkImageView().setContentDescription(getContext().getString(R.string.f189953c));
        }
        getBookmarkImageView().setEnabled(z2);
    }

    public final void setBookmarkListener(@Nullable final Function1<? super Boolean, Unit> function1) {
        getBookmarkLayout().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widgetV2.shopping.card.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShoppingCardMedium.m166889l(function1, this, view);
            }
        });
        this.bookmarkListener = function1;
    }

    public final void setCreditVisible(boolean z2) {
        this.isCreditVisible = z2;
        StickerView creditStickerView = getCreditStickerView();
        if (z2) {
            ViewExtensions.m166279i(creditStickerView);
        } else {
            ViewExtensions.m166275e(creditStickerView);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        setBookmarkVisible(enabled);
        setAlpha(enabled ? 1.0f : 0.3f);
    }

    public final void setImage(@Nullable Drawable drawable) {
        this.image = drawable;
        getPhotoImageView().setImageDrawable(this.image);
        if (drawable != null) {
            ViewExtensions.m166279i(getPhotoImageView());
            ViewExtensions.m166275e(getPhotoPlaceholderImageView());
        } else {
            ViewExtensions.m166275e(getPhotoImageView());
            AppCompatImageView photoPlaceholderImageView = getPhotoPlaceholderImageView();
            photoPlaceholderImageView.setImageDrawable(AppCompatResources.m875b(photoPlaceholderImageView.getContext(), R.drawable.f189847f));
            ViewExtensions.m166279i(photoPlaceholderImageView);
        }
    }

    public final void setLink(boolean z2) {
        this.isLink = z2;
        if (!z2) {
            ViewExtensions.m166279i(getPhotoImageView());
            getValueTextView().setTextColor(ContextCompat.getColor(getContext(), R.color.f189820l));
            AppCompatImageView photoPlaceholderImageView = getPhotoPlaceholderImageView();
            photoPlaceholderImageView.clearColorFilter();
            if (this.image != null) {
                ViewExtensions.m166275e(photoPlaceholderImageView);
                return;
            } else {
                photoPlaceholderImageView.setImageDrawable(AppCompatResources.m875b(photoPlaceholderImageView.getContext(), R.drawable.f189847f));
                return;
            }
        }
        ViewExtensions.m166275e(getPhotoImageView());
        TextCaption1View valueTextView = getValueTextView();
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        valueTextView.setTextColor(GuiContextExtensions.m166265e(context, R.attr.f189784b));
        AppCompatImageView photoPlaceholderImageView2 = getPhotoPlaceholderImageView();
        photoPlaceholderImageView2.setImageDrawable(AppCompatResources.m875b(photoPlaceholderImageView2.getContext(), R.drawable.f189849h));
        Context context2 = photoPlaceholderImageView2.getContext();
        Intrinsics.m151743i(context2, "context");
        photoPlaceholderImageView2.setColorFilter(GuiContextExtensions.m166265e(context2, R.attr.f189784b));
        ViewExtensions.m166279i(photoPlaceholderImageView2);
    }

    public final void setOfferVisible(boolean z2) {
        this.isOfferVisible = z2;
        StickerView offerStickerView = getOfferStickerView();
        if (z2) {
            ViewExtensions.m166279i(offerStickerView);
        } else {
            ViewExtensions.m166275e(offerStickerView);
        }
    }

    public final void setPercentVisible(boolean z2) {
        this.isPercentVisible = z2;
        StickerView percentStickerView = getPercentStickerView();
        if (z2) {
            ViewExtensions.m166279i(percentStickerView);
        } else {
            ViewExtensions.m166275e(percentStickerView);
        }
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
        getTitleTextView().setText(str);
    }

    public final void setValue(@Nullable String str) {
        this.value = str;
        getValueTextView().setText(str);
    }
}
