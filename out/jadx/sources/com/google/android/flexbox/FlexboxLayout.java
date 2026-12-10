package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class FlexboxLayout extends ViewGroup implements FlexContainer {

    /* JADX INFO: renamed from: b */
    private int f81037b;

    /* JADX INFO: renamed from: c */
    private int f81038c;

    /* JADX INFO: renamed from: d */
    private int f81039d;

    /* JADX INFO: renamed from: f */
    private int f81040f;

    /* JADX INFO: renamed from: g */
    private int f81041g;

    /* JADX INFO: renamed from: h */
    private int f81042h;

    /* JADX INFO: renamed from: i */
    private Drawable f81043i;

    /* JADX INFO: renamed from: j */
    private Drawable f81044j;

    /* JADX INFO: renamed from: k */
    private int f81045k;

    /* JADX INFO: renamed from: l */
    private int f81046l;

    /* JADX INFO: renamed from: m */
    private int f81047m;

    /* JADX INFO: renamed from: n */
    private int f81048n;

    /* JADX INFO: renamed from: o */
    private int[] f81049o;

    /* JADX INFO: renamed from: p */
    private SparseIntArray f81050p;

    /* JADX INFO: renamed from: q */
    private FlexboxHelper f81051q;

    /* JADX INFO: renamed from: r */
    private List f81052r;

    /* JADX INFO: renamed from: s */
    private FlexboxHelper.FlexLinesResult f81053s;

    /* JADX INFO: loaded from: classes8.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface DividerMode {
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new Parcelable.Creator<LayoutParams>() { // from class: com.google.android.flexbox.FlexboxLayout.LayoutParams.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int i3) {
                return new LayoutParams[i3];
            }
        };

        /* JADX INFO: renamed from: b */
        private int f81054b;

        /* JADX INFO: renamed from: c */
        private float f81055c;

        /* JADX INFO: renamed from: d */
        private float f81056d;

        /* JADX INFO: renamed from: f */
        private int f81057f;

        /* JADX INFO: renamed from: g */
        private float f81058g;

        /* JADX INFO: renamed from: h */
        private int f81059h;

        /* JADX INFO: renamed from: i */
        private int f81060i;

        /* JADX INFO: renamed from: j */
        private int f81061j;

        /* JADX INFO: renamed from: k */
        private int f81062k;

        /* JADX INFO: renamed from: l */
        private boolean f81063l;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f81054b = 1;
            this.f81055c = 0.0f;
            this.f81056d = 1.0f;
            this.f81057f = -1;
            this.f81058g = -1.0f;
            this.f81059h = -1;
            this.f81060i = -1;
            this.f81061j = 16777215;
            this.f81062k = 16777215;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f81122c);
            this.f81054b = typedArrayObtainStyledAttributes.getInt(R.styleable.f81131l, 1);
            this.f81055c = typedArrayObtainStyledAttributes.getFloat(R.styleable.f81125f, 0.0f);
            this.f81056d = typedArrayObtainStyledAttributes.getFloat(R.styleable.f81126g, 1.0f);
            this.f81057f = typedArrayObtainStyledAttributes.getInt(R.styleable.f81123d, -1);
            this.f81058g = typedArrayObtainStyledAttributes.getFraction(R.styleable.f81124e, 1, 1, -1.0f);
            this.f81059h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f81130k, -1);
            this.f81060i = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f81129j, -1);
            this.f81061j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f81128i, 16777215);
            this.f81062k = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f81127h, 16777215);
            this.f81063l = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f81132m, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        protected LayoutParams(Parcel parcel) {
            super(0, 0);
            this.f81054b = 1;
            this.f81055c = 0.0f;
            this.f81056d = 1.0f;
            this.f81057f = -1;
            this.f81058g = -1.0f;
            this.f81059h = -1;
            this.f81060i = -1;
            this.f81061j = 16777215;
            this.f81062k = 16777215;
            this.f81054b = parcel.readInt();
            this.f81055c = parcel.readFloat();
            this.f81056d = parcel.readFloat();
            this.f81057f = parcel.readInt();
            this.f81058g = parcel.readFloat();
            this.f81059h = parcel.readInt();
            this.f81060i = parcel.readInt();
            this.f81061j = parcel.readInt();
            this.f81062k = parcel.readInt();
            this.f81063l = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f81054b = 1;
            this.f81055c = 0.0f;
            this.f81056d = 1.0f;
            this.f81057f = -1;
            this.f81058g = -1.0f;
            this.f81059h = -1;
            this.f81060i = -1;
            this.f81061j = 16777215;
            this.f81062k = 16777215;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f81054b = 1;
            this.f81055c = 0.0f;
            this.f81056d = 1.0f;
            this.f81057f = -1;
            this.f81058g = -1.0f;
            this.f81059h = -1;
            this.f81060i = -1;
            this.f81061j = 16777215;
            this.f81062k = 16777215;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f81054b = 1;
            this.f81055c = 0.0f;
            this.f81056d = 1.0f;
            this.f81057f = -1;
            this.f81058g = -1.0f;
            this.f81059h = -1;
            this.f81060i = -1;
            this.f81061j = 16777215;
            this.f81062k = 16777215;
            this.f81054b = layoutParams.f81054b;
            this.f81055c = layoutParams.f81055c;
            this.f81056d = layoutParams.f81056d;
            this.f81057f = layoutParams.f81057f;
            this.f81058g = layoutParams.f81058g;
            this.f81059h = layoutParams.f81059h;
            this.f81060i = layoutParams.f81060i;
            this.f81061j = layoutParams.f81061j;
            this.f81062k = layoutParams.f81062k;
            this.f81063l = layoutParams.f81063l;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: O1 */
        public int mo74382O1() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: U0 */
        public int mo74383U0() {
            return this.f81057f;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: W0 */
        public float mo74384W0() {
            return this.f81056d;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: Z */
        public int mo74385Z() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: a2 */
        public int mo74386a2() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: b2 */
        public int mo74387b2() {
            return this.f81060i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: f2 */
        public int mo74388f2() {
            return this.f81062k;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return this.f81054b;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: h1 */
        public void mo74389h1(int i3) {
            this.f81060i = i3;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: j1 */
        public float mo74390j1() {
            return this.f81055c;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: k1 */
        public float mo74391k1() {
            return this.f81058g;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: o1 */
        public boolean mo74392o1() {
            return this.f81063l;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinWidth(int i3) {
            this.f81059h = i3;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: w */
        public int mo74393w() {
            return this.f81061j;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: w0 */
        public int mo74394w0() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f81054b);
            parcel.writeFloat(this.f81055c);
            parcel.writeFloat(this.f81056d);
            parcel.writeInt(this.f81057f);
            parcel.writeFloat(this.f81058g);
            parcel.writeInt(this.f81059h);
            parcel.writeInt(this.f81060i);
            parcel.writeInt(this.f81061j);
            parcel.writeInt(this.f81062k);
            parcel.writeByte(this.f81063l ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: x */
        public int mo74395x() {
            return this.f81059h;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m74461a(int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (((FlexLine) this.f81052r.get(i4)).m74398c() > 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m74462b(int i3, int i4) {
        for (int i5 = 1; i5 <= i4; i5++) {
            View viewM74477l = m74477l(i3 - i5);
            if (viewM74477l != null && viewM74477l.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private void m74463d(Canvas canvas, boolean z2, boolean z3) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f81052r.size();
        for (int i3 = 0; i3 < size; i3++) {
            FlexLine flexLine = (FlexLine) this.f81052r.get(i3);
            for (int i4 = 0; i4 < flexLine.f81014h; i4++) {
                int i5 = flexLine.f81021o + i4;
                View viewM74477l = m74477l(i5);
                if (viewM74477l != null && viewM74477l.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewM74477l.getLayoutParams();
                    if (m74467n(i5, i4)) {
                        m74466g(canvas, z2 ? viewM74477l.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (viewM74477l.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f81048n, flexLine.f81008b, flexLine.f81013g);
                    }
                    if (i4 == flexLine.f81014h - 1 && (this.f81046l & 4) > 0) {
                        m74466g(canvas, z2 ? (viewM74477l.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f81048n : viewM74477l.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, flexLine.f81008b, flexLine.f81013g);
                    }
                }
            }
            if (m74468p(i3)) {
                m74465f(canvas, paddingLeft, z3 ? flexLine.f81010d : flexLine.f81008b - this.f81047m, iMax);
            }
            if (m74469q(i3) && (this.f81045k & 4) > 0) {
                m74465f(canvas, paddingLeft, z3 ? flexLine.f81008b - this.f81047m : flexLine.f81010d, iMax);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m74464e(Canvas canvas, boolean z2, boolean z3) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f81052r.size();
        for (int i3 = 0; i3 < size; i3++) {
            FlexLine flexLine = (FlexLine) this.f81052r.get(i3);
            for (int i4 = 0; i4 < flexLine.f81014h; i4++) {
                int i5 = flexLine.f81021o + i4;
                View viewM74477l = m74477l(i5);
                if (viewM74477l != null && viewM74477l.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewM74477l.getLayoutParams();
                    if (m74467n(i5, i4)) {
                        m74465f(canvas, flexLine.f81007a, z3 ? viewM74477l.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : (viewM74477l.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f81047m, flexLine.f81013g);
                    }
                    if (i4 == flexLine.f81014h - 1 && (this.f81045k & 4) > 0) {
                        m74465f(canvas, flexLine.f81007a, z3 ? (viewM74477l.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f81047m : viewM74477l.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, flexLine.f81013g);
                    }
                }
            }
            if (m74468p(i3)) {
                m74466g(canvas, z2 ? flexLine.f81009c : flexLine.f81007a - this.f81048n, paddingTop, iMax);
            }
            if (m74469q(i3) && (this.f81046l & 4) > 0) {
                m74466g(canvas, z2 ? flexLine.f81007a - this.f81048n : flexLine.f81009c, paddingTop, iMax);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m74465f(Canvas canvas, int i3, int i4, int i5) {
        Drawable drawable = this.f81043i;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i3, i4, i5 + i3, this.f81047m + i4);
        this.f81043i.draw(canvas);
    }

    /* JADX INFO: renamed from: g */
    private void m74466g(Canvas canvas, int i3, int i4, int i5) {
        Drawable drawable = this.f81044j;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i3, i4, this.f81048n + i3, i5 + i4);
        this.f81044j.draw(canvas);
    }

    /* JADX INFO: renamed from: n */
    private boolean m74467n(int i3, int i4) {
        if (m74462b(i3, i4)) {
            if (mo74373D()) {
                return (this.f81046l & 1) != 0;
            }
            return (this.f81045k & 1) != 0;
        }
        if (mo74373D()) {
            return (this.f81046l & 2) != 0;
        }
        return (this.f81045k & 2) != 0;
    }

    /* JADX INFO: renamed from: p */
    private boolean m74468p(int i3) {
        if (i3 < 0 || i3 >= this.f81052r.size()) {
            return false;
        }
        if (m74461a(i3)) {
            if (mo74373D()) {
                return (this.f81045k & 1) != 0;
            }
            return (this.f81046l & 1) != 0;
        }
        if (mo74373D()) {
            return (this.f81045k & 2) != 0;
        }
        return (this.f81046l & 2) != 0;
    }

    /* JADX INFO: renamed from: q */
    private boolean m74469q(int i3) {
        if (i3 < 0 || i3 >= this.f81052r.size()) {
            return false;
        }
        for (int i4 = i3 + 1; i4 < this.f81052r.size(); i4++) {
            if (((FlexLine) this.f81052r.get(i4)).m74398c() > 0) {
                return false;
            }
        }
        if (mo74373D()) {
            return (this.f81045k & 4) != 0;
        }
        return (this.f81046l & 4) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e7  */
    /* JADX INFO: renamed from: s */
    private void m74470s(boolean z2, int i3, int i4, int i5, int i6) {
        float measuredWidth;
        float f3;
        float f4;
        int i7;
        View viewM74477l;
        int i8;
        int i9;
        float f5;
        int i10;
        LayoutParams layoutParams;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i11 = i5 - i3;
        int paddingBottom = (i6 - i4) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.f81052r.size();
        int i12 = 0;
        while (i12 < size) {
            FlexLine flexLine = (FlexLine) this.f81052r.get(i12);
            if (m74468p(i12)) {
                int i13 = this.f81047m;
                paddingBottom -= i13;
                paddingTop += i13;
            }
            int i14 = this.f81039d;
            int i15 = 1;
            if (i14 == 0) {
                measuredWidth = paddingLeft;
                f3 = i11 - paddingRight;
            } else if (i14 != 1) {
                if (i14 == 2) {
                    int i16 = flexLine.f81011e;
                    measuredWidth = paddingLeft + ((i11 - i16) / 2.0f);
                    f3 = (i11 - paddingRight) - ((i11 - i16) / 2.0f);
                } else if (i14 == 3) {
                    measuredWidth = paddingLeft;
                    int iM74398c = flexLine.m74398c();
                    f4 = (i11 - flexLine.f81011e) / (iM74398c != 1 ? iM74398c - 1 : 1.0f);
                    f3 = i11 - paddingRight;
                } else if (i14 == 4) {
                    int iM74398c2 = flexLine.m74398c();
                    f4 = iM74398c2 != 0 ? (i11 - flexLine.f81011e) / iM74398c2 : 0.0f;
                    float f6 = f4 / 2.0f;
                    measuredWidth = paddingLeft + f6;
                    f3 = (i11 - paddingRight) - f6;
                } else {
                    if (i14 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f81039d);
                    }
                    int iM74398c3 = flexLine.m74398c();
                    f4 = iM74398c3 != 0 ? (i11 - flexLine.f81011e) / (iM74398c3 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f4;
                    f3 = (i11 - paddingRight) - f4;
                }
                float fMax = Math.max(f4, 0.0f);
                i7 = 0;
                while (i7 < flexLine.f81014h) {
                    int i17 = flexLine.f81021o + i7;
                    viewM74477l = m74477l(i17);
                    if (viewM74477l != null || viewM74477l.getVisibility() == 8) {
                        i8 = paddingLeft;
                        i9 = i7;
                    } else {
                        LayoutParams layoutParams2 = (LayoutParams) viewM74477l.getLayoutParams();
                        float f7 = measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                        float f8 = f3 - ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                        if (m74467n(i17, i7)) {
                            int i18 = this.f81048n;
                            float f9 = i18;
                            f7 += f9;
                            i10 = i18;
                            f5 = f8 - f9;
                        } else {
                            f5 = f8;
                            i10 = 0;
                        }
                        int i19 = (i7 != flexLine.f81014h - i15 || (this.f81046l & 4) <= 0) ? 0 : this.f81048n;
                        if (this.f81038c != 2) {
                            i8 = paddingLeft;
                            i9 = i7;
                            layoutParams = layoutParams2;
                            if (z2) {
                                this.f81051q.m74429Q(viewM74477l, flexLine, Math.round(f5) - viewM74477l.getMeasuredWidth(), paddingTop, Math.round(f5), paddingTop + viewM74477l.getMeasuredHeight());
                            } else {
                                this.f81051q.m74429Q(viewM74477l, flexLine, Math.round(f7), paddingTop, Math.round(f7) + viewM74477l.getMeasuredWidth(), paddingTop + viewM74477l.getMeasuredHeight());
                            }
                        } else if (z2) {
                            i9 = i7;
                            i8 = paddingLeft;
                            layoutParams = layoutParams2;
                            this.f81051q.m74429Q(viewM74477l, flexLine, Math.round(f5) - viewM74477l.getMeasuredWidth(), paddingBottom - viewM74477l.getMeasuredHeight(), Math.round(f5), paddingBottom);
                        } else {
                            i8 = paddingLeft;
                            i9 = i7;
                            layoutParams = layoutParams2;
                            this.f81051q.m74429Q(viewM74477l, flexLine, Math.round(f7), paddingBottom - viewM74477l.getMeasuredHeight(), Math.round(f7) + viewM74477l.getMeasuredWidth(), paddingBottom);
                        }
                        measuredWidth = f7 + viewM74477l.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        float measuredWidth2 = f5 - ((viewM74477l.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
                        if (z2) {
                            flexLine.m74399d(viewM74477l, i19, 0, i10, 0);
                        } else {
                            flexLine.m74399d(viewM74477l, i10, 0, i19, 0);
                        }
                        f3 = measuredWidth2;
                    }
                    i7 = i9 + 1;
                    paddingLeft = i8;
                    i15 = 1;
                }
                int i20 = paddingLeft;
                int i21 = flexLine.f81013g;
                paddingTop += i21;
                paddingBottom -= i21;
                i12++;
                paddingLeft = i20;
            } else {
                int i22 = flexLine.f81011e;
                f3 = i22 - paddingLeft;
                measuredWidth = (i11 - i22) + paddingRight;
            }
            f4 = 0.0f;
            float fMax2 = Math.max(f4, 0.0f);
            i7 = 0;
            while (i7 < flexLine.f81014h) {
                int i110 = flexLine.f81021o + i7;
                viewM74477l = m74477l(i110);
                if (viewM74477l != null) {
                    i8 = paddingLeft;
                    i9 = i7;
                } else {
                    i8 = paddingLeft;
                    i9 = i7;
                }
                i7 = i9 + 1;
                paddingLeft = i8;
                i15 = 1;
            }
            int i23 = paddingLeft;
            int i24 = flexLine.f81013g;
            paddingTop += i24;
            paddingBottom -= i24;
            i12++;
            paddingLeft = i23;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e4  */
    /* JADX INFO: renamed from: t */
    private void m74471t(boolean z2, boolean z3, int i3, int i4, int i5, int i6) {
        float f3;
        int i7;
        float f4;
        float f5;
        int i8;
        View viewM74477l;
        int i9;
        float f6;
        float f7;
        int i10;
        LayoutParams layoutParams;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i11 = i6 - i4;
        int i12 = (i5 - i3) - paddingRight;
        int size = this.f81052r.size();
        for (int i13 = 0; i13 < size; i13++) {
            FlexLine flexLine = (FlexLine) this.f81052r.get(i13);
            if (m74468p(i13)) {
                int i14 = this.f81048n;
                paddingLeft += i14;
                i12 -= i14;
            }
            int i15 = this.f81039d;
            if (i15 != 0) {
                if (i15 == 1) {
                    int i16 = flexLine.f81011e;
                    f3 = (i11 - i16) + paddingBottom;
                    i7 = i16 - paddingTop;
                } else if (i15 == 2) {
                    int i17 = flexLine.f81011e;
                    f4 = (i11 - paddingBottom) - ((i11 - i17) / 2.0f);
                    f3 = paddingTop + ((i11 - i17) / 2.0f);
                    f5 = 0.0f;
                } else if (i15 == 3) {
                    f3 = paddingTop;
                    int iM74398c = flexLine.m74398c();
                    f5 = (i11 - flexLine.f81011e) / (iM74398c != 1 ? iM74398c - 1 : 1.0f);
                    f4 = i11 - paddingBottom;
                } else if (i15 == 4) {
                    int iM74398c2 = flexLine.m74398c();
                    f5 = iM74398c2 != 0 ? (i11 - flexLine.f81011e) / iM74398c2 : 0.0f;
                    float f8 = f5 / 2.0f;
                    f3 = paddingTop + f8;
                    f4 = (i11 - paddingBottom) - f8;
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f81039d);
                    }
                    int iM74398c3 = flexLine.m74398c();
                    f5 = iM74398c3 != 0 ? (i11 - flexLine.f81011e) / (iM74398c3 + 1) : 0.0f;
                    f3 = paddingTop + f5;
                    f4 = (i11 - paddingBottom) - f5;
                }
                float fMax = Math.max(f5, 0.0f);
                i8 = 0;
                while (i8 < flexLine.f81014h) {
                    int i18 = flexLine.f81021o + i8;
                    viewM74477l = m74477l(i18);
                    if (viewM74477l != null || viewM74477l.getVisibility() == 8) {
                        i9 = i8;
                    } else {
                        LayoutParams layoutParams2 = (LayoutParams) viewM74477l.getLayoutParams();
                        float f9 = f3 + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                        float f10 = f4 - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        if (m74467n(i18, i8)) {
                            int i19 = this.f81047m;
                            float f11 = i19;
                            f6 = f9 + f11;
                            i10 = i19;
                            f7 = f10 - f11;
                        } else {
                            f6 = f9;
                            f7 = f10;
                            i10 = 0;
                        }
                        int i20 = (i8 != flexLine.f81014h - 1 || (this.f81045k & 4) <= 0) ? 0 : this.f81047m;
                        if (!z2) {
                            i9 = i8;
                            layoutParams = layoutParams2;
                            if (z3) {
                                this.f81051q.m74430R(viewM74477l, flexLine, false, paddingLeft, Math.round(f7) - viewM74477l.getMeasuredHeight(), paddingLeft + viewM74477l.getMeasuredWidth(), Math.round(f7));
                            } else {
                                this.f81051q.m74430R(viewM74477l, flexLine, false, paddingLeft, Math.round(f6), paddingLeft + viewM74477l.getMeasuredWidth(), Math.round(f6) + viewM74477l.getMeasuredHeight());
                            }
                        } else if (z3) {
                            i9 = i8;
                            layoutParams = layoutParams2;
                            this.f81051q.m74430R(viewM74477l, flexLine, true, i12 - viewM74477l.getMeasuredWidth(), Math.round(f7) - viewM74477l.getMeasuredHeight(), i12, Math.round(f7));
                        } else {
                            i9 = i8;
                            layoutParams = layoutParams2;
                            this.f81051q.m74430R(viewM74477l, flexLine, true, i12 - viewM74477l.getMeasuredWidth(), Math.round(f6), i12, Math.round(f6) + viewM74477l.getMeasuredHeight());
                        }
                        LayoutParams layoutParams3 = layoutParams;
                        float measuredHeight = f6 + viewM74477l.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin;
                        float measuredHeight2 = f7 - ((viewM74477l.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin);
                        if (z3) {
                            flexLine.m74399d(viewM74477l, 0, i20, 0, i10);
                        } else {
                            flexLine.m74399d(viewM74477l, 0, i10, 0, i20);
                        }
                        f3 = measuredHeight;
                        f4 = measuredHeight2;
                    }
                    i8 = i9 + 1;
                }
                int i21 = flexLine.f81013g;
                paddingLeft += i21;
                i12 -= i21;
            } else {
                f3 = paddingTop;
                i7 = i11 - paddingBottom;
            }
            f4 = i7;
            f5 = 0.0f;
            float fMax2 = Math.max(f5, 0.0f);
            i8 = 0;
            while (i8 < flexLine.f81014h) {
                int i110 = flexLine.f81021o + i8;
                viewM74477l = m74477l(i110);
                if (viewM74477l != null) {
                    i9 = i8;
                } else {
                    i9 = i8;
                }
                i8 = i9 + 1;
            }
            int i22 = flexLine.f81013g;
            paddingLeft += i22;
            i12 -= i22;
        }
    }

    /* JADX INFO: renamed from: u */
    private void m74472u(int i3, int i4) {
        this.f81052r.clear();
        this.f81053s.m74452a();
        this.f81051q.m74435c(this.f81053s, i3, i4);
        this.f81052r = this.f81053s.f81030a;
        this.f81051q.m74445p(i3, i4);
        if (this.f81040f == 3) {
            for (FlexLine flexLine : this.f81052r) {
                int iMax = Integer.MIN_VALUE;
                for (int i5 = 0; i5 < flexLine.f81014h; i5++) {
                    View viewM74477l = m74477l(flexLine.f81021o + i5);
                    if (viewM74477l != null && viewM74477l.getVisibility() != 8) {
                        LayoutParams layoutParams = (LayoutParams) viewM74477l.getLayoutParams();
                        iMax = this.f81038c != 2 ? Math.max(iMax, viewM74477l.getMeasuredHeight() + Math.max(flexLine.f81018l - viewM74477l.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) : Math.max(iMax, viewM74477l.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + Math.max((flexLine.f81018l - viewM74477l.getMeasuredHeight()) + viewM74477l.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
                    }
                }
                flexLine.f81013g = iMax;
            }
        }
        this.f81051q.m74444o(i3, i4, getPaddingTop() + getPaddingBottom());
        this.f81051q.m74432X();
        m74474w(this.f81037b, i3, i4, this.f81053s.f81031b);
    }

    /* JADX INFO: renamed from: v */
    private void m74473v(int i3, int i4) {
        this.f81052r.clear();
        this.f81053s.m74452a();
        this.f81051q.m74438f(this.f81053s, i3, i4);
        this.f81052r = this.f81053s.f81030a;
        this.f81051q.m74445p(i3, i4);
        this.f81051q.m74444o(i3, i4, getPaddingLeft() + getPaddingRight());
        this.f81051q.m74432X();
        m74474w(this.f81037b, i3, i4, this.f81053s.f81031b);
    }

    /* JADX INFO: renamed from: w */
    private void m74474w(int i3, int i4, int i5, int i6) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i5);
        if (i3 == 0 || i3 == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i3 != 2 && i3 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + i3);
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i6 = View.combineMeasuredStates(i6, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i4, i6);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i4, i6);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException("Unknown width mode is set: " + mode);
            }
            if (size < largestMainSize) {
                i6 = View.combineMeasuredStates(i6, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i4, i6);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i6 = View.combineMeasuredStates(i6, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i5, i6);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i5, i6);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException("Unknown height mode is set: " + mode2);
            }
            if (size2 < sumOfCrossSize) {
                i6 = View.combineMeasuredStates(i6, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i5, i6);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    /* JADX INFO: renamed from: x */
    private void m74475x() {
        if (this.f81043i == null && this.f81044j == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: A */
    public void mo74372A(int i3, View view) {
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: D */
    public boolean mo74373D() {
        int i3 = this.f81037b;
        return i3 == 0 || i3 == 1;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (this.f81050p == null) {
            this.f81050p = new SparseIntArray(getChildCount());
        }
        this.f81049o = this.f81051q.m74443n(view, i3, layoutParams, this.f81050p);
        super.addView(view, i3, layoutParams);
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: c */
    public void mo74374c(View view, int i3, int i4, FlexLine flexLine) {
        if (m74467n(i3, i4)) {
            if (mo74373D()) {
                int i5 = flexLine.f81011e;
                int i6 = this.f81048n;
                flexLine.f81011e = i5 + i6;
                flexLine.f81012f += i6;
                return;
            }
            int i7 = flexLine.f81011e;
            int i8 = this.f81047m;
            flexLine.f81011e = i7 + i8;
            flexLine.f81012f += i8;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignContent() {
        return this.f81041g;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignItems() {
        return this.f81040f;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.f81043i;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.f81044j;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexDirection() {
        return this.f81037b;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<FlexLine> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f81052r.size());
        for (FlexLine flexLine : this.f81052r) {
            if (flexLine.m74398c() != 0) {
                arrayList.add(flexLine);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public List<FlexLine> getFlexLinesInternal() {
        return this.f81052r;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexWrap() {
        return this.f81038c;
    }

    public int getJustifyContent() {
        return this.f81039d;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getLargestMainSize() {
        Iterator it = this.f81052r.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((FlexLine) it.next()).f81011e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getMaxLine() {
        return this.f81042h;
    }

    public int getShowDividerHorizontal() {
        return this.f81045k;
    }

    public int getShowDividerVertical() {
        return this.f81046l;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getSumOfCrossSize() {
        int size = this.f81052r.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            FlexLine flexLine = (FlexLine) this.f81052r.get(i4);
            if (m74468p(i4)) {
                i3 += mo74373D() ? this.f81047m : this.f81048n;
            }
            if (m74469q(i4)) {
                i3 += mo74373D() ? this.f81047m : this.f81048n;
            }
            i3 += flexLine.f81013g;
        }
        return i3;
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: h */
    public View mo74375h(int i3) {
        return getChildAt(i3);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: j */
    public int mo74376j(int i3, int i4, int i5) {
        return ViewGroup.getChildMeasureSpec(i3, i4, i5);
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: k */
    public int mo74377k(View view) {
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public View m74477l(int i3) {
        if (i3 < 0) {
            return null;
        }
        int[] iArr = this.f81049o;
        if (i3 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i3]);
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: m */
    public View mo74378m(int i3) {
        return m74477l(i3);
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: o */
    public int mo74379o(View view, int i3, int i4) {
        int i5;
        int i6;
        if (mo74373D()) {
            i5 = m74467n(i3, i4) ? this.f81048n : 0;
            if ((this.f81046l & 4) <= 0) {
                return i5;
            }
            i6 = this.f81048n;
        } else {
            i5 = m74467n(i3, i4) ? this.f81047m : 0;
            if ((this.f81045k & 4) <= 0) {
                return i5;
            }
            i6 = this.f81047m;
        }
        return i5 + i6;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f81044j == null && this.f81043i == null) {
            return;
        }
        if (this.f81045k == 0 && this.f81046l == 0) {
            return;
        }
        int iM27870F = ViewCompat.m27870F(this);
        int i3 = this.f81037b;
        if (i3 == 0) {
            m74463d(canvas, iM27870F == 1, this.f81038c == 2);
            return;
        }
        if (i3 == 1) {
            m74463d(canvas, iM27870F != 1, this.f81038c == 2);
            return;
        }
        if (i3 == 2) {
            boolean z2 = iM27870F == 1;
            if (this.f81038c == 2) {
                z2 = !z2;
            }
            m74464e(canvas, z2, false);
            return;
        }
        if (i3 != 3) {
            return;
        }
        boolean z3 = iM27870F == 1;
        if (this.f81038c == 2) {
            z3 = !z3;
        }
        m74464e(canvas, z3, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        boolean z3;
        int iM27870F = ViewCompat.m27870F(this);
        int i7 = this.f81037b;
        if (i7 == 0) {
            m74470s(iM27870F == 1, i3, i4, i5, i6);
            return;
        }
        if (i7 == 1) {
            m74470s(iM27870F != 1, i3, i4, i5, i6);
            return;
        }
        if (i7 == 2) {
            z3 = iM27870F == 1;
            m74471t(this.f81038c == 2 ? !z3 : z3, false, i3, i4, i5, i6);
        } else if (i7 == 3) {
            z3 = iM27870F == 1;
            m74471t(this.f81038c == 2 ? !z3 : z3, true, i3, i4, i5, i6);
        } else {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f81037b);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        if (this.f81050p == null) {
            this.f81050p = new SparseIntArray(getChildCount());
        }
        if (this.f81051q.m74428O(this.f81050p)) {
            this.f81049o = this.f81051q.m74442m(this.f81050p);
        }
        int i5 = this.f81037b;
        if (i5 == 0 || i5 == 1) {
            m74472u(i3, i4);
            return;
        }
        if (i5 == 2 || i5 == 3) {
            m74473v(i3, i4);
            return;
        }
        throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f81037b);
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: r */
    public int mo74380r(int i3, int i4, int i5) {
        return ViewGroup.getChildMeasureSpec(i3, i4, i5);
    }

    public void setAlignContent(int i3) {
        if (this.f81041g != i3) {
            this.f81041g = i3;
            requestLayout();
        }
    }

    public void setAlignItems(int i3) {
        if (this.f81040f != i3) {
            this.f81040f = i3;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable drawable) {
        if (drawable == this.f81043i) {
            return;
        }
        this.f81043i = drawable;
        if (drawable != null) {
            this.f81047m = drawable.getIntrinsicHeight();
        } else {
            this.f81047m = 0;
        }
        m74475x();
        requestLayout();
    }

    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        if (drawable == this.f81044j) {
            return;
        }
        this.f81044j = drawable;
        if (drawable != null) {
            this.f81048n = drawable.getIntrinsicWidth();
        } else {
            this.f81048n = 0;
        }
        m74475x();
        requestLayout();
    }

    public void setFlexDirection(int i3) {
        if (this.f81037b != i3) {
            this.f81037b = i3;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexLines(List<FlexLine> list) {
        this.f81052r = list;
    }

    public void setFlexWrap(int i3) {
        if (this.f81038c != i3) {
            this.f81038c = i3;
            requestLayout();
        }
    }

    public void setJustifyContent(int i3) {
        if (this.f81039d != i3) {
            this.f81039d = i3;
            requestLayout();
        }
    }

    public void setMaxLine(int i3) {
        if (this.f81042h != i3) {
            this.f81042h = i3;
            requestLayout();
        }
    }

    public void setShowDivider(int i3) {
        setShowDividerVertical(i3);
        setShowDividerHorizontal(i3);
    }

    public void setShowDividerHorizontal(int i3) {
        if (i3 != this.f81045k) {
            this.f81045k = i3;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i3) {
        if (i3 != this.f81046l) {
            this.f81046l = i3;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: z */
    public void mo74381z(FlexLine flexLine) {
        if (mo74373D()) {
            if ((this.f81046l & 4) > 0) {
                int i3 = flexLine.f81011e;
                int i4 = this.f81048n;
                flexLine.f81011e = i3 + i4;
                flexLine.f81012f += i4;
                return;
            }
            return;
        }
        if ((this.f81045k & 4) > 0) {
            int i5 = flexLine.f81011e;
            int i6 = this.f81047m;
            flexLine.f81011e = i5 + i6;
            flexLine.f81012f += i6;
        }
    }
}
