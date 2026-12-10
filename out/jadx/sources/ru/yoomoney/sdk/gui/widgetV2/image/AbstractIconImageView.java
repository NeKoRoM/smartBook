package ru.yoomoney.sdk.gui.widgetV2.image;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.drawable.ShapedDrawable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.TypedArrayExtensions;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b$\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0001fB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b\"\u0010#J\u0013\u0010%\u001a\u00020\u0007*\u00020$H\u0005¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000bH\u0002¢\u0006\u0004\b,\u0010\rJ\u001b\u0010.\u001a\u0004\u0018\u00010!2\b\u0010-\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020!2\u0006\u0010-\u001a\u00020!2\u0006\u00100\u001a\u00020!H\u0002¢\u0006\u0004\b1\u00102R\u0014\u00104\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00103R\u0014\u00106\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u00108\u001a\u0004\u0018\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00107R\u0016\u00109\u001a\u0004\u0018\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00107R\u0016\u0010:\u001a\u0004\u0018\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00107R\u0016\u0010;\u001a\u0004\u0018\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00107R\u0016\u0010<\u001a\u0004\u0018\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00107R\u001c\u0010@\u001a\u0004\u0018\u00010$8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b,\u0010=\u001a\u0004\b>\u0010?R\u001c\u0010B\u001a\u0004\u0018\u00010$8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\"\u0010=\u001a\u0004\bA\u0010?R$\u0010I\u001a\u0004\u0018\u00010C8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR/\u0010P\u001a\u0004\u0018\u00010!2\b\u0010J\u001a\u0004\u0018\u00010!8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010#\"\u0004\bN\u0010OR.\u0010V\u001a\u0004\u0018\u00010$2\b\u0010Q\u001a\u0004\u0018\u00010$8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010=\u001a\u0004\bS\u0010?\"\u0004\bT\u0010UR.\u0010Z\u001a\u0004\u0018\u00010$2\b\u0010Q\u001a\u0004\u0018\u00010$8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010=\u001a\u0004\bX\u0010?\"\u0004\bY\u0010UR\u0018\u0010\\\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010DR/\u0010`\u001a\u0004\u0018\u00010!2\b\u0010J\u001a\u0004\u0018\u00010!8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b]\u0010L\u001a\u0004\b^\u0010#\"\u0004\b_\u0010OR\u0018\u0010a\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010DR/\u0010e\u001a\u0004\u0018\u00010!2\b\u0010J\u001a\u0004\u0018\u00010!8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bb\u0010L\u001a\u0004\bc\u0010#\"\u0004\bd\u0010O¨\u0006g"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "Landroid/view/ViewGroup;", "Lru/yoomoney/sdk/gui/widgetV2/image/HasImage;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "i", "()V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "l", "t", "r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "onLayout", "(ZIIII)V", "enabled", "setEnabled", "(Z)V", "Landroid/content/res/TypedArray;", "a", "h", "(Landroid/content/res/TypedArray;)V", "Landroid/graphics/drawable/Drawable;", CampaignEx.JSON_KEY_AD_K, "()Landroid/graphics/drawable/Drawable;", "Landroid/content/res/ColorStateList;", "f", "(Landroid/content/res/ColorStateList;)I", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "size", "g", "(Landroid/view/View;I)V", "j", "icon", "e", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "bg", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "I", "imageSize", "c", "badgeSize", "Landroid/graphics/drawable/Drawable;", "imageShape", "imageShapeWithBrBadge", "imageShapeWithTrBadge", "imageShapeWithTrBrBadge", "imageBackground", "Landroid/content/res/ColorStateList;", "getImageColor", "()Landroid/content/res/ColorStateList;", "imageColor", "getBackgroundColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "setImageView", "(Landroid/widget/ImageView;)V", "imageView", "<set-?>", "m", "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView$ImageViewProperty;", "getImage", "setImage", "(Landroid/graphics/drawable/Drawable;)V", "image", "value", C13832nb.f102296q, "getImageTintColor", "setImageTintColor", "(Landroid/content/res/ColorStateList;)V", "imageTintColor", "o", "getBackgroundTintColor", "setBackgroundTintColor", "backgroundTintColor", TtmlNode.TAG_P, "badgeIconView", CampaignEx.JSON_KEY_AD_Q, "getBadge", "setBadge", "badge", "notifyBadgeIconView", "s", "getNotifyBadge", "setNotifyBadge", "notifyBadge", "ImageViewProperty", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class AbstractIconImageView extends ViewGroup implements HasImage {

    /* JADX INFO: renamed from: t */
    static final /* synthetic */ KProperty[] f190699t = {Reflection.m151771f(new MutablePropertyReference1Impl(AbstractIconImageView.class, "image", "getImage()Landroid/graphics/drawable/Drawable;", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(AbstractIconImageView.class, "badge", "getBadge()Landroid/graphics/drawable/Drawable;", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(AbstractIconImageView.class, "notifyBadge", "getNotifyBadge()Landroid/graphics/drawable/Drawable;", 0))};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int imageSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int badgeSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Drawable imageShape;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Drawable imageShapeWithBrBadge;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Drawable imageShapeWithTrBadge;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Drawable imageShapeWithTrBrBadge;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Drawable imageBackground;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ColorStateList imageColor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ColorStateList backgroundColor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private ImageView imageView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ImageViewProperty image;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private ColorStateList imageTintColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private ColorStateList backgroundTintColor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private ImageView badgeIconView;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final ImageViewProperty badge;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private ImageView notifyBadgeIconView;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final ImageViewProperty notifyBadge;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B/\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u00022\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J.\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00022\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR+\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001e¨\u0006 "}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView$ImageViewProperty;", "Lkotlin/properties/ReadWriteProperty;", "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "Landroid/graphics/drawable/Drawable;", "", "viewId", "Lkotlin/Function2;", "Landroid/widget/ImageView;", "", "onUpdateView", "<init>", "(ILkotlin/jvm/functions/Function2;)V", "Landroid/content/Context;", "context", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Landroid/widget/ImageView;", "thisRef", "Lkotlin/reflect/KProperty;", "property", "a", "(Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;Lkotlin/reflect/KProperty;)Landroid/graphics/drawable/Drawable;", "value", "c", "(Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;Lkotlin/reflect/KProperty;Landroid/graphics/drawable/Drawable;)V", "I", "getViewId", "()I", "Lkotlin/jvm/functions/Function2;", "getOnUpdateView", "()Lkotlin/jvm/functions/Function2;", "Landroid/graphics/drawable/Drawable;", "image", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    private static final class ImageViewProperty implements ReadWriteProperty<AbstractIconImageView, Drawable> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int viewId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Function2 onUpdateView;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private Drawable image;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView$ImageViewProperty$1 */
        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"Landroid/widget/ImageView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/graphics/drawable/Drawable;", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
        final class C269901 extends Lambda implements Function2<ImageView, Drawable, Unit> {

            /* JADX INFO: renamed from: g */
            public static final C269901 f190720g = new C269901();

            C269901() {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m166654b(ImageView view, Drawable drawable) {
                Intrinsics.m151744j(view, "view");
                view.setImageDrawable(drawable);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m166654b((ImageView) obj, (Drawable) obj2);
                return Unit.f175455a;
            }
        }

        public ImageViewProperty(int i3, Function2 onUpdateView) {
            Intrinsics.m151744j(onUpdateView, "onUpdateView");
            this.viewId = i3;
            this.onUpdateView = onUpdateView;
        }

        /* JADX INFO: renamed from: b */
        private final ImageView m166651b(Context context) {
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            return imageView;
        }

        @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Drawable getValue(AbstractIconImageView thisRef, KProperty property) {
            Intrinsics.m151744j(thisRef, "thisRef");
            Intrinsics.m151744j(property, "property");
            return this.image;
        }

        @Override // kotlin.properties.ReadWriteProperty
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void setValue(AbstractIconImageView thisRef, KProperty property, Drawable value) {
            Intrinsics.m151744j(thisRef, "thisRef");
            Intrinsics.m151744j(property, "property");
            this.image = value;
            if (value == null) {
                View viewFindViewById = thisRef.findViewById(this.viewId);
                if (viewFindViewById != null) {
                    thisRef.removeView(viewFindViewById);
                    this.onUpdateView.invoke((ImageView) viewFindViewById, this.image);
                    return;
                }
                return;
            }
            ImageView imageViewM166651b = (ImageView) thisRef.findViewById(this.viewId);
            if (imageViewM166651b == null) {
                Context context = thisRef.getContext();
                Intrinsics.m151743i(context, "thisRef.context");
                imageViewM166651b = m166651b(context);
                imageViewM166651b.setId(this.viewId);
                thisRef.addView(imageViewM166651b, new ViewGroup.LayoutParams(-2, -2));
            }
            this.onUpdateView.invoke(imageViewM166651b, this.image);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractIconImageView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.image = new ImageViewProperty(R.id.f189867I, new Function2<ImageView, Drawable, Unit>() { // from class: ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView$image$2
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m166657b(ImageView view, Drawable drawable) {
                Intrinsics.m151744j(view, "view");
                AbstractIconImageView abstractIconImageView = this.f190723g;
                if (drawable == null) {
                    view = null;
                }
                abstractIconImageView.setImageView(view);
                this.f190723g.mo166649i();
                this.f190723g.m166646j();
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m166657b((ImageView) obj, (Drawable) obj2);
                return Unit.f175455a;
            }
        });
        this.badge = new ImageViewProperty(R.id.f189895f, new Function2<ImageView, Drawable, Unit>() { // from class: ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView$badge$2
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m166655b(ImageView view, Drawable drawable) {
                Intrinsics.m151744j(view, "view");
                AbstractIconImageView abstractIconImageView = this.f190721g;
                if (drawable == null) {
                    view = null;
                }
                abstractIconImageView.badgeIconView = view;
                this.f190721g.m166646j();
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m166655b((ImageView) obj, (Drawable) obj2);
                return Unit.f175455a;
            }
        });
        this.notifyBadge = new ImageViewProperty(R.id.f189873O, new Function2<ImageView, Drawable, Unit>() { // from class: ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView$notifyBadge$2
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m166658b(ImageView view, Drawable drawable) {
                Intrinsics.m151744j(view, "view");
                if (drawable == null) {
                    this.f190724g.notifyBadgeIconView = null;
                } else {
                    this.f190724g.notifyBadgeIconView = view;
                }
                this.f190724g.m166646j();
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m166658b((ImageView) obj, (Drawable) obj2);
                return Unit.f175455a;
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.f190164p2, i3, 0);
        Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…          0\n            )");
        this.imageSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f190214z2, 0);
        this.badgeSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f190184t2, 0);
        this.imageShape = TypedArrayExtensions.m166270a(typedArrayObtainStyledAttributes, context, R.styleable.f190194v2);
        this.imageShapeWithBrBadge = TypedArrayExtensions.m166270a(typedArrayObtainStyledAttributes, context, R.styleable.f190199w2);
        this.imageShapeWithTrBadge = TypedArrayExtensions.m166270a(typedArrayObtainStyledAttributes, context, R.styleable.f190209y2);
        this.imageShapeWithTrBrBadge = TypedArrayExtensions.m166270a(typedArrayObtainStyledAttributes, context, R.styleable.f190204x2);
        Drawable drawableM166270a = TypedArrayExtensions.m166270a(typedArrayObtainStyledAttributes, context, R.styleable.f190174r2);
        if (drawableM166270a != null) {
            ColorStateList backgroundColor = getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String();
            if (backgroundColor == null || DrawableExtensions.m166260b(drawableM166270a, backgroundColor) == null) {
                DrawableExtensions.m166259a(drawableM166270a, 0);
            }
        } else {
            drawableM166270a = null;
        }
        this.imageBackground = drawableM166270a;
        setImageTintColor(typedArrayObtainStyledAttributes.getColorStateList(R.styleable.f189967A2));
        setImage(TypedArrayExtensions.m166270a(typedArrayObtainStyledAttributes, context, R.styleable.f190169q2));
        setBadge(TypedArrayExtensions.m166270a(typedArrayObtainStyledAttributes, context, R.styleable.f190179s2));
        setNotifyBadge(TypedArrayExtensions.m166270a(typedArrayObtainStyledAttributes, context, R.styleable.f190189u2));
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f189972B2, true));
        mo166648h(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        setClipToPadding(false);
    }

    /* JADX INFO: renamed from: d */
    private final Drawable m166643d(Drawable icon, final Drawable bg) {
        return new ShapedDrawable(icon, new Function1<Canvas, Unit>() { // from class: ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView$cutBackground$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m166656b(Canvas canvas) {
                Intrinsics.m151744j(canvas, "canvas");
                int iAbs = Math.abs(canvas.getWidth() - canvas.getHeight()) / 2;
                if (canvas.getWidth() > canvas.getHeight()) {
                    bg.setBounds(0, 0 - iAbs, canvas.getWidth(), canvas.getHeight() + iAbs);
                } else {
                    bg.setBounds(0 - iAbs, 0, canvas.getWidth() + iAbs, canvas.getHeight());
                }
                bg.draw(canvas);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m166656b((Canvas) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: e */
    private final Drawable m166644e(Drawable icon) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        if (icon == null) {
            return null;
        }
        if (getBadge() != null && getNotifyBadge() == null && (drawable4 = this.imageShapeWithBrBadge) != null) {
            return m166643d(icon, drawable4);
        }
        if (getBadge() == null && getNotifyBadge() != null && (drawable3 = this.imageShapeWithTrBadge) != null) {
            return m166643d(icon, drawable3);
        }
        if (getBadge() == null || getNotifyBadge() == null || (drawable2 = this.imageShapeWithTrBrBadge) == null) {
            return (getBadge() == null && getNotifyBadge() == null && (drawable = this.imageShape) != null) ? m166643d(icon, drawable) : icon;
        }
        return m166643d(icon, drawable2);
    }

    /* JADX INFO: renamed from: g */
    private final void m166645g(View view, int size) {
        view.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX INFO: renamed from: j */
    public final void m166646j() {
        Drawable drawableM166259a;
        Drawable drawable = this.imageBackground;
        if (getBackgroundTintColor() == null) {
            drawable = null;
        }
        if (drawable != null) {
            ColorStateList backgroundTintColor = getBackgroundTintColor();
            Intrinsics.m151741g(backgroundTintColor);
            drawableM166259a = DrawableExtensions.m166259a(drawable, m166647f(backgroundTintColor));
            if (drawableM166259a == null) {
                drawableM166259a = this.imageBackground;
            }
        } else {
            drawableM166259a = this.imageBackground;
        }
        ImageView imageView = this.imageView;
        if (imageView != null) {
            imageView.setImageDrawable(m166644e(mo166650k()));
            imageView.setBackground(m166644e(drawableM166259a));
        }
        ImageView imageView2 = this.badgeIconView;
        if (imageView2 != null) {
            imageView2.setImageDrawable(getBadge());
        }
        ImageView imageView3 = this.notifyBadgeIconView;
        if (imageView3 != null) {
            imageView3.setImageDrawable(getNotifyBadge());
        }
    }

    /* JADX INFO: renamed from: f */
    protected final int m166647f(ColorStateList colorStateList) {
        Intrinsics.m151744j(colorStateList, "<this>");
        return colorStateList.getColorForState(new int[]{isEnabled() ? android.R.attr.state_enabled : -16842910}, 0);
    }

    @Nullable
    /* JADX INFO: renamed from: getBackgroundColor, reason: from getter */
    protected ColorStateList getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String() {
        return this.backgroundColor;
    }

    @Nullable
    public final ColorStateList getBackgroundTintColor() {
        ColorStateList colorStateList = this.backgroundTintColor;
        return colorStateList == null ? getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String() : colorStateList;
    }

    @Nullable
    public final Drawable getBadge() {
        return this.badge.getValue(this, f190699t[1]);
    }

    @Nullable
    public Drawable getImage() {
        return this.image.getValue(this, f190699t[0]);
    }

    @Nullable
    protected ColorStateList getImageColor() {
        return this.imageColor;
    }

    @Nullable
    public final ColorStateList getImageTintColor() {
        ColorStateList colorStateList = this.imageTintColor;
        return colorStateList == null ? getImageColor() : colorStateList;
    }

    @Nullable
    protected final ImageView getImageView() {
        return this.imageView;
    }

    @Nullable
    public final Drawable getNotifyBadge() {
        return this.notifyBadge.getValue(this, f190699t[2]);
    }

    /* JADX INFO: renamed from: h */
    protected void mo166648h(TypedArray a3) {
        Intrinsics.m151744j(a3, "a");
    }

    /* JADX INFO: renamed from: i */
    protected void mo166649i() {
    }

    /* JADX INFO: renamed from: k */
    protected Drawable mo166650k() {
        Drawable image = getImage();
        if (getImageTintColor() == null) {
            image = null;
        }
        if (image != null) {
            ColorStateList imageTintColor = getImageTintColor();
            Intrinsics.m151741g(imageTintColor);
            Drawable drawableM166259a = DrawableExtensions.m166259a(image, m166647f(imageTintColor));
            if (drawableM166259a != null) {
                return drawableM166259a;
            }
        }
        return getImage();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l2, int t2, int r2, int b3) {
        int paddingStart = getPaddingStart() + this.imageSize;
        int paddingTop = getPaddingTop() + this.imageSize;
        ImageView imageView = this.imageView;
        if (imageView != null) {
            imageView.layout(getPaddingStart(), getPaddingTop(), paddingStart, paddingTop);
        }
        ImageView imageView2 = this.badgeIconView;
        if (imageView2 != null) {
            int i3 = this.badgeSize;
            imageView2.layout(paddingStart - i3, paddingTop - i3, paddingStart, paddingTop);
        }
        ImageView imageView3 = this.notifyBadgeIconView;
        if (imageView3 != null) {
            imageView3.layout(paddingStart - this.badgeSize, getPaddingTop(), paddingStart, getPaddingTop() + this.badgeSize);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        ImageView imageView = this.imageView;
        if (imageView != null) {
            m166645g(imageView, this.imageSize);
        }
        ImageView imageView2 = this.badgeIconView;
        if (imageView2 != null) {
            m166645g(imageView2, this.badgeSize);
        }
        ImageView imageView3 = this.notifyBadgeIconView;
        if (imageView3 != null) {
            m166645g(imageView3, this.badgeSize);
        }
        setMeasuredDimension(View.resolveSize(Math.max(getPaddingStart() + getPaddingEnd() + this.imageSize, getMinimumWidth()), widthMeasureSpec), View.resolveSize(Math.max(getPaddingTop() + getPaddingBottom() + this.imageSize, getMinimumHeight()), heightMeasureSpec));
    }

    public final void setBackgroundTintColor(@Nullable ColorStateList colorStateList) {
        this.backgroundTintColor = colorStateList;
        mo166649i();
        m166646j();
    }

    public final void setBadge(@Nullable Drawable drawable) {
        this.badge.setValue(this, f190699t[1], drawable);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        m166646j();
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.image.HasImage
    public void setImage(@Nullable Drawable drawable) {
        this.image.setValue(this, f190699t[0], drawable);
    }

    public final void setImageTintColor(@Nullable ColorStateList colorStateList) {
        this.imageTintColor = colorStateList;
        mo166649i();
        m166646j();
    }

    protected final void setImageView(@Nullable ImageView imageView) {
        this.imageView = imageView;
    }

    public final void setNotifyBadge(@Nullable Drawable drawable) {
        this.notifyBadge.setValue(this, f190699t[2], drawable);
    }
}
