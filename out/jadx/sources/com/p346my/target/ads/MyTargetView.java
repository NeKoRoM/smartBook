package com.p346my.target.ads;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.AbstractC17887l;
import com.p346my.target.AbstractC17985q;
import com.p346my.target.C17692R;
import com.p346my.target.C17787f1;
import com.p346my.target.C17853j;
import com.p346my.target.C17881ka;
import com.p346my.target.C17904m;
import com.p346my.target.C18024s5;
import com.p346my.target.C18061u9;
import com.p346my.target.C18077v9;
import com.p346my.target.C18125y9;
import com.p346my.target.common.CustomParams;
import com.p346my.target.common.models.IAdLoadingError;
import com.p346my.target.mediation.AdNetworkConfig;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes12.dex */
public final class MyTargetView extends FrameLayout {

    @NonNull
    private final C17853j adConfig;

    @NonNull
    private AdSize adSize;
    private boolean attached;

    @Nullable
    private C18077v9 engine;
    private boolean fixedSize;

    @NonNull
    private final AtomicBoolean isLoaded;

    @Nullable
    private MyTargetViewListener listener;

    @Nullable
    @RequiresApi
    private MyTargetViewRenderCrashListener webViewCrashListener;

    /* JADX INFO: loaded from: classes.dex */
    public static final class AdSize {
        public static final int BANNER_300x250 = 1;
        public static final int BANNER_320x50 = 0;
        public static final int BANNER_728x90 = 2;
        public static final int BANNER_ADAPTIVE = 3;
        private static final float MAX_HEIGHT_PROPORTION = 0.15f;
        private static final int MIN_HEIGHT = 50;
        private final int height;
        private final int heightPixels;
        private final int type;
        private final int width;
        private final int widthPixels;
        public static final AdSize ADSIZE_320x50 = new AdSize(320, 50, 0);
        public static final AdSize ADSIZE_300x250 = new AdSize(300, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 1);
        public static final AdSize ADSIZE_728x90 = new AdSize(728, 90, 2);

        private AdSize(int i3, int i4, int i5) {
            this.width = i3;
            this.height = i4;
            float fM117153a = C17881ka.m117153a();
            this.widthPixels = (int) (i3 * fM117153a);
            this.heightPixels = (int) (i4 * fM117153a);
            this.type = i5;
        }

