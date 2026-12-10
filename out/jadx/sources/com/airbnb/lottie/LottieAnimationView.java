package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes7.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: q */
    private static final String f50879q = "LottieAnimationView";

    /* JADX INFO: renamed from: r */
    private static final LottieListener f50880r = new LottieListener() { // from class: com.airbnb.lottie.b
        @Override // com.airbnb.lottie.LottieListener
        public final void onResult(Object obj) {
            LottieAnimationView.m43576C((Throwable) obj);
        }
    };

    /* JADX INFO: renamed from: b */
    private final LottieListener f50881b;

    /* JADX INFO: renamed from: c */
    private final LottieListener f50882c;

    /* JADX INFO: renamed from: d */
    private LottieListener f50883d;

    /* JADX INFO: renamed from: f */
    private int f50884f;

    /* JADX INFO: renamed from: g */
    private final LottieDrawable f50885g;

    /* JADX INFO: renamed from: h */
    private String f50886h;

    /* JADX INFO: renamed from: i */
    private int f50887i;

    /* JADX INFO: renamed from: j */
    private boolean f50888j;

    /* JADX INFO: renamed from: k */
    private boolean f50889k;

    /* JADX INFO: renamed from: l */
    private boolean f50890l;

    /* JADX INFO: renamed from: m */
    private final Set f50891m;

    /* JADX INFO: renamed from: n */
    private final Set f50892n;

    /* JADX INFO: renamed from: o */
    private LottieTask f50893o;

    /* JADX INFO: renamed from: p */
    private LottieComposition f50894p;

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$2 */
    /* JADX INFO: loaded from: classes9.dex */
    class C38282 extends LottieValueCallback<Object> {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ SimpleLottieValueCallback f50896d;

        @Override // com.airbnb.lottie.value.LottieValueCallback
        /* JADX INFO: renamed from: a */
        public Object mo43598a(LottieFrameInfo lottieFrameInfo) {
            return this.f50896d.m44398a(lottieFrameInfo);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.airbnb.lottie.LottieAnimationView.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: b */
        String f50897b;

        /* JADX INFO: renamed from: c */
        int f50898c;

        /* JADX INFO: renamed from: d */
        float f50899d;

        /* JADX INFO: renamed from: f */
        boolean f50900f;

        /* JADX INFO: renamed from: g */
        String f50901g;

        /* JADX INFO: renamed from: h */
        int f50902h;

        /* JADX INFO: renamed from: i */
        int f50903i;

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f50897b = parcel.readString();
            this.f50899d = parcel.readFloat();
            this.f50900f = parcel.readInt() == 1;
            this.f50901g = parcel.readString();
            this.f50902h = parcel.readInt();
            this.f50903i = parcel.readInt();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeString(this.f50897b);
            parcel.writeFloat(this.f50899d);
            parcel.writeInt(this.f50900f ? 1 : 0);
            parcel.writeString(this.f50901g);
            parcel.writeInt(this.f50902h);
            parcel.writeInt(this.f50903i);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private enum UserActionTaken {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f50881b = new LottieListener() { // from class: com.airbnb.lottie.d
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                this.f51324a.setComposition((LottieComposition) obj);
            }
        };
        this.f50882c = new LottieListener<Throwable>() { // from class: com.airbnb.lottie.LottieAnimationView.1
            @Override // com.airbnb.lottie.LottieListener
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(Throwable th) {
                if (LottieAnimationView.this.f50884f != 0) {
                    LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                    lottieAnimationView.setImageResource(lottieAnimationView.f50884f);
                }
                (LottieAnimationView.this.f50883d == null ? LottieAnimationView.f50880r : LottieAnimationView.this.f50883d).onResult(th);
            }
        };
        this.f50884f = 0;
        this.f50885g = new LottieDrawable();
        this.f50888j = false;
        this.f50889k = false;
        this.f50890l = true;
        this.f50891m = new HashSet();
        this.f50892n = new HashSet();
        m43588y(attributeSet, R.attr.f51035a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public /* synthetic */ LottieResult m43574A(String str) {
        return this.f50890l ? LottieCompositionFactory.m43645l(getContext(), str) : LottieCompositionFactory.m43646m(getContext(), str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public /* synthetic */ LottieResult m43575B(int i3) {
        return this.f50890l ? LottieCompositionFactory.m43654u(getContext(), i3) : LottieCompositionFactory.m43655v(getContext(), i3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m43576C(Throwable th) {
        if (!Utils.m44356k(th)) {
            throw new IllegalStateException("Unable to parse composition", th);
        }
        Logger.m44310d("Unable to load composition.", th);
    }

    /* JADX INFO: renamed from: H */
    private void m43577H() {
        boolean zM43596z = m43596z();
        setImageDrawable(null);
        setImageDrawable(this.f50885g);
        if (zM43596z) {
            this.f50885g.m43750s0();
        }
    }

    private void setCompositionTask(LottieTask<LottieComposition> lottieTask) {
        this.f50891m.add(UserActionTaken.SET_ANIMATION);
        m43585u();
        m43584t();
        this.f50893o = lottieTask.m43782d(this.f50881b).m43781c(this.f50882c);
    }

    /* JADX INFO: renamed from: t */
    private void m43584t() {
        LottieTask lottieTask = this.f50893o;
        if (lottieTask != null) {
            lottieTask.m43784j(this.f50881b);
            this.f50893o.m43783i(this.f50882c);
        }
    }

    /* JADX INFO: renamed from: u */
    private void m43585u() {
        this.f50894p = null;
        this.f50885g.m43751t();
    }

    /* JADX INFO: renamed from: w */
    private LottieTask m43586w(final String str) {
        if (isInEditMode()) {
            return new LottieTask(new Callable() { // from class: com.airbnb.lottie.a
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f51105b.m43574A(str);
                }
            }, true);
        }
        return this.f50890l ? LottieCompositionFactory.m43643j(getContext(), str) : LottieCompositionFactory.m43644k(getContext(), str, null);
    }

    /* JADX INFO: renamed from: x */
    private LottieTask m43587x(final int i3) {
        if (isInEditMode()) {
            return new LottieTask(new Callable() { // from class: com.airbnb.lottie.c
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f51322b.m43575B(i3);
                }
            }, true);
        }
        return this.f50890l ? LottieCompositionFactory.m43652s(getContext(), i3) : LottieCompositionFactory.m43653t(getContext(), i3, null);
    }

    /* JADX INFO: renamed from: y */
    private void m43588y(AttributeSet attributeSet, int i3) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.f51038C, i3, 0);
        this.f50890l = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f51040E, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R.styleable.f51050O);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(R.styleable.f51045J);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(R.styleable.f51055T);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f51050O, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.f51045J);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(R.styleable.f51055T)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.f51044I, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(R.styleable.f51039D, false)) {
            this.f50889k = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R.styleable.f51048M, false)) {
            this.f50885g.m43728P0(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f51053R)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(R.styleable.f51053R, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f51052Q)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(R.styleable.f51052Q, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f51054S)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(R.styleable.f51054S, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f51041F)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f51041F, true));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(R.styleable.f51047L));
        setProgress(typedArrayObtainStyledAttributes.getFloat(R.styleable.f51049N, 0.0f));
        m43595v(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f51043H, false));
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f51042G)) {
            m43593r(new KeyPath("**"), LottieProperty.f50991K, new LottieValueCallback(new SimpleColorFilter(AppCompatResources.m874a(getContext(), typedArrayObtainStyledAttributes.getResourceId(R.styleable.f51042G, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f51051P)) {
            int i4 = R.styleable.f51051P;
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i4, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f51046K, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f50885g.m43736T0(Boolean.valueOf(Utils.m44351f(getContext()) != 0.0f));
    }

    /* JADX INFO: renamed from: D */
    public void m43589D() {
        this.f50889k = false;
        this.f50885g.m43745o0();
    }

    /* JADX INFO: renamed from: E */
    public void m43590E() {
        this.f50891m.add(UserActionTaken.PLAY_OPTION);
        this.f50885g.m43747p0();
    }

    /* JADX INFO: renamed from: F */
    public void m43591F(InputStream inputStream, String str) {
        setCompositionTask(LottieCompositionFactory.m43647n(inputStream, str));
    }

    /* JADX INFO: renamed from: G */
    public void m43592G(String str, String str2) {
        m43591F(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public boolean getClipToCompositionBounds() {
        return this.f50885g.m43708E();
    }

    @Nullable
    public LottieComposition getComposition() {
        return this.f50894p;
    }

    public long getDuration() {
        LottieComposition lottieComposition = this.f50894p;
        if (lottieComposition != null) {
            return (long) lottieComposition.m43604d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f50885g.m43714I();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.f50885g.m43717K();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f50885g.m43721M();
    }

    public float getMaxFrame() {
        return this.f50885g.m43723N();
    }

    public float getMinFrame() {
        return this.f50885g.m43725O();
    }

    @Nullable
    public PerformanceTracker getPerformanceTracker() {
        return this.f50885g.m43727P();
    }

    @FloatRange
    public float getProgress() {
        return this.f50885g.m43729Q();
    }

    public RenderMode getRenderMode() {
        return this.f50885g.m43731R();
    }

    public int getRepeatCount() {
        return this.f50885g.m43733S();
    }

    public int getRepeatMode() {
        return this.f50885g.m43735T();
    }

    public float getSpeed() {
        return this.f50885g.m43737U();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof LottieDrawable) && ((LottieDrawable) drawable).m43731R() == RenderMode.SOFTWARE) {
            this.f50885g.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        LottieDrawable lottieDrawable = this.f50885g;
        if (drawable2 == lottieDrawable) {
            super.invalidateDrawable(lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f50889k) {
            return;
        }
        this.f50885g.m43747p0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        int i3;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f50886h = savedState.f50897b;
        Set set = this.f50891m;
        UserActionTaken userActionTaken = UserActionTaken.SET_ANIMATION;
        if (!set.contains(userActionTaken) && !TextUtils.isEmpty(this.f50886h)) {
            setAnimation(this.f50886h);
        }
        this.f50887i = savedState.f50898c;
        if (!this.f50891m.contains(userActionTaken) && (i3 = this.f50887i) != 0) {
            setAnimation(i3);
        }
        if (!this.f50891m.contains(UserActionTaken.SET_PROGRESS)) {
            setProgress(savedState.f50899d);
        }
        if (!this.f50891m.contains(UserActionTaken.PLAY_OPTION) && savedState.f50900f) {
            m43590E();
        }
        if (!this.f50891m.contains(UserActionTaken.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.f50901g);
        }
        if (!this.f50891m.contains(UserActionTaken.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.f50902h);
        }
        if (this.f50891m.contains(UserActionTaken.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.f50903i);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f50897b = this.f50886h;
        savedState.f50898c = this.f50887i;
        savedState.f50899d = this.f50885g.m43729Q();
        savedState.f50900f = this.f50885g.m43743Z();
        savedState.f50901g = this.f50885g.m43717K();
        savedState.f50902h = this.f50885g.m43735T();
        savedState.f50903i = this.f50885g.m43733S();
        return savedState;
    }

    /* JADX INFO: renamed from: r */
    public void m43593r(KeyPath keyPath, Object obj, LottieValueCallback lottieValueCallback) {
        this.f50885g.m43746p(keyPath, obj, lottieValueCallback);
    }

    /* JADX INFO: renamed from: s */
    public void m43594s() {
        this.f50891m.add(UserActionTaken.PLAY_OPTION);
        this.f50885g.m43749s();
    }

    public void setAnimation(@RawRes int i3) {
        this.f50887i = i3;
        this.f50886h = null;
        setCompositionTask(m43587x(i3));
    }

    public void setAnimation(String str) {
        this.f50886h = str;
        this.f50887i = 0;
        setCompositionTask(m43586w(str));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        m43592G(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f50890l ? LottieCompositionFactory.m43656w(getContext(), str) : LottieCompositionFactory.m43657x(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z2) {
        this.f50885g.m43752u0(z2);
    }

    public void setCacheComposition(boolean z2) {
        this.f50890l = z2;
    }

    public void setClipToCompositionBounds(boolean z2) {
        this.f50885g.m43753v0(z2);
    }

    public void setComposition(@NonNull LottieComposition lottieComposition) {
        if (C3826L.f50868a) {
            Log.v(f50879q, "Set Composition \n" + lottieComposition);
        }
        this.f50885g.setCallback(this);
        this.f50894p = lottieComposition;
        this.f50888j = true;
        boolean zM43754w0 = this.f50885g.m43754w0(lottieComposition);
        this.f50888j = false;
        if (getDrawable() != this.f50885g || zM43754w0) {
            if (!zM43754w0) {
                m43577H();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it = this.f50892n.iterator();
            while (it.hasNext()) {
                ((LottieOnCompositionLoadedListener) it.next()).m43771a(lottieComposition);
            }
        }
    }

    public void setFailureListener(@Nullable LottieListener<Throwable> lottieListener) {
        this.f50883d = lottieListener;
    }

    public void setFallbackResource(@DrawableRes int i3) {
        this.f50884f = i3;
    }

    public void setFontAssetDelegate(FontAssetDelegate fontAssetDelegate) {
        this.f50885g.m43755x0(fontAssetDelegate);
    }

    public void setFrame(int i3) {
        this.f50885g.m43757y0(i3);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z2) {
        this.f50885g.m43759z0(z2);
    }

    public void setImageAssetDelegate(ImageAssetDelegate imageAssetDelegate) {
        this.f50885g.m43703A0(imageAssetDelegate);
    }

    public void setImageAssetsFolder(String str) {
        this.f50885g.m43704B0(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        m43584t();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        m43584t();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i3) {
        m43584t();
        super.setImageResource(i3);
    }

    public void setMaintainOriginalImageBounds(boolean z2) {
        this.f50885g.m43705C0(z2);
    }

    public void setMaxFrame(int i3) {
        this.f50885g.m43707D0(i3);
    }

    public void setMaxFrame(String str) {
        this.f50885g.m43709E0(str);
    }

    public void setMaxProgress(@FloatRange float f3) {
        this.f50885g.m43711F0(f3);
    }

    public void setMinAndMaxFrame(String str) {
        this.f50885g.m43713H0(str);
    }

    public void setMinFrame(int i3) {
        this.f50885g.m43715I0(i3);
    }

    public void setMinFrame(String str) {
        this.f50885g.m43716J0(str);
    }

    public void setMinProgress(float f3) {
        this.f50885g.m43718K0(f3);
    }

    public void setOutlineMasksAndMattes(boolean z2) {
        this.f50885g.m43720L0(z2);
    }

    public void setPerformanceTrackingEnabled(boolean z2) {
        this.f50885g.m43722M0(z2);
    }

    public void setProgress(@FloatRange float f3) {
        this.f50891m.add(UserActionTaken.SET_PROGRESS);
        this.f50885g.m43724N0(f3);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.f50885g.m43726O0(renderMode);
    }

    public void setRepeatCount(int i3) {
        this.f50891m.add(UserActionTaken.SET_REPEAT_COUNT);
        this.f50885g.m43728P0(i3);
    }

    public void setRepeatMode(int i3) {
        this.f50891m.add(UserActionTaken.SET_REPEAT_MODE);
        this.f50885g.m43730Q0(i3);
    }

    public void setSafeMode(boolean z2) {
        this.f50885g.m43732R0(z2);
    }

    public void setSpeed(float f3) {
        this.f50885g.m43734S0(f3);
    }

    public void setTextDelegate(TextDelegate textDelegate) {
        this.f50885g.m43738U0(textDelegate);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        LottieDrawable lottieDrawable;
        if (!this.f50888j && drawable == (lottieDrawable = this.f50885g) && lottieDrawable.m43742Y()) {
            m43589D();
        } else if (!this.f50888j && (drawable instanceof LottieDrawable)) {
            LottieDrawable lottieDrawable2 = (LottieDrawable) drawable;
            if (lottieDrawable2.m43742Y()) {
                lottieDrawable2.m43745o0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    /* JADX INFO: renamed from: v */
    public void m43595v(boolean z2) {
        this.f50885g.m43756y(z2);
    }

    /* JADX INFO: renamed from: z */
    public boolean m43596z() {
        return this.f50885g.m43742Y();
    }
}
