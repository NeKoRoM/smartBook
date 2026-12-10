package com.monetization.ads.nativeads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.mobile.ads.C21220R;
import com.yandex.mobile.ads.impl.ViewOnAttachStateChangeListenerC22316qf;
import com.yandex.mobile.ads.impl.a82;
import com.yandex.mobile.ads.impl.z72;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B#\b\u0007\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\u0006\u0010\"\u001a\u00020\u0002¢\u0006\u0004\b#\u0010$B\u0011\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b#\u0010%B\u001b\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b#\u0010&R*\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@DX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\u0004\u0010\bR$\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\u0007R$\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u0005\u001a\u0004\b\u000e\u0010\u0007R(\u0010\u0015\u001a\u0004\u0018\u00010\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006'"}, m150671d2 = {"Lcom/monetization/ads/nativeads/CustomizableMediaView;", "Landroid/widget/FrameLayout;", "", "<set-?>", "a", "I", "getVideoControlsLayoutId", "()I", "(I)V", "videoControlsLayoutId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getWidthMeasureSpec", "widthMeasureSpec", "c", "getHeightMeasureSpec", "heightMeasureSpec", "Lcom/yandex/mobile/ads/impl/z72;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/mobile/ads/impl/z72;", "getVideoScaleType", "()Lcom/yandex/mobile/ads/impl/z72;", "videoScaleType", "Lcom/monetization/ads/nativeads/CustomizableMediaView$a;", "e", "Lcom/monetization/ads/nativeads/CustomizableMediaView$a;", "getOnSizeChangedListener$mobileads_externalRelease", "()Lcom/monetization/ads/nativeads/CustomizableMediaView$a;", "setOnSizeChangedListener$mobileads_externalRelease", "(Lcom/monetization/ads/nativeads/CustomizableMediaView$a;)V", "onSizeChangedListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public class CustomizableMediaView extends FrameLayout {

    /* JADX INFO: renamed from: f */
    @LayoutRes
    private static final int f127803f = C21220R.layout.monetization_ads_internal_outstream_controls_default;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @LayoutRes
    private int videoControlsLayoutId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int widthMeasureSpec;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int heightMeasureSpec;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private z72 videoScaleType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private InterfaceC17682a onSizeChangedListener;

    /* JADX INFO: renamed from: com.monetization.ads.nativeads.CustomizableMediaView$a */
    /* JADX INFO: loaded from: classes8.dex */
    public interface InterfaceC17682a {
        /* JADX INFO: renamed from: a */
        void mo116379a(int i3, int i4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomizableMediaView(@NotNull Context context) {
        this(context, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomizableMediaView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"CustomViewStyleable"})
    public CustomizableMediaView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C21220R.styleable.MonetizationAdsInternalMediaView);
            Intrinsics.m151743i(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.videoControlsLayoutId = typedArrayObtainStyledAttributes.getResourceId(C21220R.styleable.f149545x71af5829, f127803f);
            this.videoScaleType = a82.m133866a(typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.videoControlsLayoutId = f127803f;
            this.videoScaleType = null;
        }
        addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC22316qf(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.monetization.ads.nativeads.a
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                CustomizableMediaView.m116376a(this.f127809b);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m116376a(CustomizableMediaView this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC17682a interfaceC17682a = this$0.onSizeChangedListener;
        if (interfaceC17682a != null) {
            interfaceC17682a.mo116379a(this$0.getWidth(), this$0.getHeight());
        }
    }

    /* JADX INFO: renamed from: a */
    protected final void m116378a(int i3) {
        this.videoControlsLayoutId = i3;
    }

    public final int getHeightMeasureSpec() {
        return this.heightMeasureSpec;
    }

    @Nullable
    /* JADX INFO: renamed from: getOnSizeChangedListener$mobileads_externalRelease, reason: from getter */
    public final InterfaceC17682a getOnSizeChangedListener() {
        return this.onSizeChangedListener;
    }

    public final int getVideoControlsLayoutId() {
        return this.videoControlsLayoutId;
    }

    @Nullable
    public final z72 getVideoScaleType() {
        return this.videoScaleType;
    }

    public final int getWidthMeasureSpec() {
        return this.widthMeasureSpec;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected final void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        this.widthMeasureSpec = i3;
        this.heightMeasureSpec = i4;
    }

    @Override // android.view.View
    protected final void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        InterfaceC17682a interfaceC17682a = this.onSizeChangedListener;
        if (interfaceC17682a != null) {
            interfaceC17682a.mo116379a(i3, i4);
        }
    }

    public final void setOnSizeChangedListener$mobileads_externalRelease(@Nullable InterfaceC17682a interfaceC17682a) {
        this.onSizeChangedListener = interfaceC17682a;
    }
}