        private AdSize(int i3, int i4, int i5, int i6, int i7) {
            this.width = i3;
            this.height = i4;
            this.widthPixels = i5;
            this.heightPixels = i6;
            this.type = i7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        public static AdSize fromInt(int i3, @NonNull Context context) {
            if (i3 == 1) {
                return ADSIZE_300x250;
            }
            if (i3 != 2) {
                return i3 != 3 ? ADSIZE_320x50 : getAdSizeForCurrentOrientation(context);
            }
            return ADSIZE_728x90;
        }

        @NonNull
        public static AdSize getAdSizeForCurrentOrientation(int i3, int i4, @NonNull Context context) {
            Point pointM117169b = C17881ka.m117169b(context);
            float fM117153a = C17881ka.m117153a();
            return getSize(i3 * fM117153a, Math.min(i4 * fM117153a, pointM117169b.y * 0.15f));
        }

        @NonNull
        public static AdSize getAdSizeForCurrentOrientation(int i3, @NonNull Context context) {
            return getSize(i3 * C17881ka.m117153a(), C17881ka.m117169b(context).y * 0.15f);
        }

        @NonNull
        public static AdSize getAdSizeForCurrentOrientation(@NonNull Context context) {
            Point pointM117169b = C17881ka.m117169b(context);
            return getSize(pointM117169b.x, pointM117169b.y * 0.15f);
        }

        @NonNull
        private static AdSize getSize(float f3, float f4) {
            float fM117153a = C17881ka.m117153a();
            float fMax = Math.max(Math.min(f3 > 524.0f ? (f3 / 728.0f) * 90.0f : (f3 / 320.0f) * 50.0f, f4), 50.0f * fM117153a);
            return new AdSize((int) (f3 / fM117153a), (int) (fMax / fM117153a), (int) f3, (int) fMax, 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isSame(@NonNull AdSize adSize, @NonNull AdSize adSize2) {
            return adSize.height == adSize2.height && adSize.width == adSize2.width && adSize.type == adSize2.type;
        }

        public int getHeight() {
            return this.height;
        }

        public int getHeightPixels() {
            return this.heightPixels;
        }

        public int getType() {
            return this.type;
        }

        public int getWidth() {
            return this.width;
        }

        public int getWidthPixels() {
            return this.widthPixels;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface MyTargetViewListener {
        void onClick(@NonNull MyTargetView myTargetView);

        void onLoad(@NonNull MyTargetView myTargetView);

        void onNoAd(@NonNull IAdLoadingError iAdLoadingError, @NonNull MyTargetView myTargetView);

        void onShow(@NonNull MyTargetView myTargetView);
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    public interface MyTargetViewRenderCrashListener {
        void onViewRenderCrash(@NonNull MyTargetView myTargetView);
    }

    public MyTargetView(@NonNull Context context) {
        this(context, null);
    }

    public MyTargetView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyTargetView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet, i3);
        this.isLoaded = new AtomicBoolean();
        this.fixedSize = false;
        AbstractC17864ja.m117090c("MyTargetView created. Version - 5.22.1");
        this.adConfig = C17853j.newConfig(0, "");
        this.adSize = AdSize.getAdSizeForCurrentOrientation(context);
        if (attributeSet == null) {
            return;
        }
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C17692R.styleable.MyTargetView);
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("MyTargetView: Unable to get view attributes - " + th.getMessage());
            typedArrayObtainStyledAttributes = null;
        }
        if (typedArrayObtainStyledAttributes == null) {
            return;
        }
        this.adConfig.setSlotId(typedArrayObtainStyledAttributes.getInt(C17692R.styleable.MyTargetView_myTarget_slotId, 0));
        this.adConfig.setRefreshAd(typedArrayObtainStyledAttributes.getBoolean(C17692R.styleable.MyTargetView_myTarget_isRefreshAd, true));
        int i4 = typedArrayObtainStyledAttributes.getInt(C17692R.styleable.MyTargetView_myTarget_adSize, -1);
        if (i4 >= 0) {
            if (i4 != 3) {
                this.fixedSize = true;
            }
            this.adSize = AdSize.fromInt(i4, context);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleResult, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$load$0(@Nullable C18125y9 c18125y9, @Nullable IAdLoadingError iAdLoadingError, @NonNull C18024s5.a aVar) {
        MyTargetViewListener myTargetViewListener = this.listener;
        if (myTargetViewListener == null) {
            return;
        }
        if (c18125y9 == null) {
            if (iAdLoadingError == null) {
                iAdLoadingError = C17904m.f128498i;
            }
            myTargetViewListener.onNoAd(iAdLoadingError, this);
            return;
        }
        C18077v9 c18077v9 = this.engine;
        if (c18077v9 != null) {
            c18077v9.m118085a();
        }
        C18077v9 c18077v9M118084a = C18077v9.m118084a(this, this.adConfig, aVar);
        this.engine = c18077v9M118084a;
        c18077v9M118084a.m118091a(this.attached);
        this.engine.m118093b(c18125y9);
        this.adConfig.setBidId(null);
    }

    private void setFormat() {
        C17853j c17853j;
        String str;
        AdSize adSize = this.adSize;
        if (adSize == AdSize.ADSIZE_320x50) {
            c17853j = this.adConfig;
            str = "standard_320x50";
        } else if (adSize == AdSize.ADSIZE_300x250) {
            c17853j = this.adConfig;
            str = "standard_300x250";
        } else if (adSize == AdSize.ADSIZE_728x90) {
            c17853j = this.adConfig;
            str = "standard_728x90";
        } else {
            c17853j = this.adConfig;
            str = "standard";
        }
        c17853j.setFormat(str);
    }

    private void updateAdaptiveSize() {
        Context context = getContext();
        Point pointM117169b = C17881ka.m117169b(context);
        int i3 = pointM117169b.x;
        float f3 = pointM117169b.y;
        AdSize adSize = this.adSize;
        if (i3 != adSize.width || adSize.height > f3 * 0.15f) {
            AdSize adSizeForCurrentOrientation = AdSize.getAdSizeForCurrentOrientation(context);
            this.adSize = adSizeForCurrentOrientation;
            C18077v9 c18077v9 = this.engine;
            if (c18077v9 != null) {
                c18077v9.m118086a(adSizeForCurrentOrientation);
            }
        }
    }

    public void destroy() {
        C18077v9 c18077v9 = this.engine;
        if (c18077v9 != null) {
            c18077v9.m118085a();
            this.engine = null;
        }
        this.listener = null;
        if (Build.VERSION.SDK_INT >= 26) {
            this.webViewCrashListener = null;
        }
    }

    @Nullable
    public String getAdSource() {
        C18077v9 c18077v9 = this.engine;
        if (c18077v9 != null) {
            return c18077v9.m118092b();
        }
        return null;
    }

    public float getAdSourcePriority() {
        C18077v9 c18077v9 = this.engine;
        if (c18077v9 != null) {
            return c18077v9.m118095c();
        }
        return 0.0f;
    }

    @NonNull
    public CustomParams getCustomParams() {
        return this.adConfig.getCustomParams();
    }

    @Nullable
    public MyTargetViewListener getListener() {
        return this.listener;
    }

    @Nullable
    @RequiresApi
    public MyTargetViewRenderCrashListener getRenderCrashListener() {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            return this.webViewCrashListener;
        }
        AbstractC17864ja.m117088b("Trying to get a MyTargetViewRenderCrashListener on api = " + i3 + ", but min api = 26, return null");
        return null;
    }

    @NonNull
    public AdSize getSize() {
        return this.adSize;
    }

    public void handleSection(@NonNull C18125y9 c18125y9, @NonNull AdSize adSize) {
        final C18024s5.a aVarM117896a = C18024s5.m117896a(this.adConfig.getSlotId());
        C18061u9.m118044a(c18125y9, this.adConfig, aVarM117896a).m117189a(new AbstractC17887l.b() { // from class: com.my.target.ads.c
            @Override // com.p346my.target.AbstractC17887l.b
            /* JADX INFO: renamed from: a */
            public final void mo116471a(AbstractC17985q abstractC17985q, C17904m c17904m) {
                this.f127865a.lambda$handleSection$1(aVarM117896a, (C18125y9) abstractC17985q, c17904m);
            }
        }).mo117190a(aVarM117896a.m117904a(), getContext());
    }

    @Deprecated
    public void init(int i3) {
        init(i3, true);
    }

    @Deprecated
    public void init(int i3, int i4) {
        init(i3, i4, true);
    }

    @Deprecated
    public void init(int i3, int i4, boolean z2) {
        setAdSize(AdSize.fromInt(i4, getContext()));
        this.adConfig.setSlotId(i3);
        this.adConfig.setRefreshAd(z2);
        AbstractC17864ja.m117087a("MyTargetView: Initialized");
    }

    @Deprecated
    public void init(int i3, boolean z2) {
        init(i3, 0, z2);
    }

    public boolean isMediationEnabled() {
        return this.adConfig.isMediationEnabled();
    }

    public void load() {
        if (!this.isLoaded.compareAndSet(false, true)) {
            AbstractC17864ja.m117087a("MyTargetView: Doesn't support multiple load");
            return;
        }
        final C18024s5.a aVarM117896a = C18024s5.m117896a(this.adConfig.getSlotId());
        C18024s5 c18024s5M117904a = aVarM117896a.m117904a();
        AbstractC17864ja.m117087a("MyTargetView: View load");
        setFormat();
        C18061u9.m118043a(this.adConfig, aVarM117896a).m117189a(new AbstractC17887l.b() { // from class: com.my.target.ads.d
            @Override // com.p346my.target.AbstractC17887l.b
            /* JADX INFO: renamed from: a */
            public final void mo116471a(AbstractC17985q abstractC17985q, C17904m c17904m) {
                this.f127867a.lambda$load$0(aVarM117896a, (C18125y9) abstractC17985q, c17904m);
            }
        }).mo117190a(c18024s5M117904a, getContext());
    }

    public void loadFromBid(@NonNull String str) {
        this.adConfig.setBidId(str);
        this.adConfig.setRefreshAd(false);
        load();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.attached = true;
        C18077v9 c18077v9 = this.engine;
        if (c18077v9 != null) {
            c18077v9.m118091a(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.attached = false;
        C18077v9 c18077v9 = this.engine;
        if (c18077v9 != null) {
            c18077v9.m118091a(false);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        if (!this.fixedSize) {
            updateAdaptiveSize();
        }
        super.onMeasure(i3, i4);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        C18077v9 c18077v9 = this.engine;
        if (c18077v9 != null) {
            c18077v9.m118094b(z2);
        }
    }

    public void setAdNetworkConfig(@NonNull String str, @NonNull AdNetworkConfig adNetworkConfig) {
        this.adConfig.setAdNetworkConfig(str, adNetworkConfig);
    }

    public void setAdSize(@NonNull AdSize adSize) {
        if (adSize == null) {
            AbstractC17864ja.m117087a("MyTargetView: AdSize cannot be null");
            return;
        }
        if (this.fixedSize && AdSize.isSame(this.adSize, adSize)) {
            return;
        }
        this.fixedSize = true;
        if (this.isLoaded.get()) {
            AdSize adSize2 = this.adSize;
            AdSize adSize3 = AdSize.ADSIZE_300x250;
            if (AdSize.isSame(adSize2, adSize3) || AdSize.isSame(adSize, adSize3)) {
                AbstractC17864ja.m117087a("MyTargetView: unable to switch size to/from 300x250");
                return;
            }
        }
        C18077v9 c18077v9 = this.engine;
        if (c18077v9 != null) {
            c18077v9.m118086a(adSize);
            View childAt = getChildAt(0);
            if (childAt instanceof C17787f1) {
                childAt.requestLayout();
            }
        }
        this.adSize = adSize;
        setFormat();
    }

    public void setListener(@Nullable MyTargetViewListener myTargetViewListener) {
        this.listener = myTargetViewListener;
    }

    public void setMediationEnabled(boolean z2) {
        this.adConfig.setMediationEnabled(z2);
    }

    public void setRefreshAd(boolean z2) {
        this.adConfig.setRefreshAd(z2);
    }

    @RequiresApi
    public void setRenderCrashListener(@Nullable MyTargetViewRenderCrashListener myTargetViewRenderCrashListener) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            this.webViewCrashListener = myTargetViewRenderCrashListener;
            return;
        }
        AbstractC17864ja.m117088b("Can't set MyTargetViewRenderCrashListener: available only on api >= 26, your api = " + i3);
    }

    public void setSlotId(int i3) {
        if (this.isLoaded.get()) {
            return;
        }
        this.adConfig.setSlotId(i3);
    }
}
