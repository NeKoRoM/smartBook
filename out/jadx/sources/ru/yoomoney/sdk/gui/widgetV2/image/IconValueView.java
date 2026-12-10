package ru.yoomoney.sdk.gui.widgetV2.image;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.drawable.TextDrawable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.color.ColorStateSetKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0018\u0010\u0019R.\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010%\u001a\u0004\u0018\u00010 8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010'\u001a\u0004\u0018\u00010 8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$¨\u0006("}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/image/IconValueView;", "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "value", "Landroid/graphics/drawable/Drawable;", "l", "(Ljava/lang/CharSequence;)Landroid/graphics/drawable/Drawable;", "Landroid/content/res/TypedArray;", "a", "", "h", "(Landroid/content/res/TypedArray;)V", "", "enabled", "setEnabled", "(Z)V", CampaignEx.JSON_KEY_AD_K, "()Landroid/graphics/drawable/Drawable;", "u", "Ljava/lang/CharSequence;", "getValue", "()Ljava/lang/CharSequence;", "setValue", "(Ljava/lang/CharSequence;)V", "Landroid/content/res/ColorStateList;", "v", "Landroid/content/res/ColorStateList;", "getBackgroundColor", "()Landroid/content/res/ColorStateList;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "getImageColor", "imageColor", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class IconValueView extends AbstractIconImageView {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private CharSequence value;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final ColorStateList backgroundColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconValueView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
    }

    public /* synthetic */ IconValueView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? R.attr.f189807y : i3);
    }

    /* JADX INFO: renamed from: l */
    private final Drawable m166660l(CharSequence value) {
        float dimension = getResources().getDimension(R.dimen.f189841t);
        ColorStateList imageTintColor = getImageTintColor();
        return new TextDrawable(value, dimension, imageTintColor != null ? Integer.valueOf(m166647f(imageTintColor)) : null, Typeface.create("sans-serif-medium", 0));
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView
    @Nullable
    /* JADX INFO: renamed from: getBackgroundColor, reason: from getter */
    protected ColorStateList getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String() {
        return this.backgroundColor;
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView
    @Nullable
    protected ColorStateList getImageColor() {
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        return ColorStateSetKt.m166249i(context);
    }

    @Nullable
    public final CharSequence getValue() {
        return this.value;
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView
    /* JADX INFO: renamed from: h */
    protected void mo166648h(TypedArray a3) {
        Intrinsics.m151744j(a3, "a");
        setValue(a3.getText(R.styleable.f189977C2));
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView
    /* JADX INFO: renamed from: k */
    protected Drawable mo166650k() {
        return m166660l(this.value);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        setImage(m166660l(this.value));
    }

    public final void setValue(@Nullable CharSequence charSequence) {
        this.value = charSequence;
        setImage(m166660l(charSequence));
    }
}
