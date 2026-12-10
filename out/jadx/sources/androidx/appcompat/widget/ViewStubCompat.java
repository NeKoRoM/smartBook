package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public final class ViewStubCompat extends View {

    /* JADX INFO: renamed from: b */
    private int f3600b;

    /* JADX INFO: renamed from: c */
    private int f3601c;

    /* JADX INFO: renamed from: d */
    private WeakReference f3602d;

    /* JADX INFO: renamed from: f */
    private LayoutInflater f3603f;

    /* JADX INFO: renamed from: g */
    private OnInflateListener f3604g;

    /* JADX INFO: loaded from: classes.dex */
    public interface OnInflateListener {
        /* JADX INFO: renamed from: a */
        void m1936a(ViewStubCompat viewStubCompat, View view);
    }

    public ViewStubCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f3600b = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f1997a4, i3, 0);
        this.f3601c = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f2015d4, -1);
        this.f3600b = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f2009c4, 0);
        setId(typedArrayObtainStyledAttributes.getResourceId(R.styleable.f2003b4, -1));
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    /* JADX INFO: renamed from: a */
    public View m1935a() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        }
        if (this.f3600b == 0) {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        LayoutInflater layoutInflaterFrom = this.f3603f;
        if (layoutInflaterFrom == null) {
            layoutInflaterFrom = LayoutInflater.from(getContext());
        }
        View viewInflate = layoutInflaterFrom.inflate(this.f3600b, viewGroup, false);
        int i3 = this.f3601c;
        if (i3 != -1) {
            viewInflate.setId(i3);
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(viewInflate, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(viewInflate, iIndexOfChild);
        }
        this.f3602d = new WeakReference(viewInflate);
        OnInflateListener onInflateListener = this.f3604g;
        if (onInflateListener != null) {
            onInflateListener.m1936a(this, viewInflate);
        }
        return viewInflate;
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    public int getInflatedId() {
        return this.f3601c;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f3603f;
    }

    public int getLayoutResource() {
        return this.f3600b;
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i3) {
        this.f3601c = i3;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f3603f = layoutInflater;
    }

    public void setLayoutResource(int i3) {
        this.f3600b = i3;
    }

    public void setOnInflateListener(OnInflateListener onInflateListener) {
        this.f3604g = onInflateListener;
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        WeakReference weakReference = this.f3602d;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (view == null) {
                throw new IllegalStateException("setVisibility called on un-referenced view");
            }
            view.setVisibility(i3);
            return;
        }
        super.setVisibility(i3);
        if (i3 == 0 || i3 == 4) {
            m1935a();
        }
    }
}
