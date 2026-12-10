package com.bytedance.adsdk.ugeno.qsH;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.json.InterfaceC13347c3;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.qsH.tN */
/* JADX INFO: loaded from: classes5.dex */
public class C5886tN extends ViewGroup {
    int AlY;
    private int BPI;

    /* JADX INFO: renamed from: Bh */
    private EdgeEffect f63684Bh;

    /* JADX INFO: renamed from: Bn */
    private int f63685Bn;
    private boolean Cfr;
    private boolean Cqy;
    private final ArrayList<Sg> DSW;

    /* JADX INFO: renamed from: EH */
    private vc f63686EH;

    /* JADX INFO: renamed from: GA */
    private Scroller f63687GA;

    /* JADX INFO: renamed from: GS */
    private float f63688GS;

    /* JADX INFO: renamed from: Ga */
    private int f63689Ga;
    private wN Hjb;

    /* JADX INFO: renamed from: Jc */
    private List<AlY> f63690Jc;

    /* JADX INFO: renamed from: Ld */
    private boolean f63691Ld;

    /* JADX INFO: renamed from: Ne */
    private int f63692Ne;
    private final Rect NjR;

    /* JADX INFO: renamed from: RX */
    private AlY f63693RX;
    private float Sco;

    /* JADX INFO: renamed from: UI */
    private VelocityTracker f63694UI;
    private boolean UZM;

    /* JADX INFO: renamed from: VB */
    private int f63695VB;
    private int VOe;
    private int Wwa;
    private int YFl;

    /* JADX INFO: renamed from: YI */
    private boolean f63696YI;
    private ClassLoader YoT;

    /* JADX INFO: renamed from: ZU */
    private int f63697ZU;
    private float aIu;

    /* JADX INFO: renamed from: bZ */
    private boolean f63698bZ;
    private boolean dGX;
    private boolean dXO;

    /* JADX INFO: renamed from: dd */
    private int f63699dd;

    /* JADX INFO: renamed from: eT */
    private Parcelable f63700eT;
    private boolean fIu;

    /* JADX INFO: renamed from: hQ */
    private int f63701hQ;

    /* JADX INFO: renamed from: iY */
    private EdgeEffect f63702iY;

    /* JADX INFO: renamed from: ib */
    private List<Object> f63703ib;

    /* JADX INFO: renamed from: in */
    private final Runnable f63704in;

    /* JADX INFO: renamed from: ko */
    private int f63705ko;

    /* JADX INFO: renamed from: lG */
    private Drawable f63706lG;

    /* JADX INFO: renamed from: lL */
    private int f63707lL;

    /* JADX INFO: renamed from: lu */
    private float f63708lu;

    /* JADX INFO: renamed from: mB */
    private int f63709mB;

    /* JADX INFO: renamed from: mn */
    private int f63710mn;

    /* JADX INFO: renamed from: nc */
    private int f63711nc;
    private boolean pDU;

    /* JADX INFO: renamed from: pq */
    private int f63712pq;

    /* JADX INFO: renamed from: qO */
    private int f63713qO;
    private final Sg qsH;
    private int rkt;

    /* JADX INFO: renamed from: tN */
    AbstractC5883Sg f63714tN;

    /* JADX INFO: renamed from: tQ */
    private AlY f63715tQ;
    private float wXo;

    /* JADX INFO: renamed from: zB */
    private float f63716zB;

    /* JADX INFO: renamed from: zG */
    private int f63717zG;

    /* JADX INFO: renamed from: zz */
    private ArrayList<View> f63718zz;

