package com.yandex.div.core.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.CallSuper;
import com.bytedance.adsdk.ugeno.NjR.AlY.AbstractC5848a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.R;
import com.yandex.div.core.images.LoadReference;
import com.yandex.div.core.view2.divs.widgets.LoadableImage;
import com.yandex.div.core.view2.drawable.ScaleDrawable;
import com.yandex.div.internal.widget.AspectImageView;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0015\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0014J\u001b\u0010\u001c\u001a\u00020\f2\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010\u000eJ\u0019\u0010!\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b!\u0010\u0014J\u0019\u0010#\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0016H\u0017¢\u0006\u0004\b#\u0010\u0018J\u0017\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u0011H\u0016¢\u0006\u0004\b%\u0010\u0014J\u0019\u0010'\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b'\u0010\u0014J\u001f\u0010+\u001a\u00020\f2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\bH\u0014¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\fH\u0014¢\u0006\u0004\b-\u0010\u000eJ\u000f\u0010.\u001a\u00020\fH\u0014¢\u0006\u0004\b.\u0010\u000eJ\u0017\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\f2\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u000103¢\u0006\u0004\b5\u00106J\u0013\u00107\u001a\u00020\u0011*\u00020\u0011H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020/H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020/2\u0006\u0010;\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010=R$\u0010C\u001a\u0004\u0018\u00010\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010\u0018R$\u0010K\u001a\u0004\u0018\u00010D8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001e\u0010M\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010LR$\u0010U\u001a\u0004\u0018\u00010N8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR.\u0010\\\u001a\u0004\u0018\u00010\u00112\b\u0010V\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\u0014R\u0014\u0010^\u001a\u00020/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010:R\u0014\u0010`\u001a\u00020/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b_\u0010:¨\u0006a"}, m150671d2 = {"Lcom/yandex/div/core/widget/LoadableImageView;", "Lcom/yandex/div/internal/widget/AspectImageView;", "Lcom/yandex/div/core/view2/divs/widgets/LoadableImage;", "Lcom/yandex/div/core/widget/DivExtendableView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", TtmlNode.TAG_P, "()V", "s", "t", "Landroid/graphics/drawable/Drawable;", "drawable", "setPlaceholder", "(Landroid/graphics/drawable/Drawable;)V", "setPreview", "Landroid/graphics/Bitmap;", "bitmap", "(Landroid/graphics/Bitmap;)V", "setImage", "Ljava/util/concurrent/Future;", "task", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/concurrent/Future;)V", "getLoadingTask", "()Ljava/util/concurrent/Future;", "g", "setImageDrawable", "bm", "setImageBitmap", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RATE, "invalidateDrawable", "who", "unscheduleDrawable", "Landroid/view/View;", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "onAttachedToWindow", "onDetachedFromWindow", "", "autoScale", "buildDrawingCache", "(Z)V", "Lkotlin/Function0;", "callback", "setImageChangeCallback", "(Lkotlin/jvm/functions/Function0;)V", "u", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "v", "()Z", "size", "w", "(I)Z", "i", "Landroid/graphics/Bitmap;", "getCurrentBitmapWithoutFilters$div_release", "()Landroid/graphics/Bitmap;", "setCurrentBitmapWithoutFilters$div_release", "currentBitmapWithoutFilters", "Lcom/yandex/div/core/images/LoadReference;", "j", "Lcom/yandex/div/core/images/LoadReference;", "getLoadReference$div_release", "()Lcom/yandex/div/core/images/LoadReference;", "setLoadReference$div_release", "(Lcom/yandex/div/core/images/LoadReference;)V", "loadReference", "Lkotlin/jvm/functions/Function0;", "imageChangeCallback", "Lcom/yandex/div/core/widget/DivViewDelegate;", "l", "Lcom/yandex/div/core/widget/DivViewDelegate;", "getDelegate", "()Lcom/yandex/div/core/widget/DivViewDelegate;", "setDelegate", "(Lcom/yandex/div/core/widget/DivViewDelegate;)V", "delegate", "value", "m", "Landroid/graphics/drawable/Drawable;", "getExternalImage", "()Landroid/graphics/drawable/Drawable;", "setExternalImage", "externalImage", CampaignEx.JSON_KEY_AD_Q, "isImageLoaded", "r", "isImagePreview", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class LoadableImageView extends AspectImageView implements LoadableImage, DivExtendableView {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Bitmap currentBitmapWithoutFilters;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private LoadReference loadReference;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Function0 imageChangeCallback;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private DivViewDelegate delegate;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private Drawable externalImage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadableImageView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX INFO: renamed from: u */
    private final Drawable m122711u(Drawable drawable) {
        if (!m122712v()) {
            return drawable;
        }
        if (!(drawable instanceof BitmapDrawable)) {
            return (Build.VERSION.SDK_INT < 28 || !AbstractC5848a.m56489a(drawable)) ? drawable : new ScaleDrawable(drawable, getContext().getResources().getDisplayMetrics().density);
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        Bitmap bitmap = bitmapDrawable.getBitmap();
        if (bitmap != null) {
            bitmap.setDensity(160);
        }
        bitmapDrawable.setTargetDensity(getContext().getResources().getDisplayMetrics());
        return drawable;
    }

    /* JADX INFO: renamed from: v */
    private final boolean m122712v() {
        return (m122713w(getLayoutParams().width) && m122713w(getLayoutParams().height)) || getImageScale() == AspectImageView.Scale.NO_SCALE;
    }

    /* JADX INFO: renamed from: w */
    private final boolean m122713w(int size) {
        return size == -3 || size == -2;
    }

    @Override // android.view.View
    public void buildDrawingCache(boolean autoScale) {
        DivViewDelegate delegate = getDelegate();
        if (delegate != null) {
            delegate.m122582b(autoScale);
        }
        super.buildDrawingCache(autoScale);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.LoadableImage
    /* JADX INFO: renamed from: g */
    public void mo122359g() {
        setTag(R.id.f131615b, null);
    }

    @Nullable
    /* JADX INFO: renamed from: getCurrentBitmapWithoutFilters$div_release, reason: from getter */
    public final Bitmap getCurrentBitmapWithoutFilters() {
        return this.currentBitmapWithoutFilters;
    }

    @Nullable
    public DivViewDelegate getDelegate() {
        return this.delegate;
    }

    @Nullable
    public final Drawable getExternalImage() {
        return this.externalImage;
    }

    @Nullable
    /* JADX INFO: renamed from: getLoadReference$div_release, reason: from getter */
    public final LoadReference getLoadReference() {
        return this.loadReference;
    }

    @Override // com.yandex.div.core.view2.divs.widgets.LoadableImage
    @Nullable
    public Future<?> getLoadingTask() {
        Object tag = getTag(R.id.f131615b);
        if (tag instanceof Future) {
            return (Future) tag;
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable dr) {
        Drawable drawableInvalidateDrawable;
        Intrinsics.m151744j(dr, "dr");
        DivViewDelegate delegate = getDelegate();
        if (delegate != null && (drawableInvalidateDrawable = delegate.invalidateDrawable(dr)) != null) {
            dr = drawableInvalidateDrawable;
        }
        super.invalidateDrawable(dr);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.LoadableImage
    /* JADX INFO: renamed from: k */
    public void mo122360k(Future task) {
        Intrinsics.m151744j(task, "task");
        setTag(R.id.f131615b, task);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        DivViewDelegate delegate = getDelegate();
        if (delegate != null) {
            delegate.onAttachedToWindow();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        DivViewDelegate delegate = getDelegate();
        if (delegate != null) {
            delegate.onDetachedFromWindow();
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View changedView, int visibility) {
        Intrinsics.m151744j(changedView, "changedView");
        DivViewDelegate delegate = getDelegate();
        if (delegate == null || delegate.onVisibilityChanged(changedView, visibility)) {
            return;
        }
        super.onVisibilityChanged(changedView, visibility);
    }

    /* JADX INFO: renamed from: p */
    public void m122714p() {
        setTag(R.id.f131633t, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: q */
    public boolean m122715q() {
        return Intrinsics.m151739e(getTag(R.id.f131633t), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: r */
    public boolean m122716r() {
        return Intrinsics.m151739e(getTag(R.id.f131633t), Boolean.FALSE);
    }

    /* JADX INFO: renamed from: s */
    public void m122717s() {
        setTag(R.id.f131633t, Boolean.FALSE);
    }

    public final void setCurrentBitmapWithoutFilters$div_release(@Nullable Bitmap bitmap) {
        this.currentBitmapWithoutFilters = bitmap;
    }

    public void setDelegate(@Nullable DivViewDelegate divViewDelegate) {
        this.delegate = divViewDelegate;
    }

    public final void setExternalImage(@Nullable Drawable drawable) {
        this.externalImage = drawable != null ? m122711u(drawable) : null;
        invalidate();
    }

    public void setImage(@Nullable Bitmap bitmap) {
        setImageBitmap(bitmap);
    }

    public void setImage(@Nullable Drawable drawable) {
        setImageDrawable(drawable);
        Object drawable2 = getDrawable();
        if ((drawable2 instanceof Animatable) && this.externalImage == null) {
            ((Animatable) drawable2).start();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    @CallSuper
    public void setImageBitmap(@Nullable Bitmap bm) {
        if (this.externalImage == null) {
            if (m122712v() && bm != null) {
                bm.setDensity(160);
            }
            super.setImageBitmap(bm);
            Function0 function0 = this.imageChangeCallback;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Drawable drawable = getDrawable();
        Drawable drawable2 = this.externalImage;
        if (drawable != drawable2) {
            super.setImageDrawable(drawable2);
        }
        Function0 function1 = this.imageChangeCallback;
        if (function1 != null) {
            function1.invoke();
        }
    }

    public final void setImageChangeCallback(@Nullable Function0<Unit> callback) {
        this.imageChangeCallback = callback;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    @CallSuper
    public void setImageDrawable(@Nullable Drawable drawable) {
        if (this.externalImage == null) {
            super.setImageDrawable(drawable != null ? m122711u(drawable) : null);
            Function0 function0 = this.imageChangeCallback;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Drawable drawable2 = getDrawable();
        Drawable drawable3 = this.externalImage;
        if (drawable2 != drawable3) {
            super.setImageDrawable(drawable3);
        }
        Function0 function1 = this.imageChangeCallback;
        if (function1 != null) {
            function1.invoke();
        }
    }

    public final void setLoadReference$div_release(@Nullable LoadReference loadReference) {
        this.loadReference = loadReference;
    }

    public void setPlaceholder(@Nullable Drawable drawable) {
        setImageDrawable(drawable);
    }

    public void setPreview(@Nullable Bitmap bitmap) {
        setImageBitmap(bitmap);
    }

    public void setPreview(@Nullable Drawable drawable) {
        setImageDrawable(drawable);
    }

    /* JADX INFO: renamed from: t */
    public void mo122300t() {
        setTag(R.id.f131633t, null);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable who) {
        DivViewDelegate delegate = getDelegate();
        if (delegate != null) {
            delegate.m122581a(who);
        }
        super.unscheduleDrawable(who);
    }
}
