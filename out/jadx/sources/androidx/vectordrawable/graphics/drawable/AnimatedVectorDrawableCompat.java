package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.RequiresApi;
import androidx.collection.ArrayMap;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes7.dex */
public class AnimatedVectorDrawableCompat extends VectorDrawableCommon implements Animatable2Compat {

    /* JADX INFO: renamed from: c */
    private AnimatedVectorDrawableCompatState f47959c;

    /* JADX INFO: renamed from: d */
    private Context f47960d;

    /* JADX INFO: renamed from: f */
    private android.animation.ArgbEvaluator f47961f;

    /* JADX INFO: renamed from: g */
    AnimatedVectorDrawableDelegateState f47962g;

    /* JADX INFO: renamed from: h */
    private Animator.AnimatorListener f47963h;

    /* JADX INFO: renamed from: i */
    ArrayList f47964i;

    /* JADX INFO: renamed from: j */
    final Drawable.Callback f47965j;

    /* JADX INFO: loaded from: classes12.dex */
    private static class AnimatedVectorDrawableCompatState extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        int f47968a;

        /* JADX INFO: renamed from: b */
        VectorDrawableCompat f47969b;

        /* JADX INFO: renamed from: c */
        AnimatorSet f47970c;

        /* JADX INFO: renamed from: d */
        ArrayList f47971d;

        /* JADX INFO: renamed from: e */
        ArrayMap f47972e;