    /* JADX INFO: renamed from: Sg */
    static final int[] f63681Sg = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: wN */
    private static final Comparator<Sg> f63683wN = new Comparator<Sg>() { // from class: com.bytedance.adsdk.ugeno.qsH.tN.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public int compare(Sg sg, Sg sg2) {
            return sg.f63721Sg - sg2.f63721Sg;
        }
    };

    /* JADX INFO: renamed from: vc */
    private static final Interpolator f63682vc = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.qsH.tN.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f3) {
            float f4 = f3 - 1.0f;
            return (f4 * f4 * f4 * f4 * f4) + 1.0f;
        }
    };
    private static final qsH Vmj = new qsH();

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.qsH.tN$AlY */
    /* JADX INFO: loaded from: classes6.dex */
    public interface AlY {
        void YFl(int i3, float f3, int i4);

        void qsH(int i3);
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.qsH.tN$DSW */
    /* JADX INFO: loaded from: classes3.dex */
    public static class DSW extends com.bytedance.adsdk.ugeno.qsH.YFl {
        public static final Parcelable.Creator<DSW> CREATOR = new Parcelable.ClassLoaderCreator<DSW>() { // from class: com.bytedance.adsdk.ugeno.qsH.tN.DSW.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public DSW createFromParcel(Parcel parcel) {
                return new DSW(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public DSW createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new DSW(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public DSW[] newArray(int i3) {
                return new DSW[i3];
            }
        };
        ClassLoader AlY;

        /* JADX INFO: renamed from: Sg */
        int f63719Sg;

        /* JADX INFO: renamed from: tN */
        Parcelable f63720tN;

        DSW(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f63719Sg = parcel.readInt();
            this.f63720tN = parcel.readParcelable(classLoader);
            this.AlY = classLoader;
        }

        public DSW(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f63719Sg + "}";
        }

        @Override // com.bytedance.adsdk.ugeno.qsH.YFl, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f63719Sg);
            parcel.writeParcelable(this.f63720tN, i3);
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.qsH.tN$Sg */
    /* JADX INFO: loaded from: classes.dex */
    static class Sg {
        float AlY;

        /* JADX INFO: renamed from: Sg */
        int f63721Sg;
        Object YFl;

        /* JADX INFO: renamed from: tN */
        boolean f63722tN;

        /* JADX INFO: renamed from: wN */
        float f63723wN;

        Sg() {
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.qsH.tN$YFl */
    /* JADX INFO: loaded from: classes10.dex */
    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface YFl {
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.qsH.tN$qsH */
    /* JADX INFO: loaded from: classes10.dex */
    static class qsH implements Comparator<View> {
        qsH() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            tN tNVar = (tN) view.getLayoutParams();
            tN tNVar2 = (tN) view2.getLayoutParams();
            boolean z2 = tNVar.YFl;
            if (z2 != tNVar2.YFl) {
                return z2 ? 1 : -1;
            }
            return tNVar.f63727wN - tNVar2.f63727wN;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.qsH.tN$tN */
    public static class tN extends ViewGroup.LayoutParams {
        boolean AlY;

        /* JADX INFO: renamed from: Sg */
        public int f63724Sg;
        public boolean YFl;

        /* JADX INFO: renamed from: tN */
        float f63725tN;

        /* JADX INFO: renamed from: vc */
        int f63726vc;

        /* JADX INFO: renamed from: wN */
        int f63727wN;

        public tN() {
            super(-1, -1);
            this.f63725tN = 0.0f;
        }

        public tN(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f63725tN = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5886tN.f63681Sg);
            this.f63724Sg = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.qsH.tN$vc */
    /* JADX INFO: loaded from: classes.dex */
    private class vc extends DataSetObserver {
        vc() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            C5886tN.this.m56622Sg();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            C5886tN.this.m56622Sg();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.qsH.tN$wN */
    /* JADX INFO: loaded from: classes6.dex */
    public interface wN {
        void YFl(View view, float f3);
    }

    public C5886tN(Context context) {
        super(context);
        this.DSW = new ArrayList<>();
        this.qsH = new Sg();
        this.NjR = new Rect();
        this.f63711nc = -1;
        this.f63700eT = null;
        this.YoT = null;
        this.aIu = -3.4028235E38f;
        this.wXo = Float.MAX_VALUE;
        this.f63689Ga = 1;
        this.f63709mB = -1;
        this.dGX = true;
        this.f63691Ld = false;
        this.f63704in = new Runnable() { // from class: com.bytedance.adsdk.ugeno.qsH.tN.3
            @Override // java.lang.Runnable
            public void run() {
                C5886tN.this.setScrollState(0);
                C5886tN.this.m56623tN();
            }
        };
        this.f63685Bn = 0;
        YFl();
    }

    private boolean AlY(int i3) {
        if (this.DSW.size() == 0) {
            if (this.dGX) {
                return false;
            }
            this.Cqy = false;
            YFl(0, 0.0f, 0);
            if (this.Cqy) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        Sg sgNjR = NjR();
        int clientWidth = getClientWidth();
        int i4 = this.rkt;
        int i5 = clientWidth + i4;
        float f3 = clientWidth;
        int i6 = sgNjR.f63721Sg;
        float f4 = ((i3 / f3) - sgNjR.f63723wN) / (sgNjR.AlY + (i4 / f3));
        this.Cqy = false;
        YFl(i6, f4, (int) (i5 * f4));
        if (this.Cqy) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private void DSW() {
        if (this.f63707lL != 0) {
            ArrayList<View> arrayList = this.f63718zz;
            if (arrayList == null) {
                this.f63718zz = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                this.f63718zz.add(getChildAt(i3));
            }
            Collections.sort(this.f63718zz, Vmj);
        }
    }

    private Sg NjR() {
        int i3;
        int clientWidth = getClientWidth();
        float f3 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f4 = clientWidth > 0 ? this.rkt / clientWidth : 0.0f;
        Sg sg = null;
        float f5 = 0.0f;
        int i4 = -1;
        int i5 = 0;
        boolean z2 = true;
        while (i5 < this.DSW.size()) {
            Sg sg2 = this.DSW.get(i5);
            if (!z2 && sg2.f63721Sg != (i3 = i4 + 1)) {
                sg2 = this.qsH;
                sg2.f63723wN = f3 + f5 + f4;
                sg2.f63721Sg = i3;
                sg2.AlY = this.f63714tN.YFl(i3);
                i5--;
            }
            Sg sg3 = sg2;
            f3 = sg3.f63723wN;
            float f6 = sg3.AlY + f3 + f4;
            if (!z2 && scrollX < f3) {
                return sg;
            }
            if (scrollX < f6 || i5 == this.DSW.size() - 1) {
                return sg3;
            }
            int i6 = sg3.f63721Sg;
            float f7 = sg3.AlY;
            i5++;
            z2 = false;
            i4 = i6;
            f5 = f7;
            sg = sg3;
        }
        return sg;
    }

    /* JADX INFO: renamed from: Sg */
    private void m56611Sg(int i3, float f3, int i4) {
        AlY alY = this.f63693RX;
        if (alY != null) {
            alY.YFl(i3, f3, i4);
        }
        List<AlY> list = this.f63690Jc;
        if (list != null) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                AlY alY2 = this.f63690Jc.get(i5);
                if (alY2 != null) {
                    alY2.YFl(i3, f3, i4);
                }
            }
        }
        AlY alY3 = this.f63715tQ;
        if (alY3 != null) {
            alY3.YFl(i3, f3, i4);
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m56612Sg(boolean z2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).setLayerType(z2 ? this.f63699dd : 0, null);
        }
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m56613Sg(float f3) {
        boolean z2;
        boolean z3;
        float f4 = this.f63716zB - f3;
        this.f63716zB = f3;
        float scrollX = getScrollX() + f4;
        float clientWidth = getClientWidth();
        float f5 = this.aIu * clientWidth;
        float f6 = this.wXo * clientWidth;
        boolean z4 = false;
        Sg sg = this.DSW.get(0);
        ArrayList<Sg> arrayList = this.DSW;
        Sg sg2 = arrayList.get(arrayList.size() - 1);
        if (sg.f63721Sg != 0) {
            f5 = sg.f63723wN * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (sg2.f63721Sg != this.f63714tN.YFl() - 1) {
            f6 = sg2.f63723wN * clientWidth;
            z3 = false;
        } else {
            z3 = true;
        }
        if (scrollX < f5) {
            if (z2) {
                this.f63702iY.onPull(Math.abs(f5 - scrollX) / clientWidth);
                z4 = true;
            }
            scrollX = f5;
        } else if (scrollX > f6) {
            if (z3) {
                this.f63684Bh.onPull(Math.abs(scrollX - f6) / clientWidth);
                z4 = true;
            }
            scrollX = f6;
        }
        int i3 = (int) scrollX;
        this.f63716zB += scrollX - i3;
        scrollTo(i3, getScrollY());
        AlY(i3);
        return z4;
    }

    private int YFl(int i3, float f3, int i4, int i5) {
        if (Math.abs(i5) <= this.f63717zG || Math.abs(i4) <= this.f63697ZU) {
            i3 += (int) (f3 + (i3 >= this.AlY ? 0.4f : 0.6f));
        } else if (i4 <= 0) {
            i3++;
        }
        if (this.DSW.size() <= 0) {
            return i3;
        }
        Sg sg = this.DSW.get(0);
        ArrayList<Sg> arrayList = this.DSW;
        return Math.max(sg.f63721Sg, Math.min(i3, arrayList.get(arrayList.size() - 1).f63721Sg));
    }

    private Rect YFl(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private void YFl(int i3, int i4, int i5, int i6) {
        if (i4 > 0 && !this.DSW.isEmpty()) {
            if (!this.f63687GA.isFinished()) {
                this.f63687GA.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i4 - getPaddingLeft()) - getPaddingRight()) + i6)) * (((i3 - getPaddingLeft()) - getPaddingRight()) + i5)), getScrollY());
                return;
            }
        }
        Sg sgM56620Sg = m56620Sg(this.AlY);
        int iMin = (int) ((sgM56620Sg != null ? Math.min(sgM56620Sg.f63723wN, this.wXo) : 0.0f) * ((i3 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            YFl(false);
            scrollTo(iMin, getScrollY());
        }
    }

    private void YFl(int i3, boolean z2, int i4, boolean z3) {
        Sg sgM56620Sg = m56620Sg(i3);
        int clientWidth = sgM56620Sg != null ? (int) (getClientWidth() * Math.max(this.aIu, Math.min(sgM56620Sg.f63723wN, this.wXo))) : 0;
        if (z2) {
            YFl(clientWidth, 0, i4);
            if (z3) {
                m56619wN(i3);
                return;
            }
            return;
        }
        if (z3) {
            m56619wN(i3);
        }
        YFl(false);
        scrollTo(clientWidth, 0);
        AlY(clientWidth);
    }

    private void YFl(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f63709mB) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.f63716zB = motionEvent.getX(i3);
            this.f63709mB = motionEvent.getPointerId(i3);
            VelocityTracker velocityTracker = this.f63694UI;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void YFl(Sg sg, int i3, Sg sg2) {
        int i4;
        int i5;
        Sg sg3;
        Sg sg4;
        int iYFl = this.f63714tN.YFl();
        int clientWidth = getClientWidth();
        float f3 = clientWidth > 0 ? this.rkt / clientWidth : 0.0f;
        if (sg2 != null) {
            int i6 = sg2.f63721Sg;
            int i7 = sg.f63721Sg;
            if (i6 < i7) {
                float fYFl = sg2.f63723wN + sg2.AlY + f3;
                int i8 = i6 + 1;
                int i9 = 0;
                while (i8 <= sg.f63721Sg && i9 < this.DSW.size()) {
                    Sg sg5 = this.DSW.get(i9);
                    while (true) {
                        sg4 = sg5;
                        if (i8 <= sg4.f63721Sg || i9 >= this.DSW.size() - 1) {
                            break;
                        }
                        i9++;
                        sg5 = this.DSW.get(i9);
                    }
                    while (i8 < sg4.f63721Sg) {
                        fYFl += this.f63714tN.YFl(i8) + f3;
                        i8++;
                    }
                    sg4.f63723wN = fYFl;
                    fYFl += sg4.AlY + f3;
                    i8++;
                }
            } else if (i6 > i7) {
                int size = this.DSW.size() - 1;
                float fYFl2 = sg2.f63723wN;
                while (true) {
                    i6--;
                    if (i6 < sg.f63721Sg || size < 0) {
                        break;
                    }
                    Sg sg6 = this.DSW.get(size);
                    while (true) {
                        sg3 = sg6;
                        if (i6 >= sg3.f63721Sg || size <= 0) {
                            break;
                        }
                        size--;
                        sg6 = this.DSW.get(size);
                    }
                    while (i6 > sg3.f63721Sg) {
                        fYFl2 -= this.f63714tN.YFl(i6) + f3;
                        i6--;
                    }
                    fYFl2 -= sg3.AlY + f3;
                    sg3.f63723wN = fYFl2;
                }
            }
        }
        int size2 = this.DSW.size();
        float fYFl3 = sg.f63723wN;
        int i10 = sg.f63721Sg;
        int i11 = i10 - 1;
        this.aIu = i10 == 0 ? fYFl3 : -3.4028235E38f;
        int i12 = iYFl - 1;
        this.wXo = i10 == i12 ? (sg.AlY + fYFl3) - 1.0f : Float.MAX_VALUE;
        int i13 = i3 - 1;
        while (i13 >= 0) {
            Sg sg7 = this.DSW.get(i13);
            while (true) {
                i5 = sg7.f63721Sg;
                if (i11 <= i5) {
                    break;
                }
                fYFl3 -= this.f63714tN.YFl(i11) + f3;
                i11--;
            }
            fYFl3 -= sg7.AlY + f3;
            sg7.f63723wN = fYFl3;
            if (i5 == 0) {
                this.aIu = fYFl3;
            }
            i13--;
            i11--;
        }
        float fYFl4 = sg.f63723wN + sg.AlY + f3;
        int i14 = sg.f63721Sg + 1;
        int i15 = i3 + 1;
        while (i15 < size2) {
            Sg sg8 = this.DSW.get(i15);
            while (true) {
                i4 = sg8.f63721Sg;
                if (i14 >= i4) {
                    break;
                }
                fYFl4 += this.f63714tN.YFl(i14) + f3;
                i14++;
            }
            if (i4 == i12) {
                this.wXo = (sg8.AlY + fYFl4) - 1.0f;
            }
            sg8.f63723wN = fYFl4;
            fYFl4 += sg8.AlY + f3;
            i15++;
            i14++;
        }
        this.f63691Ld = false;
    }

    private void YFl(boolean z2) {
        boolean z3 = this.f63685Bn == 2;
        if (z3) {
            setScrollingCacheEnabled(false);
            if (!this.f63687GA.isFinished()) {
                this.f63687GA.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f63687GA.getCurrX();
                int currY = this.f63687GA.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        AlY(currX);
                    }
                }
            }
        }
        this.f63696YI = false;
        for (int i3 = 0; i3 < this.DSW.size(); i3++) {
            Sg sg = this.DSW.get(i3);
            if (sg.f63722tN) {
                sg.f63722tN = false;
                z3 = true;
            }
        }
        if (z3) {
            if (z2) {
                postOnAnimation(this.f63704in);
            } else {
                this.f63704in.run();
            }
        }
    }

    private boolean YFl(float f3, float f4) {
        if (f3 >= this.f63712pq || f4 <= 0.0f) {
            return f3 > ((float) (getWidth() - this.f63712pq)) && f4 < 0.0f;
        }
        return true;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    /* JADX INFO: renamed from: nc */
    private void m56614nc() {
        this.dXO = false;
        this.Cfr = false;
        VelocityTracker velocityTracker = this.f63694UI;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f63694UI = null;
        }
    }

    private boolean qsH() {
        this.f63709mB = -1;
        m56614nc();
        this.f63702iY.onRelease();
        this.f63684Bh.onRelease();
        return this.f63702iY.isFinished() || this.f63684Bh.isFinished();
    }

    private void setScrollingCacheEnabled(boolean z2) {
        if (this.UZM != z2) {
            this.UZM = z2;
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m56615tN(boolean z2) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z2);
        }
    }

    /* JADX INFO: renamed from: tN */
    private static boolean m56616tN(View view) {
        return view.getClass().getAnnotation(YFl.class) != null;
    }

    /* JADX INFO: renamed from: vc */
    private void m56617vc() {
        int i3 = 0;
        while (i3 < getChildCount()) {
            if (!((tN) getChildAt(i3).getLayoutParams()).YFl) {
                removeViewAt(i3);
                i3--;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: vc */
    private void m56618vc(int i3) {
        List<AlY> list = this.f63690Jc;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                this.f63690Jc.get(i4);
            }
        }
    }

    /* JADX INFO: renamed from: wN */
    private void m56619wN(int i3) {
        AlY alY = this.f63693RX;
        if (alY != null) {
            alY.qsH(i3);
        }
        List<AlY> list = this.f63690Jc;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                AlY alY2 = this.f63690Jc.get(i4);
                if (alY2 != null) {
                    alY2.qsH(i3);
                }
            }
        }
        AlY alY3 = this.f63715tQ;
        if (alY3 != null) {
            alY3.qsH(i3);
        }
    }

    boolean AlY() {
        int i3 = this.AlY;
        if (i3 <= 0) {
            return false;
        }
        YFl(i3 - 1, true);
        return true;
    }

    /* JADX INFO: renamed from: Sg */
    Sg m56620Sg(int i3) {
        for (int i4 = 0; i4 < this.DSW.size(); i4++) {
            Sg sg = this.DSW.get(i4);
            if (sg.f63721Sg == i3) {
                return sg;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    Sg m56621Sg(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return YFl(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* JADX INFO: renamed from: Sg */
    void m56622Sg() {
        int iYFl = this.f63714tN.YFl();
        this.YFl = iYFl;
        boolean z2 = this.DSW.size() < (this.f63689Ga * 2) + 1 && this.DSW.size() < iYFl;
        int iMax = this.AlY;
        int i3 = 0;
        while (i3 < this.DSW.size()) {
            Sg sg = this.DSW.get(i3);
            int iYFl2 = this.f63714tN.YFl(sg.YFl);
            if (iYFl2 != -1) {
                if (iYFl2 == -2) {
                    this.DSW.remove(i3);
                    i3--;
                    this.f63714tN.YFl((ViewGroup) this, sg.f63721Sg, sg.YFl);
                    int i4 = this.AlY;
                    if (i4 == sg.f63721Sg) {
                        iMax = Math.max(0, Math.min(i4, iYFl - 1));
                    }
                } else {
                    int i5 = sg.f63721Sg;
                    if (i5 != iYFl2) {
                        if (i5 == this.AlY) {
                            iMax = iYFl2;
                        }
                        sg.f63721Sg = iYFl2;
                    }
                }
                z2 = true;
            }
            i3++;
        }
        Collections.sort(this.DSW, f63683wN);
        if (z2) {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                tN tNVar = (tN) getChildAt(i6).getLayoutParams();
                if (!tNVar.YFl) {
                    tNVar.f63725tN = 0.0f;
                }
            }
            YFl(iMax, false, true);
            requestLayout();
        }
    }

    float YFl(float f3) {
        return (float) Math.sin((f3 - 0.5f) * 0.47123894f);
    }

    Sg YFl(int i3, int i4) {
        Sg sg = new Sg();
        sg.f63721Sg = i3;
        sg.YFl = this.f63714tN.YFl((ViewGroup) this, i3);
        sg.AlY = this.f63714tN.YFl(i3);
        if (i4 < 0 || i4 >= this.DSW.size()) {
            this.DSW.add(sg);
        } else {
            this.DSW.add(i4, sg);
        }
        return sg;
    }

    Sg YFl(View view) {
        for (int i3 = 0; i3 < this.DSW.size(); i3++) {
            Sg sg = this.DSW.get(i3);
            if (this.f63714tN.YFl(view, sg.YFl)) {
                return sg;
            }
        }
        return null;
    }

    void YFl() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f63687GA = new Scroller(context, f63682vc);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f3 = context.getResources().getDisplayMetrics().density;
        this.f63710mn = viewConfiguration.getScaledPagingTouchSlop();
        this.f63697ZU = (int) (400.0f * f3);
        this.BPI = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f63702iY = new EdgeEffect(context);
        this.f63684Bh = new EdgeEffect(context);
        this.f63717zG = (int) (25.0f * f3);
        this.f63705ko = (int) (2.0f * f3);
        this.f63701hQ = (int) (f3 * 16.0f);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c5 A[PHI: r7 r10 r15
      0x00c5: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:63:0x00e9, B:60:0x00d3, B:52:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x00c5: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:63:0x00e9, B:60:0x00d3, B:52:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x00c5: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:63:0x00e9, B:60:0x00d3, B:52:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    void YFl(int i3) {
        Sg sgM56620Sg;
        String hexString;
        Sg sgYFl;
        Sg sgYFl2;
        Sg sg;
        int i4 = this.AlY;
        if (i4 != i3) {
            sgM56620Sg = m56620Sg(i4);
            this.AlY = i3;
        } else {
            sgM56620Sg = null;
        }
        if (this.f63714tN == null) {
            DSW();
            return;
        }
        if (this.f63696YI) {
            DSW();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        int i5 = this.f63689Ga;
        int iMax = Math.max(0, this.AlY - i5);
        int iYFl = this.f63714tN.YFl();
        int iMin = Math.min(iYFl - 1, this.AlY + i5);
        if (iYFl != this.YFl) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.YFl + ", found: " + iYFl + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f63714tN.getClass());
        }
        int i6 = 0;
        while (true) {
            if (i6 < this.DSW.size()) {
                sgYFl = this.DSW.get(i6);
                int i7 = sgYFl.f63721Sg;
                int i8 = this.AlY;
                if (i7 >= i8) {
                    if (i7 != i8) {
                        break;
                    } else {
                        break;
                    }
                }
                i6++;
            }
            sgYFl = null;
            break;
        }
        if (sgYFl == null && iYFl > 0) {
            sgYFl = YFl(this.AlY, i6);
        }
        if (sgYFl != null) {
            int i9 = i6 - 1;
            Sg sg2 = i9 >= 0 ? this.DSW.get(i9) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - sgYFl.AlY) + (getPaddingLeft() / clientWidth);
            float f3 = 0.0f;
            for (int i10 = this.AlY - 1; i10 >= 0; i10--) {
                if (f3 >= paddingLeft && i10 < iMax) {
                    if (sg2 == null) {
                        break;
                    }
                    if (i10 == sg2.f63721Sg && !sg2.f63722tN) {
                        this.DSW.remove(i9);
                        this.f63714tN.YFl((ViewGroup) this, i10, sg2.YFl);
                        i9--;
                        i6--;
                        if (i9 >= 0) {
                            sg = this.DSW.get(i9);
                        } else {
                            sg = null;
                        }
                        sg2 = sg;
                    }
                } else {
                    if (sg2 == null || i10 != sg2.f63721Sg) {
                        f3 += YFl(i10, i9 + 1).AlY;
                        i6++;
                        if (i9 >= 0) {
                            sg = this.DSW.get(i9);
                        } else {
                            sg = null;
                        }
                    } else {
                        f3 += sg2.AlY;
                        i9--;
                        if (i9 >= 0) {
                            sg = this.DSW.get(i9);
                        } else {
                            sg = null;
                        }
                    }
                    sg2 = sg;
                }
            }
            float f4 = sgYFl.AlY;
            int i11 = i6 + 1;
            if (f4 < 2.0f) {
                Sg sg3 = i11 < this.DSW.size() ? this.DSW.get(i11) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i12 = this.AlY;
                while (true) {
                    i12++;
                    if (i12 >= iYFl) {
                        break;
                    }
                    if (f4 >= paddingRight && i12 > iMin) {
                        if (sg3 == null) {
                            break;
                        }
                        if (i12 == sg3.f63721Sg && !sg3.f63722tN) {
                            this.DSW.remove(i11);
                            this.f63714tN.YFl((ViewGroup) this, i12, sg3.YFl);
                            if (i11 < this.DSW.size()) {
                                sg3 = this.DSW.get(i11);
                            }
                        }
                    } else if (sg3 == null || i12 != sg3.f63721Sg) {
                        Sg sgYFl3 = YFl(i12, i11);
                        i11++;
                        f4 += sgYFl3.AlY;
                        sg3 = i11 < this.DSW.size() ? this.DSW.get(i11) : null;
                    } else {
                        f4 += sg3.AlY;
                        i11++;
                        if (i11 < this.DSW.size()) {
                            sg3 = this.DSW.get(i11);
                        }
                    }
                }
            }
            YFl(sgYFl, i6, sgM56620Sg);
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            tN tNVar = (tN) childAt.getLayoutParams();
            tNVar.f63726vc = i13;
            if (!tNVar.YFl && tNVar.f63725tN == 0.0f && (sgYFl2 = YFl(childAt)) != null) {
                tNVar.f63725tN = sgYFl2.AlY;
                tNVar.f63727wN = sgYFl2.f63721Sg;
            }
        }
        DSW();
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            Sg sgM56621Sg = viewFindFocus != null ? m56621Sg(viewFindFocus) : null;
            if (sgM56621Sg == null || sgM56621Sg.f63721Sg != this.AlY) {
                for (int i14 = 0; i14 < getChildCount(); i14++) {
                    View childAt2 = getChildAt(i14);
                    Sg sgYFl4 = YFl(childAt2);
                    if (sgYFl4 != null && sgYFl4.f63721Sg == this.AlY && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    protected void YFl(int i3, float f3, int i4) {
        int iMax;
        int width;
        int left;
        if (this.f63695VB > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                tN tNVar = (tN) childAt.getLayoutParams();
                if (tNVar.YFl) {
                    int i6 = tNVar.f63724Sg & 7;
                    if (i6 != 1) {
                        if (i6 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i6 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i7 = iMax;
                    width = paddingLeft;
                    paddingLeft = i7;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        m56611Sg(i3, f3, i4);
        if (this.Hjb != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i8 = 0; i8 < childCount2; i8++) {
                View childAt2 = getChildAt(i8);
                if (!((tN) childAt2.getLayoutParams()).YFl) {
                    this.Hjb.YFl(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.Cqy = true;
    }

    void YFl(int i3, int i4, int i5) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f63687GA;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.pDU ? this.f63687GA.getCurrX() : this.f63687GA.getStartX();
            this.f63687GA.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i6 = scrollX;
        int scrollY = getScrollY();
        int i7 = i3 - i6;
        int i8 = i4 - scrollY;
        if (i7 == 0 && i8 == 0) {
            YFl(false);
            m56623tN();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i9 = clientWidth / 2;
        float f3 = clientWidth;
        float f4 = i9;
        float fYFl = f4 + (YFl(Math.min(1.0f, (Math.abs(i7) * 1.0f) / f3)) * f4);
        int iAbs2 = Math.abs(i5);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fYFl / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i7) / ((f3 * this.f63714tN.YFl(this.AlY)) + this.rkt)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.pDU = false;
        this.f63687GA.startScroll(i6, scrollY, i7, i8, iMin);
        postInvalidateOnAnimation();
    }

    public void YFl(int i3, boolean z2) {
        this.f63696YI = false;
        YFl(i3, z2, false);
    }

    void YFl(int i3, boolean z2, boolean z3) {
        YFl(i3, z2, z3, 0);
    }

    void YFl(int i3, boolean z2, boolean z3, int i4) {
        AbstractC5883Sg abstractC5883Sg = this.f63714tN;
        if (abstractC5883Sg == null || abstractC5883Sg.YFl() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z3 && this.AlY == i3 && this.DSW.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i3 < 0) {
            i3 = 0;
        } else if (i3 >= this.f63714tN.YFl()) {
            i3 = this.f63714tN.YFl() - 1;
        }
        int i5 = this.f63689Ga;
        int i6 = this.AlY;
        if (i3 > i6 + i5 || i3 < i6 - i5) {
            for (int i7 = 0; i7 < this.DSW.size(); i7++) {
                this.DSW.get(i7).f63722tN = true;
            }
        }
        boolean z4 = this.AlY != i3;
        if (!this.dGX) {
            YFl(i3);
            YFl(i3, z2, i4, z4);
        } else {
            this.AlY = i3;
            if (z4) {
                m56619wN(i3);
            }
            requestLayout();
        }
    }

    public void YFl(AlY alY) {
        if (this.f63690Jc == null) {
            this.f63690Jc = new ArrayList();
        }
        this.f63690Jc.add(alY);
    }

    public void YFl(boolean z2, wN wNVar) {
        YFl(z2, wNVar, 2);
    }

    public void YFl(boolean z2, wN wNVar, int i3) {
        boolean z3 = wNVar != null;
        boolean z4 = z3 != (this.Hjb != null);
        this.Hjb = wNVar;
        setChildrenDrawingOrderEnabled(z3);
        if (z3) {
            this.f63707lL = z2 ? 2 : 1;
            this.f63699dd = i3;
        } else {
            this.f63707lL = 0;
        }
        if (z4) {
            m56623tN();
        }
    }

    public boolean YFl(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return keyEvent.hasModifiers(2) ? AlY() : m56624tN(17);
            }
            if (keyCode == 22) {
                return keyEvent.hasModifiers(2) ? m56625wN() : m56624tN(66);
            }
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return m56624tN(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return m56624tN(1);
                }
            }
        }
        return false;
    }

    protected boolean YFl(View view, boolean z2, int i3, int i4, int i5) {
        int i6;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i7 = i4 + scrollX;
                if (i7 >= childAt.getLeft() && i7 < childAt.getRight() && (i6 = i5 + scrollY) >= childAt.getTop() && i6 < childAt.getBottom() && YFl(childAt, true, i3, i7 - childAt.getLeft(), i6 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z2 && view.canScrollHorizontally(-i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i3, int i4) {
        Sg sgYFl;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                View childAt = getChildAt(i5);
                if (childAt.getVisibility() == 0 && (sgYFl = YFl(childAt)) != null && sgYFl.f63721Sg == this.AlY) {
                    childAt.addFocusables(arrayList, i3, i4);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i4 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        Sg sgYFl;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (sgYFl = YFl(childAt)) != null && sgYFl.f63721Sg == this.AlY) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        tN tNVar = (tN) layoutParams;
        boolean zM56616tN = tNVar.YFl | m56616tN(view);
        tNVar.YFl = zM56616tN;
        if (!this.f63698bZ) {
            super.addView(view, i3, layoutParams);
        } else {
            if (zM56616tN) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            tNVar.AlY = true;
            addViewInLayout(view, i3, layoutParams);
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i3) {
        if (this.f63714tN == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i3 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.aIu));
        }
        return i3 > 0 && scrollX < ((int) (((float) clientWidth) * this.wXo));
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof tN) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.pDU = true;
        if (this.f63687GA.isFinished() || !this.f63687GA.computeScrollOffset()) {
            YFl(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f63687GA.getCurrX();
        int currY = this.f63687GA.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!AlY(currX)) {
                this.f63687GA.abortAnimation();
                scrollTo(0, currY);
            }
        }
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || YFl(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        Sg sgYFl;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (sgYFl = YFl(childAt)) != null && sgYFl.f63721Sg == this.AlY && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        AbstractC5883Sg abstractC5883Sg;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (abstractC5883Sg = this.f63714tN) != null && abstractC5883Sg.YFl() > 1)) {
            if (!this.f63702iY.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.aIu * width);
                this.f63702iY.setSize(height, width);
                zDraw = this.f63702iY.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f63684Bh.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.wXo + 1.0f)) * width2);
                this.f63684Bh.setSize(height2, width2);
                zDraw |= this.f63684Bh.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.f63702iY.finish();
            this.f63684Bh.finish();
        }
        if (zDraw) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f63706lG;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new tN();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new tN(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public AbstractC5883Sg getAdapter() {
        return this.f63714tN;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i3, int i4) {
        if (this.f63707lL == 2) {
            i4 = (i3 - 1) - i4;
        }
        return ((tN) this.f63718zz.get(i4).getLayoutParams()).f63726vc;
    }

    public int getCurrentItem() {
        return this.AlY;
    }

    public int getOffscreenPageLimit() {
        return this.f63689Ga;
    }

    public int getPageMargin() {
        return this.rkt;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.dGX = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f63704in);
        Scroller scroller = this.f63687GA;
        if (scroller != null && !scroller.isFinished()) {
            this.f63687GA.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i3;
        float f3;
        super.onDraw(canvas);
        if (this.rkt <= 0 || this.f63706lG == null || this.DSW.size() <= 0 || this.f63714tN == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f4 = width;
        float f5 = this.rkt / f4;
        int i4 = 0;
        Sg sg = this.DSW.get(0);
        float f6 = sg.f63723wN;
        int size = this.DSW.size();
        int i5 = sg.f63721Sg;
        int i6 = this.DSW.get(size - 1).f63721Sg;
        while (i5 < i6) {
            while (true) {
                i3 = sg.f63721Sg;
                if (i5 <= i3 || i4 >= size) {
                    break;
                }
                i4++;
                sg = this.DSW.get(i4);
            }
            if (i5 == i3) {
                float f7 = sg.f63723wN;
                float f8 = sg.AlY;
                f3 = (f7 + f8) * f4;
                f6 = f7 + f8 + f5;
            } else {
                float fYFl = this.f63714tN.YFl(i5);
                f3 = (f6 + fYFl) * f4;
                f6 += fYFl + f5;
            }
            if (this.rkt + f3 > scrollX) {
                this.f63706lG.setBounds(Math.round(f3), this.Wwa, Math.round(this.rkt + f3), this.f63713qO);
                this.f63706lG.draw(canvas);
            }
            if (f3 > scrollX + width) {
                return;
            }
            i5++;
            f5 = f5;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            qsH();
            return false;
        }
        if (action != 0) {
            if (this.dXO) {
                return true;
            }
            if (this.Cfr) {
                return false;
            }
        }
        if (action == 0) {
            float x2 = motionEvent.getX();
            this.f63688GS = x2;
            this.f63716zB = x2;
            float y2 = motionEvent.getY();
            this.f63708lu = y2;
            this.Sco = y2;
            this.f63709mB = motionEvent.getPointerId(0);
            this.Cfr = false;
            this.pDU = true;
            this.f63687GA.computeScrollOffset();
            if (this.f63685Bn != 2 || Math.abs(this.f63687GA.getFinalX() - this.f63687GA.getCurrX()) <= this.f63705ko) {
                YFl(false);
                this.dXO = false;
            } else {
                this.f63687GA.abortAnimation();
                this.f63696YI = false;
                m56623tN();
                this.dXO = true;
                m56615tN(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i3 = this.f63709mB;
            if (i3 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i3)) != -1) {
                float x3 = motionEvent.getX(iFindPointerIndex);
                float f3 = x3 - this.f63716zB;
                float fAbs = Math.abs(f3);
                float y3 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y3 - this.f63708lu);
                if (f3 != 0.0f && !YFl(this.f63716zB, f3) && YFl(this, false, (int) f3, (int) x3, (int) y3)) {
                    this.f63716zB = x3;
                    this.Sco = y3;
                    this.Cfr = true;
                    return false;
                }
                int i4 = this.f63710mn;
                if (fAbs > i4 && fAbs * 0.5f > fAbs2) {
                    this.dXO = true;
                    m56615tN(true);
                    setScrollState(1);
                    float f4 = this.f63688GS;
                    float f5 = this.f63710mn;
                    this.f63716zB = f3 > 0.0f ? f4 + f5 : f4 - f5;
                    this.Sco = y3;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i4) {
                    this.Cfr = true;
                }
                if (this.dXO && m56613Sg(x3)) {
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            YFl(motionEvent);
        }
        if (this.f63694UI == null) {
            this.f63694UI = VelocityTracker.obtain();
        }
        this.f63694UI.addMovement(motionEvent);
        return this.dXO;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        boolean z3;
        Sg sgYFl;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i7 = i5 - i3;
        int i8 = i6 - i4;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                tN tNVar = (tN) childAt.getLayoutParams();
                if (tNVar.YFl) {
                    int i11 = tNVar.f63724Sg;
                    int i12 = i11 & 7;
                    int i13 = i11 & InterfaceC13347c3.d.b.f99519j;
                    if (i12 != 1) {
                        if (i12 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i12 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i7 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i13 != 16) {
                            if (i13 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i13 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i8 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i14 = paddingLeft + scrollX;
                            childAt.layout(i14, paddingTop, childAt.getMeasuredWidth() + i14, paddingTop + childAt.getMeasuredHeight());
                            i9++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i8 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i15 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i15;
                        int i16 = paddingLeft + scrollX;
                        childAt.layout(i16, paddingTop, childAt.getMeasuredWidth() + i16, paddingTop + childAt.getMeasuredHeight());
                        i9++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i7 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i17 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i17;
                    if (i13 != 16) {
                        if (i13 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i13 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i8 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i18 = paddingLeft + scrollX;
                        childAt.layout(i18, paddingTop, childAt.getMeasuredWidth() + i18, paddingTop + childAt.getMeasuredHeight());
                        i9++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i8 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i19 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i19;
                    int i110 = paddingLeft + scrollX;
                    childAt.layout(i110, paddingTop, childAt.getMeasuredWidth() + i110, paddingTop + childAt.getMeasuredHeight());
                    i9++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i20 = (i7 - paddingLeft) - paddingRight;
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8) {
                tN tNVar2 = (tN) childAt2.getLayoutParams();
                if (!tNVar2.YFl && (sgYFl = YFl(childAt2)) != null) {
                    float f3 = i20;
                    int i22 = ((int) (sgYFl.f63723wN * f3)) + paddingLeft;
                    if (tNVar2.AlY) {
                        tNVar2.AlY = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f3 * tNVar2.f63725tN), 1073741824), View.MeasureSpec.makeMeasureSpec((i8 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i22, paddingTop, childAt2.getMeasuredWidth() + i22, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.Wwa = paddingTop;
        this.f63713qO = i8 - paddingBottom;
        this.f63695VB = i9;
        if (this.dGX) {
            z3 = false;
            YFl(this.AlY, false, 0, false);
        } else {
            z3 = false;
        }
        this.dGX = z3;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae A[SYNTHETIC] */
    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        tN tNVar;
        tN tNVar2;
        int i5;
        int i6;
        int i7;
        setMeasuredDimension(View.getDefaultSize(0, i3), View.getDefaultSize(0, i4));
        int measuredWidth = getMeasuredWidth();
        this.f63712pq = Math.min(measuredWidth / 10, this.f63701hQ);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i8 = 0;
        while (true) {
            boolean z2 = true;
            int i9 = 1073741824;
            if (i8 >= childCount) {
                break;
            }
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8 && (tNVar2 = (tN) childAt.getLayoutParams()) != null && tNVar2.YFl) {
                int i10 = tNVar2.f63724Sg;
                int i11 = i10 & 7;
                int i12 = i10 & InterfaceC13347c3.d.b.f99519j;
                boolean z3 = i12 == 48 || i12 == 80;
                if (i11 != 3 && i11 != 5) {
                    z2 = false;
                }
                int i13 = Integer.MIN_VALUE;
                if (z3) {
                    i13 = 1073741824;
                } else {
                    i5 = z2 ? 1073741824 : Integer.MIN_VALUE;
                    i6 = ((ViewGroup.LayoutParams) tNVar2).width;
                    if (i6 != -2) {
                        if (i6 == -1) {
                            i6 = paddingLeft;
                        }
                        i13 = 1073741824;
                    } else {
                        i6 = paddingLeft;
                    }
                    i7 = ((ViewGroup.LayoutParams) tNVar2).height;
                    if (i7 != -2) {
                        i7 = measuredHeight;
                        i9 = i5;
                    } else if (i7 == -1) {
                        i7 = measuredHeight;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, i13), View.MeasureSpec.makeMeasureSpec(i7, i9));
                    if (z3) {
                        measuredHeight -= childAt.getMeasuredHeight();
                    } else if (z2) {
                        paddingLeft -= childAt.getMeasuredWidth();
                    }
                }
                i6 = ((ViewGroup.LayoutParams) tNVar2).width;
                if (i6 != -2) {
                    if (i6 == -1) {
                        i6 = paddingLeft;
                    }
                    i13 = 1073741824;
                } else {
                    i6 = paddingLeft;
                }
                i7 = ((ViewGroup.LayoutParams) tNVar2).height;
                if (i7 != -2) {
                    i7 = measuredHeight;
                    i9 = i5;
                } else if (i7 == -1) {
                    i7 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, i13), View.MeasureSpec.makeMeasureSpec(i7, i9));
                if (z3) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z2) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i8++;
        }
        this.f63692Ne = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.VOe = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f63698bZ = true;
        m56623tN();
        this.f63698bZ = false;
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            View childAt2 = getChildAt(i14);
            if (childAt2.getVisibility() != 8 && ((tNVar = (tN) childAt2.getLayoutParams()) == null || !tNVar.YFl)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * tNVar.f63725tN), 1073741824), this.VOe);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i3, Rect rect) {
        int i4;
        int i5;
        int i6;
        Sg sgYFl;
        int childCount = getChildCount();
        if ((i3 & 2) != 0) {
            i5 = childCount;
            i4 = 0;
            i6 = 1;
        } else {
            i4 = childCount - 1;
            i5 = -1;
            i6 = -1;
        }
        while (i4 != i5) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() == 0 && (sgYFl = YFl(childAt)) != null && sgYFl.f63721Sg == this.AlY && childAt.requestFocus(i3, rect)) {
                return true;
            }
            i4 += i6;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof DSW)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        DSW dsw = (DSW) parcelable;
        super.onRestoreInstanceState(dsw.YFl());
        if (this.f63714tN != null) {
            YFl(dsw.f63719Sg, false, true);
            return;
        }
        this.f63711nc = dsw.f63719Sg;
        this.f63700eT = dsw.f63720tN;
        this.YoT = dsw.AlY;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        DSW dsw = new DSW(super.onSaveInstanceState());
        dsw.f63719Sg = this.AlY;
        AbstractC5883Sg abstractC5883Sg = this.f63714tN;
        if (abstractC5883Sg != null) {
            dsw.f63720tN = abstractC5883Sg.m56609Sg();
        }
        return dsw;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        if (i3 != i5) {
            int i7 = this.rkt;
            YFl(i3, i5, i7, i7);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC5883Sg abstractC5883Sg;
        int iFindPointerIndex;
        if (this.fIu) {
            return true;
        }
        boolean zQsH = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (abstractC5883Sg = this.f63714tN) == null || abstractC5883Sg.YFl() == 0) {
            return false;
        }
        if (this.f63694UI == null) {
            this.f63694UI = VelocityTracker.obtain();
        }
        this.f63694UI.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f63687GA.abortAnimation();
            this.f63696YI = false;
            m56623tN();
            float x2 = motionEvent.getX();
            this.f63688GS = x2;
            this.f63716zB = x2;
            float y2 = motionEvent.getY();
            this.f63708lu = y2;
            this.Sco = y2;
            this.f63709mB = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (actionIndex != -1) {
                            this.f63716zB = motionEvent.getX(actionIndex);
                            this.f63709mB = motionEvent.getPointerId(actionIndex);
                        }
                    } else if (action == 6) {
                        YFl(motionEvent);
                        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f63709mB);
                        if (iFindPointerIndex2 != -1) {
                            this.f63716zB = motionEvent.getX(iFindPointerIndex2);
                        }
                    }
                } else if (this.dXO) {
                    YFl(this.AlY, true, 0, false);
                    zQsH = qsH();
                }
            } else if (!this.dXO) {
                int iFindPointerIndex3 = motionEvent.findPointerIndex(this.f63709mB);
                if (iFindPointerIndex3 == -1) {
                    zQsH = qsH();
                } else {
                    float x3 = motionEvent.getX(iFindPointerIndex3);
                    float fAbs = Math.abs(x3 - this.f63716zB);
                    float y3 = motionEvent.getY(iFindPointerIndex3);
                    float fAbs2 = Math.abs(y3 - this.Sco);
                    if (fAbs > this.f63710mn && fAbs > fAbs2) {
                        this.dXO = true;
                        m56615tN(true);
                        float f3 = this.f63688GS;
                        this.f63716zB = x3 - f3 > 0.0f ? f3 + this.f63710mn : f3 - this.f63710mn;
                        this.Sco = y3;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.dXO) {
                        zQsH = m56613Sg(motionEvent.getX(iFindPointerIndex));
                    }
                }
            } else if (this.dXO && (iFindPointerIndex = motionEvent.findPointerIndex(this.f63709mB)) != -1) {
                zQsH = m56613Sg(motionEvent.getX(iFindPointerIndex));
            }
        } else if (this.dXO) {
            VelocityTracker velocityTracker = this.f63694UI;
            velocityTracker.computeCurrentVelocity(1000, this.BPI);
            int xVelocity = (int) velocityTracker.getXVelocity(this.f63709mB);
            this.f63696YI = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            Sg sgNjR = NjR();
            float f4 = clientWidth;
            float f5 = this.rkt / f4;
            int i3 = sgNjR.f63721Sg;
            float f6 = ((scrollX / f4) - sgNjR.f63723wN) / (sgNjR.AlY + f5);
            int iFindPointerIndex4 = motionEvent.findPointerIndex(this.f63709mB);
            if (iFindPointerIndex4 != -1) {
                YFl(YFl(i3, f6, xVelocity, (int) (motionEvent.getX(iFindPointerIndex4) - this.f63688GS)), true, true, xVelocity);
                zQsH = qsH();
            }
        }
        if (zQsH) {
            postInvalidateOnAnimation();
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f63698bZ) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(AbstractC5883Sg abstractC5883Sg) {
        AbstractC5883Sg abstractC5883Sg2 = this.f63714tN;
        if (abstractC5883Sg2 != null) {
            abstractC5883Sg2.YFl((DataSetObserver) null);
            for (int i3 = 0; i3 < this.DSW.size(); i3++) {
                Sg sg = this.DSW.get(i3);
                this.f63714tN.YFl((ViewGroup) this, sg.f63721Sg, sg.YFl);
            }
            this.DSW.clear();
            m56617vc();
            this.AlY = 0;
            scrollTo(0, 0);
        }
        this.f63714tN = abstractC5883Sg;
        this.YFl = 0;
        if (abstractC5883Sg != null) {
            if (this.f63686EH == null) {
                this.f63686EH = new vc();
            }
            this.f63714tN.YFl((DataSetObserver) this.f63686EH);
            this.f63696YI = false;
            boolean z2 = this.dGX;
            this.dGX = true;
            this.YFl = this.f63714tN.YFl();
            int i4 = this.f63711nc;
            if (i4 >= 0) {
                YFl(i4, false, true);
                this.f63711nc = -1;
                this.f63700eT = null;
                this.YoT = null;
            } else if (z2) {
                requestLayout();
            } else {
                m56623tN();
            }
        }
        List<Object> list = this.f63703ib;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.f63703ib.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f63703ib.get(i5);
        }
    }

    public void setCurrentItem(int i3) {
        this.f63696YI = false;
        YFl(i3, !this.dGX, false);
    }

    public void setOffscreenPageLimit(int i3) {
        if (i3 <= 0) {
            Log.w("ViewPager", "Requested offscreen page limit " + i3 + " too small; defaulting to 1");
            i3 = 1;
        }
        if (i3 != this.f63689Ga) {
            this.f63689Ga = i3;
            m56623tN();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(AlY alY) {
        this.f63693RX = alY;
    }

    public void setPageMargin(int i3) {
        int i4 = this.rkt;
        this.rkt = i3;
        int width = getWidth();
        YFl(width, width, i3, i4);
        requestLayout();
    }

    public void setPageMarginDrawable(int i3) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i3));
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f63706lG = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i3) {
        if (this.f63685Bn == i3) {
            return;
        }
        this.f63685Bn = i3;
        if (this.Hjb != null) {
            m56612Sg(i3 != 0);
        }
        m56618vc(i3);
    }

    public void setScroller(Scroller scroller) {
        this.f63687GA = scroller;
    }

    /* JADX INFO: renamed from: tN */
    void m56623tN() {
        YFl(this.AlY);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b9  */
    /* JADX INFO: renamed from: tN */
    public boolean m56624tN(int i3) {
        boolean zAlY;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i3);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i3 == 17 || i3 == 1) {
                zAlY = AlY();
            } else if (i3 == 66 || i3 == 2) {
                zAlY = m56625wN();
            } else {
                zAlY = false;
            }
        } else if (i3 == 17) {
            zAlY = (viewFindFocus == null || YFl(this.NjR, viewFindNextFocus).left < YFl(this.NjR, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : AlY();
        } else if (i3 == 66) {
            int i4 = YFl(this.NjR, viewFindNextFocus).left;
            int i5 = YFl(this.NjR, viewFindFocus).left;
            if (viewFindFocus == null || i4 > i5) {
                zAlY = viewFindNextFocus.requestFocus();
            } else {
                zAlY = m56625wN();
            }
        } else {
            zAlY = false;
        }
        if (zAlY) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i3));
        }
        return zAlY;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f63706lG;
    }

    /* JADX INFO: renamed from: wN */
    boolean m56625wN() {
        AbstractC5883Sg abstractC5883Sg = this.f63714tN;
        if (abstractC5883Sg == null || this.AlY >= abstractC5883Sg.YFl() - 1) {
            return false;
        }
        YFl(this.AlY + 1, true);
        return true;
    }
}
