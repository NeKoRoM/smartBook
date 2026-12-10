package com.p346my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.common.models.ImageData;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.my.target.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC17986q0 extends LinearLayout implements View.OnTouchListener, InterfaceC17969p0 {

    /* JADX INFO: renamed from: a */
    public final C17995q9 f128844a;

    /* JADX INFO: renamed from: b */
    public final TextView f128845b;

    /* JADX INFO: renamed from: c */
    public final TextView f128846c;

    /* JADX INFO: renamed from: d */
    public final Button f128847d;

    /* JADX INFO: renamed from: e */
    public final C17778e9 f128848e;

    /* JADX INFO: renamed from: f */
    public final Set f128849f;

    /* JADX INFO: renamed from: g */
    public final int f128850g;

    /* JADX INFO: renamed from: h */
    public final int f128851h;

    /* JADX INFO: renamed from: i */
    public final int f128852i;

    /* JADX INFO: renamed from: j */
    public InterfaceC17969p0.a f128853j;

    /* JADX INFO: renamed from: k */
    public ImageData f128854k;

    /* JADX INFO: renamed from: l */
    public boolean f128855l;

    public ViewOnTouchListenerC17986q0(Context context, C18010r8 c18010r8, C17778e9 c17778e9) {
        super(context);
        this.f128849f = new HashSet();
        setOrientation(1);
        this.f128848e = c17778e9;
        this.f128844a = new C17995q9(context);
        this.f128845b = new TextView(context);
        this.f128846c = new TextView(context);
        this.f128847d = new Button(context);
        this.f128850g = c17778e9.m116726a(C17778e9.f128043T);
        this.f128851h = c17778e9.m116726a(C17778e9.f128055i);
        this.f128852i = c17778e9.m116726a(C17778e9.f128031H);
        m117616a(c18010r8);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void setClickArea(@NonNull C18100x0 c18100x0) {
        setOnTouchListener(this);
        this.f128844a.setOnTouchListener(this);
        this.f128845b.setOnTouchListener(this);
        this.f128846c.setOnTouchListener(this);
        this.f128847d.setOnTouchListener(this);
        this.f128849f.clear();
        if (c18100x0.f129443m) {
            this.f128855l = true;
            return;
        }
        if (c18100x0.f129437g) {
            this.f128849f.add(this.f128847d);
        } else {
            this.f128847d.setEnabled(false);
            this.f128849f.remove(this.f128847d);
        }
        if (c18100x0.f129442l) {
            this.f128849f.add(this);
        } else {
            this.f128849f.remove(this);
        }
        if (c18100x0.f129431a) {
            this.f128849f.add(this.f128845b);
        } else {
            this.f128849f.remove(this.f128845b);
        }
        if (c18100x0.f129432b) {
            this.f128849f.add(this.f128846c);
        } else {
            this.f128849f.remove(this.f128846c);
        }
        if (c18100x0.f129434d) {
            this.f128849f.add(this.f128844a);
        } else {
            this.f128849f.remove(this.f128844a);
        }
    }

    @Override // com.p346my.target.InterfaceC17969p0
    /* JADX INFO: renamed from: a */
    public View mo117564a() {
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final void m117615a(int i3, int i4) {
        this.f128844a.measure(i3, i4);
        if (this.f128845b.getVisibility() == 0) {
            this.f128845b.measure(i3, i4);
        }
        if (this.f128846c.getVisibility() == 0) {
            this.f128846c.measure(i3, i4);
        }
        if (this.f128847d.getVisibility() == 0) {
            C17881ka.m117162a(this.f128847d, this.f128844a.getMeasuredWidth() - (this.f128848e.m116726a(C17778e9.f128039P) * 2), this.f128850g, 1073741824);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117616a(C18010r8 c18010r8) {
        this.f128847d.setTransformationMethod(null);
        this.f128847d.setSingleLine();
        this.f128847d.setTextSize(1, this.f128848e.m116726a(C17778e9.f128069w));
        Button button = this.f128847d;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        button.setEllipsize(truncateAt);
        this.f128847d.setGravity(17);
        this.f128847d.setIncludeFontPadding(false);
        Button button2 = this.f128847d;
        int i3 = this.f128851h;
        button2.setPadding(i3, 0, i3, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        C17778e9 c17778e9 = this.f128848e;
        int i4 = C17778e9.f128039P;
        layoutParams.leftMargin = c17778e9.m116726a(i4);
        layoutParams.rightMargin = this.f128848e.m116726a(i4);
        layoutParams.topMargin = this.f128852i;
        layoutParams.gravity = 1;
        this.f128847d.setLayoutParams(layoutParams);
        C17881ka.m117171b(this.f128847d, c18010r8.m117774d(), c18010r8.m117778f(), this.f128848e.m116726a(C17778e9.f128061o));
        this.f128847d.setTextColor(c18010r8.m117776e());
        this.f128845b.setTextSize(1, this.f128848e.m116726a(C17778e9.f128040Q));
        this.f128845b.setTextColor(c18010r8.m117787k());
        this.f128845b.setIncludeFontPadding(false);
        TextView textView = this.f128845b;
        C17778e9 c17778e10 = this.f128848e;
        int i5 = C17778e9.f128038O;
        textView.setPadding(c17778e10.m116726a(i5), 0, this.f128848e.m116726a(i5), 0);
        this.f128845b.setTypeface(null, 1);
        this.f128845b.setLines(this.f128848e.m116726a(C17778e9.f128027D));
        this.f128845b.setEllipsize(truncateAt);
        this.f128845b.setGravity(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = this.f128851h;
        this.f128845b.setLayoutParams(layoutParams2);
        this.f128846c.setTextColor(c18010r8.m117786j());
        this.f128846c.setIncludeFontPadding(false);
        this.f128846c.setLines(this.f128848e.m116726a(C17778e9.f128028E));
        this.f128846c.setTextSize(1, this.f128848e.m116726a(C17778e9.f128041R));
        this.f128846c.setEllipsize(truncateAt);
        this.f128846c.setPadding(this.f128848e.m116726a(i5), 0, this.f128848e.m116726a(i5), 0);
        this.f128846c.setGravity(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        this.f128846c.setLayoutParams(layoutParams3);
        C17881ka.m117172b(this, "card_view");
        C17881ka.m117172b(this.f128845b, "card_title_text");
        C17881ka.m117172b(this.f128846c, "card_description_text");
        C17881ka.m117172b(this.f128847d, "card_cta_button");
        C17881ka.m117172b(this.f128844a, "card_image");
        addView(this.f128844a);
        addView(this.f128845b);
        addView(this.f128846c);
        addView(this.f128847d);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        m117615a(i3, i4);
        if (getMeasuredHeight() > 0 && getMeasuredWidth() > 0 && getMeasuredWidth() == size) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        int measuredWidth = this.f128844a.getMeasuredWidth();
        int measuredHeight = this.f128844a.getMeasuredHeight();
        if (size <= size2) {
            measuredHeight = getPaddingBottom() + getPaddingTop();
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                View childAt = getChildAt(i5);
                int measuredHeight2 = measuredHeight + childAt.getMeasuredHeight() + childAt.getPaddingTop() + childAt.getPaddingBottom();
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = measuredHeight2 + layoutParams.topMargin + layoutParams.bottomMargin;
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean zContains;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                setBackgroundColor(0);
                this.f128847d.setPressed(false);
                if (this.f128853j != null) {
                    int i3 = 2;
                    if (!this.f128855l) {
                        zContains = this.f128849f.contains(view);
                        if (!zContains || view != this.f128847d) {
                            i3 = 1;
                        }
                    } else if (view == this.f128847d) {
                        zContains = true;
                    } else {
                        zContains = true;
                        i3 = 1;
                    }
                    this.f128853j.mo117565a(zContains, i3);
                }
            } else if (action == 3) {
                setBackgroundColor(0);
                this.f128847d.setPressed(false);
            }
        } else if (this.f128855l || this.f128849f.contains(view)) {
            Button button = this.f128847d;
            if (view == button) {
                button.setPressed(true);
            } else {
                setBackgroundColor(-13421773);
            }
        }
        return true;
    }

    @Override // com.p346my.target.InterfaceC17969p0
    public void setBanner(@Nullable C18039t3 c18039t3) {
        if (c18039t3 == null) {
            this.f128849f.clear();
            ImageData imageData = this.f128854k;
            if (imageData != null) {
                C17954o2.m117510a(imageData, this.f128844a);
            }
            this.f128844a.setPlaceholderDimensions(0, 0);
            this.f128845b.setVisibility(8);
            this.f128846c.setVisibility(8);
            this.f128847d.setVisibility(8);
            return;
        }
        ImageData image = c18039t3.getImage();
        this.f128854k = image;
        if (image != null) {
            this.f128844a.setPlaceholderDimensions(image.getWidth(), this.f128854k.getHeight());
            C17954o2.m117514b(this.f128854k, this.f128844a);
        }
        if (c18039t3.isImageOnly()) {
            this.f128845b.setVisibility(8);
            this.f128846c.setVisibility(8);
            this.f128847d.setVisibility(8);
        } else {
            this.f128845b.setVisibility(0);
            this.f128846c.setVisibility(0);
            this.f128847d.setVisibility(0);
            this.f128845b.setText(c18039t3.getTitle());
            this.f128846c.setText(c18039t3.getDescription());
            this.f128847d.setText(c18039t3.getCtaText());
        }
        setClickArea(c18039t3.getClickArea());
    }

    @Override // com.p346my.target.InterfaceC17969p0
    public void setListener(@Nullable InterfaceC17969p0.a aVar) {
        this.f128853j = aVar;
    }
}