        public AnimatedVectorDrawableCompatState(Context context, AnimatedVectorDrawableCompatState animatedVectorDrawableCompatState, Drawable.Callback callback, Resources resources) {
            if (animatedVectorDrawableCompatState != null) {
                this.f47968a = animatedVectorDrawableCompatState.f47968a;
                VectorDrawableCompat vectorDrawableCompat = animatedVectorDrawableCompatState.f47969b;
                if (vectorDrawableCompat != null) {
                    Drawable.ConstantState constantState = vectorDrawableCompat.getConstantState();
                    if (resources != null) {
                        this.f47969b = (VectorDrawableCompat) constantState.newDrawable(resources);
                    } else {
                        this.f47969b = (VectorDrawableCompat) constantState.newDrawable();
                    }
                    VectorDrawableCompat vectorDrawableCompat2 = (VectorDrawableCompat) this.f47969b.mutate();
                    this.f47969b = vectorDrawableCompat2;
                    vectorDrawableCompat2.setCallback(callback);
                    this.f47969b.setBounds(animatedVectorDrawableCompatState.f47969b.getBounds());
                    this.f47969b.m41177h(false);
                }
                ArrayList arrayList = animatedVectorDrawableCompatState.f47971d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f47971d = new ArrayList(size);
                    this.f47972e = new ArrayMap(size);
                    for (int i3 = 0; i3 < size; i3++) {
                        Animator animator = (Animator) animatedVectorDrawableCompatState.f47971d.get(i3);
                        Animator animatorClone = animator.clone();
                        String str = (String) animatedVectorDrawableCompatState.f47972e.get(animator);
                        animatorClone.setTarget(this.f47969b.m41176d(str));
                        this.f47971d.add(animatorClone);
                        this.f47972e.put(animatorClone, str);
                    }
                    m41146a();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m41146a() {
            if (this.f47970c == null) {
                this.f47970c = new AnimatorSet();
            }
            this.f47970c.playTogether(this.f47971d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f47968a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static class AnimatedVectorDrawableDelegateState extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        private final Drawable.ConstantState f47973a;

        public AnimatedVectorDrawableDelegateState(Drawable.ConstantState constantState) {
            this.f47973a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f47973a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f47973a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            Drawable drawableNewDrawable = this.f47973a.newDrawable();
            animatedVectorDrawableCompat.f47978b = drawableNewDrawable;
            drawableNewDrawable.setCallback(animatedVectorDrawableCompat.f47965j);
            return animatedVectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            Drawable drawableNewDrawable = this.f47973a.newDrawable(resources);
            animatedVectorDrawableCompat.f47978b = drawableNewDrawable;
            drawableNewDrawable.setCallback(animatedVectorDrawableCompat.f47965j);
            return animatedVectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            Drawable drawableNewDrawable = this.f47973a.newDrawable(resources, theme);
            animatedVectorDrawableCompat.f47978b = drawableNewDrawable;
            drawableNewDrawable.setCallback(animatedVectorDrawableCompat.f47965j);
            return animatedVectorDrawableCompat;
        }
    }

    AnimatedVectorDrawableCompat() {
        this(null, null, null);
    }

    private AnimatedVectorDrawableCompat(Context context) {
        this(context, null, null);
    }

    private AnimatedVectorDrawableCompat(Context context, AnimatedVectorDrawableCompatState animatedVectorDrawableCompatState, Resources resources) {
        this.f47961f = null;
        this.f47963h = null;
        this.f47964i = null;
        Drawable.Callback callback = new Drawable.Callback() { // from class: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.1
            @Override // android.graphics.drawable.Drawable.Callback
            public void invalidateDrawable(Drawable drawable) {
                AnimatedVectorDrawableCompat.this.invalidateSelf();
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void scheduleDrawable(Drawable drawable, Runnable runnable, long j3) {
                AnimatedVectorDrawableCompat.this.scheduleSelf(runnable, j3);
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
                AnimatedVectorDrawableCompat.this.unscheduleSelf(runnable);
            }
        };
        this.f47965j = callback;
        this.f47960d = context;
        if (animatedVectorDrawableCompatState != null) {
            this.f47959c = animatedVectorDrawableCompatState;
        } else {
            this.f47959c = new AnimatedVectorDrawableCompatState(context, animatedVectorDrawableCompatState, callback, resources);
        }
    }

    /* JADX INFO: renamed from: a */
    public static AnimatedVectorDrawableCompat m41137a(Context context, int i3) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat(context);
            Drawable drawableM27013f = ResourcesCompat.m27013f(context.getResources(), i3, context.getTheme());
            animatedVectorDrawableCompat.f47978b = drawableM27013f;
            drawableM27013f.setCallback(animatedVectorDrawableCompat.f47965j);
            animatedVectorDrawableCompat.f47962g = new AnimatedVectorDrawableDelegateState(animatedVectorDrawableCompat.f47978b.getConstantState());
            return animatedVectorDrawableCompat;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(i3);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return m41138b(context, context.getResources(), xml, attributeSetAsAttributeSet, context.getTheme());
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e3) {
            Log.e("AnimatedVDCompat", "parser error", e3);
            return null;
        } catch (XmlPullParserException e4) {
            Log.e("AnimatedVDCompat", "parser error", e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static AnimatedVectorDrawableCompat m41138b(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat(context);
        animatedVectorDrawableCompat.inflate(resources, xmlPullParser, attributeSet, theme);
        return animatedVectorDrawableCompat;
    }

    /* JADX INFO: renamed from: c */
    public static void m41139c(Drawable drawable, Animatable2Compat.AnimationCallback animationCallback) {
        if (drawable == null || animationCallback == null || !(drawable instanceof Animatable)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            m41140e((AnimatedVectorDrawable) drawable, animationCallback);
        } else {
            ((AnimatedVectorDrawableCompat) drawable).m41144d(animationCallback);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m41140e(AnimatedVectorDrawable animatedVectorDrawable, Animatable2Compat.AnimationCallback animationCallback) {
        animatedVectorDrawable.registerAnimationCallback(animationCallback.m41134a());
    }

    /* JADX INFO: renamed from: f */
    private void m41141f() {
        Animator.AnimatorListener animatorListener = this.f47963h;
        if (animatorListener != null) {
            this.f47959c.f47970c.removeListener(animatorListener);
            this.f47963h = null;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m41142g(String str, Animator animator) {
        animator.setTarget(this.f47959c.f47969b.m41176d(str));
        AnimatedVectorDrawableCompatState animatedVectorDrawableCompatState = this.f47959c;
        if (animatedVectorDrawableCompatState.f47971d == null) {
            animatedVectorDrawableCompatState.f47971d = new ArrayList();
            this.f47959c.f47972e = new ArrayMap();
        }
        this.f47959c.f47971d.add(animator);
        this.f47959c.f47972e.put(animator, str);
    }

    /* JADX INFO: renamed from: i */
    private static boolean m41143i(AnimatedVectorDrawable animatedVectorDrawable, Animatable2Compat.AnimationCallback animationCallback) {
        return animatedVectorDrawable.unregisterAnimationCallback(animationCallback.m41134a());
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            DrawableCompat.m27182a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            return DrawableCompat.m27183b(drawable);
        }
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* JADX INFO: renamed from: d */
    public void m41144d(Animatable2Compat.AnimationCallback animationCallback) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            m41140e((AnimatedVectorDrawable) drawable, animationCallback);
            return;
        }
        if (animationCallback == null) {
            return;
        }
        if (this.f47964i == null) {
            this.f47964i = new ArrayList();
        }
        if (this.f47964i.contains(animationCallback)) {
            return;
        }
        this.f47964i.add(animationCallback);
        if (this.f47963h == null) {
            this.f47963h = new AnimatorListenerAdapter() { // from class: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.f47964i);
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((Animatable2Compat.AnimationCallback) arrayList.get(i3)).mo41135b(AnimatedVectorDrawableCompat.this);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.f47964i);
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((Animatable2Compat.AnimationCallback) arrayList.get(i3)).mo41136c(AnimatedVectorDrawableCompat.this);
                    }
                }
            };
        }
        this.f47959c.f47970c.addListener(this.f47963h);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f47959c.f47969b.draw(canvas);
        if (this.f47959c.f47970c.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f47978b;
        return drawable != null ? DrawableCompat.m27185d(drawable) : this.f47959c.f47969b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f47978b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f47959c.f47968a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f47978b;
        return drawable != null ? DrawableCompat.m27186e(drawable) : this.f47959c.f47969b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f47978b == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new AnimatedVectorDrawableDelegateState(this.f47978b.getConstantState());
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f47978b;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f47959c.f47969b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f47978b;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f47959c.f47969b.getIntrinsicWidth();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f47978b;
        return drawable != null ? drawable.getOpacity() : this.f47959c.f47969b.getOpacity();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* JADX INFO: renamed from: h */
    public boolean m41145h(Animatable2Compat.AnimationCallback animationCallback) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            m41143i((AnimatedVectorDrawable) drawable, animationCallback);
        }
        ArrayList arrayList = this.f47964i;
        if (arrayList == null || animationCallback == null) {
            return false;
        }
        boolean zRemove = arrayList.remove(animationCallback);
        if (this.f47964i.size() == 0) {
            m41141f();
        }
        return zRemove;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            DrawableCompat.m27188g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(resources, theme, attributeSet, AndroidResources.f47949e);
                    int resourceId = typedArrayM27049k.getResourceId(0, 0);
                    if (resourceId != 0) {
                        VectorDrawableCompat vectorDrawableCompatM41170b = VectorDrawableCompat.m41170b(resources, resourceId, theme);
                        vectorDrawableCompatM41170b.m41177h(false);
                        vectorDrawableCompatM41170b.setCallback(this.f47965j);
                        VectorDrawableCompat vectorDrawableCompat = this.f47959c.f47969b;
                        if (vectorDrawableCompat != null) {
                            vectorDrawableCompat.setCallback(null);
                        }
                        this.f47959c.f47969b = vectorDrawableCompatM41170b;
                    }
                    typedArrayM27049k.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, AndroidResources.f47950f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f47960d;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        m41142g(string, AnimatorInflaterCompat.m41156i(context, resourceId2));
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f47959c.m41146a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f47978b;
        return drawable != null ? DrawableCompat.m27189h(drawable) : this.f47959c.f47969b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f47978b;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f47959c.f47970c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f47978b;
        return drawable != null ? drawable.isStateful() : this.f47959c.f47969b.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f47959c.f47969b.setBounds(rect);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i3) {
        Drawable drawable = this.f47978b;
        return drawable != null ? drawable.setLevel(i3) : this.f47959c.f47969b.setLevel(i3);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f47978b;
        return drawable != null ? drawable.setState(iArr) : this.f47959c.f47969b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            drawable.setAlpha(i3);
        } else {
            this.f47959c.f47969b.setAlpha(i3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z2) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            DrawableCompat.m27191j(drawable, z2);
        } else {
            this.f47959c.f47969b.setAutoMirrored(z2);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i3) {
        super.setChangingConfigurations(i3);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i3, PorterDuff.Mode mode) {
        super.setColorFilter(i3, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f47959c.f47969b.setColorFilter(colorFilter);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z2) {
        super.setFilterBitmap(z2);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f3, float f4) {
        super.setHotspot(f3, f4);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i3, int i4, int i5, int i6) {
        super.setHotspotBounds(i3, i4, i5, i6);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i3) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            DrawableCompat.m27195n(drawable, i3);
        } else {
            this.f47959c.f47969b.setTint(i3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            DrawableCompat.m27196o(drawable, colorStateList);
        } else {
            this.f47959c.f47969b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            DrawableCompat.m27197p(drawable, mode);
        } else {
            this.f47959c.f47969b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z2, boolean z3) {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            return drawable.setVisible(z2, z3);
        }
        this.f47959c.f47969b.setVisible(z2, z3);
        return super.setVisible(z2, z3);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f47959c.f47970c.isStarted()) {
                return;
            }
            this.f47959c.f47970c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f47978b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f47959c.f47970c.end();
        }
    }
}
